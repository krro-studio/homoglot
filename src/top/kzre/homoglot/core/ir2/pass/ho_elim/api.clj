(ns top.kzre.homoglot.core.ir2.pass.ho-elim.api
  (:require
    [top.kzre.homoglot.core.ir2.pass.ho-elim.core]
    [top.kzre.homoglot.core.ir2.pass.ho-elim.env]
    [top.kzre.homoglot.internal.re-export :refer [re-export]]))


(re-export
  [top.kzre.homoglot.core.ir2.pass.ho-elim.core
   :refer [elim]])

(re-export
  [top.kzre.homoglot.core.ir2.pass.ho-elim.env
   :refer [make-env]])