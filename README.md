# TP 14 — CRUD avec DAO générique en Java

Ouvrir le dossier dans IntelliJ IDEA avec un JDK 17 ou ultérieur. Marquer `src` comme **Sources Root**, puis exécuter `ma.project.Main`.

![Ajout, recherche, modification et suppression de machines dans IntelliJ](captures/01-operations-crud.jpg)

Le DAO en mémoire refuse l’identifiant en double. Le filtre retrouve les deux machines de la salle A1. La référence de la machine 1 devient `PC-DELL-PRO`. Après suppression de la machine 3, la recherche par ID renvoie `null` et la salle B2 est vide.
