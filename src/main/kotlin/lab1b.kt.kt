import kotlin.random.Random

fun main() {
    println("Let's play Rock, Paper, Scissors!")

    while (true) {
        val playerChoice = getPlayerChoice()
        if (playerChoice == null) {
            println("Invalid input. Please choose Rock, Paper, or Scissors.")
            continue
        }

        val computerChoice = getComputerChoice()

        println("You chose: $playerChoice")
        println("Computer chose: $computerChoice")

        val result = determineWinner(playerChoice, computerChoice)
        println(result)

        println("Play again? (yes/no)")
        val playAgainInput = readln().lowercase()
        if (playAgainInput != "yes") {
            break
        }
    }
    println("Thanks for playing!")
}

fun getPlayerChoice(): String? {
    print("Enter your choice (Rock, Paper, or Scissors): ")
    val input = readln().lowercase()
    return when (input) {
        "rock", "paper", "scissors" -> input
        else -> null
    }
}

fun getComputerChoice(): String {
    val choices = listOf("rock", "paper", "scissors")
    return choices[Random.nextInt(choices.size)]
}

fun determineWinner(playerChoice: String, computerChoice: String): String {
    return when {
        playerChoice == computerChoice -> "It's a tie!"
        (playerChoice == "rock" && computerChoice == "scissors") ||
                (playerChoice == "paper" && computerChoice == "rock") ||
                (playerChoice == "scissors" && computerChoice == "paper") -> "You win!"
        else -> "Computer wins!"
    }
}
