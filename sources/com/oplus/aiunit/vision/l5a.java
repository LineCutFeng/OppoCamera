package com.oplus.aiunit.vision;

import java.util.List;

/* compiled from: ICaptionAbility.kt */
/* loaded from: classes9.dex */
public interface l5a extends AutoCloseable, m5a {
    n5a G1();

    void T5(String str);

    @Override // java.lang.AutoCloseable
    void close();

    void g(boolean z);

    List<Long> h0(List<d13> list);

    boolean init();

    boolean isDownloading();

    void r5(n5a n5a);

    String r6();

    void release();

    String y5();
}
