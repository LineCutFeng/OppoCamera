package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class v1d extends Lambda implements Function0<Unit> {
    final /* synthetic */ hca.a<Bundle, Unit> $chain;
    final /* synthetic */ ModelBackgroundDownloadInterceptor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v1d(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor, hca.a<Bundle, Unit> aVar) {
        super(0);
        this.this$0 = modelBackgroundDownloadInterceptor;
        this.$chain = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.this$0;
        hca.a<Bundle, Unit> aVar = this.$chain;
        modelBackgroundDownloadInterceptor.d(R$string.base_plugin_download_finished);
        modelBackgroundDownloadInterceptor.e();
        Bundle param = aVar.getParam();
        param.putBoolean("background_download", true);
        aVar.a(param);
    }
}
