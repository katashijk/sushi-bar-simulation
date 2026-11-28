
# Symulator Sushi Baru (Wielowątkowość)

Aplikacja desktopowa w Java 25 (JavaFX) symulująca pracę sushi baru z ruchomym torem, stworzona w ramach zajęć laboratoryjnych z kursu **Języki Programowania** na Politechnice Wrocławskiej. Projekt demonstruje praktyczną synchronizację wielu współbieżnych wątków na współdzielonym zasobie przy użyciu mechanizmu monitora (`synchronized()`, `wait()`, `notifyAll()`).


## Funkcjonalności

- **Wizualizacja 2D** - plansza zbudowana z etykiet tekstowych przedstawiająca:
  - zewnętrzny pierścień miejsc dla klientów (`a...z`),
  - środkowy tor z "łódzeczkami" poruszającymi się zgodnie z ruchem wskazówek zegara,
  - wewnętrzną strefę kucharzy ustawionych bezpośrednio przy torze.
- **Konfigurowalne parametry symulacji** - przed uruchomieniem można dostosować rozmiar toru, liczbę kucharzy, prędkość taśmy oraz przedziały czasowe pracy kucharczy i klientów.
- **Kolejka życzeń każdego klienta** - każdy klient losuje własną listę dań w określonej kolejności i oczekuje na przyjazd wybranego talerzyka.
- **Podgląd stanów wątków na żywo** - panel monitorujący na bieżąco wyświetla aktywne wątki oraz ich `Thread.State` (`RUNNABLE`, `WAITING`, `TIMED_WAITING`).


## Architektura współbieżności

### Zasób współdzielony (`SushiBelt`)
Centralnym punktem synchronizacji jest klasa `SushiBelt`, pełniąca rolę monitora
chroniącego tablicę "łódek", stanowisk kucharzy i miejsc klientów:
- Dostęp do stanu odbywa się w sekcjach chronionych wewnętrznym obiektem blokady
  (`synchronized (monitor)`).
- Wątki oczekujące na wolne miejsce lub konkretne danie usypiają przez `monitor.wait()`.
- Każda zmiana układu (ruch toru, położenie lub zdjęcie dania) wybudza oczekujące wątki poprzez `monitor.notifyAll()`.
- Interfejs graficzny otrzymuje niemutowalne migawki stanu (`SimulationSnapshot`) i odświeża widok.

### Wątki w aplikacji
| Wątek | Klasa | Rola w symulacji |
| :--- | :--- | :--- |
| **Silnik** | `BeltEngine` | Cyklicznie usypia (`engineDelay`) i przesuwa wszystkie łódeczki na torze o 1 pozycję. |
| **Kucharz** | `Chef` | Działa przez cały czas: losuje danie, przygotowuje je (`sleep`) i odkłada na przypisane pole przed sobą. |
| **Klient** | `Customer` | Czeka na kolejne dania ze swojej listy życzeń, konsumuje je (`sleep`), po czym zwalnia miejsce i kończy działanie. |
| **Kreator** | `Creator` | Uruchamia silnik i kucharzy, a następnie cyklicznie tworzy nowe wątki klientów na wolnych miejscach. |

## Legenda planszy 2D
| Symbol | Znaczenie |
| :---: | :--- |
| `-` | Pusta łódeczka na torze |
| `▓` `Â` `█` `¤` | Dania na torze (`Nigiri`, `Onigiri`, `Sashimi`, `Maki`) |
| `a..z` | Wolne miejsce przy torze |
| `?▓` | Klient oczekuje na konkretne danie (np. `▓`) |
| `▓` *(zielone tło)* | Klient aktualnie konsumuje wybrane danie |
| `X`, `Y`, ... | Kucharz gotowy do pracy |
| `▓` *(pomarańczowe tło)* | Kucharz w trakcie przygotowywania dania |
| `X!` | Kucharz czeka na zwolnienie miejsca na torze przed sobą |
## Struktura pakietów
```text
pl.edu.pwr.student.dmarchut.jp
├── gui
│   ├── BoardPane.java          # Renderowanie planszy 2D
│   ├── ConfigPanel.java        # Panel parametryzacji symulacji
│   ├── SushiBarApp.java        # Główne okno JavaFX i monitor wątków
│   └── ThemeColor.java         # Paleta kolorów
├── model
│   ├── chef
│   │   ├── ChefStatus.java
│   │   └── ChefView.java
│   ├── customer
│   │   ├── CustomerStatus.java
│   │   └── CustomerView.java
│   ├── DishType.java           # Rodzaje dań i ich znaki ASCII
│   ├── SimulationConfig.java   # Parametry uruchomienia symulacji
│   └── SimulationSnapshot.java # Niemutowalna migawka stanu dla GUI
├── sync
│   └── SushiBelt.java          # Zasób współdzielony (monitor)
└── threads
    ├── BeltEngine.java         # Wątek przesuwający tor
    ├── Chef.java               # Wątek kucharza
    ├── Creator.java            # Wątek zarządzający tworzeniem wątków
    └── Customer.java           # Wątek klienta
```
## Wymagania i uruchomienie

- **JDK:** Java 25 (dowolna dystrybucja)

Uruchom aplikację za pomocą Maven Wrappera:
- Linux / macOS:
    ```bash
    ./mvnw javafx:run
    ```
- Windows:
    ```cmd
    mvnw.cmd javafx:run
    ```
    