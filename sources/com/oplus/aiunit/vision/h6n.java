package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import com.oplus.aiunit.vision.l55;

/* compiled from: UpdateReq.java */
/* loaded from: classes9.dex */
public final class h6n extends l55<Integer> {
    public final s7a<Void, ContentValues> f;
    public final String g;
    public final String[] h;

    /* compiled from: UpdateReq.java */
    /* loaded from: classes9.dex */
    public static final class a extends l55.a<Integer> {
        public s7a<Void, ContentValues> f;
        public String g;
        public String[] h;

        public a() {
            super(2);
        }

        public final h6n a() {
            return new h6n(this);
        }
    }

    public h6n(a aVar) {
        super(aVar);
        w65.e(aVar.f, "mConvert must not be null");
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
    }

    public final Integer a() {
        ufi ufi = j35.b.f5733a;
        ufi.getClass();
        return Integer.valueOf(ufi.a(this.f6622a).h(this));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        return ContentProviderOperation.newUpdate(z7a.g(this)).withSelection(this.g, this.h).withValues(this.f.convert(null)).build();
    }
}
