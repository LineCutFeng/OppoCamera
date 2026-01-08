package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.khn;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoPlayProductTracker.kt */
/* loaded from: classes8.dex */
public final class lhn extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ int $avKey;
    final /* synthetic */ WeakReference<AVPlayer> $avPlayerRef;
    final /* synthetic */ Uri $uriKey;
    final /* synthetic */ khn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lhn(khn khn, Uri uri, int i, WeakReference<AVPlayer> weakReference) {
        super(1);
        this.this$0 = khn;
        this.$uriKey = uri;
        this.$avKey = i;
        this.$avPlayerRef = weakReference;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        if (((khn.a) this.this$0.c.get(this.$uriKey)) == null) {
            khn khn = this.this$0;
            int i = this.$avKey;
            Uri uri = this.$uriKey;
            WeakReference<AVPlayer> weakReference = this.$avPlayerRef;
            khn.b.put(Integer.valueOf(i), uri);
            khn.c.put(uri, new khn.a(uri, weakReference, j));
            Unit unit = Unit.INSTANCE;
        }
    }
}
