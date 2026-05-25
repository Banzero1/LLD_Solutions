Functional Requirements
User provides a starting URL.
Example:
https://example.com
System crawls pages concurrently.
Each page may contain multiple links.
Extract links and crawl them recursively.
Avoid visiting same URL twice.
Limit maximum worker threads to N.
Stop after crawling K pages.
Print:
current thread name
URL being crawled