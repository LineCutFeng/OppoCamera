package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.fl5;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class hq7 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ il5 $diskLruCacheUri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hq7(il5 il5) {
        super(0);
        this.$diskLruCacheUri = il5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        Bitmap bitmap;
        Throwable th;
        fl5.d s;
        InputStream inputStream;
        il5 il5 = this.$diskLruCacheUri;
        Intrinsics.checkNotNullParameter(il5, "uri");
        Bitmap bitmap2 = null;
        if (il5.b()) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            fl5 a2 = hl5.a(il5);
            s = a2 != null ? a2.s(il5.g) : null;
            if (s != null) {
                try {
                    inputStream = s.f4188a[0];
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } else {
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = bitmap2;
        }
        try {
            try {
                Bitmap.Config config = w85.f11599a;
                try {
                    bitmap = BitmapFactory.decodeStream(inputStream);
                } catch (Exception e) {
                    kg8.o("DecodeUtils", "decode uri=" + inputStream + " fail=", e);
                    bitmap = null;
                }
                try {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    try {
                        CloseableKt.closeFinally(s, null);
                        Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th4) {
                        th = th4;
                        Result.Companion companion2 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th));
                        return bitmap;
                    }
                    return bitmap;
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Throwable th7) {
            th = th7;
            bitmap2 = null;
            throw th;
        }
    }
}
