package com.oplus.aiunit.vision;

import android.widget.ImageView;
import com.coui.appcompat.cardview.COUICardView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBubbleWindowDecoration.kt */
/* loaded from: classes9.dex */
public final class uaf extends Lambda implements Function0<String> {
    final /* synthetic */ saf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uaf(saf saf) {
        super(0);
        this.this$0 = saf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[ensureBubbleWindow] bubbleWindow init done. previewWindow=");
        COUICardView cOUICardView = this.this$0.c;
        ImageView imageView = null;
        if (cOUICardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewWindow");
            cOUICardView = null;
        }
        sb.append(cOUICardView);
        sb.append(", previewView=");
        ImageView imageView2 = this.this$0.d;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewView");
        } else {
            imageView = imageView2;
        }
        sb.append(imageView);
        return sb.toString();
    }
}
