package pro1.reports.report2;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ActionsList;
import pro1.reports.report2.reportDataModel.DepartmentStats;

import java.util.HashSet;

public class DepartmentStatsReporting {
    public static DepartmentStats GetReport(DataSource dataSource, String rok, String katedra) {
        var actionsListJson = dataSource.getRozvrhByKatedra(rok, katedra);
        var actionsList = new Gson().fromJson(actionsListJson, ActionsList.class);
        return new DepartmentStats(
                maxActionStudentsCount(actionsList),
                emptyActionsCount(actionsList),
                maxTeacherScore(actionsList)
        );
    }

    private static long maxActionStudentsCount(ActionsList actionsList) {
        if (actionsList == null || actionsList.items == null) {
            return 0;
        }
        return actionsList.items.stream()
                .filter(action -> action.studentsCount != null)
                .mapToLong(action -> action.studentsCount)
                .max()
                .orElse(0);
    }

    private static long emptyActionsCount(ActionsList actionsList) {
        if (actionsList == null || actionsList.items == null) {
            return 0;
        }
        return actionsList.items.stream()
                .filter(action -> action.studentsCount != null && action.studentsCount == 0)
                .count();
    }

    private static long maxTeacherScore(ActionsList actionsList) {
        if (actionsList == null || actionsList.items == null) {
            return 0;
        }
        var teacherIds = new HashSet<Long>();
        for (var action : actionsList.items) {
            if (action.teacherId != null) {
                teacherIds.add(action.teacherId);
            }
        }
        return teacherIds.stream()
                .mapToLong(teacherId -> teacherScore(teacherId, actionsList))
                .max()
                .orElse(0);
    }

    private static long teacherScore(long teacherId, ActionsList actionsList) {
        return actionsList.items.stream()
                .filter(action -> action.teacherId != null && action.teacherId == teacherId)
                .filter(action -> action.studentsCount != null)
                .mapToLong(action -> action.studentsCount)
                .sum();
    }
}
