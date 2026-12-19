(ns top.kzre.homoglot.core.irstmt.transform.declare.api
  (:require
    [top.kzre.homoglot.core.irstmt.transform.declare.polyfill]
    [top.kzre.homoglot.core.irstmt.transform.declare.strip]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))



(re-export
  [top.kzre.homoglot.core.irstmt.transform.declare.polyfill
   :refer [polyfill-function]])


(re-export
  [top.kzre.homoglot.core.irstmt.transform.declare.strip
   :refer [strip-function]])
