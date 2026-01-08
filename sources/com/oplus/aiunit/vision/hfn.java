package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class hfn extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hfn(int i, i iVar) {
        super(0);
        this.$index = i;
        this.this$0 = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$index;
        Uri uri = this.this$0.e.f5416a;
        return "[enqueueEos] queue EOS failed for index=" + i + ", uri=" + uri;
    }
}
