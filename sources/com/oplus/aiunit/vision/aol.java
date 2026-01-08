package com.oplus.aiunit.vision;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class aol {

    /* renamed from: a  reason: collision with root package name */
    public String f2016a;
    public long b;
    public String c;
    public Uri d;
    public String e;
    public String f;

    public aol() {
    }

    public aol(String str, long j, String str2, Uri uri, String str3, String str4) {
        this.f2016a = str;
        this.b = j;
        this.c = str2;
        this.d = uri;
        this.e = str3;
        this.f = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SynergyFileInfo{mFileName='");
        sb.append(this.f2016a);
        sb.append("', mFileSize=");
        sb.append(this.b);
        sb.append(", mFileMd5='");
        sb.append(this.c);
        sb.append("', mFileUri=");
        sb.append(this.d);
        sb.append(", mFilePreViewBase64='");
        return vdo.a(sb, this.e, "'}");
    }
}
