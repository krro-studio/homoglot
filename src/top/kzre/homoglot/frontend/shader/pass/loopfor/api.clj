(ns top.kzre.homoglot.frontend.shader.pass.loopfor.api
  (:require
    [top.kzre.homoglot.frontend.shader.pass.loopfor.core]
    [top.kzre.homoglot.frontend.shader.pass.loopfor.env]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.frontend.shader.pass.loopfor.core
   :refer [run]])

(re-export
  [top.kzre.homoglot.frontend.shader.pass.loopfor.env
   :refer [make-env]])