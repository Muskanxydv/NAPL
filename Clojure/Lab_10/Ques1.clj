
(println "===== LIST OPERATIONS =====")

(def original-list '(10 20 30 40))

(println "Original List:" original-list)
(println "First Element:" (first original-list))
(println "Rest of List:" (rest original-list))

(def new-list (conj original-list 5))

(println "New List after conj:" new-list)
(println "Original List Unchanged:" original-list)


(println "\n===== VECTOR OPERATIONS =====")

(def original-vector [10 20 30 40])

(println "Original Vector:" original-vector)

(def new-vector (conj original-vector 50))

(println "New Vector after conj:" new-vector)
(println "Element at Index 2:" (get original-vector 2))
(println "Count:" (count original-vector))
(println "Original Vector Unchanged:" original-vector)


(println "\n===== MAP OPERATIONS =====")

(def original-map {:name "Rahul" :age 20 :city "Delhi"})

(println "Original Map:" original-map)

(def new-map (assoc original-map :age 21))

(println "New Map after assoc:" new-map)

(def updated-map (dissoc new-map :city))

(println "New Map after dissoc:" updated-map)
(println "Get Name:" (get original-map :name))
(println "Original Map Unchanged:" original-map)


(println "\n===== SET OPERATIONS =====")

(def original-set #{10 20 30 40})

(println "Original Set:" original-set)

(def new-set (conj original-set 50))

(println "New Set after conj:" new-set)

(def updated-set (disj new-set 20))

(println "New Set after disj:" updated-set)
(println "Contains 30:" (contains? original-set 30))
(println "Original Set Unchanged:" original-set)
