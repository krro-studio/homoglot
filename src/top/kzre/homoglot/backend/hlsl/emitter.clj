(ns top.kzre.homoglot.backend.hlsl.emitter
  (:require
    [top.kzre.homoglot.backend.format :as format]
    [top.kzre.homoglot.backend.hlsl.emit :as emit]
    [top.kzre.homoglot.frontend.shader.lower :as lower]
    [top.kzre.homoglot.frontend.shader.pass.array-assign :as array-assign]
    [top.kzre.homoglot.core.cfg.irstmt.adapt :as cfg-adapt]
    [top.kzre.homoglot.core.cfg.irstmt.opt :as opt]
    [top.kzre.homoglot.core.irstmt.lower :as irstmt.lower]
    [top.kzre.homoglot.core.irstmt.pass.statementize :as statementize]
    [top.kzre.homoglot.internal.compile-result :as compile-result]
    [top.kzre.homoglot.internal.module-unit :as mu]
    [top.kzre.homoglot.internal.protocol :as p]
    [top.kzre.homoglot.internal.utils :as iu]))


(defrecord HLSLEmitter []
  p/IEmitter
  (emit [_ nodes ctx {:keys [unit]}]
    (println "ir2: " nodes)
    (let [config (p/config ctx)
          out-dir (p/output-path (p/config ctx))
          path (format/ensure-suffix
                 (if unit
                   (str out-dir "/"
                        (iu/ns->module-path (mu/module-ns unit)
                                            (p/module-naming-style config)))
                          out-dir)
                 ".hlsl")
          irstmts (irstmt.lower/lower nodes (irstmt.lower/make-env))
          sted (statementize/statementize-nodes irstmts)
          cfged        (opt/optimize sted (cfg-adapt/make-adapter ctx))
          shader-asts (lower/lower cfged)
          vec-copied (array-assign/expand shader-asts)
          emitted (emit/emit vec-copied)]


      (println "ir-stmts " irstmts)
      (println "stmted" sted)
      (println "shader-asts" shader-asts)
      (print "emitted:" emitted)
      (compile-result/make-module-result path emitted))))

(defonce ^:private emitter* (->HLSLEmitter))

(defn emitter [] emitter*)