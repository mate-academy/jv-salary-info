package core.basesyntax;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SalaryInfo {
    public String getSalaryInfo(String[] names, String[] data, String dateFrom, String dateTo) {

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        LocalDate from = LocalDate.parse(dateFrom, dateTimeFormatter);
        LocalDate to = LocalDate.parse(dateTo, dateTimeFormatter);

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("Report for period ")
                .append(dateFrom)
                .append(" - ")
                .append(dateTo);

        for (String name : names) {
            int salary = 0;
            for (String memory : data) {

                String[] parts = memory.split(" ");

                LocalDate date = LocalDate.parse(parts[0], dateTimeFormatter);
                String employee = parts[1];
                int hours = Integer.parseInt(parts[2]);
                int rate = Integer.parseInt(parts[3]);

                if (name.equals(employee)
                        && !date.isBefore(from)
                        && !date.isAfter(to)) {
                    salary += hours * rate;
                }
            }
            stringBuilder.append(System.lineSeparator())
                    .append(name)
                    .append(" - ")
                    .append(salary);
        }

        return stringBuilder.toString();
    }
}
