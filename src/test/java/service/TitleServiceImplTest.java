package service;

import erik.repository.TitleRepository;
import erik.repository.TitleRepositoryImpl;
import erik.service.TitleServiceImpl.TitleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;



 class TitleServiceImplTest {

    private TitleServiceImpl titleService;

    @BeforeEach
    void setUp(){
        TitleRepository titleRepository = new TitleRepositoryImpl();
        titleService = new TitleServiceImpl(titleRepository);
    }


    @ParameterizedTest
    @DisplayName("All should match with Software Engineer(lowercase or uppercase")
    @ValueSource(strings = {"JAVA ENGINEER,C# Engineer, Software Developer"})
     void shouldReturnSoftwareEngineer(String input){
        String result = titleService.normalise(input);
        assertEquals("Software Engineer",result);
    }

    @DisplayName("Space should not impact the result")
    @Test
     void normalise_with_extra_space(){
        String normal = titleService.normalise("Quantity surveyor");
        String extraSpace = titleService.normalise("Quantity      surveyor   ");
        assertEquals(normal,extraSpace);
    }

    @DisplayName("Null exception to be handled correctly")
    @Test
     void normalise_toThrow_IllegalArgumentException_For_Null(){
        assertThrows(IllegalArgumentException.class,() ->titleService.normalise(null));
    }
    @DisplayName("Blank input to be handled correctly")
    @Test
     void normalise_toThrow_IllegalArgumentException_For_Blank(){
        assertThrows(IllegalArgumentException.class,() ->titleService.normalise("     "));
    }

    @DisplayName("Non matching input will return no match")
    @ParameterizedTest
    @ValueSource(strings = {"Random Text,Pilot, Receptionist"})
     void normalise_toReturn_NoMatch(String input){
        String result = titleService.normalise(input);
        assertEquals("No match",result);
    }

    @DisplayName("Typos still return closest match")
    @ParameterizedTest
    @ValueSource(strings = {"Java Egnineer, Sotfware Engiiner, Sowftware Developer"})
     void normalise_toReturn_Software_Engineer(String input){
        String result = titleService.normalise(input);
        assertEquals("Software Engineer",result);
    }

}
