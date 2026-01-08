package com.meicam.sdk;

/* loaded from: classes6.dex */
public class NvsControlPointModePair {
    public static final int ControlPointMode_Bezier = 1;
    public static final int ControlPointMode_Linear = 0;
    public int backwardControlPointMode;
    public int forwardControlPointMode;

    public NvsControlPointModePair(int i, int i2) {
        this.backwardControlPointMode = i;
        this.forwardControlPointMode = i2;
    }
}
