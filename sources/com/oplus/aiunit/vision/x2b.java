package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.net.Uri;
import com.oplus.aiunit.vision.l55;

/* compiled from: InsertReq.java */
/* loaded from: classes9.dex */
public final class x2b extends l55<Uri> {
    public final s7a<Void, ContentValues> f;

    /* compiled from: InsertReq.java */
    /* loaded from: classes9.dex */
    public static final class a extends l55.a<Uri> {
        public s7a<Void, ContentValues> f;

        public a() {
            super(0);
        }

        public final x2b a() {
            return new x2b(this);
        }
    }

    public x2b(a aVar) {
        super(aVar);
        w65.e(aVar.f, "mConvert must not be null");
        this.f = aVar.f;
    }

    public final Uri a() {
        ufi ufi = j35.b.f5733a;
        ufi.getClass();
        return ufi.a(this.f6622a).c(this);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        return ContentProviderOperation.newInsert(z7a.g(this)).withValues(this.f.convert(null)).build();
    }
}
