package za.co.wethinkcode;

import java.util.*;

public class DataStructuresAssessment {

    // ============================
    // TODO: Question 1
    // ============================

    /*
     * The Cape Town Cycle Tour organisers in the City Bowl have
     * two separate data streams coming from their GPS tracking system —
     * one list of x positions and one list of y positions.
     *
     * Merge both lists into coordinate pairs.
     *
     * Example:
     *
     * xVals = [12, 15, 18]
     * yVals = [45, 48, 51]
     *
     * Output:
     * [(12,45), (15,48), (18,51)]
     */

    public static List<String> pairCoordinates(List<Integer> xVals, List<Integer> yVals) {

        // TODO: Write your code here

        return new ArrayList<>();
    }

    // ============================
    // TODO: Question 2
    // ============================

    /*
     * A Johannesburg social media startup wants to count
     * how many times each hashtag appeared.
     *
     * Return a Map where:
     * - key = hashtag
     * - value = count
     *
     * Example:
     *
     * ["Bafana", "Soccer", "Bafana"]
     *
     * Output:
     * {
     *   Bafana=2,
     *   Soccer=1
     * }
     */

    public static Map<String, Integer> countOccurrences(List<String> items) {

        // TODO: Write your code here

        return new HashMap<>();
    }

    // ============================
    // TODO: Question 3
    // ============================

    /*
     * A recruitment agency wants to know which skills
     * every applicant has in common.
     *
     * Return a Set containing shared skills only.
     *
     * Example:
     *
     * {
     *   "Lerato" -> ["Python", "SQL", "Git"],
     *   "Thabo"  -> ["Python", "Git"]
     * }
     *
     * Output:
     * ["Python", "Git"]
     */

    public static Set<String> findCommonSkills(Map<String, List<String>> applicants) {

        // TODO: Write your code here

        return new HashSet<>();
    }

    // ============================
    // TODO: Question 4
    // ============================

    /*
     * A school timetable was exported as nested lists.
     *
     * Convert the nested schedule into one flat list.
     *
     * Example:
     *
     * [
     *   ["Maths", "English"],
     *   ["Science", "History"]
     * ]
     *
     * Output:
     *
     * ["Maths", "English", "Science", "History"]
     */

    public static List<String> flattenSchedule(List<List<String>> schedule) {

        // TODO: Write your code here

        return new ArrayList<>();
    }

    // ============================
    // TODO: Question 5
    // ============================

    /*
     * Eskom engineers use a sliding window
     * to calculate totals across consecutive hours.
     *
     * Example:
     *
     * numbers = [2, 4, 6, 8, 10]
     * windowSize = 3
     *
     * Output:
     * [12, 18, 24]
     */

    public static List<Integer> slidingWindowSum(List<Integer> numbers, int windowSize) {

        // TODO: Write your code here

        return new ArrayList<>();
    }

    // ============================
    // TODO: Question 6
    // ============================

    /*
     * StatsSA needs city records grouped by province.
     *
     * Example:
     *
     * [
     *   {"city":"Durban", "province":"KwaZulu-Natal"},
     *   {"city":"Bloemfontein", "province":"Free State"}
     * ]
     *
     * Output:
     *
     * {
     *   "KwaZulu-Natal" -> ["Durban"],
     *   "Free State" -> ["Bloemfontein"]
     * }
     */

    public static Map<String, List<String>> groupByProvince(List<Map<String, String>> cities) {

        // TODO: Write your code here

        return new HashMap<>();
    }
}