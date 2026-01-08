package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import com.oplus.aiunit.vision.l55;

/* compiled from: DeleteReq.java */
/* loaded from: classes9.dex */
public final class ld5 extends l55<Integer> {
    public final String f;
    public final String[] g;

    /* compiled from: DeleteReq.java */
    /* loaded from: classes9.dex */
    public static final class a extends l55.a<Integer> {
        public String f;
        public String[] g;

        public a() {
            super(1);
        }

        public final ld5 a() {
            return new ld5(this);
        }
    }

    public ld5(a aVar) {
        super(aVar);
        this.f = aVar.f;
        this.g = aVar.g;
    }

    public final Integer a() {
        return Integer.valueOf(j35.b.b(this));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        return ContentProviderOperation.newDelete(z7a.g(this)).withSelection(this.f, this.g).build();
    }
}
