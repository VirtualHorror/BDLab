a = LOAD 'athletes.csv' USING PigStorage(',') AS (athlete_url, athlete_full_name, games_participations, first_game, athlete_year_birth, athlete_medals, bio);
h = LOAD 'hosts.csv' USING PigStorage(',') AS (game_slug, game_end_date, game_start_date, game_location, game_name, game_season, game_year:int);

t = FILTER a BY first_game == 'Tokyo 2020';
DUMP t;

c = FILTER h BY game_location == 'China';
DUMP c;

g = GROUP h BY game_season;
n = FOREACH g GENERATE group, COUNT(h);
DUMP n;

y = FILTER h BY game_year > 2000;
DUMP y;
