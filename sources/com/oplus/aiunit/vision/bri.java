package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: RenameToFileRequest.java */
/* loaded from: classes9.dex */
public final class bri {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f2484a;
    public final tt7 b;
    public final Boolean c;
    public final String d;
    public final ContentValues e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* compiled from: RenameToFileRequest.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public tt7 f2485a;
        public Boolean b;
        public tt7 c;
        public String d;
        public ContentValues e;
        public boolean f;
        public boolean g = true;
        public boolean h = false;
    }

    public bri(a aVar) {
        this.g = true;
        this.h = false;
        this.f2484a = aVar.f2485a;
        this.c = aVar.b;
        this.b = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
    }

    public final String a() {
        return this.b.f();
    }

    public final String toString() {
        return "RenameToFileRequest{mSrcFile=" + this.f2484a + ", mTargetFile=" + this.b + ", mUri=null, mIsImage=" + this.c + ", mMediaId='" + this.d + ", mContentValues=" + this.e + '}';
    }
}
