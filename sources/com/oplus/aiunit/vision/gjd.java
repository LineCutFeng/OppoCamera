package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.net.Uri;

/* compiled from: NewFileRequest.java */
/* loaded from: classes9.dex */
public final class gjd {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f4607a;
    public final Uri b;
    public final Boolean c;
    public final ContentValues d;

    /* compiled from: NewFileRequest.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public tt7 f4608a;
        public ContentValues b;
        public Boolean c;
        public Uri d;
    }

    public gjd(a aVar) {
        this.f4607a = aVar.f4608a;
        this.d = aVar.b;
        this.c = aVar.c;
        this.b = aVar.d;
    }

    public final String toString() {
        return "NewFileRequest{mFile=" + this.f4607a + ", mIsImage=" + this.c + ", mContentValues=" + this.d + ", mContentUri=" + this.b + '}';
    }
}
