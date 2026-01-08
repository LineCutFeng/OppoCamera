package com.oplus.gallery.business_lib.model.data.base;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.vjc;

/* loaded from: classes8.dex */
public abstract class MediaObject {
    public static long d;

    /* renamed from: a  reason: collision with root package name */
    public long f13572a;
    public fue b;
    public Context c;

    /* loaded from: classes8.dex */
    public enum ImportPosition {
        FIRST,
        MIDDLE,
        END,
        ONLY_ONE
    }

    public MediaObject(long j) {
        this.f13572a = j;
    }

    public static synchronized long k() {
        long j;
        synchronized (MediaObject.class) {
            j = d + 1;
            d = j;
        }
        return j;
    }

    public Uri e() {
        throw new UnsupportedOperationException();
    }

    public vjc f(Context context) {
        return new vjc();
    }

    public String g() {
        return getClass().getName();
    }

    public long h() {
        return 0;
    }

    public abstract boolean i();

    public boolean j(ImportPosition importPosition) {
        throw new UnsupportedOperationException();
    }
}
