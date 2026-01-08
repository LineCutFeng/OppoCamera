package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: IEmbeddingAbility.kt */
/* loaded from: classes9.dex */
public interface p9a extends AutoCloseable, aga {
    boolean A();

    boolean O2(String str);

    ArrayList O4(LinkedHashMap linkedHashMap);

    @Override // java.lang.AutoCloseable
    void close();

    @Override // com.oplus.aiunit.vision.aga
    boolean f();

    void g(boolean z);

    int g2();

    String getTag();

    String getType();

    @Override // com.oplus.aiunit.vision.aga
    Float h();

    boolean init();

    boolean isDownloading();

    void l();

    String o();

    @Override // com.oplus.aiunit.vision.aga
    void release();

    ArrayList t(List list);

    boolean u1(long j, String str);

    boolean v(String str);

    boolean w();

    boolean z();
}
