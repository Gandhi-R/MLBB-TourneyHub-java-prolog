# 🎮 MLBB TourneyHub

Aplikasi CLI untuk mengelola turnamen **Mobile Legends: Bang Bang**, dibangun dengan dua paradigma:

- **Java** (berorientasi objek) mengurus data: tim, pemain, hasil pertandingan, dan klasemen.
- **Prolog** (logika) mengurus penalaran: tim mana yang boleh bertanding dan siapa yang mendominasi siapa.

Proyek ini dibuat untuk <nama mata kuliah / tujuan proyek>.

---

## ✨ Fitur

- Pendaftaran tim (maksimal 8 tim) dan pemain (5 pemain per tim, role tidak boleh kembar)
- Pencatatan hasil pertandingan format **Best of 3** (hanya skor 2-0 atau 2-1 yang sah)
- Klasemen otomatis berdasarkan poin, plus daftar tim yang lolos playoff
- Pembagian **Upper / Lower Bracket** berdasarkan poin
- Ekspor data turnamen menjadi fakta Prolog
- Mesin logika Prolog untuk matchmaking yang adil dan analisis dominasi

---

## 📏 Aturan Turnamen

| Aturan | Nilai |
|---|---|
| Maksimal tim | 8 |
| Pemain per tim | 5 (gold, exp, mid, jungle, roam; tiap role hanya sekali) |
| Format pertandingan | Best of 3 (2-0 atau 2-1) |
| Syarat bertanding | Kedua tim harus roster lengkap |
| Poin | Menang = 3, kalah = 0 |
| Upper Bracket | Poin ≥ 3 |
| Lolos playoff | Poin ≥ 6 |

---

## 🗂️ Struktur Proyek

```
PROJEK_PEMLAN_MLBB_TourneyHub/
├── java_app/
│   ├── Main.java                    # Menu CLI
│   ├── TournamentManager.java       # Pengelola turnamen, klasemen, ekspor Prolog
│   ├── TournamentEntity.java        # Kelas induk abstrak
│   ├── Team.java                    # Tim (extends Entity, implements Scorable)
│   ├── Player.java                  # Pemain (extends Entity)
│   ├── Match.java                   # Pertandingan BO3
│   ├── Scorable.java                # Interface penilaian poin
│   └── TournamentFullException.java # Exception buatan sendiri
└── prolog_engine/
    ├── tournament_kb.pl             # Basis pengetahuan (fakta)
    └── matchmaking_rules.pl         # Aturan (rules)
```

---

## 🧱 Konsep yang Diterapkan

| Konsep | Penerapan |
|---|---|
| Inheritance | `Team` dan `Player` mewarisi `TournamentEntity` |
| Abstract class | `TournamentEntity` dengan method abstrak `getSummary()` |
| Interface | `Scorable` diimplementasi oleh `Team` |
| Polymorphism | `List<TournamentEntity>` berisi tim dan pemain, tiap `getSummary()` berbeda |
| Encapsulation | Field `private`/`protected`, diakses lewat method |
| Custom exception | `TournamentFullException` untuk kuota tim/roster penuh |
| Collections | `LinkedHashMap`, `ArrayList`, `List.of` |
| Stream & Lambda | Klasemen (`sorted`), playoff (`filter`), cek role kembar (`anyMatch`) |
| Prolog | Fakta, aturan, unifikasi, negasi (`\+`), backtracking, rekursi |

---

## ⚙️ Prasyarat

- **JDK 14 atau lebih baru** (memakai sintaks `switch` dengan panah)
- **SWI-Prolog** (https://www.swi-prolog.org/download/stable)

Cek instalasi:

```bash
java -version
javac -version
swipl --version
```

---

## 🚀 Cara Menjalankan

### 1. Aplikasi Java

```bash
cd java_app
javac *.java
java Main
```

Saat dijalankan, program otomatis memuat **data contoh** (4 tim dan 2 pertandingan) supaya langsung bisa dicoba.

| Menu | Fungsi |
|---|---|
| 1 | Mendaftarkan tim baru |
| 2 | Menambahkan pemain ke tim |
| 3 | Mencatat hasil pertandingan |
| 4 | Melihat klasemen dan tim lolos playoff |
| 5 | Melihat seluruh entitas (tim dan pemain) |
| 6 | Mengekspor data sebagai fakta Prolog |
| 0 | Keluar |

### 2. Mesin Logika Prolog

```bash
cd prolog_engine
swipl -s matchmaking_rules.pl
```

Lalu coba query berikut:

```prolog
?- eligible_team(T).          % tim yang sah bertanding
?- fair_matchup(A, B).        % pasangan yang adil dipertemukan
?- dominates(t001, t003).     % apakah t001 mendominasi t003?
```

---

## 🔗 Alur Java → Prolog

```
Input data di Java (menu 1-3)
        ↓
Menu 6: Ekspor fakta Prolog
        ↓
Salin output ke prolog_engine/tournament_kb.pl
        ↓
Jalankan query di Prolog
```

Contoh output ekspor:

```prolog
team_status(t001, active).
roster_complete(t001).
point_bracket(t001, high).
defeated(t001, t002).
```

> **Catatan:** nilai `point_bracket` di Prolog adalah `high` (Upper Bracket) dan `low` (Lower Bracket).

---

## 🧠 Aturan Prolog

| Aturan | Arti |
|---|---|
| `eligible_team(T)` | Tim berstatus `active` **dan** roster lengkap |
| `fair_matchup(A, B)` | Keduanya eligible, berbeda, **satu bracket**, dan **belum pernah bertemu** |
| `dominates(A, B)` | Ada rantai kemenangan dari A ke B (rekursif, aman dari siklus) |

Contoh: jika `A` mengalahkan `B` dan `B` mengalahkan `C`, maka `dominates(A, C)` bernilai benar.

---

## ⚠️ Keterbatasan

- Sinkronisasi Java → Prolog masih manual (salin-tempel hasil menu 6).
- Data hanya tersimpan di memori; tutup program, data hilang.
- Belum ada fitur diskualifikasi tim di sisi Java.
- Belum ada aturan tie-break untuk poin yang sama.

---

## 🛣️ Rencana Pengembangan

- [ ] Ekspor otomatis ke file `tournament_kb.pl`
- [ ] Penyimpanan data ke file atau database
- [ ] Aturan tie-break klasemen
- [ ] Fitur diskualifikasi tim

---

## 👤 Pembuat

<Nama kamu> (<NIM / username GitHub>)