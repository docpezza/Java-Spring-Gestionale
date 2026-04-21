# Java Spring Gestionale

Applicazione backend sviluppata con Spring Boot che espone API REST 
per la gestione di un inventario prodotti con database MySQL.

## Tecnologie Utilizzate

- **Java 17**
- **Spring Boot 4.x**
- **Spring Data JPA / Hibernate**
- **MySQL** (via XAMPP)
- **Maven**

## Architettura

- **Entity**: rappresenta la tabella `prodotto` nel database
- **Repository**: interfaccia JPA per le operazioni CRUD
- **Controller**: espone gli endpoint REST

## Endpoint disponibili

| Metodo | URL | Descrizione |
|--------|-----|-------------|
| GET | /prodotti | Restituisce tutti i prodotti |
| GET | /prodotti/disponibili | Restituisce solo i prodotti disponibili |

## Come avviare il progetto

1. Avvia MySQL tramite XAMPP
2. Crea un database chiamato `esercizi_java`
3. Clona il repository
4. Esegui `mvn spring-boot:run`
5. Apri `http://localhost:8080/prodotti`

---

*Progetto sviluppato come parte di un percorso di specializzazione in Java Development.*
