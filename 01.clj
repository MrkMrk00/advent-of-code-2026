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

(defn parse-input [raw-input]
  (->> raw-input str/split-lines (map parse-long)))

(defn solve [input op]
  (->> (frequencies input)
       (sort-by val op)
       (take 3)
       (map key)
       (reduce *)))

(def input (slurp "inputs/01.txt"))

(println "Solution 1:")
(println (solve (parse-input test-input) >))
(println (solve (parse-input input) >))

(println)

(println "Solution 2:")
(println (solve (parse-input test-input) <))
(println (solve (parse-input input) <))
