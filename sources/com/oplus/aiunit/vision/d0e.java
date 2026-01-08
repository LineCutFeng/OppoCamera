package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zzd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveFrameFillerChecker.kt */
/* loaded from: classes8.dex */
public final class d0e extends Lambda implements Function0<String> {
    final /* synthetic */ zzd.a $it;
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d0e(zzd.a aVar, qlc qlc) {
        super(0);
        this.$it = aVar;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseOliveVideoInfo] get from mediaItem, oliveVideoInfo: " + this.$it + ", id: " + this.$mediaItem.F();
    }
}
