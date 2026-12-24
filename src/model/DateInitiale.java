package model;

import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;

import java.time.LocalDate;

public class DateInitiale {

    public static void incarcaCatalog(Platforma platforma) throws DateInvalideException {
        Gen sf = new Gen("SF");
        Gen drama = new Gen("Drama");
        Gen actiune = new Gen("Actiune");
        Gen comedie = new Gen("Comedie");
        Gen thriller = new Gen("Thriller");
        Gen animatie = new Gen("Animatie");

        Regizor nolan = new Regizor("Christopher Nolan", 1970);
        Regizor villeneuve = new Regizor("Denis Villeneuve", 1967);

        Film inception = new Film(1, "Inception", 2010, sf, "Un hot care fura idei din vise.",
                "postere/inception.jpg", false, 148, nolan);
        inception.adaugaActor(new Actor("Leonardo DiCaprio", 1974));
        platforma.adaugaContinut(inception);

        Film interstellar = new Film(3, "Interstellar", 2014, sf, "O calatorie in spatiu pentru salvarea omenirii.",
                "postere/interstellar.jpg", false, 169, nolan);
        interstellar.adaugaActor(new Actor("Matthew McConaughey", 1969));
        interstellar.adaugaActor(new Actor("Anne Hathaway", 1982));
        platforma.adaugaContinut(interstellar);

        Film darkKnight = new Film(4, "The Dark Knight", 2008, actiune, "Batman il infrunta pe Joker.",
                "postere/dark_knight.jpg", true, 152, nolan);
        darkKnight.adaugaActor(new Actor("Christian Bale", 1974));
        platforma.adaugaContinut(darkKnight);

        Film dune = new Film(5, "Dune", 2021, sf, "Lupta pentru planeta Arrakis.",
                "postere/dune.jpg", true, 155, villeneuve);
        dune.adaugaActor(new Actor("Timothee Chalamet", 1995));
        platforma.adaugaContinut(dune);

        Film arrival = new Film(6, "Arrival", 2016, sf, "O lingvista incearca sa comunice cu extraterestrii.",
                "postere/arrival.jpg", false, 116, villeneuve);
        arrival.adaugaActor(new Actor("Amy Adams", 1974));
        platforma.adaugaContinut(arrival);

        Film parasite = new Film(7, "Parasite", 2019, thriller, "O familie saraca se strecoara in casa unora bogati.",
                "postere/parasite.jpg", true, 132, new Regizor("Bong Joon-ho", 1969));
        parasite.adaugaActor(new Actor("Song Kang-ho", 1967));
        platforma.adaugaContinut(parasite);

        Film whiplash = new Film(8, "Whiplash", 2014, drama, "Un tobosar si profesorul lui foarte dur.",
                "postere/whiplash.jpg", false, 106, new Regizor("Damien Chazelle", 1985));
        whiplash.adaugaActor(new Actor("Miles Teller", 1987));
        platforma.adaugaContinut(whiplash);

        Film gladiator = new Film(9, "Gladiator", 2000, actiune, "Un general roman ajunge gladiator.",
                "postere/gladiator.jpg", false, 155, new Regizor("Ridley Scott", 1937));
        gladiator.adaugaActor(new Actor("Russell Crowe", 1964));
        platforma.adaugaContinut(gladiator);

        Film budapest = new Film(10, "The Grand Budapest Hotel", 2014, comedie, "Aventurile unui concierge celebru.",
                "postere/budapest.jpg", false, 99, new Regizor("Wes Anderson", 1969));
        budapest.adaugaActor(new Actor("Ralph Fiennes", 1962));
        platforma.adaugaContinut(budapest);

        Film coco = new Film(11, "Coco", 2017, animatie, "Un baiat ajunge pe Taramul Mortilor.",
                "postere/coco.jpg", false, 105, new Regizor("Lee Unkrich", 1967));
        platforma.adaugaContinut(coco);

        Serial breakingBad = new Serial(2, "Breaking Bad", 2008, drama, "Un profesor de chimie devine traficant.",
                "postere/breaking_bad.jpg", true);
        Sezon bb1 = new Sezon(1);
        bb1.adaugaEpisod(new Episod(1, "Pilot", 58));
        bb1.adaugaEpisod(new Episod(2, "Cat's in the Bag", 48));
        Sezon bb2 = new Sezon(2);
        bb2.adaugaEpisod(new Episod(1, "Seven Thirty-Seven", 47));
        breakingBad.adaugaSezon(bb1);
        breakingBad.adaugaSezon(bb2);
        platforma.adaugaContinut(breakingBad);

        Serial dark = new Serial(12, "Dark", 2017, thriller, "Disparitia unui copil si calatorii in timp.",
                "postere/dark.jpg", true);
        Sezon dark1 = new Sezon(1);
        dark1.adaugaEpisod(new Episod(1, "Secrets", 51));
        dark1.adaugaEpisod(new Episod(2, "Lies", 44));
        dark.adaugaSezon(dark1);
        platforma.adaugaContinut(dark);

        Serial strangerThings = new Serial(13, "Stranger Things", 2016, sf, "Fenomene ciudate intr-un orasel american.",
                "postere/stranger_things.jpg", false);
        Sezon st1 = new Sezon(1);
        st1.adaugaEpisod(new Episod(1, "The Vanishing of Will Byers", 48));
        st1.adaugaEpisod(new Episod(2, "The Weirdo on Maple Street", 55));
        strangerThings.adaugaSezon(st1);
        platforma.adaugaContinut(strangerThings);

        Serial theOffice = new Serial(14, "The Office", 2005, comedie, "Viata de zi cu zi intr-o firma de hartie.",
                "postere/the_office.jpg", false);
        Sezon office1 = new Sezon(1);
        office1.adaugaEpisod(new Episod(1, "Pilot", 23));
        office1.adaugaEpisod(new Episod(2, "Diversity Day", 22));
        theOffice.adaugaSezon(office1);
        platforma.adaugaContinut(theOffice);
    }

