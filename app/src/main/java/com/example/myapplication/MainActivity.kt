package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    data class Question(
        val text: String,
        val options: List<String>,
        val correctOptionIndex: Int,
        val weight: Int
    )

    private val questions = listOf(
        Question(
            text = "1. Что необходимо сделать первым при обнаружении пострадавшего без сознания?",
            options = listOf(
                "a) Начать сердечно-легочную реанимацию (СЛР)",
                "b) Проверить дыхание и пульс, а затем вызвать скорую помощь",
                "c) Подождать, пока пострадавший сам придет в себя",
                "d) Перевернуть его на бок"
            ),
            correctOptionIndex = 1,
            weight = 1
        ),
        Question(
            text = "2. При оказании первой помощи пострадавшему с " +
                    "кровотечением что нужно сделать в первую очередь?",
            options = listOf(
                "a) Наложить жгут выше раны",
                "b) Наложить давящую повязку и остановить кровотечение",
                "c) Непременно дать пострадавшему воды",
                "d) Проверить его состояние спустя несколько минут"
            ),
            correctOptionIndex = 1,
            weight = 1
        ),
        Question(
            text = "3. Как правильно выполнять искусственное дыхание через рот?  ",
            options = listOf(
                "a) Вдохнуть полностью и быстро в 1-2 подхода",
                "b) Сделать вдох, закрыв нос и рот пострадавшему, и выдохнуть, " +
                        "наблюдая за подъемом грудной клетки",
                "c) Вдохнуть через нос пострадавшего и выдохнуть через рот",
                "d) Не нужно делать искусственное дыхание, лучше просто усадить пострадавшего"
            ),
            correctOptionIndex = 1,
            weight = 1
        ),Question(
            text = "4. Что такое «позиция восстановления» и когда ее применяют?",
            options = listOf(
                "a) Положение, при котором пострадавший сидит на корточках, применяют при судорогах",
                "b) Лежачее положение на боку, используют при утрате сознания, чтобы обеспечить " +
                        "свободное дыхание и предотвратить удушье",
                "c) Положение, при котором пострадавший стоит или сидит, чтобы снизить кровотечение",
                "d) Положение лицом вниз для иглоукалывании"
            ),
            correctOptionIndex = 1,
            weight = 1
        ),Question(
            text = "5. Что делать, если у пострадавшего вызывает рвоту во время оказания первой помощи?",
            options = listOf(
                "a) Постараться удержать его на спине",
                "b) Перевести его на бок, чтобы рвота не вызвала удушья",
                "c) Подавить рвоту руками",
                "d) Нельзя ничего делать — пусть умирает"
            ),
            correctOptionIndex = 1,
            weight = 1
        ),Question(
            text = "6. Как нужно поступить при ожоге?",
            options = listOf(
                "a) Сразу накрыть рану полотенцем или стерильной салфеткой и оставить без охлаждения",
                "b) Остудить ожог под проточной холодной водой в течение минимум 10 минут",
                "c) Смазать ожог маслом или мазью, чтобы снизить боль",
                "d) Наложить на ожог сухую повязку"
            ),
            correctOptionIndex = 1,
            weight = 1
        ),Question(
            text = "При признаках инфаркта (боль в груди, одышка, слабость) что следует делать первым?",
            options = listOf(
                "a) Давать пострадавшему аспирин или другое разжижающее кровь средство, " +
                        "если оно есть и он согласен",
                "b) Доставить его в больницу самостоятельно",
                "c) Положить его на пол и оставить одного",
                "d) Оказывать первую помощь и вызвать скорую помощь"
            ),
            correctOptionIndex = 0,
            weight = 1
        ),
        Question(
            text = "8. Какие действия необходимо предпринять при укусах насекомых, " +
                    "вызывающих сильную реакцию?",
            options = listOf(
                "a) Убрать жало, если есть, и дать антигистаминное средство",
                "b) Наложить холодный компресс и не предпринимать других действий",
                "c) Обильно мазать место укуса красной краской",
                "d) Накрыть место укуса пеленой и оставить"
            ),
            correctOptionIndex = 0,
            weight = 1 )
    )

    private var currentQuestionIndex = 0
    private var totalScore = 0

    private lateinit var questionText: TextView
    private lateinit var answersGroup: RadioGroup
    private lateinit var nextButton: Button
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        questionText = findViewById(R.id.questionText)
        answersGroup = findViewById(R.id.answersGroup)
        nextButton = findViewById(R.id.nextButton)
        resultText = findViewById(R.id.resultText)

        loadQuestion()

        nextButton.setOnClickListener {
            if (answersGroup.checkedRadioButtonId == -1) {
                return@setOnClickListener
            }

            val selectedRadioButtonId = answersGroup.checkedRadioButtonId
            val selectedIndex = when (selectedRadioButtonId) {
                R.id.answer1 -> 0
                R.id.answer2 -> 1
                R.id.answer3 -> 2
                R.id.answer4 -> 3
                else -> -1
            }

            val currentQuestion = questions[currentQuestionIndex]
            if (selectedIndex == currentQuestion.correctOptionIndex) {
                totalScore += currentQuestion.weight
            }

            currentQuestionIndex++

            if (currentQuestionIndex < questions.size) {
                loadQuestion()
            } else {
                showResult()
            }
        }
    }

    private fun loadQuestion() {
        val question = questions[currentQuestionIndex]
        questionText.text = question.text

        val options = question.options
        (answersGroup.getChildAt(0) as RadioButton).text = options[0]
        (answersGroup.getChildAt(1) as RadioButton).text = options[1]
        (answersGroup.getChildAt(2) as RadioButton).text = options[2]
        (answersGroup.getChildAt(3) as RadioButton).text = options[3]
        answersGroup.clearCheck()
    }

    private fun showResult() {
        questionText.text = "Тест завершен!"
        answersGroup.visibility = android.view.View.GONE
        nextButton.visibility = android.view.View.GONE

        val level = when {
            totalScore >= questions.size * 0.8 -> "Продвинутый"
            totalScore >= questions.size * 0.5 -> "Средний"
            else -> "Начинающий"
        }

        val recommendation = when (level) {
            "Продвинутый" -> "Вы хорошо знаете тему! В случае чего сможете кого-то спасти."
            "Средний" -> "Нужно повторить материал и укрепить знания."
            "Начинающий" -> "Рекомендуется начать с основ и повторить базовые занания."
            else -> ""
        }

        resultText.text = "Ваш уровень: $level\n\n$recommendation"
        resultText.visibility = android.view.View.VISIBLE
    }
}