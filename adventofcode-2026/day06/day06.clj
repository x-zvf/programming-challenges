(ns day06
  (:require [clojure.string :as s]))

(defn parse [txt]
  (->> txt
       s/split-lines
       (map (fn [l]
              (let [l (s/trim l)
                    [s m] (s/split l #"-")
                    ds (into #{} (mapv Integer/parseInt (s/split m #",")))]
                [(Integer/parseInt s) ds])))
       (into {})
       ))

(defn fully-connect [neighbours]
  (->> neighbours
       (mapcat (fn [[k vs]] (for [v vs] [v k])))
       (reduce (fn [n [s t]]
                 (assoc n s (conj (or (get n s) #{}) t))) neighbours)))

(defn bellman-ford [graph src]
  (let [n  (apply max (keys graph))
        si (- src 1)
        dist (int-array (repeat n Integer/MAX_VALUE))
        pred (int-array (repeat n -1))
        edges (mapcat (fn [[s ts]] (for [t ts] [(- s 1) (- t 1)])) graph)]
    (aset dist si 0)
    (doall (for [i (range (- n 1))
                 [u v] edges
                 :let [du (aget dist u)
                       dv (aget dist v)]
                 :when (< (+ 1 du) dv)]
             (do
               (aset dist v (+ 1 du))
               (aset pred v u))))
    [dist pred]))

(defn part1 [txt]
  (let [fc (fully-connect (parse txt))
        corners  (into #{} (map first (filter (fn [[k v]] (= 2 (count v))) fc)))
        ;dists (floyd-warshall fc)
        cornerdists (map #(first (bellman-ford fc %)) corners)
        ]
    ;;cornerdists
    (+ 1 (first (keep-indexed #(if %2 %1) (apply map = cornerdists))))))



(defn part2 [txt]
  (let [fc (fully-connect (parse txt))
        corners  (into #{} (map first (filter (fn [[k v]] (= 2 (count v))) fc)))
        ;dists (floyd-warshall fc)
        c1 (first corners)
        [c1dst _] (bellman-ford fc c1)
        c2 (first (second (sort-by second (map (fn [c] [c (aget c1dst c)] )corners))))
        [c2dst _] (bellman-ford fc c2)
        [p1 p2 p3 t] (map (fn [i] [(aget c1dst (- i 1)) (aget c2dst (- i 1))]) [1 2 3 2026])
        
        dy (- 30 (first p1))
        dx (- 47 (second p1))
        
        [p1 p2 p3 pt] (map (fn [[y x]] [(+ dy y) (+ dx x)]) [p1 p2 p3 t])


        ]
    [p1 p2 p3 t]))


(def symmetries
  [(fn [[x y]] [x y])
   (fn [[x y]] [(- x) y])
   (fn [[x y]] [x (- y)])
   (fn [[x y]] [(- x) (- y)])
   (fn [[x y]] [y x])
   (fn [[x y]] [(- y) x])
   (fn [[x y]] [y (- x)])
   (fn [[x y]] [(- y) (- x)])])

(defn part2 [txt]
  (let [fc        (fully-connect (parse txt))
        corners   (into #{} (map first (filter (fn [[_ v]] (= 2 (count v))) fc)))
        c1        (first corners)
        [c1dst _] (bellman-ford fc c1)
        [c2 side] (second (sort-by second (map (fn [c] [c (aget c1dst c)]) corners)))
        [c2dst _] (bellman-ford fc c2)
        to-xy     (fn [i]
                    (let [d1 (aget c1dst (dec i))
                          d2 (aget c2dst (dec i))]
                      [(long (quot (+ (- d1 d2) side) 2))
                       (long (quot (- (+ d1 d2) side) 2))]))
        [p1 p2 p3 t] (map to-xy [1 2 3 2026])
        [t1 t2 t3]   [[47 30] [29 59] [56 35]]
        align     (fn [f]
                    (let [[q1 q2 q3 qt] (map f [p1 p2 p3 t])
                          dx    (- (first t1) (first q1))
                          dy    (- (second t1) (second q1))
                          shift (fn [[x y]] [(+ x dx) (+ y dy)])]
                      (when (and (= t2 (shift q2))
                                 (= t3 (shift q3)))
                        (shift qt))))]
    (some align symmetries)))

#_(defn line [pred s [y x] [dy dx]]
  (take-while (fn [[p _]] (< 0 p)) (iterate (fn [[p [py px]]] [(+ 1 (nth pred (- p 1))) [(+ py dy) (+ px dx)]]) [s [y x]])))


#_(defn layout [neighbours]
  (let [fc (fully-connect neighbours)
        corners (map first (filter (fn [[k v]] (= 2 (count v))) fc))
        c1 (first corners)
        [c1dst c1pred] (bellman-ford fc c1)
        [_ [a1sl a1] [a2sl a2] [diaglen opp]]
          (sort-by first (map #(vector (get c1dst (- % 1)) %) corners))
        [_ oppred] (bellman-ford fc opp)
        a1line (line c1pred a1 [0 a1sl] [0 -1])
        a2line (line c1pred a2 [a2sl 0] [-1 0])
        o1line (line oppred a1 [0 a1sl] [1 0])
        o2line (line oppred a2 [a2sl 0] [0 1])


        l (make-array Integer/TYPE (+ 1 a2sl) (+ 1 a1sl))
        outside (into {} (concat a1line a2line o1line o2line))
        _ (doall (for [[v [py px]] outside] (aset l py px v)))

        adj (fn [[y x]] (for [dy [-1 0 1]
                              dx [-1 0 1]
                              :let [ny (+ y dy)
                                    nx (+ x dx)]
                              :when (and (not (= 0 dy dx)) (<= 0 ny) (<= 0 nx) (>= a2sl ny) (>= a1sl nx))]
                          [ny nx]))


        ]
    (loop [queue (mapv (fn [[n pos]] [n pos (fc n)]) outside)

           placed (set (keys outside))
           poss {}]
      (if (empty? queue) l
        (let [[tp pos nbrs] (first queue)
              rs (subvec queue 1)
              nbrs-to-place (set (filter #(nil? (placed %)) nbrs))
              free (doall (filter (fn [[y x]] (= 0 (aget l y x))) (adj pos)))]
          (cond
            (= 0 (count nbrs-to-place)) (recur rs placed poss)
            (= 1 (count free) (count nbrs-to-place))
            (let [nb (first nbrs-to-place)
                  [y x] (first free)
                  nns (filter #(nil? (placed %)) (fc nb))]
              (aset l y x nb)
              (if (empty? nns) (recur rs (conj placed nb) poss)
              (recur (conj rs [nb [y x] (set (filter #(nil? (placed %)) nns))])
                     (conj placed nb)
                     (dissoc poss nb))))
            :else (let [possible (map (fn [nnb]
                                        (let [curposset (set free)
                                              cp (get poss nnb)
                                              nposset (if cp
                                                        (clojure.set/intersection cp curposset)
                                                        curposset)] [nnb nposset])) nbrs-to-place)
                        resolved (filter (fn [[_ ps]] (= 1 (count ps))) possible)
                        nposs (into (dissoc poss (map first resolved)) (filter (fn [[_ ps]] (< 1 (count ps))) possible))
                        npl (into placed (map first resolved))
                        _ (doall (for [[v [y x]] (map (fn [[v ps]] [v (first ps)]) resolved)] (aset l y x v) ))
                        nnb (map (fn [[v ps]] [v (first ps) (set (filter #(nil? (placed %)) npl))]) resolved)
                        ]
                    (recur (apply conj rs [tp pos nbrs] nnb) npl nposs)
                    )
          ))))))
#_(layout (parse sample))
#_(def layed-out (layout (parse input)))

#_(count (filter #(not= 0 %) (mapcat vec layed-out)))

(let [t (slurp *in*)]
  (println (part1 t))
  (println (part2 t)))

(comment
  (def sample "7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3")
  (def input (slurp "input.txt"))
  (part1 sample); 6
  (part1 input); 1555
  (part2 input); [30 50]
  )