    public static void incarcaUtilizatori(Platforma platforma) throws DateInvalideException,
            NotaInvalidaException, ContinutIndisponibilException {
        Film inception = (Film) platforma.gasesteDupaId(1);
        Film interstellar = (Film) platforma.gasesteDupaId(3);
        Film dune = (Film) platforma.gasesteDupaId(5);
        Film parasite = (Film) platforma.gasesteDupaId(7);
        Film gladiator = (Film) platforma.gasesteDupaId(9);
        Film coco = (Film) platforma.gasesteDupaId(11);
        Serial breakingBad = (Serial) platforma.gasesteDupaId(2);
        Serial theOffice = (Serial) platforma.gasesteDupaId(14);

        Utilizator ana = adaugaUtilizator(platforma, "ana", TipAbonament.PREMIUM, 50, "SF");
        ana.vizioneaza(inception, inception);
        ana.vizioneaza(dune, dune);
        ana.vizioneaza(breakingBad, breakingBad.gasesteSezon(1).getEpisoade().get(0));
        ana.scrieRecenzie(inception, 9, "Foarte bun");
        ana.scrieRecenzie(breakingBad, 10, "Cel mai bun serial");
        ana.adaugaInWatchlist(interstellar);

        Utilizator mihai = adaugaUtilizator(platforma, "mihai", TipAbonament.BASIC, 30, "SF");
        mihai.vizioneaza(inception, inception);
        mihai.vizioneaza(interstellar, interstellar);
        mihai.scrieRecenzie(inception, 8, "Complicat, dar bun");
        mihai.scrieRecenzie(interstellar, 9, "Muzica superba");
        mihai.adaugaInWatchlist(gladiator);

        Utilizator ioana = adaugaUtilizator(platforma, "ioana", TipAbonament.PREMIUM, 50, "Drama");
        ioana.vizioneaza(breakingBad, breakingBad.gasesteSezon(1).getEpisoade().get(0));
        ioana.vizioneaza(breakingBad, breakingBad.gasesteSezon(1).getEpisoade().get(1));
        ioana.vizioneaza(parasite, parasite);
        ioana.scrieRecenzie(breakingBad, 9, "Nu te poti opri din el");
        ioana.scrieRecenzie(parasite, 9, "Final neasteptat");

        Utilizator andrei = adaugaUtilizator(platforma, "andrei", TipAbonament.BASIC, 30, "Comedie");
        andrei.vizioneaza(theOffice, theOffice.gasesteSezon(1).getEpisoade().get(0));
        andrei.vizioneaza(theOffice, theOffice.gasesteSezon(1).getEpisoade().get(1));
        andrei.scrieRecenzie(theOffice, 8, "Foarte amuzant");
        andrei.adaugaInWatchlist(coco);

        Utilizator elena = adaugaUtilizator(platforma, "elena", TipAbonament.PREMIUM, 50, "Actiune");
        elena.vizioneaza(gladiator, gladiator);
        elena.vizioneaza(coco, coco);
        elena.scrieRecenzie(coco, 10, "Am plans la final");
        elena.scrieRecenzie(gladiator, 7, "Bun, dar lung");
    }

    private static Utilizator adaugaUtilizator(Platforma platforma, String username, TipAbonament tip,
                                               double pret, String gen) throws DateInvalideException {
        Utilizator u = new Utilizator(username, new Abonament(tip, pret, LocalDate.now().plusMonths(1)));
        u.getPreferinte().adaugaGen(new Gen(gen));
        platforma.adaugaUtilizator(u);
        return u;
    }
}