package com.coui.appcompat.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EmptyStateAnimView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "Lcom/oplus/anim/EffectiveAnimationView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "value", "Landroid/util/Size;", "animSize", "getAnimSize", "()Landroid/util/Size;", "setAnimSize", "(Landroid/util/Size;)V", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "coui-support-emptyview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmptyStateAnimView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmptyStateAnimView.kt\ncom/coui/appcompat/emptyview/EmptyStateAnimView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,47:1\n275#2,2:48\n*S KotlinDebug\n*F\n+ 1 EmptyStateAnimView.kt\ncom/coui/appcompat/emptyview/EmptyStateAnimView\n*L\n37#1:48,2\n*E\n"})
/* loaded from: classes5.dex */
public final class EmptyStateAnimView extends EffectiveAnimationView {
    private Size animSize = new Size(0, 0);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyStateAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        COUIDarkModeUtil.setForceDarkAllow(this, false);
    }

    public final Size getAnimSize() {
        return this.animSize;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(this.animSize.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.animSize.getHeight(), 1073741824));
    }

    public final void setAnimSize(Size size) {
        boolean z;
        Intrinsics.checkNotNullParameter(size, "value");
        this.animSize = size;
        int i = 0;
        if (size.getWidth() == 0 || size.getHeight() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 4;
        }
        setVisibility(i);
    }
}
