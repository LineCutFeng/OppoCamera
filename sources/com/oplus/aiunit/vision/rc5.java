package com.oplus.aiunit.vision;

import android.net.Uri;

/* compiled from: DeleteFileRequest.java */
/* loaded from: classes9.dex */
public final class rc5 {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f9366a;
    public final Uri b;
    public final Boolean c;
    public final String d;

    /* compiled from: DeleteFileRequest.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public tt7 f9367a;
        public Boolean b;
        public Uri c;
        public String d;
    }

    public rc5(a aVar) {
        this.f9366a = aVar.f9367a;
        this.c = aVar.b;
        this.d = aVar.d;
        this.b = aVar.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteFileRequest{mFile=");
        sb.append(this.f9366a);
        sb.append(", mUri=");
        sb.append(this.b);
        sb.append(", mIsImage=");
        sb.append(this.c);
        sb.append(", mMediaId='");
        return q15.a(sb, this.d, '}');
    }
}
