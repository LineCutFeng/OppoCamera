package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zzd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;

/* compiled from: OliveFrameFillerChecker.kt */
/* loaded from: classes8.dex */
public final class e0e extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Ref.ObjectRef<zzd.a> $oliveVideoInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0e(Ref.ObjectRef<zzd.a> objectRef, qlc qlc, long j) {
        super(0);
        this.$oliveVideoInfo = objectRef;
        this.$mediaItem = qlc;
        this.$it = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseOliveVideoInfo] oliveVideoInfo: " + this.$oliveVideoInfo.element + ", id: " + this.$mediaItem.F() + ", time used: " + ((Object) Duration.m1465toStringimpl(this.$it));
    }
}
