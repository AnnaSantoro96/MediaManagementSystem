package ManagementSystem;

import org.example.MediaManagement.Enum.Type;
import org.example.MediaManagement.Model.CD;
import org.example.MediaManagement.Model.Media;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Year;

public class CDTest {
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithNullId(){
      CD cd = new CD(null, "Metallica", "Black Album", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithEmptyId(){
        CD cd = new CD("", "Metallica", "Black Album", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithBlankId(){
        CD cd = new CD("   ", "Metallica", "Black Album", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithNullArtist(){
        CD cd = new CD("CD1", null, "Black Album", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithEmptyArtist(){
        CD cd = new CD("CD1", "", "Black Album", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithBlankArtist(){
        CD cd = new CD("CD1", "   ", "Black Album", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithNullTitle(){
        CD cd = new CD("CD1", "Metallica", null, "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithEmptyTitle(){
        CD cd = new CD("CD1", "Metallica", "", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithBlankTitle(){
        CD cd = new CD("CD1", "Metallica", "   ", "Thrash Metal", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithNullGenre(){
        CD cd = new CD("CD1", "Metallica", "Black Album", null, 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithEmptyGenre(){
        CD cd = new CD("CD1", "Metallica", "Black Album", "", 1991);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithBlankGenre(){
        CD cd = new CD("CD1", "Metallica", "Black Album", "    ", 1991);
    }


    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithInvalidMinYear(){
        CD cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1700);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCDWithInvalidMaxYear(){
        CD cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 3000);
    }

    @Test
    public void testCDWithValidMinYear(){
        CD cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1900);
        Assert.assertEquals(cd.getYear(), 1900);
    }

    @Test
    public void testCDWithCurrentYear(){
        int currentYear = Year.now().getValue();
        CD cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", currentYear);

        Assert.assertEquals(cd.getYear(), currentYear);
    }

    @Test
    public void testCDType(){
        int currentYear = Year.now().getValue();
        Media media = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", currentYear);

        Assert.assertEquals(media.getType(), Type.CD);
    }
}
