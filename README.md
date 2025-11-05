# Zadanie rekrutacyjne

## 1) Dodaj endpoint do systemu odpowiedzialny za zapisywanie nowych książek
Endpoint powinien przyjmować dane w poniższym formacie (request body):
```json
{
  "title": "xyz",
  "published": "2025-11-05",
  "author_id": 10
}
```
**Ograniczenia**
* Pole title nie może być puste.
* Pole author_id nie może być puste, nie może być liczbą ujemną ani zerem.

Jeżeli którykolwiek z powyższych warunków nie zostanie spełniony, należy zwrócić do klienta odpowiednią odpowiedź błędną wraz z wiadomością wyjaśniającą, dlaczego request został odrzucony.

Należy zweryfikować, czy w bazie istnieje autor o podanym author_id. Jeżeli nie istnieje, należy zwrócić odpowiednią informację o tym fakcie.

Jeżeli w systemie istnieje już książka o tym samym title oraz przypisana do tego samego author_id, a klient spróbuje zapisać ją ponownie, należy zwrócić informację o zaistniałym **konflikcie** ;) .


## 2) Napisz testy integracyjne do tego endpointu

Przygotuj co najmniej trzy scenariusze testowe.

Scenariusz pierwszy: poprawne utworzenie nowej książki (happy path).

Scenariusz drugi: próba dodania książki z author_id, który nie istnieje w systemie.

Scenariusz trzeci: próba dodania duplikatu książki (taki sam title i author_id).

