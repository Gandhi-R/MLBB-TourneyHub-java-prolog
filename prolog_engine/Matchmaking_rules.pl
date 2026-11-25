:- ensure_loaded('tournament_kb.pl').

% R1: Tim sah bertanding jika status active DAN roster lengkap (5 pemain)
eligible_team(Team) :-
    team_status(Team, active),
    roster_complete(Team).

% R2: Matchmaking adil (Multi-kondisi + Backtracking)
% Syarat: Kedua tim eligible, berbeda tim, satu point_bracket, dan belum pernah bertemu.
fair_matchup(TeamA, TeamB) :-
    eligible_team(TeamA),
    eligible_team(TeamB),
    TeamA \= TeamB,
    point_bracket(TeamA, Bracket),
    point_bracket(TeamB, Bracket),
    \+ defeated(TeamA, TeamB),
    \+ defeated(TeamB, TeamA).

% R3: Rekursi rantai dominasi kemenangan dengan daftar Visited (anti infinite loop)
dominates(Winner, Loser) :-
    dominates_walk(Winner, Loser, [Winner]).

% Base case: Winner mengalahkan Loser secara langsung
dominates_walk(Winner, Loser, Visited) :-
    defeated(Winner, Loser),
    \+ memberchk(Loser, Visited).

% Recursive case: Winner mengalahkan Mid, lalu telusuri dari Mid ke Loser
dominates_walk(Winner, Loser, Visited) :-
    defeated(Winner, Mid),
    \+ memberchk(Mid, Visited),
    dominates_walk(Mid, Loser, [Mid|Visited]).