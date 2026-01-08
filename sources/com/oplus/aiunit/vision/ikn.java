package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoTypeUtils.kt */
@SourceDebugExtension({"SMAP\nVideoTypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTypeUtils.kt\ncom/oplus/gallery/videoeditorpage/utlis/VideoTypeUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,411:1\n1#2:412\n*E\n"})
/* loaded from: classes11.dex */
public final class ikn {
    @JvmStatic
    public static final Pair<Integer, String> a(int i) {
        int i2;
        boolean z;
        int i3;
        String str;
        boolean z2 = false;
        if (bi8.f2380a) {
            i2 = ((Number) ci8.C1.getValue()).intValue();
        } else {
            i2 = 0;
        }
        Integer valueOf = Integer.valueOf(i2);
        int i4 = 1;
        if (valueOf.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            i3 = valueOf.intValue();
        } else {
            if (c(i)) {
                i4 = 4;
            } else if (b(i, 16)) {
                i4 = 16;
            } else {
                if ((b(i, 2) || b(i, 64)) && bq4.e("is_support_hlg_encode", false, 4)) {
                    z2 = true;
                }
                if (z2) {
                    i4 = 2;
                } else if (b(i, 8)) {
                    i4 = 8;
                }
            }
            i3 = i4;
        }
        Integer valueOf2 = Integer.valueOf(i3);
        if (i3 == 2) {
            str = "hlg";
        } else if (i3 == 4) {
            str = "hlg dolby vision";
        } else if (i3 == 8) {
            str = "st2084";
        } else if (i3 != 16) {
            str = "";
        } else {
            str = "hdr10plus";
        }
        return new Pair<>(valueOf2, str);
    }

    @JvmStatic
    public static final boolean b(int i, int i2) {
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean c(int i) {
        if (!b(i, 4) || !bq4.e("is_support_dolby_encode", false, 4)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean d(int i) {
        boolean z;
        if (b(i, 8) || b(i, 16) || c(i)) {
            return true;
        }
        if ((b(i, 2) || b(i, 64)) && bq4.e("is_support_hlg_encode", false, 4)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }
}
