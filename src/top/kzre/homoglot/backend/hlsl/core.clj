(ns top.kzre.homoglot.backend.hlsl.core
  "HLSL 代码生成公共入口。加载所有发射方法，提供上下文构造与发射函数。"
  (:require
   [top.kzre.homoglot.backend.hlsl.backend :as backend]
   [top.kzre.homoglot.backend.hlsl.emitter :as emitter]
   [top.kzre.homoglot.frontend.shader.frontend :as frontend]
   [top.kzre.homoglot.compilers.firstorder :as firstorder]
   [top.kzre.homoglot.internal.compile-target :as compile-target]))

(defonce ^:private target*
         (compile-target/make-compile-target
           (frontend/frontend)
           (backend/backend)
           (firstorder/compiler)
           (emitter/emitter)))

(defn target [] target*)