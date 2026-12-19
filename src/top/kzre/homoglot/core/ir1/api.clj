(ns top.kzre.homoglot.core.ir1.api
  "IR1 的公共入口：加载所有特殊形式处理方法，并导出核心转换函数。"
        (:require [top.kzre.homoglot.core.ir1.core]
                ;; 基础字面量
                  [top.kzre.homoglot.core.ir1.forms.literal]
                  [top.kzre.homoglot.core.ir1.forms.symbol]
                  [top.kzre.homoglot.core.ir1.forms.vector]
                  [top.kzre.homoglot.core.ir1.forms.map]
                ;; 控制流
                  [top.kzre.homoglot.core.ir1.forms.if]
                  [top.kzre.homoglot.core.ir1.forms.do]
                ;; 绑定
                  [top.kzre.homoglot.core.ir1.forms.let]
                  [top.kzre.homoglot.core.ir1.forms.fn]
                  [top.kzre.homoglot.core.ir1.forms.loop] ;; loop + recur
                ;; 引用 / 赋值
                  [top.kzre.homoglot.core.ir1.forms.set!]
                ;; 异常
                  [top.kzre.homoglot.core.ir1.forms.try]  ;; try / catch / throw
                ;; 命名空间
                  [top.kzre.homoglot.core.ir1.forms.ns]   ;; ns* 特殊形式
                ;; 记录 / 协议 / 成员访问
                  [top.kzre.homoglot.core.ir1.forms.record]
                  [top.kzre.homoglot.core.ir1.forms.protocol]
                  [top.kzre.homoglot.core.ir1.forms.member-access]
                  [top.kzre.homoglot.internal.re-export :refer [re-export]]))

(re-export
        [top.kzre.homoglot.core.ir1.core
         :refer [lower make-env]])

