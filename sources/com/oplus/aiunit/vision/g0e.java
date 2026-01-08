package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.apd;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class g0e implements uui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f4360a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ g0e(Bitmap bitmap, apd.a.C0095a aVar) {
        this.f4360a = bitmap;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.lui.a
    public final void a(long j, fme fme) {
        Bitmap bitmap = this.f4360a;
        Intrinsics.checkNotNullParameter(bitmap, "$inputBitmap");
        Function2 function2 = this.b;
        Intrinsics.checkNotNullParameter(function2, "$resultCallback");
        Intrinsics.checkNotNullParameter(fme, "outputData");
        Bitmap bitmap2 = fme.f4208a;
        if (bitmap2 != null) {
            bitmap = bitmap2;
        }
        function2.invoke(bitmap, Long.valueOf(j));
    }
}
