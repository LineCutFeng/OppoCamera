package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zqd implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f13101a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ zqd(Bitmap bitmap, Function2 function2) {
        this.f13101a = function2;
        this.b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        Bitmap bitmap = this.b;
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        if (i != 0) {
            z2c.a("[capture] error, code:", i, "OLiveViewController", null);
        }
        Function2 function2 = this.f13101a;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), bitmap);
        }
    }
}
