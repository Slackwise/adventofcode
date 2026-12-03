(ns run-day
  (:require ["node:child_process" :as child]
            [clojure.string :as str]))

(def ^:private git-key "aoc2026.savedDay")
(def ^:private max-day 12)

(defn- shell [command & [options]]
  (let [result (child/spawnSync command #js []
                                (clj->js (merge {:shell true :encoding "utf8"}
                                                (dissoc options :error-message))))]
    (if (= 0 (.-status result))
      (.-stdout result)
      (throw (js/Error.
              (str/trim (str (or (:error-message options) (str "Command failed: " command))
                             "\n"
                             (.-stderr result) (.-error result) (.-signal result))))))))

(defn- get-saved-day []
  (str/trim (shell (str "git config --local --get " git-key)
                   {:error-message "No saved day number. Rerun and select a day number."})))

(defn- set-saved-day! [day]
  (shell (str "git config --local " git-key " " day)))

(defn- prepare-day [requested number]
  (when-not (and number (<= 1 number max-day))
    (throw (js/Error. (str "Enter a day number between 1 and " max-day "."))))
  (let [day (str "day" number ".cljs")]
    (when-not (str/blank? requested)
      (set-saved-day! day))
    day))

(defn- resolve-day [requested]
  (let [requested (str/trim (or requested ""))
        selected (if (str/blank? requested)
                   (get-saved-day)
                   (str "day" requested ".cljs"))
        digits (second (re-matches #"day(\d+)\.cljs" selected))
        number (when digits (js/Number digits))]
    (prepare-day requested number)))

(defn -main [& [requested]]
  (let [day (resolve-day requested)]
    (println (str "Running " day))
    (shell (str "nbb " day) {:stdio "inherit"})))
