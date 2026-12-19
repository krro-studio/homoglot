(ns top.kzre.homoglot.core.irstmt.pass.dce.api
  (:require
    [top.kzre.homoglot.core.irstmt.pass.dce.core]
    [top.kzre.homoglot.core.irstmt.pass.dce.env]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.core.irstmt.pass.dce.core
   :refer [elim elim-node fx? ]])

(re-export
  [top.kzre.homoglot.core.irstmt.pass.dce.env
   :refer [make-env]])