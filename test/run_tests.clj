(ns run-tests
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]
   [clojure.test :as t])
  (:import (java.io File)))

(defn find-test-namespaces []
  (let [test-dir (io/file "test")
        files (file-seq test-dir)]
    (keep (fn [f]
            (when (and (.isFile f)
                       (.endsWith (.getName f) "_test.clj"))
              (let [path (.getPath f)
                    ns-sym (-> path
                               (subs 5 (- (count path) 4))
                               (str/replace (str (File/separatorChar)) ".")
                               (str/replace "_" "-")
                               (symbol))]
                ns-sym)))
          files)))

(doseq [ns-sym (find-test-namespaces)]
  (try
    (require ns-sym)
    (catch Exception e
      (println "Failed to require" ns-sym ":" (.getMessage e)))))
(let [results (apply t/run-tests (find-test-namespaces))]
  (when (pos? (+ (:error results 0) (:fail results 0)))
    (System/exit 1)))