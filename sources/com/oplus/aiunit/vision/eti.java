package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class eti extends Lambda implements Function0<String> {
    final /* synthetic */ msi $renderer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eti(msi msi) {
        super(0);
        this.$renderer = msi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        a aVar = new Function1<zri, asi>(this.$renderer) { // from class: com.oplus.aiunit.vision.eti.a
            public final asi invoke(zri zri) {
                Intrinsics.checkNotNullParameter(zri, "p0");
                return ((msi) this.receiver).t0(zri);
            }
        };
        return "[tryRender] skip, no renderingBuffer is provided by " + aVar;
    }
}
