// The b4n1-web Go example: fetch one page in light mode and read its markdown.
// The URL arrives as argv[1] (the harness serves a local page), so the example
// runs with no internet. It exits non-zero when the page content is not there.
package main

import (
	"context"
	"fmt"
	"os"
	"strings"
	"time"

	b4n1web "github.com/B4N1-com/b4n1-web/sdks/go"
)

const marker = "B4N1WEB_EXAMPLE_MARKER"

func main() {
	url := "https://example.com"
	if len(os.Args) > 1 {
		url = os.Args[1]
	}

	browser, err := b4n1web.New(b4n1web.Options{Mode: b4n1web.ModeLight, Timeout: 15 * time.Second})
	if err != nil {
		fmt.Fprintln(os.Stderr, "b4n1-web go example failed:", err)
		os.Exit(1)
	}
	defer browser.Close()

	page, err := browser.Goto(context.Background(), url, "")
	if err != nil {
		fmt.Fprintln(os.Stderr, "b4n1-web go example failed:", err)
		os.Exit(1)
	}
	fmt.Println("b4n1-web go example:", page.URL)
	if !strings.Contains(page.Markdown, marker) {
		fmt.Fprintln(os.Stderr, "marker missing from the page")
		os.Exit(1)
	}
	fmt.Println("b4n1-web go example ok")
}
