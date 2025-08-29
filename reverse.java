public class reverse
{
public static void main(String[]args)
{
String input ="amazon development center chennai";
input =input.toLowerCase();
String[] words= input.split(" ");
int wordCount = words.length;
System.out.println("Word Count: " + wordCount);
System.out.print("Reversed sentence:");
for(int i=wordCount-1;i>=0;i--)
{
System.out.print(words[i]+" ");
}
}
}