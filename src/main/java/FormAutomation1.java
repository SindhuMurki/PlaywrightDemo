import com.microsoft.playwright.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



 // creating job -- for running smoke test --> mvn clean test -Dtags="smoke'
public class FormAutomation1 {
    public static void main(String[] args) throws IOException {
        // Load Excel file
        FileInputStream fis = new FileInputStream("testdata.xlsx"); // its coming from java

        Workbook workbook = new XSSFWorkbook(fis); // it will help us to navigate through workbook

        Sheet sheet = workbook.getSheetAt(0); //
//        workbook.getSheet("");

//        Row row1 = sheet.getRow(1);
//        row1.getCell(1)

        List<String> firstNames = new ArrayList<>();

        for(int i=1;i<=6;i++){
            String firstName = sheet.getRow(i).getCell(0).getStringCellValue();
            firstNames.add(firstName);

        }

        System.out.println(firstNames);

        String firstName = sheet.getRow(1).getCell(0).getStringCellValue();
        String lastName = sheet.getRow(1).getCell(1).getStringCellValue();
        String gender = sheet.getRow(1).getCell(2).getStringCellValue();
        String country = sheet.getRow(1).getCell(3).getStringCellValue();
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = browser.newPage();
            page.navigate("https://www.techlistic.com/p/selenium-practice-form.html");

            // Fill text fields
            page.fill("input[name='firstname']", firstName);
            page.fill("input[name='lastname']", lastName);

            // Select gender radio button dynamically
            if (gender.equalsIgnoreCase("Male")) {
                page.check("input[id='sex-0']"); // this will only works along with input type radio and input
                // type checkbox
            } else {
                page.check("input[id='sex-1']");
            }

            // Select dropdown option
            page.selectOption("select[id='continents']", country); // this will only be working in case if
            // we have element called select
            // Sleect selelect
            //<select class="input-xlarge" id="continents" name="continents" style="-webkit-appearance:none;appearance:none;background-color:#fcfcfc;background-position:50%;background-repeat:no-repeat;border-color:rgba(173,176,182,.3);color:#787d85;font-family:verdana,helvetica,arial,verdana,sans-serif;font-size:13px;height:38px;line-height:22px;margin:0;outline:0;padding:5px 15px;vertical-align:baseline" fdprocessedid="zgxydl"><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">Asia</option><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">Europe</option><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">Africa</option><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">Australia</option><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">South America</option><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">North America</option><option style="margin:0;padding-bottom:0;padding-left:0;padding-right:0">Antartica</option></select>

            // Submit
            page.click("button[id='submit']");

            browser.close();
        }
        workbook.close();
        fis.close();

    }
}