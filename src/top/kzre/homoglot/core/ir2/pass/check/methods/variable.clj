(ns top.kzre.homoglot.core.ir2.pass.check.methods.variable
  (:require
    [top.kzre.homoglot.core.ir2.pass.check.core :as check]))

(defmethod check/check-node* :variable [node expected env]
  (check/check-type node expected env))