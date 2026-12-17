
package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of Person instances.
 *
 * Task 1 (Issue #1): Collection and counting methods.
 * Task 2 (Issue #3): Comparator sorting methods.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    /**
     * Adds a person if the person is not null.
     *
     * @param person person to add
     */
    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    /**
     * Removes a person from the census.
     *
     * @param person person to remove
     * @return true if removed, otherwise false
     */
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    /**
     * Returns an unmodifiable view of the people list.
     *
     * @return unmodifiable list
     */
    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    /**
     * Counts all people.
     *
     * @return total number of people
     */
    public int countPeople() {
        return people.size();
    }

    /**
     * Counts all males.
     *
     * @return number of males
     */
    public int countMales() {
        int count = 0;

        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }

        return count;
    }

    /**
     * Counts all females.
     *
     * @return number of females
     */
    public int countFemales() {
        return countPeople() - countMales();
    }

    /**
     * Sorts people by age in ascending order.
     */
    public void sortOnAge() {
        people.sort(Comparator.comparingInt(Person::getAge));
    }

    /**
     * Sorts people by height in ascending order.
     * Uses a lambda expression.
     */
    public void sortOnHeight() {
        people.sort((p1, p2) ->
                Integer.compare(p1.getHeight(), p2.getHeight()));
    }

    /**
     * Sorts people by gender.
     * Female (false) comes before male (true).
     */
    public void sortOnGender() {
        people.sort((p1, p2) ->
                Boolean.compare(p1.isMale(), p2.isMale()));
    }

    /**
     * Returns formatted census information.
     *
     * @return census details
     */
    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();

        buffer.append("People in census\n----------------\n");

        for (Person person : people) {
            buffer.append(person).append("\n");
        }

        buffer.append("----------------\n");

        return buffer.toString();
    }
}
