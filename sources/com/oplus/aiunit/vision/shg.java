package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class shg extends Lambda implements Function0<String> {
    final /* synthetic */ b $oliveOperator;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public shg(b bVar) {
        super(0);
        this.$oliveOperator = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[releasePlaybackControlOfOLive] oliveOperator = " + this.$oliveOperator;
    }
}
