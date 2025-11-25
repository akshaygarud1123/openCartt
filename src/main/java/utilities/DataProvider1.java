package utilities;
import org.testng.annotations.DataProvider;
import java.io.IOException;

public class DataProvider1 {
	@DataProvider(name="LoginData")
public String[][] getData() throws IOException{  
		String path=".\\testData\\openCartt_testdata.xlsx";  //getting xl file from test data
		ExelUtility utils=new ExelUtility(path);    //create object of excel file utils class 
	int totalRows=utils.getRowCount("Sheet1");
	int totalclos=utils.getCellCount("Sheet1", 1);
		String logindata[][]=new String[totalRows][totalclos];//create two dimentional array which can store username and password
		 for (int i=1;i<=totalRows;i++) {     //read the data of two dimentional arraay
			 for(int j=0;j<totalclos;j++) {
				 logindata[i-1][j]=utils.getCellData("Sheet1", j, i);			 
			 }
		 }
		return logindata;
	}
}
