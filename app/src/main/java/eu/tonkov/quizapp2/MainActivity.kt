package eu.tonkov.quizapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import eu.tonkov.quizapp2.ui.theme.QuizApp2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizApp2Theme {
                HomeScreen(questions, "Тест по География")
            }
        }
    }
}

val questions = listOf(
    Question(
        "Коя е най-дългата река в света?",
        listOf("Нил", "Амазонка", "Мисисипи", "Янцзе"),
        "Нил"
    ),
    Question(
        "Кой е най-високия връх в света?",
        listOf("К2", "Еверест", "Канчендзьонга", "Лхотце"),
        "Еверест"
    ),
    Question(
        "Коя държава е най-голяма по площ?",
        listOf("Канада", "САЩ", "Китай", "Русия"),
        "Русия"
    ),
    Question(
        "В кой континент се намира пустинята Сахара?",
        listOf("Азия", "Африка", "Австралия", "Южна Америка"),
        "Африка"
    ),
    Question(
        "Коя е столицата на Франция?",
        listOf("Лион", "Марсилия", "Париж", "Ница"),
        "Париж"
    ),
    Question(
        "Кой океан е най-голям?",
        listOf("Атлантически", "Индийски", "Северен ледовит", "Тихи"),
        "Тихи"
    ),
    Question(
        "Кой е най-малкият континент по площ?",
        listOf("Европа", "Антарктида", "Австралия", "Южна Америка"),
        "Австралия"
    ),
    Question(
        "Кой град е столица на Италия?",
        listOf("Милано", "Неапол", "Флоренция", "Рим"),
        "Рим"
    ),
    Question(
        "Кое е най-дълбокото езеро в света?",
        listOf("Виктория", "Байкал", "Каспийско море", "Танганика"),
        "Байкал"
    ),
    Question(
        "Коя държава е известна като \"Земята на изгряващото слънце\"?",
        listOf("Китай", "Южна Корея", "Япония", "Тайланд"),
        "Япония"
    )
)


@Composable
fun OptionRow(optionText: String, selected : Boolean, onClicked: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clickable(onClick = { onClicked()})
            .fillMaxWidth()
    ) {
        RadioButton(selected = selected, onClick = { onClicked() })
        Text(text = optionText, fontSize = 20.sp)
    }
}

@Composable
fun QuestionCard(question: Question, selectedOption : String, onClicked: (String) -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column() {
            Text(
                text = question.questionText,
                modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp),
                style = MaterialTheme.typography.titleLarge
            )
            for (option in question.options) {
                OptionRow(optionText = option, selected = option == selectedOption,onClicked = { onClicked(option) })
            }
        }
    }
}

@Composable
fun HomeScreen(questions: List<Question>, title: String) {

    val selectedOptions = remember { mutableStateListOf("") }.also { list ->
        repeat(questions.size, { list.add("") })
    }
    //repeat(questions.size, {selectedOptions.add("")})

    var numberOfCorrectAnswers by remember { mutableIntStateOf(0) }

    var isTestSubmitted by remember { mutableStateOf(false) }

    if (isTestSubmitted == false) {
        LazyColumn(horizontalAlignment = Alignment.CenterHorizontally) {
            item {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
            itemsIndexed(questions) { index, question ->
                QuestionCard(question = question, selectedOption = selectedOptions[index], onClicked = { selectedOptions[index] = it })
            }
            item {
                Button(onClick = {
                    isTestSubmitted = true

                    for (i in 0..<questions.size) {
                        if (questions[i].correctAnswer == selectedOptions[i]) {
                            numberOfCorrectAnswers++
                        }
                    }
                }, modifier = Modifier.padding(top = 16.dp, bottom = 32.dp)) {
                    Text(text = "Submit")
                }
            }
        }
    } else {
        Text(modifier = Modifier.padding(top = 100.dp),
            fontSize = 34.sp,
            text = "Correct: $numberOfCorrectAnswers",
            color = if (numberOfCorrectAnswers > questions.size/2) Color.Green else Color.Red)
    }
}


@Composable
@Preview(showSystemUi = true)
fun HomeScreenPreview() {
    HomeScreen(questions, "Тест по География")
}