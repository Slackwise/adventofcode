(ns day1 (:require [aoc :refer [input lines println]]))

(def sorted-freq
  (->> (lines)
       (mapv parse-long)
       frequencies
       (sort-by val >)))

(def part1
  (->> sorted-freq
       (take 3)
       (map key)
       (reduce *)))

(println part1)

(def part2
  (->> sorted-freq
       reverse
       (take 3)
       (map key)
       (reduce *)))

(println part2)