# Outlet Galaxy

Aplicație Android demonstrativă pentru facultate, dedicată explorării produselor fashion outlet. Interfață minimalistă alb-negru, realizată în Kotlin și Jetpack Compose.

## Funcționalități

- Autentificare, înregistrare și resetare parolă prin Firebase Authentication.
- Catalog demonstrativ, căutare, filtre, sortare, favorite și coș.
- Checkout demonstrativ, fără plăți sau comenzi reale.
- My Outfits: creare, citire, actualizare și ștergere de ținute în Room, separate prin UID Firebase.
- Galaxy Match: recomandări pe baza categoriei, stilului și bugetului.
- Galaxy Vision: cameră și galerie, recomandări pe baza caracteristicilor introduse manual (nu analiză AI a fotografiei).
- Shake to Discover: detectarea mișcării cu accelerometrul.
- Galaxy Club: puncte locale per utilizator, niveluri Explorer, Navigator și Legend și reduceri demonstrative.
- Logo, iconiță adaptivă și splash screen personalizat pe Android 12+.

## Tehnologii

Kotlin, Android Studio, Jetpack Compose, Material 3, Firebase Authentication, Room/SQLite, Kotlin Coroutines și Flow, Coil 3, Android Sensor API, Activity Result API, FileProvider, Gradle și KSP.

## Rulare

1. Clonează repository-ul și deschide proiectul în Android Studio.
2. Configurează un proiect Firebase cu aplicația Android `com.example.outletfashion`, activează autentificarea Email/Password și adaugă propriul `google-services.json` în `app/`.
3. Sincronizează Gradle și rulează pe un dispozitiv sau emulator Android (minSdk 26).
4. Pentru testarea camerei și accelerometrului se recomandă un dispozitiv compatibil.

## Limitări asumate

Catalogul și comenzile sunt demonstrative. Favoritele, coșul și datele editabile ale profilului sunt temporare. Punctele și ținutele sunt stocate local, fără sincronizare cloud. La migrarea bazei de date a ținutelor, înregistrările vechi fără proprietar sunt păstrate separat și pot fi importate explicit în contul curent numai dacă aparțin acestuia.
