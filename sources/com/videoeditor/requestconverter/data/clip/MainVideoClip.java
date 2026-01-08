package com.videoeditor.requestconverter.data.clip;

import com.google.gson.annotations.SerializedName;
import com.videoeditor.requestconverter.data.Transition;

/* loaded from: classes4.dex */
public class MainVideoClip extends VideoClip {
    public static final String JSON_TYPE_NAME = "com.videoeditor.requestconverter.data.clip.MainVideoClip";
    @SerializedName("class_type")
    private String mClassTypeForSave = JSON_TYPE_NAME;
    protected double mSpeed = 1.0d;
    private Transition mTransition;

    public double getSpeed() {
        return this.mSpeed;
    }

    public Transition getTransition() {
        return this.mTransition;
    }

    public void setSpeed(double d) {
        this.mSpeed = d;
    }

    public void setTransition(Transition transition) {
        this.mTransition = transition;
    }
}
