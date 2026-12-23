package main

import (
	"bufio"
	"bytes"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"os"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/joho/godotenv"
)

const endpoint = "https://router.huggingface.co/v1/chat/completions"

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

var models = []string{
	"meta-llama/Llama-3.1-8B-Instruct",
	"Qwen/Qwen3-32B",
	"deepseek-ai/DeepSeek-V3-0324",
}

func selectModel(value string) string {
	for i, name := range models {
		if value == fmt.Sprint(i+1) {
			return name
		}
	}
	if strings.Contains(value, "/") && !strings.ContainsAny(value, " \t") {
		return value
	}
	return ""
}

func readDataset(path string) (string, error) {
	file, err := os.Open(path)
	if err != nil {
		return "", err
	}
	defer file.Close()
	const limit = 64 * 1024
	data, err := io.ReadAll(io.LimitReader(file, limit+1))
	if err != nil {
		return "", err
	}
	if len(data) > limit {
		return "", fmt.Errorf("файл больше 64 КиБ")
	}
	if !utf8.Valid(data) || len(bytes.TrimSpace(data)) == 0 {
		return "", fmt.Errorf("нужен непустой текст в UTF-8")
	}
	return string(data), nil
}

func ask(client *http.Client, url, token string, chat RequestBody) (string, error) {
	data, err := json.Marshal(chat)
	if err != nil {
		return "", err
	}
	req, err := http.NewRequest(http.MethodPost, url, bytes.NewReader(data))
	if err != nil {
		return "", err
	}
	req.Header.Set("Authorization", "Bearer "+token)
	req.Header.Set("Content-Type", "application/json")
	resp, err := client.Do(req)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()
	if resp.StatusCode != http.StatusOK {
		return "", fmt.Errorf("Hugging Face вернул %s. Проверьте токен, лимит и доступность модели", resp.Status)
	}
	var result ResponseBody
	if err := json.NewDecoder(resp.Body).Decode(&result); err != nil {
		return "", err
	}
	if len(result.Choices) == 0 || strings.TrimSpace(result.Choices[0].Message.Content) == "" {
		return "", fmt.Errorf("модель вернула пустой ответ")
	}
	return result.Choices[0].Message.Content, nil
}

func run(input io.Reader, output io.Writer, client *http.Client, url, token string) {
	scanner := bufio.NewScanner(input)
	fmt.Fprintln(output, "Выберите модель по номеру или введите её ID:")
	for i, m := range models {
		fmt.Fprintf(output, "%d. %s\n", i+1, m)
	}
	var model string
	for model == "" {
		fmt.Fprint(output, "Модель > ")
		if !scanner.Scan() {
			return
		}
		model = selectModel(strings.TrimSpace(scanner.Text()))
		if model == "" {
			fmt.Fprintln(output, "Укажите номер из списка или ID вида автор/модель")
		}
	}
	history := []Message{{"system", "Отвечай на русском языке. Используй приложенные данные для ответа на вопрос."}}
	fmt.Fprintln(output, "/file путь — прикрепить текст к следующему вопросу, /clear — очистить историю, /exit — выйти.")
	fmt.Fprintln(output, "Данные файла будут отправлены модели вместе с вопросом. Не прикрепляйте секреты.")
	var dataset string
	for {
		fmt.Fprint(output, "Вы > ")
		if !scanner.Scan() {
			break
		}
		question := strings.TrimSpace(scanner.Text())
		switch {
		case question == "":
			continue
		case question == "/exit":
			return
		case question == "/clear":
			history = history[:1]
			dataset = ""
			fmt.Fprintln(output, "Диалог очищен")
			continue
		case question == "/file" || strings.HasPrefix(question, "/file "):
			path := strings.Trim(strings.TrimSpace(strings.TrimPrefix(question, "/file")), "\"")
			text, err := readDataset(path)
			if err != nil {
				fmt.Fprintln(output, "Ошибка чтения:", err)
				continue
			}
			dataset = text
			fmt.Fprintln(output, "Файл прикреплён. Введите вопрос.")
			continue
		}
		if dataset != "" {
			question += "\n\nДанные из файла:\n" + dataset
		}
		messages := append(history, Message{"user", question})
		answer, err := ask(client, url, token, RequestBody{model, messages})
		if err != nil {
			fmt.Fprintln(output, "Ошибка:", err)
			continue
		}
		fmt.Fprintln(output, "Модель >", answer)
		// Сохраняем пару только после успешного ответа.
		history = append(messages, Message{"assistant", answer})
		dataset = ""
	}
	if err := scanner.Err(); err != nil {
		fmt.Fprintln(output, err)
	}
}

func main() {
	if err := godotenv.Load(); err != nil && !os.IsNotExist(err) {
		fmt.Println("Ошибка чтения .env")
		return
	}
	token := strings.TrimSpace(os.Getenv("HF_TOKEN"))
	if token == "" {
		fmt.Println("Задайте HF_TOKEN в файле .env или в переменных окружения")
		return
	}
	fmt.Println("HF_TOKEN загружен")
	client := &http.Client{Timeout: 90 * time.Second}
	run(os.Stdin, os.Stdout, client, endpoint, token)
}
