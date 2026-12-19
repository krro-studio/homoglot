(ns top.kzre.homoglot.backend.glsl.core
  "大部分优化和pass都在 ShaderAST 完成，到GLSL 后，
  类型直接降级为字符串，不在 GlslAST 做复杂pass"
  (:require
   [top.kzre.homoglot.backend.glsl.emitter :as emitter]
   [top.kzre.homoglot.backend.hlsl.backend :as backend]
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