# TP 3 — Spring IoC et POC/OCP

## Objectif
Sélectionner une implémentation IDao par configuration, sans modifier MetierImpl ni Presentation2.

## Prérequis
Java 11+ et Maven 3.8+. Spring Context 5.3.39 et JUnit 4.13.2.
Le ZIP contient directement le projet Maven : pom.xml, src/, README.md et dist/.

## Compiler et tester
```sh
mvn clean test
```

Pour exécuter le projet Maven :
```sh
mvn compile exec:java -Dexec.mainClass=presentation.Presentation2
```
Pour activer un profil, définir la propriété JVM spring.profiles.active ; par exemple :
```sh
mvn -Dspring.profiles.active=dev compile exec:java -Dexec.mainClass=presentation.Presentation2
```

## Exécuter sans Maven
Le JAR et ses dépendances sont fournis. Garder dist/lib/ à côté du JAR.
```sh
java -jar dist/springdi-ocp.jar
java -Dspring.profiles.active=prod -jar dist/springdi-ocp.jar
java -Dspring.profiles.active=dev -jar dist/springdi-ocp.jar
java -Dspring.profiles.active=file -jar dist/springdi-ocp.jar
java -Dspring.profiles.active=api -jar dist/springdi-ocp.jar
java -Dspring.profiles.active=primary -jar dist/springdi-ocp.jar
java -Dspring.profiles.active=alias -jar dist/springdi-ocp.jar
java -Ddao.target=daoApi -jar dist/springdi-ocp.jar
```
Activer un seul profil à la fois. Sans profil, la configuration lit app.properties.
La propriété `dao.target` accepte `dao`, `dao2`, `daoFile` ou `daoApi`. On peut aussi modifier le fichier src/main/resources/app.properties et recompiler.
Ne pas activer un profil de source pendant un test par propriété (ou utiliser le profil property).

## Résultats
| Source | Valeur DAO | Résultat métier |
|---|---:|---:|
| prod / dao | 100.0 | 200.0 |
| dev / dao2 | 150.0 | 300.0 |
| file / daoFile | 180.0 | 360.0 |
| api / daoApi | 220.0 | 440.0 |
| primary | 150.0 | 300.0 |
| alias | 220.0 | 440.0 |

## Organisation
- dao/ : interface et quatre implémentations gérées par profils.
- metier/ : injection par type, sans @Qualifier.
- presentation/ : classe principale inchangée entre les stratégies.
- config/ : PrimaryConfig, DaoAliasConfig, PropertyDrivenConfig.
- src/test/java/test/OcpSelectionTest.java : 11 tests de non-régression.

## Adaptations du TP
Les configurations alternatives sont isolées par profils pour éviter des collisions.
La sélection par propriété utilise un bean primaire nommé selectedDao afin de conserver le bean candidat dao sans collision de nom. Le qualificateur candidate réserve la map aux quatre DAO d'origine.
Le bean prioritaire est déclaré via @Bean @Primary dans la configuration primary uniquement. L'alias dao pointe vers DaoApi dans le profil alias.
Le comportement a été compilé avec ECJ (cible Java 11) et vérifié avec les bibliothèques Spring réelles et JUnit.
<img width="421" height="109" alt="image" src="https://github.com/user-attachments/assets/f930d884-7669-410f-95b2-553cdcfcab05" />
<img width="427" height="156" alt="image" src="https://github.com/user-attachments/assets/68083bcc-8573-42ba-b2da-8a43eb38af13" />


