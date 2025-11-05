package org.ptmsoft.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    // TODO:
    /*
   1. Dodaj endpoint do systemu, który będzie odpowiadał za zapisywanie nowych książek w systemie.
    Wymagania odnośnie tego endpoint'u są następujące:
    - Request body wygląda w taki sposób:
   {
        "title": "xyz",
        "published": "2025-11-05"
        "author_id": 10
   }
   Trzeba dodać taką walidację danych:
    - tytuł oraz id autora nie mogą być puste
    - pole author_id nie może być liczbą ujemną ani zerem

   W momencie kiedy, któryś z warunków (związanych z walidacją danych) zostanie złamany należy zwrócić klientowi
   odpowiedź z odpowiednim kodem błędu oraz wiadomością z wyjaśnieniem dlaczego jego
   request został odrzucony.

   W wypadku gdy istnieje już w bazie autor (id) z daną książką (title) a klient próbuje poraz
   drugi zapisać tę samą książkę, chcemy zwrócić mu informację o tym zaistniałym konflikcie ;).

   2. Napisz testy integracyjne do tego endpointu:
   - happy path
   - przypadek kiedy mamy konflikt (istnieje już książka w systemie, a klient próbuje dodać
   duplikat)

     */

}
