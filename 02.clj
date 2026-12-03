(require '[clojure.string :as str])

(def colors "roygbv")

(defn create-waypoints
  ([] (create-waypoints colors))
  ([w] (lazy-cat w (create-waypoints w))))

(defn count-steps
  ([program]
   (count-steps program (create-waypoints) 0))

  ([program waypoints step-count]
   (if (empty? program)
     step-count
     (let* [to-find   (first program)
            ; It's find the number of steps to the "next" color.
            ; -> The distance is always at least 1.
            num-steps (+ 1 (count (take-while #(not= % to-find) (drop 1 waypoints))))]
       (count-steps
         (rest program)
         (drop num-steps waypoints)
         (+ step-count num-steps))))))

(def input (str/trimr (slurp "inputs/02.txt")))

; (println (count-steps "obbvb"))
; (println (count-steps "roygbv"))
; (println (count-steps "vbgyor"))
; (println (count-steps "vvvvvv"))

(println (count-steps input))
