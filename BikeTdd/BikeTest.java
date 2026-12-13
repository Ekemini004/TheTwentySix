import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class BikeTest {


        @Test
        public void testThat_WhenBike_OnSwitch_IsPressed_Bike_is_TurnedOn(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            Assertions.assertEquals(true, myBike.isOn);

        }

        @Test
        public void testThatWhen_Bike_isTurnedOn_IndicatorLight_isGreen(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            Assertions.assertEquals("green", myBike.getIndicatorLight());

        }

        @Test
        public void testThatWhen_Bike_isTurnedOn_ASound_Is_Heard(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            Assertions.assertTrue(myBike.getSound());

        }

        @Test
        public void testThatWhen_Bike_isTurnedOn_Bike_Vibrates(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            Assertions.assertTrue(myBike.getVibration());

        }

        @Test
        public void testThat_When_OnSwitch_Is_Turned_Off_Bike_isTurnedOff(){

            Bike myBike = new Bike();
            myBike.powerSwitch("off");
            Assertions.assertEquals(false, myBike.isOn);

        }

        @Test
        public void testThat_When_Throttle_isPressed_InGearOne_SpeedIncreases_ByOne(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            myBike.throttle("move");
            Assertions.assertEquals(1, myBike.speed);
            Assertions.assertEquals(1, myBike.gear);

        }

        @Test
        public void testThat_When_Throttle_isPressedFiveTimes_SpeedIs_5(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            for(int index = 0; index < 5; index++){
                myBike.throttle("move");

            };

            Assertions.assertEquals(5, myBike.speed);

        }

        @Test
        public void testThat_When_SpeedIs_20_Bike_isStillInGearOne(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            for(int index = 0; index < 20; index++){
                myBike.throttle("move");

            };

            Assertions.assertEquals(20, myBike.speed);
            Assertions.assertEquals(1, myBike.gear);

        }

        @Test
        public void testThat_When_SpeedPasses_20_Bike_MovesTo_GearTwo(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            for(int index = 0; index < 22; index++){
                myBike.throttle("move");

            };

            Assertions.assertEquals(2, myBike.gear);

        }

        @Test
        public void testThat_When_Throttle_isPressed_InGearTwo_SpeedIncreases_ByTwo(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            for(int index = 0; index < 22; index++){
                myBike.throttle("move");

            };

            Assertions.assertEquals(25, myBike.throttle("move"));

        }

        @Test
        public void testThat_When_Bike_isOff_Throttle_DoesNothing(){

            Bike myBike = new Bike();
            myBike.throttle("move");
            Assertions.assertEquals(0, myBike.speed);

        }

        @Test
        public void testThat_When_Move_isNotValid_Throttle_DoesNothing(){

            Bike myBike = new Bike();
            myBike.powerSwitch("on");
            myBike.throttle("kick");
            Assertions.assertEquals(0, myBike.speed);

        }

}
