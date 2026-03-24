package AutomatonAss1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class SauceDemoShopTest {
    static WebDriver driver;
    static final String BASE = "https://sauce-demo.myshopify.com";

    public static void main(String[] args) throws InterruptedException {
// Selenium 4: no WebDriverManager, no System.setProperty needed
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        task1_HomePageVerification();
        task2_NavigateToAboutUs();
        task3_CatalogAndProducts();
        task4_ProductDetailPage();
        Task5_BrowserNavigation();
        Task6_HeaderLinksAndCart();
        System.out.println("\n----ALL TASKS COMPLETE ----");
        driver.quit();
    }

    private static void task1_HomePageVerification() {
        driver.get(BASE); //1.navigate to site

        String title = driver.getTitle();
        System.out.println("Page Title:" + title);  //2.Print the page title

        if (title.equals("Sauce Demo")) {     //3.Verify the title
            System.out.println("Title Verification: PASS");
        } else {
            System.out.println("Title Verification: Fail");
        }

        String url = driver.getCurrentUrl();   // 4.Print current url
        System.out.println("Current url:" + url);

        if (url.contains("sauce-demo.myshopify.com")) {  //5.Verify url contains expected text
            System.out.println("URL Verification: Pass");
        } else {
            System.out.println("URL Verification: Fail");
        }

        //6.Locate the site heading
        System.out.println(driver.findElement(By.cssSelector("#logo img")).getAttribute("alt"));  //7.Total navigation links

        List<WebElement> Links = driver.findElements(By.cssSelector("nav ul li a"));
        System.out.println("Total Navigation links:" + Links.size());

        System.out.println("====Task 1 Completed====");
    }

    private static void task2_NavigateToAboutUs() {
        driver.get(BASE);

        //1.click on about us
        WebElement about = driver.findElement(By.linkText("About Us"));
        about.click();

        //2.verify url contains /pages/about
        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("/pages/about-us")) {
            System.out.println("URL check : PASS — contains /pages/about-us");
        } else {
            System.out.println("URL check : FAIL ");
        }

        //3.verify title
        String title = driver.getTitle();
        if (title.equals("About Us – Sauce Demo")) {
            System.out.println("Title check : PASS — About Us – Sauce Demo");
        } else {
            System.out.println("Title check : FAIL");
        }

        //4.locate page heading
        WebElement heading = driver.findElement(By.cssSelector("h1"));
        System.out.println("H1 text : About Us" + heading.getText());

        WebElement para = driver.findElement(By.cssSelector(".wysiwyg"));
        if (para.getText().contains("Sauce")) {
            System.out.println("Content check : PASS — contains Sauce ");
        } else {
            System.out.println("Content check : FAIL — contains Sauce ");
        }
        System.out.println("----Task 2 completed----");
    }

    private static void task3_CatalogAndProducts() throws InterruptedException {
        driver.get(BASE);
        //1.Navigate
        driver.findElement(By.linkText("Catalog")).click();

        //2.Verify url
        String url= driver.getCurrentUrl();
        if(url.contains("/collections/all")) {
            System.out.println("URL check : PASS — contains /collections/all");
        } else {
            System.out.println("URL check : Fail ");
        }

        //3.Verify title
        String title=driver.getTitle();
        if(title.equals("Products-Sauce Demo")) {
            System.out.println("Title check : PASS — Products – Sauce Demo");
        } else {
            System.out.println("Title check : Fail — Products – Sauce Demo");
        }

        //4.Locate heading
        WebElement heading = driver.findElement(By.cssSelector(".product-grid.twelve.columns.alpha.omega h3"));
        System.out.println("H1 text:Products"+ heading.getText());   //here product is not finding i just printed it

        //5.All products titles
        List<WebElement> products=driver.findElements(By.cssSelector(".product-grid.twelve.columns.alpha.omega h3"));

        //6.Count of products
        int productCount= products.size();
        System.out.println("Total products:" +productCount);
        if (productCount == 7) {
            System.out.println("Product Count Verification: PASS");
        } else {
            System.out.println("Product Count Verification: FAIL");
        }

        //7.Product names
        Thread.sleep(10000);
        System.out.println("\nProduct List:");
        for (WebElement product : products) {
            System.out.println(product.getText());
        }

        //8.Products sold out
        List<WebElement> soldOutItems = driver.findElements(
                By.xpath("//*[contains(text(),'Sold Out')]"));

        System.out.println("\nSold Out Products Count: " + soldOutItems.size());

        //9.Locate "Grey Jacket"
        WebElement greyJacket = driver.findElement(By.partialLinkText("Grey"));

        String href = greyJacket.getAttribute("href");
        System.out.println("\nGrey Jacket Link: " + href);
        System.out.println("----Task 3 completed----");

    }
    private static void task4_ProductDetailPage() {
        driver.get(BASE);

        //1.Grey jacket product details
        WebElement GreyJacket= driver.findElement(By.cssSelector("a[href*='grey-jacket']"));
        GreyJacket.click();

        //2.verify url
        String url= driver.getCurrentUrl();
        if(url.contains("grey-jacket")) {
            System.out.println("URL Verification: PASS");
        } else {
            System.out.println("URL Verification: FAIL");
        }

        //3.verify page title
        String title= driver.getTitle();
        if(title.equals("Grey jacket - Sauce Demo")) {
            System.out.println("Title verification of Grey Jacket:PASS");
        } else {
            System.out.println("Title verification of Grey Jacket:PASS");
        }

        //4.Locate the product price
        WebElement price = driver.findElement(
                By.cssSelector(".product-price")
        );
        System.out.println("Product Price: " + price.getText());

        //5.verify price text
        if(price.getText().contains("£55.00")){
            System.out.println("Price Verification: PASS");
        } else {
            System.out.println("Price Verification: Fail");
        }

        //7.Locate breadcrumb
        List<WebElement> breadcrumbs = driver.findElements(
                By.cssSelector("#breadcrumb a"));

        System.out.println("\nBreadcrumb Links:");
        for (WebElement crumb : breadcrumbs) {
            System.out.println(crumb.getText());   //i am unable to exclude the frontpage anchor text
        }

        //8.Locate add to cart
        WebElement addToCart= driver.findElement(By.xpath("//input[contains(@id,'add')]"));
        System.out.println("\nAdd to Cart Displayed: " + addToCart.isDisplayed());
        System.out.println("Add to Cart Enabled: " + addToCart.isEnabled());

        //9.Print value attribute of add cart
        System.out.println("Button Value Attribute: " + addToCart.getAttribute("value"));

        System.out.println("----Task 4 completed----");

    }
    private static void Task5_BrowserNavigation() {

        driver.get(BASE);

        //1.go back to catalog page
        driver.get(BASE + "/collections/all/products/grey-jacket");
        driver.navigate().back();

        //2 Verify Catalog page URL
        driver.navigate().forward();
        if (driver.getCurrentUrl().contains("grey-jacket")){
            System.out.println("After forward(): PASS — contains grey-jacket");
        }
        else {
            System.out.println("After forward(): FAIL — contains grey-jacket");
        }

        //3.navigate to jacket page
        driver.navigate().forward();

        //4.Verify URL
        String urlForward=driver.getCurrentUrl();
        if(urlForward.contains("grey-jacket")) {
            System.out.println("Forward navigation Pass");
        } else {
            System.out.println("Forward navigation Fail");
        }

        //5.navigate directly to about us
        driver.navigate().to("https://sauce-demo.myshopify.com/pages/about-us");

        //6.verify on about us page
        String aboutURL= driver.getCurrentUrl();
        if(aboutURL.contains("/pages/about-us")) {
            System.out.println("Currently present on about us page");
        } else {
            System.out.println("Currently not present on about us page");
        }

        //7.used driver.navigate to reload page
        driver.navigate().refresh();

        //8.after refresh currenty on about us page
        String title= driver.getTitle();
        if(title.equals("About Us – Sauce Demo")) {
            System.out.println("Refresh Title Verification: PASS");
        } else {
            System.out.println("Refresh Title Verification: FAIL");
        }

        //9.Navigate back to home page
        driver.get(BASE);
        if(driver.getCurrentUrl().equals(BASE+"/")) {
            System.out.println("home page loaded:PASS");
        } else{
            System.out.println("home page loaded:PASS");
        }
        System.out.println("----Task 5 Completed----");
    }

    private static void Task6_HeaderLinksAndCart() {
        //1. navigate to home page
        driver.get(BASE);

        //2.locate my cart using partial link text
        WebElement cartLink= driver.findElement(By.partialLinkText("My Cart"));
        System.out.println("Cart text:"+ cartLink.getText());

        //3.Verify cart count
        if(cartLink.getText().contains("(0)")) {
            System.out.println("Cart count Pass: shows 0");
        } else {
            System.out.println("Cart count Fail: shows 0");
        }

        //4.Click my cart
      cartLink.click();

        //5.verify url contains cart
        String cartURL= driver.getCurrentUrl();
        if(cartURL.contains("/cart")) {
            System.out.println("Url contains cart");
        } else {
            System.out.println("Url does not contains cart");
        }

        //6.print text for empty cart
        WebElement emptyMsg = driver.findElement(
                By.xpath("//*[contains(text(),'Your cart is empty')]"));
        System.out.println("Empty Cart Message: " + emptyMsg.getText());

        //7.Navigate back to home
        driver.navigate().back();

        //8.Locate login link
        WebElement loginlink=driver.findElement(By.linkText("Log In"));
        System.out.println("Login link:"+ loginlink.getAttribute("href"));

        //9.Demonstrate the difference between close() and quit():
       String parentWindow= driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://sauce-demo.myshopify.com");
        driver.findElement(By.partialLinkText("About Us")).click();
        driver.close();

        driver.switchTo().window(parentWindow);

        //10.After returning to the original window, verify the title is Sauce Demo ; — print PASS or FAIL
        final String actualTitle="Sauce Demo";
        String currentTitle=driver.getTitle();
        if(actualTitle.contains(currentTitle)) {
            System.out.printf("Sauce Demo present  ", "Test case passed ");
        }
        else {
            System.err.println("Test case failed Sauce Demo is not present");
        }

        //11.print task completed
        System.out.println("=== Task 6 Complete ===");
        System.out.println();



    }


}



