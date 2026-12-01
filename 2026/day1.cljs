(ns day1 (:require [aoc :refer [input lines println]]))

(def part1
  (->> (lines)
       (mapv parse-long)
       frequencies
       (sort-by val >)
       (take 3)
       (map key)
       (reduce *)))

(println part1)