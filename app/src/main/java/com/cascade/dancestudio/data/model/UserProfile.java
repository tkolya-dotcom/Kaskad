package com.cascade.dancestudio.data.model;

import android.os.Parcelable;
import androidx.annotation.NonNull;

/**
 * Модель профиля пользователя для игр
 */
public class UserProfile implements Parcelable {
    private String id;
    private String name;
    private String avatarUrl;
    private int level;
    private int totalScore;

    public UserProfile() {
    }

    public UserProfile(String id, String name, String avatarUrl, int level, int totalScore) {
        this.id = id;
        this.name = name;
        this.avatarUrl = avatarUrl;
        this.level = level;
        this.totalScore = totalScore;
    }

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    @NonNull
    public String getName() { return name; }
    public void setName(@NonNull String name) { this.name = name; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }

    // Required Parcelable methods
    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(name);
        dest.writeString(avatarUrl);
        dest.writeInt(level);
        dest.writeInt(totalScore);
    }

    public static final Parcelable.Creator<UserProfile> CREATOR = new Parcelable.Creator<UserProfile>() {
        public UserProfile createFromParcel(android.os.Parcel in) {
            return new UserProfile(in);
        }

        public UserProfile[] newArray(int size) {
            return new UserProfile[size];
        }
    };

    private UserProfile(android.os.Parcel in) {
        id = in.readString();
        name = in.readString();
        avatarUrl = in.readString();
        level = in.readInt();
        totalScore = in.readInt();
    }
}
