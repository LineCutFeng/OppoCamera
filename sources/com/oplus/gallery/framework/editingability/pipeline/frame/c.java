package com.oplus.gallery.framework.editingability.pipeline.frame;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.vdo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CpuFrame.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getBitmapColorFormat], bitmap.config = ");
        Bitmap.Config config = this.this$0.f14253a.getConfig();
        return vdo.a(sb, config != null ? config.name() : null, ", pipeline does not support.");
    }
}
