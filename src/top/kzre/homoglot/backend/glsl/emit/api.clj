(ns top.kzre.homoglot.backend.glsl.emit.api
  (:require
    [top.kzre.homoglot.backend.glsl.emit.env]
    [top.kzre.homoglot.backend.glsl.emit.core]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.backend.glsl.emit.env
   :refer [make-env]])

(re-export
  [top.kzre.homoglot.backend.glsl.emit.core
   :refer [emit]])