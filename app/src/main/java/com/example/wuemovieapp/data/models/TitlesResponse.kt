package com.example.wuemovieapp.data.models

data class TitlesResponse(
    val nextPageToken: String,
    val titles: List<Title>,
    val totalCount: Int
) {
    data class Title(
        val directors: List<Director>,
        val endYear: Int,
        val genres: List<String>,
        val id: String,
        val interests: List<Interest>,
        val isAdult: Boolean,
        val metacritic: Metacritic,
        val originCountries: List<OriginCountry>,
        val originalTitle: String,
        val plot: String,
        val primaryImage: PrimaryImage,
        val primaryTitle: String,
        val rating: Rating,
        val runtimeSeconds: Int,
        val spokenLanguages: List<SpokenLanguage>,
        val stars: List<Star>,
        val startYear: Int,
        val type: String,
        val writers: List<Writer>
    ) {
        data class Director(
            val alternativeNames: List<String>,
            val biography: String,
            val birthDate: BirthDate,
            val birthLocation: String,
            val birthName: String,
            val deathDate: DeathDate,
            val deathLocation: String,
            val deathReason: String,
            val displayName: String,
            val heightCm: Int,
            val id: String,
            val meterRanking: MeterRanking,
            val primaryImage: PrimaryImage,
            val primaryProfessions: List<String>
        ) {
            data class BirthDate(
                val day: Int,
                val month: Int,
                val year: Int
            )

            data class DeathDate(
                val day: Int,
                val month: Int,
                val year: Int
            )

            data class MeterRanking(
                val changeDirection: String,
                val currentRank: Int,
                val difference: Int
            )

            data class PrimaryImage(
                val height: Int,
                val type: String,
                val url: String,
                val width: Int
            )
        }

        data class Interest(
            val description: String,
            val id: String,
            val isSubgenre: Boolean,
            val name: String,
            val primaryImage: PrimaryImage,
            val similarInterests: List<SimilarInterest>
        ) {
            data class PrimaryImage(
                val height: Int,
                val type: String,
                val url: String,
                val width: Int
            )

            class SimilarInterest
        }

        data class Metacritic(
            val reviewCount: Int,
            val score: Int,
            val url: String
        )

        data class OriginCountry(
            val code: String,
            val name: String
        )

        data class PrimaryImage(
            val height: Int,
            val type: String,
            val url: String,
            val width: Int
        )

        data class Rating(
            val aggregateRating: Float,
            val voteCount: Int
        )

        data class SpokenLanguage(
            val code: String,
            val name: String
        )

        data class Star(
            val alternativeNames: List<String>,
            val biography: String,
            val birthDate: BirthDate,
            val birthLocation: String,
            val birthName: String,
            val deathDate: DeathDate,
            val deathLocation: String,
            val deathReason: String,
            val displayName: String,
            val heightCm: Int,
            val id: String,
            val meterRanking: MeterRanking,
            val primaryImage: PrimaryImage,
            val primaryProfessions: List<String>
        ) {
            data class BirthDate(
                val day: Int,
                val month: Int,
                val year: Int
            )

            data class DeathDate(
                val day: Int,
                val month: Int,
                val year: Int
            )

            data class MeterRanking(
                val changeDirection: String,
                val currentRank: Int,
                val difference: Int
            )

            data class PrimaryImage(
                val height: Int,
                val type: String,
                val url: String,
                val width: Int
            )
        }

        data class Writer(
            val alternativeNames: List<String>,
            val biography: String,
            val birthDate: BirthDate,
            val birthLocation: String,
            val birthName: String,
            val deathDate: DeathDate,
            val deathLocation: String,
            val deathReason: String,
            val displayName: String,
            val heightCm: Int,
            val id: String,
            val meterRanking: MeterRanking,
            val primaryImage: PrimaryImage,
            val primaryProfessions: List<String>
        ) {
            data class BirthDate(
                val day: Int,
                val month: Int,
                val year: Int
            )

            data class DeathDate(
                val day: Int,
                val month: Int,
                val year: Int
            )

            data class MeterRanking(
                val changeDirection: String,
                val currentRank: Int,
                val difference: Int
            )

            data class PrimaryImage(
                val height: Int,
                val type: String,
                val url: String,
                val width: Int
            )
        }
    }
}