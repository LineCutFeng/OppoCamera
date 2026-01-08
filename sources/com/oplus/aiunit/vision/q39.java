package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class q39 extends Lambda implements Function0<String> {
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ PlayOrder $order;
    final /* synthetic */ l39<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q39(OperateMode operateMode, PlayOrder playOrder, l39<Object> l39) {
        super(0);
        this.$mode = operateMode;
        this.$order = playOrder;
        this.this$0 = l39;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePlayOrder mode=" + this.$mode + " order=" + this.$order + " playOrder=" + this.this$0.f + " curResourceIndex=" + this.this$0.n;
    }
}
