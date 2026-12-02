(ns day02
  (:require [clojure.string :as s]))

(def c->n
  {\r 6
   \o 1
   \y 2
   \g 3
   \b 4
   \v 5})

(defn parse [txt]
  (mapv c->n (s/trim txt)))

(defn walk [s]
  (reduce
    (fn [pos m]
        (+ pos 6 (- (mod (- (+ pos 6) m) 6)))) 0 s))

(defn part1 [txt]
  (walk (parse txt)))

(defn part2 [txt]
  (->> txt
       parse
       sort
       reverse
       walk))


(comment
  (def input
    (slurp "input.txt"))
  (part1 "obbvb"); 16
  (part1 "roygbv"); 11
  (part1 input); 3865

  (part2 "rybryb"); 32
  (part2 "rvvvbg"); 33
  (part2 "roygbvroygbvroygbv"); 103
  (part2 input); 6271
  )

(let [t (slurp *in*)]
  (println (part1 t))
  (println (part2 t)))
