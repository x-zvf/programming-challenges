(ns day01
  (:require [clojure.string :as s]))


(defn solve [tfn txt]
  (->> txt
       s/trim
       s/split-lines
       (mapv Integer/parseInt)
       frequencies
       (into [])
       (sort-by second)
       (tfn 3)
       (map first)
       (apply *)))

(defn part1 [txt]
  (solve take-last txt))

(defn part2 [txt]
  (solve take txt))

(comment
  (def sample
    (slurp "sample.txt"))

  (def input
    (slurp "input.txt"))
  (part1 sample); 186276
  (part1 input); 36376469

  (part2 sample); 193050
  (part2 input)); 284762202

(let [t (slurp *in*)]
  (println (part1 t))
  (println (part2 t)))
