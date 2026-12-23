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

func main() {
	godotenv.Load()
	token := os.Getenv("HF_TOKEN")
	if token == "" {
		fmt.Println("Укажите HF_TOKEN в файле .env")
		return
	}

	// 1. Выбор модели
	input := bufio.NewScanner(os.Stdin)
	var chat RequestBody
	fmt.Println("Выберите модель: 1 — Llama, 2 — Qwen, 3 — DeepSeek")
	input.Scan()
	switch input.Text() {
	case "1":
		chat.Model = "meta-llama/Llama-3.1-8B-Instruct"
	case "2":
		chat.Model = "Qwen/Qwen3-32B"
	case "3":
		chat.Model = "deepseek-ai/DeepSeek-V3-0324"
	default:
		fmt.Println("Нужно ввести 1, 2 или 3")
		return
	}

	// 2. При необходимости добавляем к первому вопросу текст из файла.
	fmt.Println("Путь к файлу для отправки модели (Enter — без файла):")
	input.Scan()
	path := strings.Trim(input.Text(), " \"")
	text := ""
	if path != "" {
		data, err := os.ReadFile(path)
		if err != nil {
			fmt.Println("Не удалось прочитать файл")
			return
		}
		text = "\n" + string(data)
	}

	// 3. После каждого ответа сохраняем оба сообщения.
	fmt.Println("Введите вопрос. Пустая строка завершает чат.")
	for input.Scan() {
		question := input.Text()
		if question == "" {
			break
		}

		user := Message{"user", question + text}
		chat.Messages = append(chat.Messages, user)
		answer, err := ask(chat, token)
		if err != nil {
			fmt.Println(err)
			return
		}
		fmt.Println("Ответ:", answer)
		chat.Messages = append(chat.Messages, Message{"assistant", answer})
		text = ""
	}
}

func ask(chat RequestBody, token string) (string, error) {
	// Собираем запрос к Hugging Face.
	url := "https://router.huggingface.co/v1/chat/completions"
	data, err := json.Marshal(chat)
	if err != nil {
		return "", err
	}
	req, err := http.NewRequest("POST", url, bytes.NewReader(data))
	if err != nil {
		return "", err
	}
	req.Header.Set("Authorization", "Bearer "+token)
	req.Header.Set("Content-Type", "application/json")

	// Отправляем запрос и читаем ответ.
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
	return result.Choices[0].Message.Content, nil
}
