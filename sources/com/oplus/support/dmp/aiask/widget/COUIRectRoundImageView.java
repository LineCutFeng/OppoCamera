package com.oplus.support.dmp.aiask.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.coui.appcompat.imageview.COUIRoundImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIRectRoundImageView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/support/dmp/aiask/widget/COUIRectRoundImageView;", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class COUIRectRoundImageView extends COUIRoundImageView {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIRectRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    @Override // com.coui.appcompat.imageview.COUIRoundImageView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredWidth());
    }
}
