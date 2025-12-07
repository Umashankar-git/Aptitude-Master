package com.aptitude.app

object QuestionRepository {

    fun getCategories(): List<AptitudeCategory> {
        return listOf(
            AptitudeCategory(1, "Quantitative Aptitude", "Numbers, Algebra, Geometry", "🔢"),
            AptitudeCategory(2, "Logical Reasoning", "Patterns, Sequences, Logic", "🧩"),
            AptitudeCategory(3, "Verbal Ability", "Grammar, Vocabulary, Comprehension", "📝"),
            AptitudeCategory(4, "Data Interpretation", "Charts, Graphs, Tables", "📊"),
            AptitudeCategory(5, "Non-Verbal Reasoning", "Image patterns and spatial logic", "👁️")
        )
    }

    fun getQuestionsForCategory(categoryId: Int): List<Question> {
        return when (categoryId) {
            1 -> getQuantitativeQuestions()
            2 -> getLogicalReasoningQuestions()
            3 -> getVerbalQuestions()
            4 -> getDataInterpretationQuestions()
            5 -> getNonVerbalReasoningQuestions()
            else -> emptyList()
        }
    }

    fun getConceptForCategory(categoryId: Int): String {
        return when (categoryId) {
            1 -> getQuantitativeConcepts()
            2 -> getLogicalReasoningConcepts()
            3 -> getVerbalConcepts()
            4 -> getDataInterpretationConcepts()
            5 -> getNonVerbalReasoningConcepts()
            else -> "No concepts found for this category."
        }
    }

    // --- QUESTIONS ---

    private fun getQuantitativeQuestions(): List<Question> {
        return listOf(
            Question(1, "The sum of ages of 5 children born at the intervals of 3 years each is 50 years. What is the age of the youngest child?", listOf("4 years", "8 years", "10 years", "None of these"), 0, "Let the ages be x, x+3, x+6, x+9 and x+12. Sum = 5x + 30 = 50. 5x = 20. x = 4."),
            Question(2, "A train 125 m long passes a man, running at 5 km/hr in the same direction in which the train is going, in 10 seconds. The speed of the train is:", listOf("45 km/hr", "50 km/hr", "54 km/hr", "55 km/hr"), 1, "Relative speed = (x - 5) km/hr. (x - 5) * (5/18) = 125/10. x - 5 = 45. x = 50 km/hr."),
            Question(3, "A pump can fill a tank with water in 2 hours. Because of a leak, it took 2 1/3 hours to fill the tank. The leak can drain all the water of the tank in:", listOf("8 hours", "10 hours", "12 hours", "14 hours"), 3, "Work done by leak in 1 hr = (1/2 - 3/7) = 1/14. The leak will empty the tank in 14 hours."),
            Question(4, "What is the probability of getting a sum 9 from two throws of a dice?", listOf("1/6", "1/8", "1/9", "1/12"), 2, "Total outcomes = 36. Favorable outcomes are (3,6), (4,5), (5,4), (6,3), which is 4. Probability = 4/36 = 1/9."),
            Question(5, "The average of 20 numbers is zero. Of them, at the most, how many may be greater than zero?", listOf("0", "1", "10", "19"), 3, "Let 19 numbers be positive, their sum be x. Then the 20th number is -x. The sum of all 20 numbers is 0, and their average is 0. So, at most 19 numbers can be greater than zero.")
        )
    }

    private fun getLogicalReasoningQuestions(): List<Question> {
        return listOf(
            Question(1, "BEAT is to EHDW as ROAD is to?", listOf("URDG", "TPAE", "UQCF", "SPBE"), 0, "Each letter is moved 3 steps forward. R+3=U, O+3=R, A+3=D, D+3=G. So, URDG."),
            Question(2, "Statements: Some actors are singers. All the singers are dancers. Conclusions: 1. Some actors are dancers. 2. No singer is an actor.", listOf("Only (1) conclusion follows", "Only (2) conclusion follows", "Either (1) or (2) follows", "Neither (1) nor (2) follows"), 0, "Since some actors are singers and all singers are dancers, it is a definite conclusion that some actors are dancers.")
        )
    }

    private fun getVerbalQuestions(): List<Question> {
        return listOf(
            Question(1, "Find the correctly spelt word.", listOf("Embarrass", "Embarass", "Embarras", "Embbarass"), 0, "The correct spelling is 'Embarrass'."),
            Question(2, "The detective was _______ in his investigation, leaving no stone unturned.", listOf("perfunctory", "meticulous", "cursory", "laissez-faire"), 1, "Meticulous means showing great attention to detail; very careful and precise. This fits the context of a thorough investigation.")
        )
    }

    private fun getDataInterpretationQuestions(): List<Question> {
        return listOf(
            Question(1, "The bar graph shows the number of students in 4 different classes. If the number of boys in Class C is 20, what is the ratio of boys to girls in Class C? (Assume total students in Class C is 50)", listOf("2:3", "3:2", "2:5", "3:5"), 0, "Total = 50, Boys = 20, so Girls = 30. Ratio of Boys:Girls is 20:30, which simplifies to 2:3."),
            Question(2, "A pie chart shows a company's expenses. If 15% is spent on rent and the total budget is $200,000, how much is spent on rent?", listOf("$15,000", "$20,000", "$30,000", "$45,000"), 2, "Rent = 15% of $200,000 = 0.15 * 200,000 = $30,000.")
        )
    }

