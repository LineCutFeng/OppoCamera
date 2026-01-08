package com.oplus.aiunit.vision;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import java.security.MessageDigest;

/* compiled from: GlideUrl.java */
/* loaded from: classes5.dex */
public final class b79 implements heb {
    public final gv9 b;
    @Nullable
    public final URL c;
    @Nullable
    public final String d;
    @Nullable
    public String e;
    @Nullable
    public URL f;
    @Nullable
    public volatile byte[] g;
    public int h;

    public b79(URL url) {
        ylb ylb = gv9.f4764a;
        im5.b(url);
        this.c = url;
        this.d = null;
        im5.b(ylb);
        this.b = ylb;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(heb.f5032a);
        }
        messageDigest.update(this.g);
    }

    public final String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        im5.b(url);
        return url.toString();
    }

    public final URL d() {
        if (this.f == null) {
            if (TextUtils.isEmpty(this.e)) {
                String str = this.d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.c;
                    im5.b(url);
                    str = url.toString();
                }
                this.e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f = new URL(this.e);
        }
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (!(obj instanceof b79)) {
            return false;
        }
        b79 b79 = (b79) obj;
        if (!c().equals(b79.c()) || !this.b.equals(b79.b)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        if (this.h == 0) {
            int hashCode = c().hashCode();
            this.h = hashCode;
            this.h = this.b.hashCode() + (hashCode * 31);
        }
        return this.h;
    }

    public final String toString() {
        return c();
    }

    public b79(String str) {
        ylb ylb = gv9.f4764a;
        this.c = null;
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
            im5.b(ylb);
            this.b = ylb;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
