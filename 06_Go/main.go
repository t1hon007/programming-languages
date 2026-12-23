package main

import (
	"bufio"
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
	"os"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/joho/godotenv"
)

type Message struct {
	Role    string `json:"role"`
	Content string `json:"content"`
}

type RequestBody struct {
	Model    string    `json:"model"`
	Messages []Message `json:"messages"`
}

type ResponseBody struct {
	Choices []struct {
		Message Message `json:"message"`
	} `json:"choices"`
}

// Отправляем модели всю переписку и получаем один ответ.
func ask(chat RequestBody, token string) (string, error) {
	data, err := json.Marshal(chat)
	if err != nil {
		return "", err
	}

	url := "https://router.huggingface.co/v1/chat/completions"
	req, err := http.NewRequest("POST", url, bytes.NewReader(data))
	if err != nil {
		return "", err
	}
	req.Header.Set("Authorization", "Bearer "+token)
	req.Header.Set("Content-Type", "application/json")

	client := http.Client{Timeout: 90 * time.Second}
	resp, err := client.Do(req)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()

	if resp.StatusCode != 200 {
		return "", fmt.Errorf("ошибка сервера: %s", resp.Status)
	}

	var result ResponseBody
	err = json.NewDecoder(resp.Body).Decode(&result)
	if err != nil {
		return "", err
	}
	if len(result.Choices) == 0 {
		return "", fmt.Errorf("нет ответа")
	}
	answer := result.Choices[0].Message.Content
	if strings.TrimSpace(answer) == "" {
		return "", fmt.Errorf("пустой ответ")
	}
	return answer, nil
}

func main() {
	godotenv.Load()
	token := strings.TrimSpace(os.Getenv("HF_TOKEN"))
	if token == "" {
		fmt.Println("Укажите HF_TOKEN в файле .env")
		return
	}
	fmt.Println("Токен загружен")

	input := bufio.NewScanner(os.Stdin)
	fmt.Println("1. Llama   2. Qwen   3. DeepSeek")
	fmt.Println("Введите номер или ID модели:")
	if !input.Scan() {
		return
	}

	var chat RequestBody
	choice := strings.TrimSpace(input.Text())
	switch choice {
	case "1":
		chat.Model = "meta-llama/Llama-3.1-8B-Instruct"
	case "2":
		chat.Model = "Qwen/Qwen3-32B"
	case "3":
		chat.Model = "deepseek-ai/DeepSeek-V3-0324"
	default:
		if !strings.Contains(choice, "/") {
			fmt.Println("Нет такой модели")
			return
		}
		chat.Model = choice
	}

	fmt.Println("/file путь — отправить файл с вопросом")
	fmt.Println("/clear — очистить чат, /exit — выйти")
	fileText := ""

	for {
		fmt.Print("Вы > ")
		if !input.Scan() {
			break
		}
		question := strings.TrimSpace(input.Text())
		if question == "/exit" {
			break
		}
		if question == "" {
			continue
		}
		if question == "/clear" {
			chat.Messages = nil
			fileText = ""
			continue
		}
		if strings.HasPrefix(question, "/file ") {
			path := strings.TrimPrefix(question, "/file ")
			path = strings.Trim(path, " \"")
			data, err := os.ReadFile(path)
			if err != nil {
				fmt.Println("Не удалось прочитать файл")
				continue
			}
			if len(data) > 65536 || !utf8.Valid(data) || len(data) == 0 {
				fmt.Println("Нужен непустой текстовый файл UTF-8 до 64 КБ")
				continue
			}
			fileText = string(data)
			fmt.Println("Файл прикреплён. Введите вопрос.")
			continue
		}

		if fileText != "" {
			question += "\n" + fileText
		}

		// Если запрос не удался, в истории останутся только прошлые сообщения.
		previous := chat.Messages
		chat.Messages = append(chat.Messages, Message{"user", question})
		answer, err := ask(chat, token)
		if err != nil {
			fmt.Println(err)
			chat.Messages = previous
			continue
		}

		fmt.Println("Модель >", answer)
		chat.Messages = append(chat.Messages, Message{"assistant", answer})
		fileText = ""
	}
}
