package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.database.Cursor;
import com.oplus.aiunit.vision.l55;

/* compiled from: RawQueryReq.java */
/* loaded from: classes9.dex */
public final class gfi<Result> extends l55<Result> {
    public final String f;
    public final String[] g;
    public final s7a<Cursor, Result> h;

    /* compiled from: RawQueryReq.java */
    /* loaded from: classes9.dex */
    public static final class a<Result> extends l55.a<Result> {
        public String f;
        public String[] g;
        public s7a<Cursor, Result> h;

        public a() {
            super(3);
        }

        public final gfi<Result> a() {
            return new gfi<>(this);
        }
    }

    public gfi(a aVar) {
        super(aVar);
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
    }

    public final Result a() {
        return (Result) j35.b.d(this);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        throw new UnsupportedOperationException();
    }
}
