package test;

import org.testng.annotations.Test;
import util.Excel;

public class SampleTest extends BaseTestNew{
    @Test(priority = 1,groups= {"smoke","regression"})
    public void testValidLogin()
    {
        String un= Excel.getCellValue(xl_path, "validlogin", 1, 0);
        String pwd=Excel.getCellValue(xl_path, "validlogin", 1, 1);
//		1. enter valid un

        basePageNew.setUserName(un);
//		2. enter valid pw
        basePageNew.setPassword(pwd);
//		3. click login button
        basePageNew.clickLoginButton();


    }
}
