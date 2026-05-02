package pro1.reports.report3;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ActionsList;
import pro1.reports.report3.reportDataModel.WeekdayStats;

public class DepartmentWeekdaysReporting {
    public static WeekdayStats[] GetReport(DataSource dataSource, String rok, String katedra, String[] days) {
        var actionsListJson = dataSource.getRozvrhByKatedra(rok, katedra);
        var actionsList = new Gson().fromJson(actionsListJson, ActionsList.class);
        var report = new WeekdayStats[days.length];

        for (int i = 0; i < days.length; i++) {
            String day = days[i];
            long count = 0;
            if (actionsList != null && actionsList.items != null) {
                count = actionsList.items.stream()
                        .filter(action -> day.equals(action.weekday))
                        .count();
            }
            report[i] = new WeekdayStats(day, count);
        }

        return report;
    }
}
