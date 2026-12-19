(ns top.kzre.homoglot.core.ir2.pass.check.methods.lambda
  (:require
    [top.kzre.homoglot.core.ir2.node :as n]
    [top.kzre.homoglot.core.ir2.pass.check.core :as check]))

(defmethod check/check-node* :lambda [node expected env]
  (let [body-node (check/check-node* (n/lambda-body node) nil env)]
    (n/lambda-with-body node body-node)))