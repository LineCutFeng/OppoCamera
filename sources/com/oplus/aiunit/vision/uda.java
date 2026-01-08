package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;

/* compiled from: IMultiModalAbility.kt */
/* loaded from: classes9.dex */
public interface uda extends AutoCloseable, vda {
    boolean A();

    boolean B0(long j, Bitmap bitmap, boolean z);

    @Override // java.lang.AutoCloseable
    void close();

    @Override // com.oplus.aiunit.vision.vda
    boolean f();

    void g(boolean z);

    boolean isDownloading();

    void l();

    void l0(String str);

    String o();

    @Override // com.oplus.aiunit.vision.vda
    void release();

    ArrayList t(List list);

    boolean t7();

    boolean v(String str);

    boolean w();

    boolean z();
}
