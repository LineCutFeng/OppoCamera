package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class u1d extends Lambda implements Function0<Boolean> {
    final /* synthetic */ ModelBackgroundDownloadInterceptor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u1d(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor) {
        super(0);
        this.this$0 = modelBackgroundDownloadInterceptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.g);
    }
}
