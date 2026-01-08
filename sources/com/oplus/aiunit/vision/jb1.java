package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.codec.frameprovider.impl.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class jb1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jb1(int i, a aVar) {
        super(0);
        this.$index = i;
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$index;
        Uri uri = this.this$0.e.f5416a;
        return "[enqueueEos] queue EOS failed for index=" + i + ", uri=" + uri;
    }
}
