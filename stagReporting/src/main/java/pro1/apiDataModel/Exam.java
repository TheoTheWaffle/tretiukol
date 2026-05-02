package pro1.apiDataModel;

import com.google.gson.annotations.SerializedName;

public class Exam {
    @SerializedName("obsazeni")
    public String studentsCount;
    @SerializedName("mistnost")
    public String room;

    public long getStudentsCount() {
        if (studentsCount == null || studentsCount.isBlank()) {
            return 0;
        }
        return Long.parseLong(studentsCount);
    }
}
