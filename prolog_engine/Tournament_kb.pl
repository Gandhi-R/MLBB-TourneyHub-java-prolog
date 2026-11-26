% Status keaktifan tim
team_status(t001, active).
team_status(t002, active).
team_status(t003, active).
team_status(t004, active).
team_status(t005, disqualified).
team_status(t006, active).

% Kelengkapan 5 role MLBB
roster_complete(t001).
roster_complete(t002).
roster_complete(t003).
roseter_complete(t006).
% t004 sengaja belum lengkap rosternya

% Kelompok performa poin
point_bracket(t001, high).
point_bracket(t002, high).
point_bracket(t003, low).
point_bracket(t004, low).
point_bracket(t006, high).

% Riwayat pertandingan (termasuk contoh siklus untuk menguji keamanan rekursi)
defeated(t001, t002).
defeated(t002, t003).
defeated(t003, t001).