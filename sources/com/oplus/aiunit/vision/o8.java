package com.oplus.aiunit.vision;

import android.util.SizeF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class o8 extends Lambda implements Function0<String> {
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o8(u6 u6Var) {
        super(0);
        this.this$0 = u6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("setThumbnailSize  thumbnailSizeF: ");
        SizeF sizeF = this.this$0.t;
        Float f = null;
        sb.append(sizeF != null ? Float.valueOf(sizeF.getWidth()) : null);
        sb.append(" , ");
        SizeF sizeF2 = this.this$0.t;
        if (sizeF2 != null) {
            f = Float.valueOf(sizeF2.getHeight());
        }
        sb.append(f);
        return sb.toString();
    }
}
