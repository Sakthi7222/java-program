import java.util.Arrays;
public class LearnArrays
{
Public static void main(String[] args)
{
int[] marks=new int[5];
marks[0]=81;
marks[1]=92;
marks[3]=94;
marks[3]=88;
marks[4]=81;
int[] scores = {80,50,100,10,78};
int lengthOfArray= scores.length;
System.out.println(lengthOfArray);
System.out.println("Score in 3rd match is "+scores[2]);
Arrays.sort(scores);
System.out.println(scores[2]);
for (int i = 0; i < lengthOfArray ; i++)
{
	System.out.println(scores[i]);  // scores[0] scores[1]
}
 System.out.println("Least Value "+scores[0]);
 System.out.println("Largest value "+scores[lengthOfArray-1]);
}
}