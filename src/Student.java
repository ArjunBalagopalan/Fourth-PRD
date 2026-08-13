
class Student {

    String name;
    String courseName;
    int completedTopics;
    int questionsSolved;

    void setDetails() {
        this.name = name;
        this.courseName = courseName;
    }

    void setProgress() {
        this.completedTopics = completedTopics;
        this.questionsSolved = questionsSolved;
    }

    void displayDetails() {
        System.out.println("Student Name : " + name);
        System.out.println("Course Name : " + courseName);
    }

    void displayProgress() {
        System.out.println("Completed Topics : " + this.completedTopics);
        System.out.println("Question Solved : " + this.questionsSolved);
    }

    int addTopics(int newTopicsCompleted) {
        this.completedTopics += newTopicsCompleted;

        return this.completedTopics;

    }

    int addQuestions(int newQuestionsSolved) {
        this.questionsSolved += newQuestionsSolved;
        return this.questionsSolved;
    }

}
