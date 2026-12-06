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

(fully-connect (parse sample))
(def fci (fully-connect (parse input)))
(def fcs (fully-connect (parse sample)))


(defn floyd-warshall [graph]
  (let [n  (apply max (keys graph))
        mat (make-array Integer/TYPE n n)]
    mat
    (doall
      (for [i (range n)
            j (range n)]
        (aset mat i j (if (= i j) 0 Integer/MAX_VALUE))))
    (doall 
      (for [[s ts] graph
            t ts] (aset mat (- s 1) (- t 1) 1)))
    (doall
      (for [k (range n)
            i (range n)
            j (range n)]
        (let [d (aget mat i j)
              nd (+ (aget mat i k) (aget mat k j))]
          (if (> d nd)
            (aset mat i j nd)))))
    mat))


;    distance := list of size n
;    predecessor := list of size n
;
;    // Step 1: initialize graph
;    for each vertex v in vertices do
;        // Initialize the distance to all vertices to infinity
;        distance[v] := inf
;        // And having a null predecessor
;        predecessor[v] := null
;    
;    // The distance from the source to itself is zero
;    distance[source] := 0
;
;    // Step 2: relax edges repeatedly
;    repeat |V|−1 times:
;        for each edge (u, v) with weight w in edges do
;            if distance[u] + w < distance[v] then
;                distance[v] := distance[u] + w
;                predecessor[v] := u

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
               (aset pred v (+ 1 du)))))
    [dist pred]))

(defn part1 [txt]
  (let [fc (fully-connect (parse txt))
        corners  (into #{} (map first (filter (fn [[k v]] (= 2 (count v))) fc)))
        ;dists (floyd-warshall fc)
        cornerdists (map #(first (bellman-ford fc %)) corners)
        ]
    ;;cornerdists
    (+ 1 (first (keep-indexed #(if %2 %1) (apply map = cornerdists))))))


(bellman-ford fcs 4)
(part1 sample)

(defn fully-connect [neighbours]
  (->> neighbours
       (mapcat (fn [[k vs]] (for [v vs] [v k])))
       (reduce (fn [n [s t]]
                 (assoc n s (conj (or (get n s) #{}) t))) neighbours)))

(part1 input)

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
  (part1 sample)
; 6
; 
  (part2 sample)
  (part1 input)
; 1555
; 
  (part2 input)
  )

