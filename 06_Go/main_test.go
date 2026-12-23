package main

import (
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestDialog(t *testing.T) {
	path := filepath.Join(t.TempDir(), "example data.txt")
	if err := os.WriteFile(path, []byte("Казань 15"), 0600); err != nil {
		t.Fatal(err)
	}
	var requests []RequestBody
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.Method != "POST" || r.Header.Get("Authorization") != "Bearer test" || r.Header.Get("Content-Type") != "application/json" {
			t.Error("Неверные параметры запроса")
		}
		var body RequestBody
		if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
			t.Error(err)
		}
		requests = append(requests, body)
		if len(requests) == 2 {
			http.Error(w, "busy", 429)
			return
		}
		fmt.Fprint(w, `{"choices":[{"message":{"role":"assistant","content":"Ответ"}}]}`)
	}))
	defer server.Close()
	input := "2\n/file \"" + path + "\"\nГород?\nОшибка\nСколько?\n/clear\nНовый\n/exit\n"
	var output bytes.Buffer
	run(strings.NewReader(input), &output, server.Client(), server.URL, "test")
	if len(requests) != 4 {
		t.Fatal(output.String())
	}
	if requests[0].Model != models[1] || len(requests[0].Messages) != 2 || !strings.Contains(requests[0].Messages[1].Content, "Казань 15") {
		t.Fatal(requests[0])
	}
	m := requests[2].Messages
	if len(m) != 4 || m[2] != (Message{"assistant", "Ответ"}) || m[3].Content != "Сколько?" {
		t.Fatal(m)
	}
	if len(requests[3].Messages) != 2 || !strings.Contains(output.String(), "429") {
		t.Fatal(output.String())
	}
}

func TestModel(t *testing.T) {
	if selectModel("1") != models[0] || selectModel("99") != "" || selectModel("org/model") != "org/model" {
		t.Fatal("Ошибка выбора модели")
	}
}
