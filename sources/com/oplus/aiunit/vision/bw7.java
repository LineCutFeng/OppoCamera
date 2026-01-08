package com.oplus.aiunit.vision;

import android.net.Uri;

/* compiled from: FileResponse.java */
/* loaded from: classes9.dex */
public final class bw7 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2552a;
    public final String b;
    public Uri c;
    public final int d;
    public tt7 e;

    /* compiled from: FileResponse.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2553a = false;
        public Uri b = null;
        public int c;
        public tt7 d;
        public String e;
    }

    public bw7(a aVar) {
        this.f2552a = aVar.f2553a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.e = aVar.d;
        this.b = aVar.e;
    }

    public final tt7 a() {
        return this.e;
    }

    public final String b() {
        tt7 tt7 = this.e;
        if (tt7 != null) {
            return tt7.f();
        }
        return "";
    }

    public final Uri c() {
        return this.c;
    }

    public final boolean d() {
        return this.f2552a;
    }

    public final String toString() {
        return "FileResponse{mIsSuccess=" + this.f2552a + ", mErrorReason='" + this.b + "', mUri=" + this.c + ", mFileAccessType=" + this.d + ", mFile=" + this.e + '}';
    }
}
