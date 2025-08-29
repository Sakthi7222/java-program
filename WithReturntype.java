public class WithReturntype {
	
	public String takePhoto() {
		return "png";
    }
	
	public int browserVersion() {
		return 21;
		}
	
	public boolean isCameraAvailable() {
		return true;
     }
	
	public static void main(String[] args) {
	WithReturntype returnValue=new WithReturntype();	
       
	System.out.println(returnValue.takePhoto());
	System.out.println(returnValue.browserVersion());
	System.out.println(returnValue.isCameraAvailable());
	}

}
