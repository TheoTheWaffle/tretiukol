package pro1.reports.report4;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ThesisList;
import pro1.reports.report4.reportDataModel.ThesisDuration;

import java.time.temporal.ChronoUnit;

public class ThesisDurationReporting {
    public static ThesisDuration[] GetReport(DataSource dataSource, String katedra, String[] years) {
        var report = new ThesisDuration[years.length];

        for (int i = 0; i < years.length; i++) {
            String year = years[i];
            var thesesJson = dataSource.getKvalifikacniPrace(year, katedra);
            var thesisList = new Gson().fromJson(thesesJson, ThesisList.class);
            long sum = 0;
            long count = 0;

            if (thesisList != null && thesisList.items != null) {
                for (var thesis : thesisList.items) {
                    if (thesis.assignmentDate == null || thesis.submissionDate == null) {
                        continue;
                    }
                    var assignmentDate = thesis.assignmentDate.toLocalDate();
                    var submissionDate = thesis.submissionDate.toLocalDate();
                    if (assignmentDate == null || submissionDate == null) {
                        continue;
                    }
                    sum += ChronoUnit.DAYS.between(assignmentDate, submissionDate);
                    count++;
                }
            }

            long average = count == 0 ? 0 : Math.round((double) sum / count);
            report[i] = new ThesisDuration(year, average);
        }

        return report;
    }
}
