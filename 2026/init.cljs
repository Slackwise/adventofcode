(require '["fs" :as fs]
         '[clojure.string :as str]
         '[nbb.core :as nbb]
         '[promesa.core :as p])

(defn cache-input! [day]
  (let [path (str "input/day" day ".txt")]
    (if (fs/existsSync path)
      (p/resolved path)
      (let [session (str/trim (fs/readFileSync ".aoc-session" "utf8"))]
        (p/let [res  (js/fetch (str "https://adventofcode.com/2026/day/" day "/input")
                               #js {:headers #js {"Cookie"     (str "session=" session)
                                                  "User-Agent" "github.com/Slackwise/adventofcode"}})
                text (.text res)]
          (when-not (.-ok res)
            (throw (js/Error. (str "HTTP " (.-status res) ": " text))))
          (fs/mkdirSync "input" #js {:recursive true})
          (fs/writeFileSync path text "utf8")
          path)))))

(def day
  (or (some-> (or (re-find #"day(\d+)" (str *ns*))
                  (re-find #"day(\d+)" (str (nbb/invoked-file))))
              second
              (js/parseInt 10))
      (throw (js/Error. "Couldn't detect day"))))

(def input-path (nbb/await (cache-input! day)))
(def input (fs/readFileSync input-path "utf8"))
(def input-lines (str/split-lines input))