    private fun getNonVerbalReasoningQuestions(): List<Question> {
        return listOf(
            Question(1, "Which figure completes the series? (A series of images with a clear pattern)", listOf("Option 1", "Option 2", "Option 3", "Option 4"), 2, "The pattern involves a 90-degree clockwise rotation in each step."),
            Question(2, "Find the figure that does not belong to the group. (A set of images where all but one share a common feature)", listOf("A", "B", "C", "D"), 3, "All figures except D are symmetrical."),
            Question(3, "Which 3D shape can be formed by folding the given 2D net?", listOf("Cube", "Pyramid", "Cylinder", "Cone"), 0, "By visualizing the folding process, one can see that the net forms a standard cube."),
            Question(4, "Identify the mirror image of the given figure.", listOf("Image A", "Image B", "Image C", "Image D"), 1, "The mirror image flips the figure horizontally. Image B is the correct reflection."),
            Question(5, "Find the missing part of the figure to complete the pattern.", listOf("Part 1", "Part 2", "Part 3", "Part 4"), 3, "The overall pattern is a grid of alternating shaded and unshaded squares. Part 4 completes this pattern.")
        )
    }

    // --- CONCEPTS (WITH HTML FORMATTING) ---

    private fun getQuantitativeConcepts(): String {
        return """
        <h3>Core Concepts in Quantitative Aptitude</h3>
        
        <h4>1. Number System (HCF & LCM)</h4>
        <ul>
            <li><b>HCF (Highest Common Factor):</b> The greatest number that divides each of the given numbers.</li>
            <li><b>LCM (Least Common Multiple):</b> The smallest number that is divisible by each of the given numbers.</li>
            <li><b>Key Formula:</b> Product of two numbers = HCF * LCM</li>
        </ul>

        <h4>2. Percentages</h4>
        <ul>
            <li>A percentage is a fraction of 100. <b>x% = x/100</b></li>
            <li><b>Increase/Decrease:</b> % Increase = ((New - Old) / Old) * 100</li>
        </ul>
        """
    }

    private fun getLogicalReasoningConcepts(): String {
        return """
        <h3>Core Concepts in Logical Reasoning</h3>
        
        <h4>1. Series Completion</h4>
        <ul>
            <li><b>Number Series:</b> Look for arithmetic progression, geometric progression, squares, cubes, or alternating patterns.</li>
        </ul>

        <h4>2. Syllogisms</h4>
        <ul>
            <li>Use Venn diagrams to represent the statements.</li>
            <li><b>'All A are B':</b> Circle A is inside Circle B.</li>
        </ul>
        """
    }

    private fun getVerbalConcepts(): String {
        return """
        <h3>Core Concepts in Verbal Ability</h3>

        <h4>1. Vocabulary</h4>
        <ul>
            <li><b>Synonyms:</b> Words with the same meaning.</li>
            <li><b>Antonyms:</b> Words with the opposite meaning.</li>
        </ul>

        <h4>2. Grammar & Sentence Correction</h4>
        <ul>
            <li><b>Subject-Verb Agreement:</b> Singular subjects take singular verbs.</li>
        </ul>
        """
    }

    private fun getDataInterpretationConcepts(): String {
        return """
        <h3>Core Concepts in Data Interpretation</h3>

        <h4>1. Chart Types</h4>
        <ul>
            <li><b>Pie Charts:</b> Best for showing proportions of a whole.</li>
            <li><b>Bar Graphs:</b> Ideal for comparing discrete quantities.</li>
        </ul>

        <h4>2. Key Calculations</h4>
        <ul>
            <li><b>Average:</b> Sum of Values / Number of Values</li>
            <li><b>Percentage Change:</b> ((Final - Initial) / Initial) * 100</li>
        </ul>
        """
    }
    
    private fun getNonVerbalReasoningConcepts(): String {
        return """
        <h3>Core Concepts in Non-Verbal Reasoning</h3>

        <h4>1. Series Completion</h4>
        <ul>
            <li><b>Identify the Pattern:</b> Look for a consistent change between figures. This can be rotation, change in size, addition or removal of elements, or movement of elements.</li>
        </ul>

        <h4>2. Odd One Out (Classification)</h4>
        <ul>
            <li><b>Find the Common Feature:</b> Identify a property that all but one figure shares. The one that doesn't have this property is the odd one out. Features can include symmetry, number of lines, or shape type.</li>
        </ul>

        <h4>3. Mirror and Water Images</h4>
        <ul>
            <li><b>Mirror Image:</b> The figure is flipped horizontally (left becomes right and right becomes left).</li>
            <li><b>Water Image:</b> The figure is flipped vertically (top becomes bottom and bottom becomes top).</li>
        </ul>

        <h4>4. Pattern Completion (Matrix)</h4>
        <ul>
            <li><b>Analyze Rows and Columns:</b> In a grid of figures, find the logical rule that applies both horizontally and vertically to determine the missing figure.</li>
        </ul>
        """
    }
}