Minesweeper

Autor: Nejra Ćeranić
Predmet: Razvoj softvera
Programski jezik: Java
GUI: Swing


OPIS
Ovaj projekat predstavlja implementaciju igre Minesweeper u programskom jeziku Java.
Igra je realizovana u dvije verzije:
- konzolna verzija
- grafička verzija (Swing GUI)


UPUTE ZA POKRETANJE

Konzolna verzija:
- pokrenuti klasu ConsoleMain

GUI verzija:
- pokrenuti klasu GuiMain


KONTROLE

Konzola (pomoću tastature):
- o r c  : otvori polje (red, kolona)
- f r c  : postavi / ukloni zastavicu
- c r c  : chord (otvaranje susjednih polja)
- q      : izlaz
- r      : nova igra (restart)

GUI (pomoću miša):
- lijevi klik       : otvori polje
- desni klik        : postavi / ukloni zastavicu
- klik na otvoreno polje sa brojem (chord)
- dugme "Nova igra" : restart igre


PRAVILA IGRE

- Ploča je dimenzija 9×9 sa 10 mina
- Prvi klik nikada ne otvara minu (mine se generišu nakon prvog klika)
- Polja sa 0 susjednih mina automatski otvaraju okolna polja (flood fill)
- Igra je završena pobjedom kada su sva neminska polja otvorena
- Zastavice služe kao pomoć korisniku


FUNKCIONALNOSTI

- Generisanje ploče R×C sa B mina, pri čemu je R=C=9 i B=10
- Validacija ulaznih parametara : 5 ≤ R ≤ 50, 5 ≤ C ≤ 50, min(R,C) ≤ B ≤ 0.8·R·C
- Flood fill algoritam
- Chord (both-click) funkcionalnost
- Brojač mina (ukupne mine – postavljene zastavice)
- Timer koji se pokreće na prvi klik - BONUS
- Restart igre bez ponovnog pokretanja aplikacije


