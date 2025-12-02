public class Question {
    private int id;
    private String question;
    private String[] opt = new String[4];
    private String answer;

    public Question(int id, String question, String opt1, String opt2, String opt3, String opt4, String answer) {
        this.id = id;
        this.question = question;
        this.opt[0] = opt1;
        this.opt[1] = opt2;
        this.opt[2] = opt3;
        this.opt[3] = opt4;
        this.answer = answer;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }
    public void setQuestion(String question) {
        this.question = question;
    }

    public String[] getOptions() {
        return opt;
    }
    public void setOptions(String[] opt) {
        this.opt = opt;
    }

    public String getAnswer() {
        return answer;
    }
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "Question [id=" + id + ", question=" + question +
               ", opt1=" + opt[0] + ", opt2=" + opt[1] +
               ", opt3=" + opt[2] + ", opt4=" + opt[3] +
               ", answer=" + answer + "]";
    }
}
