import com.microsoft.playwright.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class PdfDownloadValidation {
    public static void main(String[] args) throws IOException {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setAcceptDownloads(true));
            Page page = context.newPage();

            page.navigate("https://file-examples.com/index.php/sample-documents-download/sample-pdf-download/");

            // Wait for download event
            Download download = page.waitForDownload(() -> {
                page.click("a[href*='file-sample']"); // Click download link
            });
// Save downloaded file
            Path pdfPath = download.path();
            File pdfFile = pdfPath.toFile();
            download.saveAs(pdfFile.toPath());

            // Read PDF content
            PDDocument document = PDDocument.load(pdfFile);
            PDFTextStripper pdfStripper = new PDFTextStripper();
            String pdfText = pdfStripper.getText(document);

            if (pdfText.contains("Lorem ipsum")) {
                System.out.println("✅ PDF Validation Passed: Expected text found!");
            } else {
                System.out.println("❌ PDF Validation Failed: Expected text not found!");
            }

            document.close();
            browser.close();
        }
    }
}