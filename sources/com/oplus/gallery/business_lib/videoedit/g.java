package com.oplus.gallery.business_lib.videoedit;

import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.business_lib.videoedit.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function1<NvsStreamingContext, b.a> {
    final /* synthetic */ String $path;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, String str) {
        super(1);
        this.this$0 = bVar;
        this.$path = str;
    }

    public final b.a invoke(NvsStreamingContext nvsStreamingContext) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        return b.d(this.this$0, nvsStreamingContext, this.$path);
    }
}
