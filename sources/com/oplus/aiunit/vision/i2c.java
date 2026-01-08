package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bwc;

/* compiled from: LruResourceCache.java */
/* loaded from: classes5.dex */
public final class i2c extends f2c<heb, zwi<?>> implements bwc {
    public bwc.a d;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.f2c
    public final int b(@Nullable zwi<?> zwi) {
        zwi<?> zwi2 = zwi;
        if (zwi2 == null) {
            return 1;
        }
        return zwi2.getSize();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.f2c
    public final void c(@NonNull heb heb, @Nullable zwi<?> zwi) {
        zwi<?> zwi2 = zwi;
        bwc.a aVar = this.d;
        if (aVar != null && zwi2 != null) {
            ((h87) aVar).e.a(zwi2, true);
        }
    }
}
