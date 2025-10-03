;;;;
;;;;
;;;;    I think of Clojure as kind of the greatest hits of the last 20 or 30 years of computer science. It's like that mix tape from the Guardians of the Galaxy, only in software.
;;;;    -- Russ Olsen
;;;;
;;;;    Name:               ch01_test.clj
;;;;
;;;;    Started:            Fri Oct  3 14:09:05 2025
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

(ns sicp.ch01-test
  (:require [clojure.spec.alpha :as s]
            [clojure.test :refer [are deftest is]]
            [clojure.test.check.clojure-test :refer [defspec]]
            [clojure.test.check.properties :as prop]
            [orchestra.spec.test :as st]
            [sicp.ch01 :as ch01]))

(st/instrument)

(deftest test-sum-square-max ()
  (is (== 20 (ch01/sum-square-max 2 4 1)))
  (is (== 20 (ch01/sum-square-max 2 4 2)))
  (is (== 25 (ch01/sum-square-max 2 4 3)))
  (is (== 32 (ch01/sum-square-max 2 4 4)))
  (is (== 41 (ch01/sum-square-max 2 4 5)))
  (is (== 20 (ch01/sum-square-max 4 2 1)))
  (is (== 20 (ch01/sum-square-max 4 2 2)))
  (is (== 25 (ch01/sum-square-max 4 2 3)))
  (is (== 32 (ch01/sum-square-max 4 2 4)))
  (is (== 41 (ch01/sum-square-max 4 2 5)))
  (is (== 18 (ch01/sum-square-max 3 3 1)))
  (is (== 18 (ch01/sum-square-max 3 3 3)))
  (is (== 34 (ch01/sum-square-max 3 3 5))))
