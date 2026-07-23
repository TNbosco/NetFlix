package ca.genitech.netflix.data

import ca.genitech.netflix.R
import ca.genitech.netflix.model.FilmNetflix


object Data {


    val listFilm = listOf (
        FilmNetflix(
            1, "Kalki", image = R.drawable.kalki, genre = "Sci-Fi", annee = 2024,
            description = "Un héros mystique se lève pour rétablir l’équilibre face à un mal ancien prêt à plonger le monde dans le chaos."
        ),
        FilmNetflix(2, "Legend", image = R.drawable.legend, genre = "Action", annee = 2015,description = "Deux frères aux destins opposés naviguent entre loyauté et trahison dans le milieu du crime londonien."),
        FilmNetflix(3, "Moment", image = R.drawable.moment, genre = "Thriller", annee = 2015, description = "Un instant décisif change la vie de deux inconnus qui apprennent à saisir l’instant présent."),
        FilmNetflix(4, "Mufasa", image = R.drawable.mufasa, genre = "Animation", annee = 2024,
            description = "L’ascension d’un lion courageux qui découvre la responsabilité, l’honneur et la transmission à travers la savane."),
        FilmNetflix(5, "Prometheus", image = R.drawable.prometheus, genre = "Sci-Fi", annee = 2012,
            description = "Une équipe d’explorateurs cherche l’origine de l’humanité et réveille une menace cosmique."),
        FilmNetflix(6, "Rebelle", image = R.drawable.rebelle, genre = "Animation", annee = 2012,
            description = "Une jeune femme refuse son destin imposé et trace sa propre route, quitte à défier tout un royaume."),
        FilmNetflix(7, "Sniper", image = R.drawable.sniper, genre = "Guerre", annee = 2014,
            description = "Un tireur d’élite traque une cible insaisissable, où chaque tir peut être le dernier."),
        FilmNetflix(8, "Specialist", image = R.drawable.specialist, genre = "Action", annee = 1994,
            description = "Un expert en opérations secrètes mène une mission à haut risque où rien n’est vraiment ce qu’il paraît."),
        FilmNetflix(9, "Urge", image = R.drawable.urge, genre = "Thriller", annee = 2016,
            description = "Une soirée dérape quand une drogue mystérieuse libère les pulsions les plus dangereuses d’un groupe d’amis."),
        FilmNetflix(10, "Xmen", image = R.drawable.xmen, genre = "Action", annee = 2000,
            description = "Des mutants aux pouvoirs extraordinaires luttent pour coexister avec l’humanité et éviter la guerre."),
        FilmNetflix(11, "After", image = R.drawable.after, genre = "Romance", annee = 2019 ,
            description = "Une romance tumultueuse met à l’épreuve la confiance, la passion et les choix difficiles."),
        FilmNetflix(12, "Anneau", image = R.drawable.anneau, genre = "Fantaisie", annee = 2001,
            description = "Un artefact maudit réapparaît et entraîne ses porteurs dans une spirale d’obsession et de danger."),
        FilmNetflix(13, "Archer", image = R.drawable.archer, genre = "Action", annee = 2009,
            description = "Un archer d’exception affronte un complot royal où précision et stratégie sont vitales."),
        FilmNetflix(14, "Bojarski", image = R.drawable.bojarski, genre = "Drame", annee = 2021,
            description = "Un enquêteur obstiné nommé Bojarski remonte une piste sombre entre corruption et vengeance."),
        FilmNetflix(15, "Broken", image = R.drawable.broken, genre = "Drame", annee = 2012,
            description = "Après une tragédie, une femme tente de recoller les morceaux de sa vie et de découvrir la vérité."),
        FilmNetflix(16, "Dune", image = R.drawable.dune, genre = "Sci-Fi", annee = 2021,
            description = "Sur une planète désertique, un héritier découvre son destin au cœur d’une lutte pour l’épice et le pouvoir."),
        FilmNetflix(17, "Duri", image = R.drawable.duri, genre = "Action", annee = 2023,
            description = "Entre traditions et modernité, Duri cherche sa voie et défie les attentes de sa famille."),
        FilmNetflix(18, "Expandable", image = R.drawable.expandable, genre = "Action", annee = 2010,
            description = "Une équipe de vétérans intrépides accepte une mission explosive qui pourrait être leur dernière."),
        FilmNetflix(19, "Freedom", image = R.drawable.freedom, genre = "Action", annee = 2024,
            description = "Un combat pour la liberté oppose un idéaliste à un système prêt à tout pour le faire taire."),
        FilmNetflix(20, "Hobbit", image = R.drawable.hobbit, genre = "Fantaisie", annee = 2012,
            description = "Un hobbit timide se lance dans une quête épique aux côtés de nains et de magiciens."),
        FilmNetflix(21, "Infiltre", image = R.drawable.infiltre, genre = "Action", annee = 2013,
            description = "Un agent infiltré marche sur un fil entre deux mondes, où la moindre erreur est fatale."),
    )

    val listFilmTop5 = listFilm.take(5)
    val listFilm6a15 = listFilm.slice(5..14)
    val listFilm16a21 = listFilm.slice(15..20)

    fun getFilmsParGenre(genre: String): List<FilmNetflix> {
        val tousLesFilms = Data.listFilm
        if (genre.isEmpty()) return tousLesFilms
        return tousLesFilms.filter { it.genre.equals(genre, ignoreCase = true) }
    }

    fun getFilmsParTitre(titre: String): List<FilmNetflix> {
        val tousLesFilms = Data.listFilm
        if (titre.isEmpty()) return tousLesFilms
        return tousLesFilms.filter { it.titre.startsWith(titre, ignoreCase = true) }
    }

}
