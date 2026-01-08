package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class o39 extends Lambda implements Function0<String> {
    final /* synthetic */ ClipRatio $clipRatio;
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ l39<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o39(OperateMode operateMode, ClipRatio clipRatio, l39<Object> l39) {
        super(0);
        this.$mode = operateMode;
        this.$clipRatio = clipRatio;
        this.this$0 = l39;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateDisplayRatio mode=" + this.$mode + " clipRatio=" + this.$clipRatio + " displayRatio=" + this.this$0.d;
    }
}
