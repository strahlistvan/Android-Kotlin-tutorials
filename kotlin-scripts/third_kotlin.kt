enum class Difficulty {
    EASY
   ,MEDIUM
   ,HARD
}

data class Question<T>(
  val questionText: String
 ,val answer:       T
 ,val difficulty:   Difficulty
) {
    fun print() {
     println(questionText)
     println(answer)
     println(difficulty)
     println()
 }
}

interface progressPrintable {
    val progressText : String
    fun printProgressBar()
}

class Quiz() : progressPrintable {
    val question1 = Question<String>("Quoth the raven ___", "nevermore", Difficulty.MEDIUM)
    val question2 = Question<Boolean>("The sky is green. True or false", false, Difficulty.EASY)
    val question3 = Question<Int>("How many days are there between full moons?", 28, Difficulty.HARD)    

    object StudentProgress {
      var total:    Int = 10
      var answered: Int = 3
     // fun printProgressBarInner() {
     //	repeat(Quiz.StudentProgress.answered) { print("▓") }
    // 	repeat(Quiz.StudentProgress.total - Quiz.StudentProgress.answered) { print("▒") }
    // 	println()
	//	}
    }
    override val progressText: String
      get() = "Student answered: ${Quiz.StudentProgress.answered} / ${Quiz.StudentProgress.total}"

    override fun printProgressBar() {
        repeat(Quiz.StudentProgress.answered) { print("▓") }
        repeat(Quiz.StudentProgress.total - Quiz.StudentProgress.answered) { print("▒") }
        println()
    }
    
    fun printQuiz() {
        question1.let {
          it.print()
        //  println(it.questionText)
        //  println(it.answer)
        //  println(it.difficulty)
        //  println()
        }
       question2.let {
          it.print()
        }
        question3.let {
          it.print()
        }
    }

}

val Quiz.StudentProgress.progressText: String
  get() = "Student answered: ${Quiz.StudentProgress.answered} / ${Quiz.StudentProgress.total}"

fun Quiz.StudentProgress.printProgressBar() {
    repeat(Quiz.StudentProgress.answered) { print("▓") }
    repeat(Quiz.StudentProgress.total - Quiz.StudentProgress.answered) { print("▒") }
    println()
}

fun main() {
    val myQuiz = Quiz()
    
    myQuiz.printQuiz()
    
    println(myQuiz.progressText)
  //  println(Quiz.StudentProgress.progressText)
    myQuiz.printProgressBar()
   // Quiz.StudentProgress.printProgressBar()  
   
   // applikácicó
   val quiz = Quiz().apply {
    printQuiz()
   }
   
}