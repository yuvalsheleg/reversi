val board = Array(8) { CharArray(8) {' '} }

data class Player(val name: String, val shape: String)

fun askForValidResponse(option1: String, option2: String): String {
    var answer = readln().lowercase()
    while (answer != option1 && answer != option2) {
        println("Not a valid response")
        answer = readln().lowercase()
    }
    return answer
}

fun setupGame(): List<Player> {
    println("Hello and welcome to Reversi")
    println("Would you like to play against a person or an ai?")

    val userPreference = askForValidResponse("ai", "person")

    var nameFirstPlayer: String
    var shapeFirstPlayer: String
    var nameSecondPlayer: String
    var shapeSecondPlayer: String

    if (userPreference == "ai"){
        println("What is your name?")
        nameFirstPlayer = readln().lowercase()
        println("$nameFirstPlayer, good luck playing against my ai :)")
        shapeFirstPlayer = "x"
        nameSecondPlayer = "ai"
        shapeSecondPlayer = "o"

    } else { /// Person was chosen
        println("What is the first player name?")
        nameFirstPlayer = readln()

        println("which shape will the first player be?")
        println("X or O")
        shapeFirstPlayer = askForValidResponse("x", "o")

        shapeSecondPlayer = if (shapeFirstPlayer == "x") "o" else "x" // true=o false=x

        println("What is the second player name?")
        nameSecondPlayer = readln()

        println("$nameFirstPlayer is $shapeFirstPlayer, $nameSecondPlayer is $shapeSecondPlayer")

    }
    return listOf(
        Player(nameFirstPlayer, shapeFirstPlayer),
        Player(nameSecondPlayer, shapeSecondPlayer)
    )
}

fun printLine(){
    print("  ")
    repeat(8){
        print("+---")
    }
    print("+")
    println()
}

fun printBoard() {
    print("  ")
    for (row in 1..8) {
        print("  $row ")
    }
    println() //so a new line is opened
    printLine()

    //now we enter the main printing loop

    for (row in 0..7) {
        print(row + 1)
        print(" |")
        for (column in 0..7) {
            print(" ${board[row][column]} |")
        }
        //after everything in the row was printed
        println()
        printLine()
    }
}

fun restartBoard(){
    for (row in 0..7) {
        for (column in 0..7) {
            board[row][column] = ' '
        }
    }
    board[3][3] = 'X'
    board[4][4] = 'X'
    board[3][4] = 'O'
    board[4][3] = 'O'
    printBoard()
}


fun main() {
    val players = setupGame()
    if (players[1].name == "ai") {
        println("starting 1 players game")

    } else {
        println("starting 2 players game")
    }
}
