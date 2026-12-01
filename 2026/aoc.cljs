(ns aoc
  (:refer-clojure :exclude [println])
  (:require ["fs" :as fs]
            ["path" :as path]
            [clojure.string :as str]
            [nbb.core :as nbb]))

(def ^:private base-dir
  (if nbb/*file* (path/dirname nbb/*file*) "."))

(defn- current-day []
  (or (some->> nbb/*file* path/basename (re-find #"(?i)day\d+"))
      (some->> (nbb/invoked-file) path/basename (re-find #"(?i)day\d+"))
      (throw (js/Error. "Couldn't detect day"))))

(defn input []
  (fs/readFileSync (path/join base-dir "input" (str (current-day) ".txt")) "utf8"))

(defn lines []
  (str/split-lines (input)))

(defn println [str]
  (js/console.log str))