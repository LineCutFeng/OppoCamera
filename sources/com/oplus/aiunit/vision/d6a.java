package com.oplus.aiunit.vision;

import java.util.List;

/* compiled from: IClip.java */
/* loaded from: classes11.dex */
public interface d6a {
    long E();

    void J(String str);

    int J0();

    long S(long j, boolean z);

    nnn V();

    boolean Y0();

    void a1(float f, float f2);

    long getDuration();

    String getFilePath();

    long getInPoint();

    long getOutPoint();

    double getSpeed();

    int getTrackIndex();

    void k(boolean z);

    boolean m();

    default String q() {
        return getTrackIndex() + "," + J0();
    }

    long s();

    List<lq1> u0();

    long x(long j, boolean z);

    long y0();
}
