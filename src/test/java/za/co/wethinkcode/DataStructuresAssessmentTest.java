package za.co.wethinkcode;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class DataStructuresAssessmentTest {

    // =====================================================
    // Question 1 Tests - pairCoordinates()
    // =====================================================

    @Test
    void testPairCoordinatesBasic() {

        List<String> expected = List.of(
                "(12,45)",
                "(15,48)",
                "(18,51)"
        );

        List<String> actual =
                DataStructuresAssessment.pairCoordinates(
                        List.of(12, 15, 18),
                        List.of(45, 48, 51)
                );

        assertEquals(expected, actual);
    }

    @Test
    void testPairCoordinatesSinglePair() {

        List<String> expected = List.of("(1,9)");

        List<String> actual =
                DataStructuresAssessment.pairCoordinates(
                        List.of(1),
                        List.of(9)
                );

        assertEquals(expected, actual);
    }

    @Test
    void testPairCoordinatesNegativeValues() {

        List<String> expected = List.of(
                "(0,0)",
                "(-1,-5)",
                "(99,100)"
        );

        List<String> actual =
                DataStructuresAssessment.pairCoordinates(
                        List.of(0, -1, 99),
                        List.of(0, -5, 100)
                );

        assertEquals(expected, actual);
    }

    @Test
    void testPairCoordinatesEmptyLists() {

        List<String> actual =
                DataStructuresAssessment.pairCoordinates(
                        new ArrayList<>(),
                        new ArrayList<>()
                );

        assertEquals(new ArrayList<>(), actual);
    }

    @Test
    void testPairCoordinatesLargeNumbers() {

        List<String> expected = List.of(
                "(1000,9000)",
                "(2000,8000)"
        );

        List<String> actual =
                DataStructuresAssessment.pairCoordinates(
                        List.of(1000, 2000),
                        List.of(9000, 8000)
                );

        assertEquals(expected, actual);
    }

    // =====================================================
    // Question 2 Tests - countOccurrences()
    // =====================================================

    @Test
    void testCountOccurrencesBasic() {

        Map<String, Integer> expected = new HashMap<>();

        expected.put("Bafana", 3);
        expected.put("Soccer", 2);
        expected.put("Goals", 1);

        Map<String, Integer> actual =
                DataStructuresAssessment.countOccurrences(
                        List.of(
                                "Bafana",
                                "Soccer",
                                "Bafana",
                                "Goals",
                                "Soccer",
                                "Bafana"
                        )
                );

        assertEquals(expected, actual);
    }

    @Test
    void testCountOccurrencesSingleValue() {

        Map<String, Integer> expected = new HashMap<>();
        expected.put("x", 4);

        Map<String, Integer> actual =
                DataStructuresAssessment.countOccurrences(
                        List.of("x", "x", "x", "x")
                );

        assertEquals(expected, actual);
    }

    @Test
    void testCountOccurrencesUniqueValues() {

        Map<String, Integer> expected = new HashMap<>();

        expected.put("a", 1);
        expected.put("b", 1);
        expected.put("c", 1);

        Map<String, Integer> actual =
                DataStructuresAssessment.countOccurrences(
                        List.of("a", "b", "c")
                );

        assertEquals(expected, actual);
    }

    @Test
    void testCountOccurrencesEmptyList() {

        Map<String, Integer> actual =
                DataStructuresAssessment.countOccurrences(
                        new ArrayList<>()
                );

        assertEquals(new HashMap<>(), actual);
    }

    @Test
    void testCountOccurrencesMixedWords() {

        Map<String, Integer> expected = new HashMap<>();

        expected.put("cat", 3);
        expected.put("dog", 2);
        expected.put("bird", 1);

        Map<String, Integer> actual =
                DataStructuresAssessment.countOccurrences(
                        List.of(
                                "cat",
                                "dog",
                                "cat",
                                "cat",
                                "bird",
                                "dog"
                        )
                );

        assertEquals(expected, actual);
    }

    // =====================================================
    // Question 3 Tests - findCommonSkills()
    // =====================================================

    @Test
    void testFindCommonSkillsBasic() {

        Map<String, List<String>> applicants = new HashMap<>();

        applicants.put(
                "Lerato",
                List.of("Python", "SQL", "Git", "Docker")
        );

        applicants.put(
                "Thabo",
                List.of("Python", "SQL", "Java", "Git")
        );

        applicants.put(
                "Nandi",
                List.of("Python", "SQL", "Git", "React")
        );

        Set<String> expected =
                new HashSet<>(List.of("Python", "SQL", "Git"));

        Set<String> actual =
                DataStructuresAssessment.findCommonSkills(applicants);

        assertEquals(expected, actual);
    }

    @Test
    void testFindCommonSkillsNoMatches() {

        Map<String, List<String>> applicants = new HashMap<>();

        applicants.put("Alice", List.of("Python"));
        applicants.put("Bob", List.of("Rust"));

        Set<String> actual =
                DataStructuresAssessment.findCommonSkills(applicants);

        assertEquals(new HashSet<>(), actual);
    }

    @Test
    void testFindCommonSkillsSingleApplicant() {

        Map<String, List<String>> applicants = new HashMap<>();

        applicants.put(
                "Solo",
                List.of("Python", "SQL", "Docker")
        );

        Set<String> expected =
                new HashSet<>(List.of("Python", "SQL", "Docker"));

        Set<String> actual =
                DataStructuresAssessment.findCommonSkills(applicants);

        assertEquals(expected, actual);
    }

    @Test
    void testFindCommonSkillsOneSharedSkill() {

        Map<String, List<String>> applicants = new HashMap<>();

        applicants.put(
                "A",
                List.of("Python", "SQL", "Go")package za.co.wethinkcode;

public class a {
}

        );

        applicants.put(
                "B",
                List.of("Python", "Java")
        );

        applicants.put(
                "C",
                List.of("Python", "C++")
        );

        Set<String> expected =
                new HashSet<>(List.of("Python"));

        Set<String> actual =
                DataStructuresAssessment.findCommonSkills(applicants);

        assertEquals(expected, actual);
    }

    @Test
    void testFindCommonSkillsEmptyMap() {

        Set<String> actual =
                DataStructuresAssessment.findCommonSkills(
                        new HashMap<>()
                );

        assertEquals(new HashSet<>(), actual);
    }

    // =====================================================
    // Question 4 Tests - flattenSchedule()
    // =====================================================

    @Test
    void testFlattenScheduleBasic() {

        List<List<String>> schedule = List.of(
                List.of("Maths", "English"),
                List.of("Science", "History"),
                List.of("Art", "PE", "Coding")
        );

        List<String> expected = List.of(
                "Maths",
                "English",
                "Science",
                "History",
                "Art",
                "PE",
                "Coding"
        );

        List<String> actual =
                DataStructuresAssessment.flattenSchedule(schedule);

        assertEquals(expected, actual);
    }

    @Test
    void testFlattenScheduleSingleList() {

        List<List<String>> schedule = List.of(
                List.of("Maths", "Science")
        );

        List<String> expected = List.of(
                "Maths",
                "Science"
        );

        List<String> actual =
                DataStructuresAssessment.flattenSchedule(schedule);

        assertEquals(expected, actual);
    }

    @Test
    void testFlattenScheduleEmpty() {

        List<String> actual =
                DataStructuresAssessment.flattenSchedule(
                        new ArrayList<>()
                );

        assertEquals(new ArrayList<>(), actual);
    }

    @Test
    void testFlattenScheduleMultipleSmallLists() {

        List<List<String>> schedule = List.of(
                List.of("Maths"),
                List.of("Science"),
                List.of("Art")
        );

        List<String> expected = List.of(
                "Maths",
                "Science",
                "Art"
        );

        List<String> actual =
                DataStructuresAssessment.flattenSchedule(schedule);

        assertEquals(expected, actual);
    }

    // =====================================================
    // Question 5 Tests - slidingWindowSum()
    // =====================================================

    @Test
    void testSlidingWindowBasic() {

        List<Integer> expected = List.of(
                12,
                18,
                24
        );

        List<Integer> actual =
                DataStructuresAssessment.slidingWindowSum(
                        List.of(2, 4, 6, 8, 10),
                        3
                );

        assertEquals(expected, actual);
    }

    @Test
    void testSlidingWindowSizeOne() {

        List<Integer> expected = List.of(
                3,
                7,
                2,
                5
        );

        List<Integer> actual =
                DataStructuresAssessment.slidingWindowSum(
                        List.of(3, 7, 2, 5),
                        1
                );

        assertEquals(expected, actual);
    }

    @Test
    void testSlidingWindowEntireArray() {

        List<Integer> expected = List.of(10);

        List<Integer> actual =
                DataStructuresAssessment.slidingWindowSum(
                        List.of(1, 2, 3, 4),
                        4
                );

        assertEquals(expected, actual);
    }

    @Test
    void testSlidingWindowTwoSize() {

        List<Integer> expected = List.of(
                30,
                50,
                70,
                90
        );

        List<Integer> actual =
                DataStructuresAssessment.slidingWindowSum(
                        List.of(10, 20, 30, 40, 50),
                        2
                );

        assertEquals(expected, actual);
    }

    @Test
    void testSlidingWindowRepeatedNumbers() {

        List<Integer> expected = List.of(
                15,
                15,
                15
        );

        List<Integer> actual =
                DataStructuresAssessment.slidingWindowSum(
                        List.of(5, 5, 5, 5, 5),
                        3
                );

        assertEquals(expected, actual);
    }

    // =====================================================
    // Question 6 Tests - groupByProvince()
    // =====================================================

    @Test
    void testGroupByProvinceBasic() {

        List<Map<String, String>> cities = new ArrayList<>();

        cities.add(
                Map.of(
                        "city", "Durban",
                        "province", "KwaZulu-Natal"
                )
        );

        cities.add(
                Map.of(
                        "city", "Pietermaritzburg",
                        "province", "KwaZulu-Natal"
                )
        );

        cities.add(
                Map.of(
                        "city", "Bloemfontein",
                        "province", "Free State"
                )
        );

        Map<String, List<String>> expected = new HashMap<>();

        expected.put(
                "KwaZulu-Natal",
                List.of("Durban", "Pietermaritzburg")
        );

        expected.put(
                "Free State",
                List.of("Bloemfontein")
        );

        Map<String, List<String>> actual =
                DataStructuresAssessment.groupByProvince(cities);

        assertEquals(expected, actual);
    }

    @Test
    void testGroupByProvinceSingleProvince() {

        List<Map<String, String>> cities = new ArrayList<>();

        cities.add(
                Map.of(
                        "city", "Pretoria",
                        "province", "Gauteng"
                )
        );

        cities.add(
                Map.of(
                        "city", "Johannesburg",
                        "province", "Gauteng"
                )
        );

        Map<String, List<String>> expected = new HashMap<>();

        expected.put(
                "Gauteng",
                List.of("Pretoria", "Johannesburg")
        );package za.co.wethinkcode;

public class a {
}


        Map<String, List<String>> actual =
                DataStructuresAssessment.groupByProvince(cities);

        assertEquals(expected, actual);
    }

    @Test
    void testGroupByProvinceDifferentProvinces() {

        List<Map<String, String>> cities = new ArrayList<>();

        cities.add(
                Map.of(
                        "city", "Cape Town",
                        "province", "Western Cape"
                )
        );

        cities.add(
                Map.of(
                        "city", "Polokwane",
                        "province", "Limpopo"
                )
        );

        Map<String, List<String>> expected = new HashMap<>();

        expected.put(
                "Western Cape",
                List.of("Cape Town")
        );

        expected.put(
                "Limpopo",
                List.of("Polokwane")
        );

        Map<String, List<String>> actual =
                DataStructuresAssessment.groupByProvince(cities);

        assertEquals(expected, actual);
    }

    @Test
    void testGroupByProvinceEmptyList() {

        Map<String, List<String>> actual =
                DataStructuresAssessment.groupByProvince(
                        new ArrayList<>()
                );

        assertEquals(new HashMap<>(), actual);
    }
}