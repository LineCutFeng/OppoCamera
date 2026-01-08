package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: stringUtil.kt */
/* loaded from: classes6.dex */
public final class hel {

    /* renamed from: a  reason: collision with root package name */
    public static long f5038a;
    public static String b;

    public static final a a(float f, float f2, float f3) {
        a aVar = new a(0);
        b bVar = new b(100.0f);
        bVar.c = ((float) 1) - f;
        bVar.d = false;
        bVar.b = (float) Math.sqrt(Math.pow(6.283185307179586d / ((double) f2), 2.0d));
        bVar.d = false;
        aVar.d = f3;
        aVar.h = f3;
        aVar.c = 0.0f;
        Intrinsics.checkNotNullParameter(bVar, GalleryOpenProvider.FORCE_QUERY);
        aVar.f7a = bVar;
        aVar.a();
        return aVar;
    }

    public static boolean b() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - f5038a;
        if (0 < j && j < 500) {
            return true;
        }
        f5038a = currentTimeMillis;
        b = null;
        return false;
    }

    public static boolean c(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - f5038a;
        if (0 < j && j < 500 && str.equals(b)) {
            return true;
        }
        f5038a = currentTimeMillis;
        b = str;
        return false;
    }

    public static final boolean d(String str) {
        if (str == null) {
            return false;
        }
        Pattern pattern = k9b.f6233a;
        return k9b.f6233a.matcher(new Regex("\\s").replace(str, "")).matches();
    }

    public static final boolean e(String str) {
        if (d(str) || f(str)) {
            return true;
        }
        return false;
    }

    public static final boolean f(String str) {
        if (str == null) {
            return false;
        }
        Pattern pattern = k9b.f6233a;
        return k9b.b.matcher(str).matches();
    }

    public static Bundle g(Context context, String str, Bundle bundle) {
        Bundle call = context.getContentResolver().call(Uri.parse("content://com.heytap.accessory.nfc.NfcContentProvider"), str, "", bundle);
        if (call == null) {
            return Bundle.EMPTY;
        }
        return call;
    }

    public static final byte[] h(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_SRC);
        byte[] bArr = new byte[4];
        int length = str.length();
        if (length != 0 && length <= 15) {
            long j = 0;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt != '.') {
                    int digit = Character.digit(charAt, 10);
                    if (digit < 0) {
                        return null;
                    }
                    j = (j * ((long) 10)) + ((long) digit);
                } else if (j < 0 || j > ((long) 255) || i == 3) {
                    return null;
                } else {
                    bArr[i] = (byte) ((int) (j & 255));
                    j = 0;
                    i++;
                }
            }
            if (j >= 0 && j < (1 << ((4 - i) * 8))) {
                if (i == 0) {
                    bArr[0] = (byte) ((int) ((j >> 24) & 255));
                    bArr[1] = (byte) ((int) ((j >> 16) & 255));
                    bArr[2] = (byte) ((int) ((j >> 8) & 255));
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                } else if (i == 1) {
                    bArr[1] = (byte) ((int) ((j >> 16) & 255));
                    bArr[2] = (byte) ((int) ((j >> 8) & 255));
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                } else if (i == 2) {
                    bArr[2] = (byte) ((int) ((j >> 8) & 255));
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                } else if (i == 3) {
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                }
                return bArr;
            }
        }
        return null;
    }

    public static void i(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static Object j(Class cls, Object obj) {
        if (obj == null || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }
}
