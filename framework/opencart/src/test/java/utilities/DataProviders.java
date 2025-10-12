package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {
        String path = "./src/test/resources/sample_data.xlsx"; // To xlsx file

        ExcelUtil excelUtil = new ExcelUtil(path);

        int totalRows = excelUtil.getRowCount("Sheet1");
        int totalCols = excelUtil.getCellCount("Sheet1", 1);

        String[][] loginData = new String[totalRows][totalCols]; // Created for two dimension array

        for (int i = 1; i <= totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                loginData[i - 1][j] = excelUtil.getCellData("Sheet1", i, j); // 1, 0
            }
        }

        return loginData;
    }
}
