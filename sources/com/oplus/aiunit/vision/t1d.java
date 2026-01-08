package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class t1d extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ModelBackgroundDownloadInterceptor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t1d(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor) {
        super(1);
        this.this$0 = modelBackgroundDownloadInterceptor;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.this$0;
        int i2 = R$string.base_plugin_installing;
        modelBackgroundDownloadInterceptor.getClass();
        r1d r1d = new r1d(modelBackgroundDownloadInterceptor, i2, i);
        cmd.b(modelBackgroundDownloadInterceptor.f14785a, "download", 125, modelBackgroundDownloadInterceptor.b, r1d);
    }
}
