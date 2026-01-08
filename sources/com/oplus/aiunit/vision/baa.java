package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import java.util.List;

/* compiled from: IFaceScanAbility.kt */
/* loaded from: classes9.dex */
public interface baa extends AutoCloseable {
    @WorkerThread
    hta[] H5(qlc qlc, Bitmap bitmap, int i);

    @WorkerThread
    int[] I7(int i);

    @WorkerThread
    int[] k6(List<? extends y15> list);

    @WorkerThread
    hta[] v8(String str);

    @WorkerThread
    boolean x5(boolean z, y1d y1d, qpi qpi);
}
