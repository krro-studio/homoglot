(ns top.kzre.homoglot.core.ir2.pass.lambda-elim.api
  "闭包消除 Pass 的公共入口。加载所有 defmethod 并重导出核心函数。"
  (:require
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.env]
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.core]
    ;; 所有节点类型的方法实现
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.methods.call]
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.methods.let]
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.methods.lambda]
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.methods.loop]
    [top.kzre.homoglot.core.ir2.pass.lambda-elim.methods.define]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.core.ir2.pass.lambda-elim.core
   :refer
   [elim]])

(re-export
  [top.kzre.homoglot.core.ir2.pass.lambda-elim.env
   :refer
   [make-env]])