(require '[clojure.string :as str])

(def test-input "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")


(defn solve [order-by-func input]
  (let [numbers (->>
                  (str/split-lines input)
                  (map Integer/parseInt))
        reducer (fn [occurences number] (assoc occurences number (inc (occurences number 0))))]
    (->>
      (reduce reducer {} numbers)
      seq
      (sort-by order-by-func)
      (take 3)
      (map first)
      (reduce *))))

(defn order-by-func-01 [key-value-pair] (- (second key-value-pair)))
(defn order-by-func-02 [key-value-pair] (second key-value-pair))

(def input (slurp "inputs/01.txt"))

(println "===")
(println "Solution 1:")

(println (solve order-by-func-01 test-input))
(println "===")
(println (solve order-by-func-01 input))

(println "===")
(println "Solution 2:")

(println (solve order-by-func-02 test-input))
(println "===")
(println (solve order-by-func-02 input))
