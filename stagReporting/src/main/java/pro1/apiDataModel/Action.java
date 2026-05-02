package pro1.apiDataModel;

import com.google.gson.annotations.SerializedName;

public class Action
{
    @SerializedName("ucitIdno")
    public Long teacherId;
    @SerializedName("obsazeni")
    public Long studentsCount;
    @SerializedName("denZkr")
    public String weekday;
}
