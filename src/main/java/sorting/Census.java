
package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of {@link Person} instances.
 *
 * Task 1 (Issue #1): Collection and counting methods.
 * Task 2 (Issue #2): Sorting methods using Comparators.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    /**
     * Adds a person to the census if the person is not null.
     *
     * @param person the person to add
     */
    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    /**
     * Removes a person from the census.
     *
     * @param person the person to remove
     * @return true if the person was removed, otherwise false
     */
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    /**
     * Returns an unmodifiable view of the people list.
     *
     * @return unmodifiable list of people
     */
    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    /**
     * Counts the total number of people.
     *
     * @return total number of people
     */
    public int countPeople() {
        return people.size();
    }

    /**
     * Counts all male people.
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
     * Counts all female people.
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
     */
    public void sortOnHeight() {
        people.sort(Comparator.comparingDouble(Person::getHeight));
    }

    /**
     * Sorts people by gender using Boolean comparison.
     */
    public void sortOnGender() {
        people.sort((p1, p2) ->
                Boolean.compare(p1.isMale(), p2.isMale()));
    }

    /**
     * Returns a formatted representation of the census.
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
