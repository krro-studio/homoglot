(ns top.kzre.homoglot.backend.glsl.semantic.api
  (:require
    [top.kzre.homoglot.backend.glsl.semantic.config]
    [top.kzre.homoglot.backend.glsl.semantic.core]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.backend.glsl.semantic.core
   :refer [plan stage-keeps]])

(re-export
  [top.kzre.homoglot.backend.glsl.semantic.config
   :refer [make-config]])