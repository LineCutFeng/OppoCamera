package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import com.oplus.aiunit.vision.l55;

/* compiled from: BulkInsertReq.java */
/* loaded from: classes9.dex */
public final class tg2 extends l55<Integer> {
    public final s7a<Void, ContentValues[]> f;

    /* compiled from: BulkInsertReq.java */
    /* loaded from: classes9.dex */
    public static final class a extends l55.a<Integer> {
        public s7a<Void, ContentValues[]> f;

        public a() {
            super(-1);
        }

        public final tg2 a() {
            return new tg2(this);
        }
    }

    public tg2(a aVar) {
        super(aVar);
        w65.e(aVar.f, "mConvert must not be null");
        this.f = aVar.f;
    }

    public final Integer a() {
        ufi ufi = j35.b.f5733a;
        ufi.getClass();
        return Integer.valueOf(ufi.a(this.f6622a).e(this));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        throw new UnsupportedOperationException();
    }
}
