package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.khn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoPlayProductTracker.kt */
/* loaded from: classes8.dex */
public final class mhn extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ boolean $isMuted;
    final /* synthetic */ Uri $uriKey;
    final /* synthetic */ khn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mhn(khn khn, boolean z, Uri uri) {
        super(1);
        this.this$0 = khn;
        this.$isMuted = z;
        this.$uriKey = uri;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        this.this$0.f6321a.a0().r("mute_or_not", this.$isMuted ? "1" : "0", "click");
        khn.a aVar = (khn.a) this.this$0.c.get(this.$uriKey);
        if (aVar != null) {
            boolean z = this.$isMuted;
            if (z) {
                long j2 = aVar.f;
                if (j2 != 0) {
                    aVar.g = (j - j2) + aVar.g;
                    aVar.f = 0;
                }
            }
            if (!z && aVar.f == 0) {
                aVar.f = j;
            }
        }
    }
}
