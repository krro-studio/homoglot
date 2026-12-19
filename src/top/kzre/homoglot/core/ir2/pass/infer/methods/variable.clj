(ns top.kzre.homoglot.core.ir2.pass.infer.methods.variable
  (:require
    [top.kzre.homoglot.core.ir2.node :as n]
    [top.kzre.homoglot.core.ir2.pass.infer.core :as core]
    [top.kzre.homoglot.core.ir2.pass.constraint.gen.env :as env]
    [clojure.string :as str]
    [top.kzre.homoglot.core.ir2.pass.type :as ty]))

(defmethod core/infer-node* :variable [node env]
  (if-let [type (or (ty/get-type node)
                    (env/resolve-var-type env (n/var-name node)))]
    (if (ty/concrete? type)
      (core/success type (ty/ensure-type node type) env)
      (core/nothing node env))
    (core/nothing node env)))