package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import com.oplus.aiunit.vision.l55;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BatchReq.java */
/* loaded from: classes9.dex */
public final class nz1 extends l55<oz1[]> {
    public final ArrayList f;

    /* compiled from: BatchReq.java */
    /* loaded from: classes9.dex */
    public static final class a extends l55.a<oz1[]> {
        public final ArrayList f = new ArrayList();

        public a() {
            super(-1);
        }

        public final void a(l55 l55) {
            this.f.add(l55);
        }

        public final void b(List list) {
            this.f.addAll(list);
        }

        public final nz1 c() {
            return new nz1(this);
        }
    }

    public nz1(a aVar) {
        super(aVar);
        this.f = aVar.f;
    }

    public final oz1[] a() {
        return j35.b.a(this);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentProviderOperation convert(z7a z7a) {
        throw new UnsupportedOperationException();
    }
}
