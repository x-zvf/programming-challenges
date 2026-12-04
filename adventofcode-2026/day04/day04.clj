(ns day04
  (:require [clojure.string :as s]))

(defn part2
  ([bc] (part2 (into [] (filter #{\r \o \y \g \b \v \?} bc)) 1))
  ([bc n]
  (loop [acc (vec (repeat n nil))
         i 0]
    (let [j (mod i n)
          v (get bc i)
          c (nth acc j)]
      (cond
        (= i (count bc)) n
        (= \? v) (recur acc (inc i))
        (= c v) (recur acc (inc i))
        (nil? c) (recur (assoc acc j v) (inc i))
        :else (part2 bc (inc n))
        )))))

(defn part1 [txt]
  (->> txt s/trim s/split-lines
      (map part2)
      (apply +)))

(let [t (slurp *in*)]
  (println (part1 t))
  (println (part2 t)))

(comment
  (def input
    (slurp "input.txt"))
(def sample "rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???")
(def sample2 "rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r")
  (part1 sample); 16
  (part2 sample2); 16
  (part1 input); 7843
  (part2 input); 1581
  )
