(require '[clojure.string :as str])

(def colors ["r" "o" "y" "g" "b" "v"])

(defn create-waypoints
  ([] (create-waypoints colors))
  ([w] (lazy-cat w (create-waypoints w))))

(defn to-previous-color [waypoints]
  (drop (- (count colors) 1) waypoints))

(defn num-steps-to-color [waypoints color]
  (+ 1 (count (take-while (partial not= color) (drop 1 waypoints)))))

(defn count-steps
  ([program]
   (count-steps (mapv str program) (create-waypoints) 0))

  ([program waypoints step-count]
   (if (empty? program)
     step-count
     (let [to-find (first program)
           ; It's find the number of steps to the "next" color.
           ; -> The distance is always at least 1.
           num-steps (num-steps-to-color waypoints to-find)]
       (recur
         (rest program)
         (drop num-steps waypoints)
         (+ step-count num-steps))))))

(defn reorder
  ([program]
   (reorder (mapv str program) (create-waypoints) []))

  ([program waypoints reordered-program]
   (if (empty? program)
     reordered-program

     (let [to-find (first waypoints)
           [start [found & tail]] (split-with (partial not= to-find) program)]
       (cond
         (and (empty? start) (empty? tail))
          (conj reordered-program found)

         (nil? found)
          (recur program (to-previous-color waypoints) reordered-program)

         :else
          (recur
            (into (vec start) tail)
            (drop (num-steps-to-color waypoints to-find) waypoints)
            (conj reordered-program found)))))))

(def input (str/trimr (slurp "inputs/02.txt")))

; (println (count-steps "obbvb"))
; (println (count-steps "roygbv"))
; (println (count-steps "vbgyor"))
; (println (count-steps "vvvvvv"))

(println "Solution 1:" (count-steps input))

; (println (count-steps (reorder "rybryb")))
; (println (count-steps (reorder "vrvbvg")))
; (println (count-steps (reorder "groovyyoyo")))
; (println (count-steps (reorder "roygbvroygbvroygbv")))

(println "Solution 2:" (count-steps (reorder input)))
