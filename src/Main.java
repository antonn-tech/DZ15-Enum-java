void main() {
    System.out.println("Виконав: Антон");
    System.out.println("-----------------------------------");

    DayAdvisor advisor = new DayAdvisor();

    // Тестуємо робочий день
    advisor.advise(Day.MONDAY);

    // Тестуємо п'ятницю
    advisor.advise(Day.FRIDAY);

    // Тестуємо вихідний
    advisor.advise(Day.SUNDAY);
}