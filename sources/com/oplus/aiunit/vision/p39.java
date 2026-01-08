package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class p39 extends Lambda implements Function0<String> {
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ float $timeInSecond;
    final /* synthetic */ l39<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p39(OperateMode operateMode, float f, l39<Object> l39) {
        super(0);
        this.$mode = operateMode;
        this.$timeInSecond = f;
        this.this$0 = l39;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePlayInterval mode=" + this.$mode + " timeInSecond=" + this.$timeInSecond + " playInterval=" + this.this$0.c;
    }
}
