package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SizeExt.kt */
@SourceDebugExtension({"SMAP\nSizeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SizeExt.kt\ncom/oplus/gallery/videoeditorpage/utlis/SizeExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
/* loaded from: classes11.dex */
public final class atk {

    /* renamed from: a  reason: collision with root package name */
    public static final Size f2078a = new Size(0, 0);

    public static final float a(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        if (size.getHeight() == 0) {
            return 0.0f;
        }
        return ((float) size.getWidth()) / ((float) size.getHeight());
    }

    public static final Size b(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        if (size.getWidth() % 4 == 0 && size.getHeight() % 2 == 0) {
            return size;
        }
        return new Size((((size.getWidth() + 4) - 1) / 4) * 4, (((size.getHeight() + 2) - 1) / 2) * 2);
    }

    public static final Size c(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        if (size.getWidth() <= 100 || size.getHeight() <= 100) {
            return new Size(Math.max(size.getWidth(), 100), Math.max(size.getHeight(), 100));
        }
        return size;
    }

    public static final Size d(float f, Size size) {
        boolean z;
        Intrinsics.checkNotNullParameter(size, "<this>");
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int width = (int) (((float) size.getWidth()) / f);
            int height = (int) (((float) size.getHeight()) * f);
            if (width <= size.getHeight()) {
                return new Size(size.getWidth(), width);
            }
            return new Size(height, size.getHeight());
        }
        throw new IllegalArgumentException(("Aspect ratio must be positive, but was " + f).toString());
    }
}
