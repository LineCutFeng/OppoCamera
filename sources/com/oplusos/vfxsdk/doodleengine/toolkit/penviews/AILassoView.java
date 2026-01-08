package com.oplusos.vfxsdk.doodleengine.toolkit.penviews;

import android.content.Context;
import android.util.AttributeSet;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AILassoView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/AILassoView;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/AbsPenView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AILassoView extends AbsPenView {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AILassoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentDescription(context.getString(R$string.de_toolkit_lasso));
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView
    public final void c(boolean z) {
        if (z) {
            setImageResource(R$drawable.de_toolkit_ic_ai_lasso_m_v);
        } else if (getDirection() == 1) {
            setImageResource(R$drawable.de_toolkit_ic_ai_lasso_v);
        } else {
            setImageResource(R$drawable.de_toolkit_ic_ai_lasso_h);
        }
    }
}
