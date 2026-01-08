package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyPolicySpanBuilder.kt */
/* loaded from: classes5.dex */
public final class vxh extends ibd {
    public final /* synthetic */ View.OnClickListener c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxh(View.OnClickListener onClickListener, Context context) {
        super(context);
        this.c = onClickListener;
        Intrinsics.checkNotNullExpressionValue(context, "context");
    }

    @Override // com.oplus.aiunit.vision.ibd, android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "widget");
        this.c.onClick(view);
    }
}
