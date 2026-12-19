(ns top.kzre.homoglot.core.ir2.pass.inline.api
  "内联相关 Pass 的统一入口。"
  (:require
    [top.kzre.homoglot.core.ir2.pass.inline.core]
    [top.kzre.homoglot.core.ir2.pass.inline.env]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))

(re-export
  [top.kzre.homoglot.core.ir2.pass.inline.core
   :refer
   [inline]])

(re-export
  [top.kzre.homoglot.core.ir2.pass.inline.env
   :refer
   [make-env]])