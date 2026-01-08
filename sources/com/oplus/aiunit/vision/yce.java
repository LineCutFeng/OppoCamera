package com.oplus.aiunit.vision;

import android.net.Uri;

/* compiled from: OpenFileRequest.java */
/* loaded from: classes9.dex */
public final class yce {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f12496a;
    public final Uri b;
    public final Boolean c;
    public final String d;
    public final int e;

    /* compiled from: OpenFileRequest.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public tt7 f12497a;
        public int b;
        public Boolean c;
        public Uri d;
        public String e;

        public final void a(String str) {
            this.f12497a = new tt7(str);
        }
    }

    public yce(a aVar) {
        this.f12496a = aVar.f12497a;
        this.c = aVar.c;
        this.e = aVar.b;
        this.d = aVar.e;
        this.b = aVar.d;
    }

    public final String toString() {
        return "OpenFileRequest{mMediaId=" + this.d + ", mIsImage=" + this.c + ", mModeType=" + this.e + ", mUri=" + this.b + '}';
    }
}
