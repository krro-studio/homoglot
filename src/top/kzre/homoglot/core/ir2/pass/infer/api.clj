(ns top.kzre.homoglot.core.ir2.pass.infer.api
  "局部类型推断的公共入口。加载所有 defmethod 并重导出核心函数。"
  (:require
    [top.kzre.homoglot.core.ir2.pass.constraint.gen.env]
    [top.kzre.homoglot.core.ir2.pass.infer.core]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.assign]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.block]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.call]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.convert]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.define]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.if]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.binding]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.let]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.literal]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.loop]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.map]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.member-access]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.ns]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.protocol]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.record]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.recur] ;; 包含 try / catch / throw
    [top.kzre.homoglot.core.ir2.pass.infer.methods.try]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.variable]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.vector]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.array]
    [top.kzre.homoglot.core.ir2.pass.infer.methods.while]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))

(re-export
  [top.kzre.homoglot.core.ir2.pass.constraint.gen.env
   :refer [make-env]])

(re-export
  [top.kzre.homoglot.core.ir2.pass.infer.core
   :refer [infer]])