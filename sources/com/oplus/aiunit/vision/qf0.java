package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: AlbumEntryListConvert.kt */
/* loaded from: classes8.dex */
public final class qf0 implements s7a {
    public static boolean a(fue fue) {
        MediaObject f = fue.f();
        if (f instanceof uvb) {
            return m65.I(((uvb) f).V);
        }
        return false;
    }

    public static boolean b(fue fue) {
        MediaObject f = fue.f();
        if (f instanceof qwb) {
            return t0d.i(((qwb) f).H());
        }
        return false;
    }

    public static boolean c(fue fue) {
        if (fue == null) {
            return false;
        }
        MediaObject f = fue.f();
        if (!(f instanceof qwb)) {
            return false;
        }
        qwb qwb = (qwb) f;
        String w = qwb.w();
        if (TextUtils.isEmpty(w)) {
            return false;
        }
        if (w.toLowerCase().endsWith("dng")) {
            return true;
        }
        return t0d.m(qwb.H());
    }

    public static boolean d(qlc qlc) {
        if (qlc == null) {
            return true;
        }
        return e(qlc.H());
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        if (t0d.l(str) || (StringsKt__StringsJVMKt.equals("image/x-icon", str, true)) || t0d.h(str) || t0d.o(str) || (StringsKt__StringsJVMKt.equals("image/tiff", str, true))) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:147:0x028d, code lost:
        if (r7 != null) goto L_0x0292;
     */
    @Override // com.oplus.aiunit.vision.s7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object convert(java.lang.Object r31) {
        /*
        // Method dump skipped, instructions count: 732
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qf0.convert(java.lang.Object):java.lang.Object");
    }
}
