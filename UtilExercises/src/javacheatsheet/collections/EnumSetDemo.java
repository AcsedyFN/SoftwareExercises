package javacheatsheet.collections;

import java.util.EnumSet;

enum Day { //maintains enum declaration order, no null allowed, is an ordered set of enums
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class EnumSetDemo {
    public static void main(String[] args) {
        EnumSet<Day> workdays = EnumSet.of(Day.MONDAY, Day.TUESDAY, Day.WEDNESDAY, Day.THURSDAY, Day.FRIDAY);
        EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);

        System.out.println("Workdays:");
        workdays.forEach(System.out::println);

        System.out.println("\nWeekend:");
        weekend.forEach(System.out::println);

        System.out.println("\nAdd all weekend to workdays:");
        workdays.addAll(weekend);
        workdays.forEach(System.out::println);

        System.out.println("\nEnumSet is empty? " + workdays.isEmpty());
        System.out.println("EnumSet size: " + workdays.size());
        
        //methods to create enum sets tailored to your needs:
        EnumSet<Day> set1 = EnumSet.noneOf(Day.class);      // Empty set
        EnumSet<Day> set2 = EnumSet.allOf(Day.class);       // All enum constants
        EnumSet<Day> set3 = EnumSet.of(Day.MONDAY, Day.FRIDAY);  // Specific values
        EnumSet<Day> set4 = EnumSet.range(Day.MONDAY, Day.FRIDAY);  // Range
    }
}

