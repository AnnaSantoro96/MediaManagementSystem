package ManagementSystem;

import org.example.MediaManagement.Enum.Type;
import org.example.MediaManagement.Model.Media;
import org.example.MediaManagement.Model.Vinyl;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Year;

public class VinylTest {
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithNullId(){
        Vinyl vinyl = new Vinyl(null, "Metallica", "Black Album", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithEmptyId(){
        Vinyl vinyl = new Vinyl("", "Metallica", "Black Album", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithBlankId(){
        Vinyl vinyl = new Vinyl("   ", "Metallica", "Black Album", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithNullArtist(){
        Vinyl vinyl = new Vinyl("VINYL1", null, "Black Album", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithEmptyArtist(){
        Vinyl vinyl = new Vinyl("VINYL1", "", "Black Album", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithBlankArtist(){
        Vinyl vinyl = new Vinyl("VINYL1", "   ", "Black Album", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithNullTitle(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", null, "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithEmptyTitle(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithBlankTitle(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "   ", "Thrash Metal", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithNullGenre(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", null, 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithEmptyGenre(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithBlankGenre(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "    ", 1991, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithNullRpmType(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 1991, null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithEmptyRpmType(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 1991, "");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithBlankRpmType(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 1991, "   ");
    }

    @Test
    public void testVinylWithValidRpmType(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 1991, "33");
        Assert.assertEquals(vinyl.getRpmType(), "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithInvalidMinYear(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 1700, "33");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testVinylWithInvalidMaxYear(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 3000, "33");
    }

    @Test
    public void testVinylWithValidMinYear(){
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", 1900, "33");
        Assert.assertEquals(vinyl.getYear(), 1900);
    }

    @Test
    public void testVinylWithCurrentYear(){
        int currentYear = Year.now().getValue();
        Vinyl vinyl = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", currentYear, "33");
        Assert.assertEquals(vinyl.getYear(), currentYear);
    }

    @Test
    public void testVinylType(){
        int currentYear = Year.now().getValue();
        Media media = new Vinyl("VINYL1", "Metallica", "Black Album", "Thrash Metal", currentYear, "33");
        Assert.assertEquals(media.getType(), Type.VINYL);
    }
}
