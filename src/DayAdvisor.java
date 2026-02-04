public class DayAdvisor implements Advisor {

    @Override
    public void advise(Day day) {
        switch (day) {
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
                System.out.println("Порада для " + day + ": Складіть план на день і зосередьтеся на пріоритетних завданнях для максимальної продуктивності!");
                break;
            case FRIDAY:
                System.out.println("Happy Friday! Завершуйте справи та готуйтеся до відпочинку.");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("Вихідні! Рекомендуємо відвідати парк, театр або просто провести час на природі.");
                break;
            default:
                System.out.println("Невідомий день.");
        }
    }
}