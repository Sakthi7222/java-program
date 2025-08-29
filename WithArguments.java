public class WithArguments 
{
public void takePhoto(boolean ext) 
{
System.out.println(ext);
}
public static void main(String[] args) 
{
WithArguments photo=new WithArguments();
photo.takePhoto(false);
}
}