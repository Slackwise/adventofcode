(require '["fs" :as fs]
         '[clojure.string :as str]
         '[nbb.core :as nbb])

(def day
  (or (re-find #"(?i)day\d+" (str *ns*))
      (re-find #"(?i)day\d+" (str (nbb/invoked-file)))
      (throw (js/Error. "Couldn't detect day"))))

(def input (fs/readFileSync (str "input/" day ".txt") "utf8"))
(def input-lines (str/split-lines input))