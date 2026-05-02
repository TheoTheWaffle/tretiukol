package pro1.reports.report5;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ExamsList;
import pro1.reports.report5.reportDataModel.DepartmentExamsStats;

import java.util.ArrayList;
import java.util.TreeSet;

public class DepartmentExamsStatsReporting {
    public static DepartmentExamsStats GetReport(DataSource dataSource, String katedra) {
        var examsListJson = dataSource.getTerminyZkousek2(katedra);
        var examsList = new Gson().fromJson(examsListJson, ExamsList.class);
        long realizedExamsCount = 0;
        var rooms = new TreeSet<String>();

        if (examsList != null && examsList.items != null) {
            for (var exam : examsList.items) {
                if (exam.getStudentsCount() > 0) {
                    realizedExamsCount++;
                }
                if (exam.room != null && !exam.room.isBlank()) {
                    rooms.add(exam.room);
                }
            }
        }

        return new DepartmentExamsStats(realizedExamsCount, new ArrayList<>(rooms));
    }
}
