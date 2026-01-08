package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.yce;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: FileAccessManager.java */
/* loaded from: classes9.dex */
public final class ut7 implements jaa {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ut7 f10969a;

    public static jaa i(int i) {
        if (i == 1) {
            if (cmb.f2897a == null) {
                synchronized (cmb.class) {
                    if (cmb.f2897a == null) {
                        cmb.f2897a = new cmb();
                    }
                }
            }
            return cmb.f2897a;
        } else if (i == 2) {
            return dnc.i();
        } else {
            if (i != 3) {
                return null;
            }
            return hw7.f5248a.getValue();
        }
    }

    public static ut7 j() {
        if (f10969a == null) {
            synchronized (ut7.class) {
                if (f10969a == null) {
                    f10969a = new ut7();
                }
            }
        }
        return f10969a;
    }

    /* JADX INFO: finally extract failed */
    public static String k(boolean z, tt7 tt7) {
        InputStream inputStream;
        try {
            inputStream = null;
            try {
                yce.a aVar = new yce.a();
                aVar.f12497a = tt7;
                aVar.c = Boolean.valueOf(z);
                inputStream = j().a(zt4.f13129a, new yce(aVar));
                String c = mhc.c(inputStream);
                yfa.a(inputStream);
                return c;
            } catch (Exception e) {
                kg8.e("FileAccessManager", "getMD5: ", e);
                yfa.a(inputStream);
                return "";
            }
        } catch (Throwable th) {
            yfa.a(inputStream);
            throw th;
        }
    }

    public static jaa l(String str) {
        int i;
        boolean z;
        if (!a.D(str)) {
            if (TextUtils.isEmpty(str)) {
                z = false;
            } else {
                z = str.contains("/.");
            }
            if (!z) {
                i = 2;
                return i(i);
            }
        }
        i = 1;
        return i(i);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final InputStream a(Context context, yce yce) {
        tt7 tt7 = yce.f12496a;
        if (tt7 == null) {
            return null;
        }
        return l(tt7.f()).a(context, yce);
    }

    @Override // com.oplus.aiunit.vision.jaa
    @Nullable
    public final ParcelFileDescriptor b(Context context, yce yce) {
        tt7 tt7 = yce.f12496a;
        if (tt7 == null) {
            return null;
        }
        return l(tt7.f()).b(context, yce);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r1 != false) goto L_0x0028;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0042  */
    @Override // com.oplus.aiunit.vision.jaa
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.bw7 c(android.content.Context r4, com.oplus.aiunit.vision.bri r5) {
        /*
            r3 = this;
            r3 = 0
            com.oplus.aiunit.vision.tt7 r0 = r5.f2484a
            if (r0 == 0) goto L_0x004a
            com.oplus.aiunit.vision.tt7 r1 = r5.b
            if (r1 != 0) goto L_0x000a
            goto L_0x004a
        L_0x000a:
            java.lang.String r0 = r0.f()
            java.lang.String r1 = r5.a()
            boolean r2 = com.oplus.gallery.standard_lib.file.utils.a.D(r1)
            if (r2 != 0) goto L_0x0028
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x0020
            r1 = 0
            goto L_0x0026
        L_0x0020:
            java.lang.String r2 = "/."
            boolean r1 = r1.contains(r2)
        L_0x0026:
            if (r1 == 0) goto L_0x0030
        L_0x0028:
            boolean r0 = com.oplus.gallery.standard_lib.file.utils.a.D(r0)
            if (r0 == 0) goto L_0x0030
            r0 = 1
            goto L_0x0037
        L_0x0030:
            boolean r0 = r5.h
            if (r0 == 0) goto L_0x0036
            r0 = 3
            goto L_0x0037
        L_0x0036:
            r0 = 2
        L_0x0037:
            com.oplus.aiunit.vision.jaa r0 = i(r0)
            if (r0 == 0) goto L_0x0042
            com.oplus.aiunit.vision.bw7 r3 = r0.c(r4, r5)
            return r3
        L_0x0042:
            java.lang.String r4 = "FileAccessManager"
            java.lang.String r5 = "renameTo, fileAccess is null"
            com.oplus.aiunit.vision.kg8.K(r4, r5, r3)
        L_0x004a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ut7.c(android.content.Context, com.oplus.aiunit.vision.bri):com.oplus.aiunit.vision.bw7");
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final boolean d(Context context, rc5 rc5) {
        int i;
        tt7 tt7 = rc5.f9366a;
        if (tt7 == null) {
            return false;
        }
        if (a.D(tt7.f())) {
            i = 1;
        } else {
            i = 2;
        }
        return i(i).d(context, rc5);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor e(Context context, Uri uri) {
        return l("").e(context, uri);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final OutputStream f(Context context, yce yce) {
        tt7 tt7 = yce.f12496a;
        if (tt7 == null) {
            return null;
        }
        return l(tt7.f()).f(context, yce);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final bw7 g(Context context, gjd gjd) {
        int i;
        tt7 tt7 = gjd.f4607a;
        if (tt7 == null) {
            return null;
        }
        if (a.D(tt7.f())) {
            i = 1;
        } else {
            i = 2;
        }
        return i(i).g(context, gjd);
    }

    @Override // com.oplus.aiunit.vision.jaa
    @Nullable
    public final bw7 h(Context context, bv4 bv4) {
        int i;
        tt7 tt7 = bv4.f2539a;
        if (tt7 == null || tt7.f() == null) {
            return null;
        }
        String f = tt7.f();
        if (a.D(bv4.b.f()) && a.D(f)) {
            i = 1;
        } else if (bv4.i) {
            i = 3;
        } else {
            i = 2;
        }
        jaa i2 = i(i);
        if (i2 != null) {
            return i2.h(context, bv4);
        }
        return null;
    }
}
