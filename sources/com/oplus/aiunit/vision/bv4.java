package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.net.Uri;

/* compiled from: CopyFileRequest.java */
/* loaded from: classes9.dex */
public final class bv4 {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f2539a;
    public final tt7 b;
    public final Uri c;
    public final Boolean d;
    public final String e;
    public final ContentValues f;
    public final boolean g;
    public final b h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    /* compiled from: CopyFileRequest.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public tt7 f2540a;
        public Boolean b;
        public tt7 c;
        public String d;
        public Uri e;
        public ContentValues f;
        public boolean g;
        public b h;
        public boolean i;
        public boolean j;
        public boolean k;
    }

    /* compiled from: CopyFileRequest.java */
    /* loaded from: classes9.dex */
    public interface b {
        void b(Long l);
    }

    public bv4(a aVar) {
        this.f2539a = aVar.f2540a;
        this.d = aVar.b;
        this.b = aVar.c;
        this.e = aVar.d;
        this.c = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CopyFileRequest{mSrcFile=");
        sb.append(this.f2539a);
        sb.append(", mTargetFile=");
        sb.append(this.b);
        sb.append(", mUri=");
        sb.append(this.c);
        sb.append(", mIsImage=");
        sb.append(this.d);
        sb.append(", mMediaId='");
        sb.append(this.e);
        sb.append(", mContentValues=");
        sb.append(this.f);
        sb.append(", mOnlyWriteStreams=");
        sb.append(this.i);
        sb.append(", mIsCard=");
        sb.append(this.k);
        sb.append(", mIsOtg=");
        return lg2.c(sb, this.j, '}');
    }
}
