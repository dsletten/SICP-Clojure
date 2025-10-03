;;;;
;;;;
;;;;    Clojure is great for apps where you need access to the bare meta.
;;;;    -- Jay Fields
;;;;
;;;;    Name:               ch01.clj
;;;;
;;;;    Started:            Sun Sep 21 10:22:00 2025
;;;;    Modifications:
;;;;
;;;;    Purpose:
;;;;
;;;;
;;;;
;;;;    Calling Sequence:
;;;;
;;;;
;;;;    Inputs:
;;;;
;;;;    Outputs:
;;;;
;;;;    Example:
;;;;
;;;;    Notes:
;;;;
;;;;

(ns sicp.ch01
  (:require [clojure.spec.alpha :as s]))

;;;
;;;    1.1
;;;    
10
(+ 5 3 4)
(- 9 1)
(/ 6 2)
(+ (* 2 4) (- 4 6))

(def a 3)
(def b (+ a 1))

(+ a b (* a b))

(== a b)

(if (and (> b a) (< b (* a b)))
    b
    a)

(cond (== a 4) 6
      (== b 4) (+ 6 7 a)
      :else 25)

(+ 2 (if (> b a) b a))

(* (cond (> a b) a
         (< a b) b
         :else -1)
   (+ a 1))

;;;
;;;    1.3
;;;
(defn square [x]
  (* x x))

(defn sum-of-squares [x y]
  (+ (square x) (square y)))

;;;
;;;    Naive
;;;    
(defn sum-square-max [a b c]
  (if (< a b)
      (if (< a c)
          (sum-of-squares b c)
          (sum-of-squares a b))
      (if (< b c)
          (sum-of-squares a c)
          (sum-of-squares a b))))

(defn sum-square-max [a b c]
  (cond (and (< a b) (< a c)) (sum-of-squares b c)
        (and (not (< a b)) (< b c)) (sum-of-squares a c)
        :else (sum-of-squares a b)))

(defn discard-min [xs]
  (letfn [(discard [target l result]
            (cond (empty? l) result
                  (< (first l) target) (recur (first l) (rest l) (cons target result))
                  :else (recur target (rest l) (cons (first l) result))))]
    (if (empty? xs)
        '()
        (discard (first xs) (rest xs) '()))) )

(defn sum-square-max [a b c]
  (apply sum-of-squares (discard-min (list a b c))))

;;;
;;;    "Bubblesort"
;;;
(defn sum-square-max [a b c]
  (cond (< b a) (recur b a c)
        (< c b) (recur a c b)
        :else (sum-of-squares b c)))


