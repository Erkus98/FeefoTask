package erik.repository;


import java.util.List;


public class TitleRepositoryImpl implements TitleRepository {

    private final List<String> titles = List.of(
            "Architect",
            "Software Engineer",
            "Quantity surveyor",
            "Accountant"
    );


    @Override
    public List<String> getTitles() {
        return titles;
    }
}
