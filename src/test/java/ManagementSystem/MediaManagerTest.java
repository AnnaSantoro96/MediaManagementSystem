package ManagementSystem;

import org.example.MediaManagement.Enum.RPM;
import org.example.MediaManagement.Model.CD;
import org.example.MediaManagement.Model.DigitalMedia;
import org.example.MediaManagement.Model.Vinyl;
import org.example.MediaManagement.Service.MediaManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Year;

public class MediaManagerTest {
    private PrintStream originalOut;
    private ByteArrayOutputStream outputContent;

    @BeforeMethod
    public void setUp(){
        originalOut = System.out;
        outputContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputContent));
    }

    @AfterMethod
    public void tearDown(){
        System.setOut(originalOut);
    }

    @Test
    public void testProcessCD(){
        CD cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        MediaManager mediaManager = new MediaManager();
        mediaManager.processMedia(cd1);
        Assert.assertEquals(outputContent.toString().trim(), "Processing CD");
    }

    @Test
    public void testProcessVinyl(){
        int currentYear = Year.now().getValue();
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", currentYear, RPM.RPM_33);

        MediaManager mediaManager = new MediaManager();
        mediaManager.processMedia(vinyl);
        Assert.assertEquals(outputContent.toString().trim(), "Processing Vinyl");
    }

    @Test
    public void testProcessDigitalMedia(){
        DigitalMedia digital  = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", 1991);

        MediaManager mediaManager = new MediaManager();
        mediaManager.processMedia(digital);
        Assert.assertEquals(outputContent.toString().trim(), "Processing Digital Media");
    }

    @Test
    public void testProcessMediaWithNull() {
        MediaManager manager = new MediaManager();

        IllegalArgumentException exception =
                Assert.expectThrows(
                        IllegalArgumentException.class,
                        () -> manager.processMedia(null)
                );

        Assert.assertEquals(exception.getMessage(), "Invalid media");
    }

}
