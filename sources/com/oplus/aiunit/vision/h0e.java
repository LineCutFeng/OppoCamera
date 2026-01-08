package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveImageProcessingEngine.kt */
/* loaded from: classes10.dex */
public final class h0e extends Lambda implements Function0<xui> {
    final /* synthetic */ j0e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0e(j0e j0e) {
        super(0);
        this.this$0 = j0e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xui invoke() {
        j0e j0e = this.this$0;
        Uri uri = j0e.f5710a;
        hvi b = j0e.b();
        j0e j0e2 = this.this$0;
        return new xui(uri, b, j0e2.b, (SingleThreadBlockingPipeline) j0e2.d.getValue());
    }
}
