package geoPolitical;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GeoPoliticalZoneTest {


    @Test
public void testThatTheAppCanCollectState(){

        GeoPolitcalZone geoPolitical= new GeoPolitcalZone();
        Zones zone= geoPolitical.getZone("benue");

        assertEquals(Zones.NORTH_CENTRAL, zone);




}


}
