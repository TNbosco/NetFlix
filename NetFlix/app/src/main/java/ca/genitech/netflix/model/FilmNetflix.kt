package ca.genitech.netflix.model


data class FilmNetflix(
    var id: Int,
    var titre: String,
    var image: Int,
    var genre: String = "Action",
    var annee: Int,
    var description: String,
)