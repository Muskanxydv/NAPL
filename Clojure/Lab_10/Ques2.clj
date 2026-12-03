
(def collection1 (range 1 11))

(println "===== COLLECTION 1 =====")
(println "Original Collection:" collection1)

(println "Map - Squares:"
         (map #(* % %) collection1))

(println "Filter - Even Numbers:"
         (filter even? collection1))

(println "Reduce - Sum:"
         (reduce + collection1))

(println "Take - First 5 Elements:"
         (take 5 collection1))

(println "Drop - Remove First 5 Elements:"
         (drop 5 collection1))

(println "\nThreading Macro - Square Even Numbers:"
         (->> collection1
              (filter even?)
              (map #(* % %))))


(def collection2 (range 11 21))

(println "\n===== COLLECTION 2 =====")
(println "Original Collection:" collection2)

(println "Map - Squares:"
         (map #(* % %) collection2))

(println "Filter - Even Numbers:"
         (filter even? collection2))

(println "Reduce - Sum:"
         (reduce + collection2))

(println "Take - First 4 Elements:"
         (take 4 collection2))

(println "Drop - Remove First 4 Elements:"
         (drop 4 collection2))

(println "\nThreading Macro - Square Even Numbers:"
         (->> collection2
              (filter even?)
              (map #(* % %))))
