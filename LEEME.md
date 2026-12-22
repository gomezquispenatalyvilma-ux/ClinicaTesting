# Cómo ejecutarlo en IntelliJ
1. File > Open > carpeta ClinicaTesting. Acepta "Load Maven Project" y espera (necesita internet y JDK 17 o superior).
2. JUnit: clic derecho en src/test/java/unit/ValidadorTest > Run.
3. TestNG + Selenium: clic derecho en testng.xml > Run. (La app se abre sola: antes detén App si está corriendo.)
4. App: clic derecho en src/main/java/clinica/App > Run. Entra a http://localhost:8080 (admin / 1234).
5. Con App corriendo, en la terminal:
   newman run postman/API-Clinica.postman_collection.json -r "cli,htmlextra"
6. Con App corriendo: abre selenium-ide/Clinica.side en Selenium IDE (Edge) y ejecuta "Login".
