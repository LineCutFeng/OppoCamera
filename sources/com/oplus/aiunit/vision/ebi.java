package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.database.Cursor;
import com.oplus.aiunit.vision.l55;

/* compiled from: QueryReq.java */
/* loaded from: classes9.dex */
public final class ebi<Result> extends l55<Result> {
    public final String[] f;
    public final String g;
    public final String[] h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final s7a<Cursor, Result> m;

    /* compiled from: QueryReq.java */
    /* loaded from: classes9.dex */
    public static final class a<Result> extends l55.a<Result> {
        public String[] f;
        public String g;
        public String[] h;
        public String i;
        public String j;
        public String k;
        public String l;
        public s7a<Cursor, Result> m;

        public a() {
            super(3);
        }

        public final void a(String str, String str2) {
            this.e.put(str, str2);
        }

        public final ebi<Result> b() {
            return new ebi<>(this);
        }
    }

    public ebi(a aVar) {
        super(aVar);
        w65.e(aVar.m, "mConvert must not be null");
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
        this.m = aVar.m;
    }

    public final Result a() {
        return (Result) j35.b.c(this);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        return ContentProviderOperation.newAssertQuery(z7a.g(this)).withSelection(this.g, this.h).build();
    }
}
