package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.khn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoPlayProductTracker.kt */
/* loaded from: classes8.dex */
public final class nhn extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ Uri $uriKey;
    final /* synthetic */ khn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nhn(khn khn, Uri uri) {
        super(1);
        this.this$0 = khn;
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
        d65.g(this.this$0.f6321a.a0(), "play_or_pause", "1", 4);
        khn.a aVar = (khn.a) this.this$0.c.get(this.$uriKey);
        if (aVar != null) {
            long j2 = aVar.e;
            if (j2 != 0) {
                aVar.h = (j - j2) + aVar.h;
                aVar.e = 0;
            }
        }
    }
}
