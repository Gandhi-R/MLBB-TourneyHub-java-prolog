# MLBB TourneyHub (Java + SWI-Prolog)

Aplikasi manajemen turnamen Mobile Legends (CLI) dan mesin penalaran matchmaking/rantai kemenangan berbasis logika.

## Cara Menjalankan
1. **Modul Java:**
   ```bash
   cd java_app
   javac *.java
   java Main
   ```
2. **Modul Prolog:**
   ```bash
   cd prolog_engine
   swipl -s matchmaking_rules.pl
   ```
   Lalu coba query:
   ```prolog
   ?- eligible_team(T).
   ?- fair_matchup(A, B).
   ?- dominates(t001, t003).
   ```