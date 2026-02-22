package Accessor_Mutator;

public class BrowserDriver_ {

	public static void main(String[]args) {
		
		Browser browser=new Browser();
		browser.setDetailsOfBrowser("Chrome", 26,"MacOS");
		System.out.println(browser.getDetailsOfBrowser());
	}
}
