(ns top.kzre.homoglot.frontend.shader.pass.array-allocate.reallocate)



(defn- reallocate-node [node])

(defn reallocate [nodes]
  (mapv reallocate-node nodes))