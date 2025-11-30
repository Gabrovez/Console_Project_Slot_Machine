fun main() {
    val machine = SlotMachine()
    var balance = 500

    println("🎰 Добро пожаловать в 'Три Барабана'!")
    println("💰 Баланс: $balance монет")
    println("Ставка от 1 до $balance. Выигрыш при 3 одинаковых значениях")
    while (balance > 0) {
        print("\nВведите ставку (или 0 для выхода): ")
        val input = readLine()?.trim() ?: break
        if (input == "0") break
        val stake = input.toIntOrNull()
        if (stake == null || stake <= 0 || stake > balance) {
            println("⚠️ Некорректная ставка!")
            continue
        }
        balance -= stake
        println("💸 Ставка: $stake. Остаток: $balance")
        println("\n┌─────────┬─────────┬─────────┐")
        println("│         │         │         │")
        repeat(12) {
            val f = List(3) { Symbol.entries.random() }
            print("\r│   ${f[0].icon}    │   ${f[1].icon}    │   ${f[2].icon}    │")
            Thread.sleep(100)
        }
        val result = machine.spin()
        print("\r│   ${result[0].icon}    │   ${result[1].icon}    │   ${result[2].icon}    │\n")
        println("│         │         │         │")
        println("└─────────┴─────────┴─────────┘")

        val win = machine.calculateWin(stake, result)
        if (win > 0) {
            balance += win
            println("🎉 ПОБЕДА! Вы выиграли $win монет! ($stake × ${result[0].payout}x)")
        } else {
            println("😞 Не повезло...")
        }
        println("💰 Баланс: $balance")
    }
    println("\nСпасибо за игру! Итоговый баланс: $balance монет.")
}