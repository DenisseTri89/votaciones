package com.example.shared

class Vote {
    var votesElPadrino = 0
    var votesTitanic = 0
    var votesInception = 0

    fun addVote(movie: String) {
        when (movie) {
            "El Padrino" -> votesElPadrino++
            "Titanic" -> votesTitanic++
            "Inception" -> votesInception++
        }
    }

    fun getVotes(): Triple<Int, Int, Int> {
        return Triple(votesElPadrino, votesTitanic, votesInception)
    }

    fun resetVotes() {
        votesElPadrino = 0
        votesTitanic = 0
        votesInception = 0
    }
}