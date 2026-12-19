(ns top.kzre.homoglot.core.ir2.pass.check.methods.ns
  (:require
    [top.kzre.homoglot.core.ir2.pass.check.core :as check]))

(defmethod check/check-node* :ns [node expected env]
  node)