package Accessor_Mutator;

public class Browser {

	String nameOfBrowser;
	int version;
	String OsVersion;
	
	public void setDetailsOfBrowser(String nameOfBrowser,int version,String OsVersion) {
		this.nameOfBrowser=nameOfBrowser;
		this.OsVersion=OsVersion;
		this.version=version;
	}
	
	public String getDetailsOfBrowser() {
		
		return "Name of browser is:"+nameOfBrowser+"\nVersion of Browser is :"+version+"\n OSVersion is : "+ OsVersion;
	}
}
