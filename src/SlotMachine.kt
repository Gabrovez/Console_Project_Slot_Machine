class SlotMachine (
    private val reels: List<List<Symbol>> = List(3) { Symbol.entries.toList().shuffled()}
) {
    fun spin(): List<Symbol> {
        return reels.map { it.random() }
    }
    fun isWin(spinResult: List<Symbol>): Boolean {
        return spinResult.size == 3 && spinResult[0] == spinResult[1] && spinResult[1] == spinResult[2]
    }
    fun calculateWin(stake: Int, spinResult: List<Symbol>): Int {
        return if (isWin(spinResult)) stake * spinResult[0].payout else 0
    }
}