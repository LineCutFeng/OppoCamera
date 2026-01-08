package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kj8;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryLayoutInflater.kt */
/* loaded from: classes9.dex */
public final class lj8 extends Lambda implements Function0<String> {
    final /* synthetic */ kj8.c $instance;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lj8(kj8.c cVar) {
        super(0);
        this.$instance = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initThread:" + this.$instance;
    }
}
