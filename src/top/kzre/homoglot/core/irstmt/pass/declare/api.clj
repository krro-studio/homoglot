(ns top.kzre.homoglot.core.irstmt.pass.declare.api
  "声明的消除重建，目的是不让CFG 考虑作用域"
  (:require
    [top.kzre.homoglot.core.irstmt.pass.declare.polyfill]
    [top.kzre.homoglot.core.irstmt.pass.declare.strip]
    [top.kzre.homoglot.core.irstmt.pass.declare.env]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.core.irstmt.pass.declare.polyfill
   :refer [polyfill polyfill-function]])


(re-export
  [top.kzre.homoglot.core.irstmt.pass.declare.strip
   :refer [strip strip-node]])
