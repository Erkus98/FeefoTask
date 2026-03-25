package erik;

import erik.repository.TitleRepositoryImpl;
import erik.service.TitleService;
import erik.service.TitleServiceImpl.TitleServiceImpl;

//Not using Spring boot, since I was not sure if it was allowed to be used.
public class Main {
    public static void main(String[] args) {

        String jt = "";


        TitleRepositoryImpl titleRepositoryImpl = new TitleRepositoryImpl();
        TitleService titleService = new TitleServiceImpl(titleRepositoryImpl);
        String test = titleService.normalise(jt);
        System.out.println(test);
    }
}