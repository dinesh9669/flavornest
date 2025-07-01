package com.example.flavornest.models;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

public class Recipe implements Parcelable {
    private String name;
    private String description;
    private String time;
    private Uri imageUri;

    public Recipe(String name, String description, String time, Uri imageUri) {
        this.name = name;
        this.description = description;
        this.time = time;
        this.imageUri = imageUri;
    }

    protected Recipe(Parcel in) {
        name = in.readString();
        description = in.readString();
        time = in.readString();
        imageUri = in.readParcelable(Uri.class.getClassLoader());
    }

    public static final Creator<Recipe> CREATOR = new Creator<Recipe>() {
        @Override
        public Recipe createFromParcel(Parcel in) {
            return new Recipe(in);
        }

        @Override
        public Recipe[] newArray(int size) {
            return new Recipe[size];
        }
    };

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getTime() {
        return time;
    }

    public Uri getImageUri() {
        return imageUri;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(description);
        dest.writeString(time);
        dest.writeParcelable(imageUri, flags);
    }
}
