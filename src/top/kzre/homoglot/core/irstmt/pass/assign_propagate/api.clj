(ns top.kzre.homoglot.core.irstmt.pass.assign-propagate.api
  (:require
    [top.kzre.homoglot.core.irstmt.pass.assign-propagate.env]
    [top.kzre.homoglot.core.irstmt.pass.assign-propagate.core]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))

(re-export
  [top.kzre.homoglot.core.irstmt.pass.assign-propagate.core
   :refer [propagate]])

(re-export
  [top.kzre.homoglot.core.irstmt.pass.assign-propagate.env
   :refer [make-env]])