
import java.util.Arrays;
import java.util.Scanner;

public class QuestionService 
{
    Question[] questions = new Question[5];
    String ans[] = new String[5];
    Scanner s = new Scanner(System.in);

    public QuestionService()
    {
        questions[0]=new Question(1,"size of int","2","4", "6", "8","4");
        questions[1]=new Question(2,"size of double","2","4", "6", "8", "8");
        questions[2]=new Question(3,"size of char","2","4", "6", "8", "2");
        questions[3]=new Question(4,"size of long","2","4","6", "8", "8");
        questions[4]=new Question(5,"size of boolean","1","2","4","6","1");
    }
    public void playQuiz()
    {
        int i=0;
        for(Question q : questions)
        {
            System.out.println("Question : "+q.getId()+" "+q.getQuestion());
            System.out.println(Arrays.toString(q.getOptions()));
            System.out.print("Ans : ");
            ans[i] = s.nextLine();
            i++;
        }

        for(String a : ans)
        {
            System.out.println("Your answers are: ");
            System.out.print(a+" ");
        }
    }

    public void printScore()
    {
        int score = 0;
        for(int i=0;i<5;i++)
        {
            Question que = questions[i];
            String actualAnswer = que.getAnswer();
            String userAnswer = ans[i];

            if(actualAnswer.equals(userAnswer))
            {
                score++;
            }
        }

        System.out.println("Your score is : "+score);
    }

}
