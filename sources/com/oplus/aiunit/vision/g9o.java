package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.io.InputStream;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class g9o extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ o9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g9o(o9o o9o) {
        super(0);
        this.this$0 = o9o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        swb swb = this.this$0.b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            InputStream j = q64.j(swb.c(), String.valueOf(swb.d()));
            if (j != null) {
                Intrinsics.checkNotNull(j);
                t9o a2 = new aao().a(j, options, false);
                CloseableKt.closeFinally(j, null);
                if (a2 != null) {
                    byte[] bArr = a2.g;
                    if (bArr == null) {
                        kg8.s("YuvBitmapRequester", 3, null, j9o.INSTANCE, 4);
                        return null;
                    }
                    Bitmap f = w42.f(a2.f(), a2.e(), Bitmap.Config.RGBA_1010102);
                    if (f == null) {
                        f = Bitmap.createBitmap(a2.f(), a2.e(), Bitmap.Config.RGBA_1010102);
                        Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
                    }
                    a42.e(f, bArr);
                    Bitmap f2 = w42.f(a2.f(), a2.e(), Bitmap.Config.ARGB_8888);
                    if (f2 == null) {
                        f2 = Bitmap.createBitmap(a2.f(), a2.e(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(f2, "createBitmap(...)");
                    }
                    new Canvas(f2).drawBitmap(f, 0.0f, 0.0f, new Paint(4));
                    w42.g(f);
                    kg8.c("YuvBitmapRequester", 3, new i9o(currentTimeMillis));
                    return f2;
                }
            }
            kg8.s("YuvBitmapRequester", 3, null, k9o.INSTANCE, 4);
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            kg8.m("YuvBitmapRequester", 5, c, l9o.INSTANCE);
            return null;
        }
    }
}
