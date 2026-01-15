import kotlin.random.Random

fun main()
{
    val options = arrayOf("Rock", "Paper", "Scissors")
    val computerChoice = options.random()
    var playerChoice = ""

    println("Rock, Paper or Scissors? Enter your choice!")
    playerChoice = readln()

    println("Player chose: $playerChoice")
    println("Computer chose: $computerChoice")

    val winner = when {
        playerChoice == computerChoice -> "Tie"
        playerChoice == "Rock" && computerChoice == "Scissors" -> "Player"
        playerChoice == "Paper" && computerChoice == "Rock" -> "Player"
        playerChoice == "Scissors" && computerChoice == "Paper" -> "Player"
        else -> "Computer"

    }
    fun getplayerChoice(): String? { println("enter your choice (rock, paper or scissors):")
    val input = readln().lowercase()
        return when (input) {"rock", "paper", "scissors" ->
    input else -> null}
    }

    fun getComputerChoice(): String? { val Choices = listOf("rock", "paper", "scissors")
        return Choices[Random.nextInt(Choices.size)]
    }
    if (winner == "Tie") {
        println("The game is a tie!")
    } else {
        println("$winner won!")
    }
}