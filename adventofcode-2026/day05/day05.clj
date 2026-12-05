(ns day05
  (:require [clojure.string :as s]))

(defn parse [txt]
  (-> txt
       s/trim
       (s/replace #"\[" "")
       (s/replace #"\]" "")
       (s/split #" ")
       (->> (into []))))

(defn btn [n bs]
  (cond
    (= "bksp" bs) (quot n 10)
    (= "oct" bs) (Integer/parseInt (Integer/toOctalString n))
    (= \* (first bs)) (* n (Integer/parseInt (str (second bs))))
    (= \/ (first bs)) (quot n (Integer/parseInt (str (second bs))))
    (< 2 (count bs)) (Integer/parseInt (s/replace (Integer/toString n) (first bs) (last bs)))
    :else (+ (Integer/parseInt bs) (* 10 n))))

(defn safebtn [n bs]
  (let [r (btn n bs)]
    (if (< r 10000) r n)))


(defn solve [f txt]
  (let [xs (parse txt)]
    (->> (iterate
             (fn [reach]
               (into reach
                     (for [s reach
                           x xs]
                       (safebtn s x)))) #{0})
         f
         (apply +))))

(defn part1 [txt]
  (solve #(nth % 3) txt))

(defn part2 [txt]
  (solve #(first (first (drop-while (fn [[p t]] (< (count p) (count t))) (partition 2 1 %)))) txt))

(let [t (slurp *in*)]
  (println (part1 t))
  (println (part2 t)))

(comment
  (def sample "[9] [*9] [/2] [1->9] [oct] [bksp]")
  (def input "[0->7] [/2] [1] [*8] [1->9] [oct] [*7] [bksp] [3]")
  (part1 sample); 4268
  (part2 sample); 35332647
  (part1 input); 14502
  (part2 input); 41934935
  )

