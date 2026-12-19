(ns top.kzre.homoglot.core.ir2.forms.quote
  (:require [top.kzre.homoglot.core.ir1.node :as n1]
            [top.kzre.homoglot.core.ir2.core :as ir2]))

(defmethod ir2/lower-ast :quote [node env]
  (let [expr (n1/quoted-expr node)]
    (ir2/lower-ast expr env)))