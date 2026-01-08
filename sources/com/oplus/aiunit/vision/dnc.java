package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: MediaStoreAccessImp.java */
/* loaded from: classes9.dex */
public final class dnc implements jaa {

    /* renamed from: a  reason: collision with root package name */
    public static volatile dnc f3343a;

    public static dnc i() {
        if (f3343a == null) {
            synchronized (dnc.class) {
                if (f3343a == null) {
                    f3343a = new dnc();
                }
            }
        }
        return f3343a;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final InputStream a(Context context, yce yce) {
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "getInputStream context is null", null);
            return null;
        }
        s6o.b();
        return mh5.b(context, yce);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor b(Context context, yce yce) {
        String str;
        s6o.b();
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "openFile context is null", null);
            return null;
        }
        Uri l = wnc.l(context, yce);
        if (l == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        int i = yce.e;
        if (i == 1 || i == 2) {
            str = "w";
        } else {
            str = "r";
        }
        return contentResolver.openFileDescriptor(l, str);
    }

    @Override // com.oplus.aiunit.vision.jaa
    @Nullable
    public final bw7 c(Context context, bri bri) {
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "renameTo context is null", null);
            return null;
        }
        s6o.b();
        return pnc.e(context, bri);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final boolean d(Context context, rc5 rc5) {
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "newCreateFile context is null", null);
            return false;
        }
        s6o.b();
        return x16.f(context, rc5);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor e(Context context, Uri uri) {
        if (context == null || uri == null) {
            return null;
        }
        try {
            return context.getContentResolver().openFileDescriptor(uri, "r");
        } catch (Throwable th) {
            kg8.n("MediaStoreAccessImp", "openFile, th = " + th);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final OutputStream f(Context context, yce yce) {
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "getOutStream context is null", null);
            return null;
        }
        s6o.b();
        return mh5.c(context, yce);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final bw7 g(Context context, gjd gjd) {
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "newCreateFile context is null", null);
            return null;
        }
        s6o.b();
        return gnc.a(context, gjd);
    }

    @Override // com.oplus.aiunit.vision.jaa
    @Nullable
    public final bw7 h(Context context, bv4 bv4) {
        if (context == null) {
            kg8.o("MediaStoreAccessImp", "copyFile context is null", null);
            return null;
        }
        s6o.b();
        return fnc.a(context, bv4);
    }
}
