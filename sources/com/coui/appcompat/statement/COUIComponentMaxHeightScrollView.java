package com.coui.appcompat.statement;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.support.statement.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: COUIComponentMaxHeightScrollView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;", "Lcom/coui/appcompat/statement/COUIMaxHeightScrollView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isProtocolFixed", "", "()Z", "setProtocolFixed", "(Z)V", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class COUIComponentMaxHeightScrollView extends COUIMaxHeightScrollView {
    private boolean isProtocolFixed;

    public /* synthetic */ COUIComponentMaxHeightScrollView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final boolean isProtocolFixed() {
        return this.isProtocolFixed;
    }

    @Override // com.coui.appcompat.statement.COUIMaxHeightScrollView, com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (getMaxHeight() > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtMost(getMaxHeight(), View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        if (this.isProtocolFixed && getChildCount() > 0) {
            int i3 = 0;
            measureChild(getChildAt(0), i, i2);
            if (getChildAt(0).getMeasuredHeight() > View.MeasureSpec.getSize(i2) - getPaddingTop()) {
                i3 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_bottom_sheet_margin);
            }
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), i3);
        }
        super.onMeasure(i, i2);
    }

    public final void setProtocolFixed(boolean z) {
        this.isProtocolFixed = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIComponentMaxHeightScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
