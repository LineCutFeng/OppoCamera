package com.oplus.aiunit.vision;

/* compiled from: IBasicToneSource.kt */
/* loaded from: classes.dex */
public interface m4a {

    /* compiled from: IBasicToneSource.kt */
    /* loaded from: classes.dex */
    public interface a {
        float[] getDitherTable();

        float getDvig();

        float getStr();

        boolean isTuneLutEnable();

        boolean isVigEnable();
    }

    a getBaseToneInfo();

    int getDitherTableHeight();

    int getDitherTableWidth();

    byte[] getLmtLutTable();

    float[] getVigTable();

    int getVigTableHeight();

    int getVigTableWidth();
}
