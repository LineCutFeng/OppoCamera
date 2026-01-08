package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.hardware.DataSpace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorStandards.kt */
@SourceDebugExtension({"SMAP\nColorStandards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorStandards.kt\ncom/oplus/gallery/cobox/gfx/misc/ColorStandardsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,620:1\n1#2:621\n*E\n"})
/* loaded from: classes8.dex */
public final class il4 {
    public static final int a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace == null) {
            colorSpace = (ColorSpace.Rgb) fl4.f4182a.getValue();
        }
        Intrinsics.checkNotNull(colorSpace);
        f65 f65 = f65.f4006a;
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.b.getValue())) {
            return DataSpace.DATASPACE_SRGB;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.c.getValue())) {
            return DataSpace.DATASPACE_SRGB_LINEAR;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.d.getValue())) {
            return DataSpace.DATASPACE_SCRGB;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.e.getValue())) {
            return DataSpace.DATASPACE_SCRGB_LINEAR;
        }
        if (Intrinsics.areEqual(colorSpace, fl4.c())) {
            return DataSpace.DATASPACE_DISPLAY_P3;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.g.getValue())) {
            return f65.b;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.h.getValue())) {
            return f65.d;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.i.getValue())) {
            return f65.c;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.j.getValue())) {
            return DataSpace.DATASPACE_BT601_525;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.k.getValue())) {
            return DataSpace.DATASPACE_BT601_625;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.l.getValue())) {
            return DataSpace.DATASPACE_BT709;
        }
        if (Intrinsics.areEqual(colorSpace, fl4.b())) {
            return DataSpace.DATASPACE_BT2020;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.o.getValue())) {
            return f65.e;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.p.getValue())) {
            return f65.f;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) fl4.n.getValue())) {
            return f65.g;
        }
        return colorSpace.getDataSpace();
    }

    public static final Gainmap b(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (!bitmap.isRecycled() && f()) {
            return bitmap.getGainmap();
        }
        return null;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static final boolean c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static final boolean d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static final boolean e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static final boolean f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }
}
