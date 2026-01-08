package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RectFExt.kt */
@SourceDebugExtension({"SMAP\nRectFExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectFExt.kt\ncom/oplus/gallery/videoeditorpage/utlis/RectFExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
/* loaded from: classes11.dex */
public final class aji {

    /* renamed from: a  reason: collision with root package name */
    public static final RectF f1957a = new RectF(-1.0f, 1.0f, 1.0f, -1.0f);

    public static final boolean a(RectF rectF, RectF rectF2, float f) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(rectF2, "other");
        if (Math.abs(rectF.left - rectF2.left) >= f || Math.abs(rectF.top - rectF2.top) >= f || Math.abs(rectF.right - rectF2.right) >= f || Math.abs(rectF.bottom - rectF2.bottom) >= f) {
            return false;
        }
        return true;
    }

    public static final RectF b(float f, RectF rectF) {
        boolean z;
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        boolean z2 = true;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float width = rectF.width();
            float height = rectF.height();
            if (width <= 0.0f || height <= 0.0f) {
                z2 = false;
            }
            if (z2) {
                RectF rectF2 = new RectF();
                float f2 = rectF.left;
                float f3 = rectF.top;
                if (f > width / height) {
                    float f4 = width / f;
                    float f5 = ((height - f4) / ((float) 2)) + f3;
                    rectF2.set(f2, f5, width + f2, f4 + f5);
                } else {
                    float f6 = f * height;
                    float f7 = ((width - f6) / ((float) 2)) + f2;
                    rectF2.set(f7, f3, f6 + f7, height + f3);
                }
                return rectF2;
            }
            throw new IllegalArgumentException("Container size must be positive".toString());
        }
        throw new IllegalArgumentException(("Content ratio must be positive, but was " + f).toString());
    }

    public static final RectF c(RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(rectF2, "paddings");
        return new RectF(rectF.left + rectF2.left, rectF.top + rectF2.top, rectF.right - rectF2.right, rectF.bottom - rectF2.bottom);
    }
}
