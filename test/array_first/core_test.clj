(ns array-first.core-test
  (:require [clojure.test :refer [deftest is]]
            [array-first.core :as af]))

(deftest returns-first-element
  (is (= "a" (af/array-first ["a" "b" "c" "d" "e" "f"]))))

(deftest returns-first-element-when-n-is-1
  (is (= "a" (af/array-first ["a" "b" "c" "d" "e" "f"] 1))))

(deftest returns-first-n-elements
  (is (= ["a" "b" "c"] (af/array-first ["a" "b" "c" "d" "e" "f"] 3))))

(deftest returns-nil-for-empty
  (is (nil? (af/array-first [])))
  (is (nil? (af/array-first [] 3))))

(deftest n-less-than-one-treated-as-one
  (is (= "a" (af/array-first ["a" "b" "c"] 0))))
