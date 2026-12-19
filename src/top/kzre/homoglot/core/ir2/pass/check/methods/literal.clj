(ns top.kzre.homoglot.core.ir2.pass.check.methods.literal
  (:require
    [top.kzre.homoglot.core.ir2.pass.check.core :as check]))

(defmethod check/check-node* :literal [node expected env]
  (check/check-type node expected env))