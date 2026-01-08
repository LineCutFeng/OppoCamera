package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleThreadBlockingPipeline.kt */
/* loaded from: classes10.dex */
public final class e extends Lambda implements Function0<a> {
    final /* synthetic */ Uri $imageUri;
    final /* synthetic */ SingleThreadBlockingPipeline this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Uri uri, SingleThreadBlockingPipeline singleThreadBlockingPipeline) {
        super(0);
        this.$imageUri = uri;
        this.this$0 = singleThreadBlockingPipeline;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.$imageUri, this.this$0.b);
    }
}
