package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.fastcapture.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: FastCaptureUtils.java */
/* loaded from: classes8.dex */
public final class kr7 {
    public static int a(int i, int i2, long j, String str) {
        if (TextUtils.isEmpty(str) || i > 0 || i2 > 0 || m65.I(j) || e(str) || !b(str)) {
            return 0;
        }
        return kta.a(str);
    }

    public static boolean b(String str) {
        boolean z;
        boolean z2;
        oj5 oj5 = oj5.i;
        String e = oj5.e();
        String d = oj5.d();
        if (TextUtils.isEmpty(e) || !str.startsWith(e)) {
            z = false;
        } else {
            z = true;
        }
        if (TextUtils.isEmpty(d) || !str.startsWith(d)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    public static boolean c(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        a aVar = new a(str, 0, 0, 0, 0, (long) i);
        aVar.a();
        if ((!aVar.h.getCaptureFormat().isDJQuick() || !aVar.d()) && !aVar.f()) {
            return false;
        }
        return true;
    }

    public static boolean d(qlc qlc) {
        if (!(qlc instanceof uvb)) {
            return false;
        }
        uvb uvb = (uvb) qlc;
        String str = uvb.j;
        long j = uvb.h;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        a aVar = new a(str, 0, 0, 0, 0, j);
        aVar.a();
        return aVar.e();
    }

    @VisibleForTesting
    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Intrinsics.checkNotNullParameter(str, "filePath");
        a aVar = new a(str, 0, 0, 0, 0, 0, 62);
        aVar.a();
        if (!aVar.h()) {
            return true;
        }
        if (!vu7.b(str)) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            if (!(StringsKt__StringsJVMKt.endsWith$default(str, "dng", false, 2, null)) && !vu7.a(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        a aVar = new a(str, 0, 0, 0, 0, j);
        aVar.a();
        return aVar.g();
    }

    public static boolean g(MediaObject mediaObject) {
        if (!(mediaObject instanceof uvb)) {
            return false;
        }
        uvb uvb = (uvb) mediaObject;
        return f(uvb.h, uvb.j);
    }
}
