(ns hello.core
  (:gen-class)
  (:require [clojure.string :as str]))

(defn greet
  "Returns a greeting string for the given language."
  [language]
  (str "Hello World, this is " language "\nclj version: " (clojure-version) "\njvm version: " (System/getProperty "java.version")))

(defn -main
  "Application entry point."
  [& args]
  (let [target-lang (or (if-let [second-lang (second args)] (clojure.string/join " and " [(first args),(second args)]) (first args)) "Closure")]
      (println (greet target-lang))))
