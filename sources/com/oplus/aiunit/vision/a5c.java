package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainTextureDataProcess.kt */
/* loaded from: classes10.dex */
public final class a5c extends n8i<IAvSink.b, ioa> {
    public final k8i<ioa> c;

    public a5c(k8i<ioa> k8i) {
        this.c = k8i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.n8i
    public final ioa b(IAvSink.b bVar) {
        IAvSink.b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, "data");
        return new yah(bVar2.f14128a, bVar2.b, bVar2.c, gzl.b(bVar2.e), bVar2.d, bVar2.f, bVar2.h);
    }

    @Override // com.oplus.aiunit.vision.n8i
    public final k8i<ioa> c() {
        return this.c;
    }
}
