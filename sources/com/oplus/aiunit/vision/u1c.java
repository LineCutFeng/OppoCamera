package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.graphics.lowlatency.LowLatencyCanvasView;
import androidx.graphics.lowlatency.LowLatencyCanvasView$update$2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class u1c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10615a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u1c(int i, Object obj, Object obj2) {
        this.f10615a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10615a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                LowLatencyCanvasView$update$2.onBufferReady$lambda$0((Bitmap) obj2, (LowLatencyCanvasView) obj);
                return;
            default:
                w9d w9d = (w9d) obj2;
                HashMap hashMap = (HashMap) obj;
                Intrinsics.checkNotNullParameter(w9d, "this$0");
                Intrinsics.checkNotNullParameter(hashMap, "$resultMap");
                gxc.m(w9d, "result_success", hashMap, null, false, 12);
                return;
        }
    }
}
