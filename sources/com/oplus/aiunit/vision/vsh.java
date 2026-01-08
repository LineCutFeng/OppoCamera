package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class vsh extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $displayRect;
    final /* synthetic */ RectF $previewRect;
    final /* synthetic */ rsh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vsh(RectF rectF, RectF rectF2, rsh rsh) {
        super(0);
        this.$displayRect = rectF;
        this.$previewRect = rectF2;
        this.this$0 = rsh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onDisplaySizeChanged] displayArea=" + this.$displayRect + " previewArea=" + this.$previewRect + " contentSize=" + this.this$0.d.x;
    }
}
