package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: OliveThumbnailParser.kt */
/* loaded from: classes10.dex */
public final class t3e implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final String f10200a;
    public final fga b;
    public final Lazy c = LazyKt.lazy(q3e.INSTANCE);
    public final Lazy d = LazyKt.lazy(p3e.INSTANCE);

    public t3e(String str, r6e r6e) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f10200a = str;
        this.b = r6e;
    }

    public static Bitmap c(int i, int i2, Bitmap bitmap) {
        Integer num;
        Integer num2;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        if (bitmap != null) {
            num2 = Integer.valueOf(bitmap.getHeight());
        } else {
            num2 = null;
        }
        if (num == null || num2 == null) {
            return null;
        }
        if (i2 == 14) {
            float max = ((float) i) / ((float) Math.max(num.intValue(), num2.intValue()));
            return Bitmap.createScaledBitmap(bitmap, MathKt.roundToInt(((float) num.intValue()) * max), MathKt.roundToInt(((float) num2.intValue()) * max), true);
        }
        float min = ((float) i) / ((float) Math.min(num.intValue(), num2.intValue()));
        int roundToInt = MathKt.roundToInt(((float) num.intValue()) * min);
        int roundToInt2 = MathKt.roundToInt(((float) num2.intValue()) * min);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, roundToInt, roundToInt2, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        if (roundToInt == roundToInt2) {
            return createScaledBitmap;
        }
        int min2 = Math.min(roundToInt, roundToInt2);
        return Bitmap.createBitmap(createScaledBitmap, (roundToInt - min2) / 2, (roundToInt2 - min2) / 2, min2, min2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ad A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap a(com.oplus.aiunit.vision.qlc r24, long r25, int r27) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t3e.a(com.oplus.aiunit.vision.qlc, long, int):android.graphics.Bitmap");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ((uin) this.c.getValue()).close();
        g5a g5a = (g5a) this.d.getValue();
        if (g5a != null) {
            g5a.close();
        }
    }
}
