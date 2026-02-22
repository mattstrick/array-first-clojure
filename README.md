# array-first (Clojure)

Get the first element or first n elements of a sequence. Clojure port of [js-array-first-clone](https://github.com/mattstrick/js-array-first-clone).

## Usage

```clojure
(require '[array-first.core :as af])

(af/array-first ["a" "b" "c" "d" "e" "f"])
;; => "a"

(af/array-first ["a" "b" "c" "d" "e" "f"] 1)
;; => "a"

(af/array-first ["a" "b" "c" "d" "e" "f"] 3)
;; => ["a" "b" "c"]
```

## API

- **`(array-first coll)`** — Returns the first element, or `nil` if empty.
- **`(array-first coll n)`** — Returns the first `n` elements (or first element if n is 1).

## Running tests

```bash
clj -M:test
```

## License

MIT
