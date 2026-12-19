(ns top.kzre.homoglot.core.ir2.pass.check.methods.default
  (:require
    [top.kzre.homoglot.core.ir2.pass.check.core :as check]))

(defmethod check/check-node* :default [node expected env]
  (throw (ex-info (str "Check not implemented for " (get-in node [:kind]))
                  {:node node})))