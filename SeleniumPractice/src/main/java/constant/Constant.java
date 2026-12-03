package constant;

public class Constant {
	public static final String URLPATH = System.getProperty("user.dir")+"\\src\\main\\resources\\config.properties";
	public static final String TESTDATAFILE = System.getProperty("user.dir")+"\\src\\test\\resources\\TestData.xlsx";
	public static final String ASSERTLOGINVALIDCRED = "by giving valid credentials,home page not loading";
	public static final String ASSERTLOGININVALIDCRED = "by giving invalid credentials,alert not displayed";
	public static final String ASSERTLOGININVALIDPASS = "by giving invalid credentials,alert not displayed";
	public static final String ASSERTLOGININVALIDUSE = "by giving invalid credentials,alert not displayed";
}
