package software.ulpgc.katas.adapters;

import com.google.gson.annotations.SerializedName;

public record DriverDTO(
        @SerializedName("full_name") String fullName,
        @SerializedName("name_acronym") String nameAcronym,
        @SerializedName("team_name") String teamName
) {}
