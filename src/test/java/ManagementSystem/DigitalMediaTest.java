package ManagementSystem;

import org.example.MediaManagement.Enum.Type;
import org.example.MediaManagement.Exception.MediaAlreadyExsistsException;
import org.example.MediaManagement.Model.DigitalMedia;
import org.example.MediaManagement.Model.Media;
import org.example.MediaManagement.Service.Store;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Year;

public class DigitalMediaTest {

    @Test
    public void testDigitalMediaValidInput(){
        DigitalMedia digital  = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Assert.assertEquals(digital.getArtist(), "Metallica");

    }

    @Test
    public void testDigitalMediaWithNullArtist(){
        DigitalMedia digital  = new DigitalMedia("DIG1", null, "Black Album", "Thrash Metal", 1991);
        Assert.assertNull(digital.getArtist());
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDigitalMediaWithNullTitle(){
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", null, "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDigitalMediaWithEmptyTitle(){
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", "", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDigitalMediaWithBlankTitle(){
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", "   ", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDigitalMediaWithInvalidMinYear(){
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", 1700);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDigitalMediaWithInvalidMaxYear(){
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", 3000);
    }

    @Test
    public void testDigitalMediaType(){
        int currentYear = Year.now().getValue();
        Media media = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", currentYear);

        Assert.assertEquals(media.getType(), Type.DIGITAL);
    }

    @Test
    public void testDigitalMediaWithValidMinYear(){
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", 1900);
        Assert.assertEquals(digital.getYear(), 1900);
    }

    @Test
    public void testDigitalMediaWithCurrentYear(){
        int currentYear = Year.now().getValue();
        DigitalMedia digital = new DigitalMedia("DIG1", "Metallica", "Black Album", "Thrash Metal", currentYear);

        Assert.assertEquals(digital.getYear(), currentYear);
    }


}
