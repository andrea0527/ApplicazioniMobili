package com.example.rockpaperscissors

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rockpaperscissors.ui.theme.RockPaperScissorsTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RockPaperScissorsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        InfiniteRpsGame()
                    }
                }
            }
        }
    }
}

enum class GamePhase { PLAYING, RESULT }

sealed class Move {
    abstract fun winsOn(other: Move): Boolean
}

object Sasso:Move() {
    override fun winsOn(other: Move): Boolean {
        return other == Forbici
    }
}

object Carta:Move() {
    override fun winsOn(other: Move): Boolean  {
        return other == Sasso
    }
}

object Forbici:Move() {
    override fun winsOn(other: Move): Boolean  {
        return other == Carta
    }
}

fun getRandomMove(): Move {
    return listOf(Sasso, Carta, Forbici).random()
}

fun rps(playerMove: Move, computerMove: Move): Boolean {
    val win = playerMove.winsOn(computerMove)
    return win
}

fun mustWinOrLose(mustWin: Boolean, didWin: Boolean): Boolean {
    val isCorrectResponse = (mustWin == didWin)
    return isCorrectResponse
}

@Preview
@Composable
fun InfiniteRpsGame() {
    val context = LocalContext.current
    var currentPhase by remember { mutableStateOf(GamePhase.PLAYING) }
    var computerMove by remember { mutableStateOf(getRandomMove()) }
    var mustWin by remember { mutableStateOf(Random.nextBoolean()) }

    var selectedMove by remember { mutableStateOf<Move>(Sasso) }
    var testPassed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Center
    ) {
        when (currentPhase) {
            GamePhase.PLAYING -> {
                val objectiveText = if (mustWin) "VINCERE" else "PERDERE"
                Text(text = "Devi $objectiveText contro: ${computerMove.javaClass.simpleName}")
                Spacer(modifier = Modifier.height(16.dp))

                val moves = listOf(Sasso, Carta, Forbici)
                moves.forEach { move ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (move == selectedMove),
                                onClick = {
                                    selectedMove = move
                                    val didWinRps = rps(playerMove = selectedMove, computerMove)
                                    testPassed = mustWinOrLose(mustWin, didWinRps)
                                    currentPhase = GamePhase.RESULT}
                            )
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (move == selectedMove),
                            onClick = {
                                selectedMove = move
                                val didWinRps = rps(playerMove = selectedMove, computerMove)
                                testPassed = mustWinOrLose(mustWin, didWinRps)
                                currentPhase = GamePhase.RESULT
                            }
                        )
                        Text(text = move.javaClass.simpleName)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
            GamePhase.RESULT -> {
                if (testPassed) {
                    Toast.makeText(context, "Corretta", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Sbagliata", Toast.LENGTH_SHORT).show()
                }
                computerMove = getRandomMove()
                mustWin = Random.nextBoolean()
                currentPhase = GamePhase.PLAYING
            }
        }
    }
}




/*
@Composable
fun RpsRadioButton(modifier: Modifier = Modifier) {
    //val radioOptions = listOf("Rock", "Paper", "Scissor")
    //val (selectedOption, onOptionSelected) = remember { mutableStateOf(radioOptions[2]) }
    //val context = LocalContext.current

    var selectedMove: Move by remember { mutableStateOf(Rock) }

    val moves = listOf(Rock, Paper, Scissor)

    var randomWinOrLose = listOf(true, false).random()
    if (randomWinOrLose) {
        val request = "Devi vincere"
    }
    else {
        val request = "Devi perdere"
    }

    Column(
        modifier = modifier.selectableGroup(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        moves.forEach { move ->
            /*Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (text == selectedOption),
                        onClick = {
                            onOptionSelected(text)
                            Toast.makeText(
                                context,
                                text,
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {*/
                RadioButton(
                    selected = (move == selectedMove),
                    onClick = {
                        selectedMove = move
                    },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = MaterialTheme.colorScheme.primary,
                        unselectedColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                )
                Text(
                    text = move.javaClass.simpleName,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }


    val result =  mustWinOrLose(randomWinOrLose, rps(selectedMove, randomMove()))
    Text(
        text = result.toString(),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(start = 16.dp)
    )

}











*/





/*
val moves = arrayOf("Rock", "Paper", "Scissor")

rock.winOn(val obj) {obj = "Scissor" ? True}
paper.WinOn(val obj) {obj = "Rock" ? True}
scissor.WinOn(val obj) {obj = "Paper" ? True}

fun rps(val playerMove, val computerMove) {
    val win playerMove.winOn(computerMove)
}

fun mustWinOrLose(val winOrLose, val win) {
    val correctResponse = winOrLose || win
}*/