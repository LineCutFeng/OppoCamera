package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.cache.R$dimen;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ThumbnailSizeUtils.kt */
/* loaded from: classes9.dex */
public final class m6m {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7064a;
    public static final int b;
    public static final int c;
    public static int d;
    public static final int e;
    public static final int f;
    public static int g;
    public static int h;
    public static final float i;
    public static final float j;
    public static final float k;

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Resources resources = context.getResources();
        f7064a = resources.getDimensionPixelSize(R$dimen.common_micro_thumbnail_item_width_threshold_105dp);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.common_microthumbnail_target_size_72dp);
        b = dimensionPixelSize;
        c = resources.getDimensionPixelSize(R$dimen.common_microthumbnail_target_size_85dp);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.common_microthumbnail_target_size_118dp);
        d = dimensionPixelSize;
        e = dimensionPixelSize2;
        f = resources.getDimensionPixelSize(R$dimen.common_video_player_thumbnail_size);
        g = 4096;
        h = VideoUtils.VIDEO_RESOLUTION_1280;
        String f2 = fo7.f("debug.thumbnail.full.multi", "0.8");
        Intrinsics.checkNotNullExpressionValue(f2, "get(...)");
        i = Float.parseFloat(f2);
        String f3 = fo7.f("debug.thumbnail.middle.multi", "0.625");
        Intrinsics.checkNotNullExpressionValue(f3, "get(...)");
        j = Float.parseFloat(f3);
        String f4 = fo7.f("debug.thumbnail.small.multi", "0.375");
        Intrinsics.checkNotNullExpressionValue(f4, "get(...)");
        k = Float.parseFloat(f4);
    }

    @JvmStatic
    public static final int a(int i2, int i3) {
        float f2;
        float f3;
        int i4;
        int coerceAtLeast = RangesKt.coerceAtLeast(i2, i3);
        int i5 = ogj.f;
        if (coerceAtLeast > ((int) (((float) i5) * 0.75f))) {
            i4 = e(b());
        } else {
            if (coerceAtLeast > ((int) (((float) i5) * 0.5f))) {
                f2 = (float) i5;
                f3 = j;
            } else {
                boolean z = true;
                if (i2 == i3) {
                    int coerceAtLeast2 = RangesKt.coerceAtLeast(i2, i3);
                    int e2 = e(d(i2));
                    int i6 = (int) (((float) ogj.f) * 0.25f);
                    if ((coerceAtLeast2 <= i6 || i6 <= e2) && ((float) coerceAtLeast2) <= ((float) e2) * 1.25f) {
                        z = false;
                    }
                }
                if (!z) {
                    return d(i2);
                }
                f2 = (float) ogj.f;
                f3 = k;
            }
            i4 = (int) (f2 * f3);
        }
        return (i4 << 6) | 11;
    }

    @JvmStatic
    public static final int b() {
        return (RangesKt.coerceAtLeast(960, (int) (((float) ogj.c) * i)) << 6) | 10;
    }

    @JvmStatic
    public static final int c(int i2) {
        return (i2 << 6) | 10;
    }

    @JvmStatic
    public static final int d(int i2) {
        int i3;
        if (i2 > f7064a) {
            i3 = e;
        } else {
            i3 = d;
        }
        return (i3 << 6) | 2;
    }

    @JvmStatic
    public static final int e(int i2) {
        int i3 = i2 & 63;
        if (i3 == 0) {
            return 0;
        }
        if (i3 == 1) {
            return 960;
        }
        if (i3 == 5) {
            return g;
        }
        if (i3 == 6) {
            return 960;
        }
        if (i3 == 7) {
            return VideoUtils.VIDEO_RESOLUTION_1440;
        }
        if (i3 == 14) {
            return VideoUtils.VIDEO_RESOLUTION_1280;
        }
        if (i3 == 18) {
            return 2156;
        }
        int i4 = i2 >> 6;
        if (i4 > 0) {
            return i4;
        }
        throw new IllegalArgumentException(cfi.a("getTargetSizeInType size error, key:", i2, ", type:", i3));
    }

    @JvmStatic
    public static final String f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append('[');
        sb.append(i2 & 63);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        return kj1.a(sb, i2 >> 6, ']');
    }

    @JvmStatic
    public static final int g(int i2) {
        int i3 = f;
        if (i2 > i3) {
            i3 = d;
        }
        return (i3 << 6) | 3;
    }

    @JvmStatic
    public static final boolean h(int i2) {
        if ((i2 & 63) == 11) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean i(int i2) {
        if ((i2 & 63) == 10) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean j(int i2) {
        if ((i2 & 63) == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean k(int i2) {
        int i3 = i2 & 63;
        if (i3 == 10 || i3 == 5) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean l(int i2) {
        if ((i2 & 63) == 3) {
            return true;
        }
        return false;
    }
}
