(ns day03
  (:require [clojure.string :as s]))

(defn solve [p2? txt]
  (let [mtx (->> txt s/trim s/split-lines (mapv vec))
        h (count mtx)
        w (count (mtx 0))
        tree? (fn [y x]
                (and
                  (>= y 0) (>= x 0)
                  (< y h) (< x w)
                  (= \# ((mtx y) x))))
        edges (for [y (range h)
                    x (range w)
                    :when (tree? y x)
                    y2 (if p2? (range y h) [y])
                    x2 (range (+ 1 x) w)
                    :when (tree? y2 x2)
                    :let [dy (- y2 y)
                          dx (- x2 x)]
                    :when (tree? (+ y2 dx) (- x2 dy))
                    :when (tree? (+ y dx) (- x dy))]
                1)]
    (count edges)))

(defn part1 [txt] (solve false txt))
(defn part2 [txt] (solve true txt))

(let [t (slurp *in*)]
  (println (part1 t))
  (println (part2 t)))

(comment
  (def input
    (slurp "input.txt"))
  (part1 input); 290
  (part2 input); 1115
  )


