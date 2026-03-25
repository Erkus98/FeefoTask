package erik.service.TitleServiceImpl;

import erik.repository.TitleRepository;
import erik.service.TitleService;

import java.util.HashSet;
import java.util.Set;

public class TitleServiceImpl implements TitleService {

    private final TitleRepository titleRepository;

    private static final byte SYLLABLE_LENGTH = 3;

    public TitleServiceImpl(TitleRepository titleRepository) {
        this.titleRepository = titleRepository;
    }

    /*Compares syllables from input and title,
    looks for best similarity and prints it out
    using scoring system(The higher score is, the
    better match is*/
    @Override
    public String normalise(String input) {
        double score = 0;
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Input cannot be blank!");
        }
        Set<String> inputSyllables = divideWord(input);
        double maxScore = 0;
        String closestMatch = "No match";
        for (String title : titleRepository.getTitles()) {
            Set<String> titleSyllables = divideWord(title);
            Set<String> matches = new HashSet<>(inputSyllables);
            matches.retainAll(titleSyllables);

            Set<String> allSyllables = new HashSet<>(inputSyllables);
            allSyllables.addAll(titleSyllables);

            if (!allSyllables.isEmpty()) {
                score = (double) matches.size() / allSyllables.size();
            }
            if (maxScore < score) {
                maxScore = score;
                closestMatch = title;
            }

        }
        return closestMatch;

    }


    //Remove spaces and divide into syllables
    private Set<String> divideWord(String input) {
        Set<String> syllables = new HashSet<>();
        String modifiedInput = input
                .toLowerCase()
                .replaceAll("\\s+", "");
        for (int i = 0; i <= modifiedInput.length() - SYLLABLE_LENGTH; i++) {
            syllables.add(modifiedInput.substring(i, i + SYLLABLE_LENGTH));
        }
        return syllables;
    }
}
