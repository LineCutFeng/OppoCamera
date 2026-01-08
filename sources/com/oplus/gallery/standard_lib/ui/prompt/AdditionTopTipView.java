package com.oplus.gallery.standard_lib.ui.prompt;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdditionTopTipView.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/prompt/AdditionTopTipView;", "Lcom/oplus/gallery/standard_lib/ui/prompt/TopTipView;", "", "setIsOverlap", "", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class AdditionTopTipView extends TopTipView {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdditionTopTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0, 0, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutSetEnable(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0059, code lost:
        if (r6 > r8) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006d, code lost:
        if (r6 > r8) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0070, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0071, code lost:
        setIsOverlap(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
        if (r2 == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0079, code lost:
        r1.removeRule(15);
        r9.removeRule(15);
        r9.addRule(3, r5);
        r9.topMargin = getContext().getResources().getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_addition_margin_top);
        setPadding(getPaddingLeft(), getContext().getResources().getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_content_multiline_top_padding), getPaddingRight(), getContext().getResources().getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_content_multiline_bottom_padding));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ba, code lost:
        r1.addRule(15);
        r9.removeRule(3);
        r9.addRule(15);
        r9.topMargin = 0;
        r5 = getContext().getResources().getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_content_single_line_vertical_padding);
        setPadding(getPaddingLeft(), r5, getPaddingRight(), r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00de, code lost:
        r7.setLayoutParams(r9);
        setLayoutSetEnable(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00e4, code lost:
        return;
     */
    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        /*
            r4 = this;
            super.onLayout(r5, r6, r7, r8, r9)
            boolean r5 = r4.getLayoutSetEnable()
            if (r5 == 0) goto L_0x00e4
            int r5 = com.oplus.gallery.foundation.ui.R$id.layout_top_tip_main
            android.view.View r6 = r4.findViewById(r5)
            int r7 = com.oplus.gallery.foundation.ui.R$id.layout_top_tip_addition
            android.view.View r7 = r4.findViewById(r7)
            int r8 = com.oplus.gallery.foundation.ui.R$id.tv_top_tip_action_btn_1
            android.view.View r8 = r4.findViewById(r8)
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)
            android.widget.RelativeLayout$LayoutParams r9 = (android.widget.RelativeLayout.LayoutParams) r9
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.widget.RelativeLayout$LayoutParams r1 = (android.widget.RelativeLayout.LayoutParams) r1
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.getLayoutDirection()
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L_0x0045
            r0 = r2
            goto L_0x0046
        L_0x0045:
            r0 = r3
        L_0x0046:
            if (r0 == 0) goto L_0x005c
            int r6 = r6.getRight()
            int r0 = r7.getLeft()
            int r6 = r6 - r0
            if (r8 == 0) goto L_0x0058
            int r8 = r8.getPaddingStart()
            goto L_0x0059
        L_0x0058:
            r8 = r3
        L_0x0059:
            if (r6 <= r8) goto L_0x0070
            goto L_0x0071
        L_0x005c:
            int r6 = r6.getLeft()
            int r0 = r7.getRight()
            int r6 = r6 - r0
            if (r8 == 0) goto L_0x006c
            int r8 = r8.getPaddingStart()
            goto L_0x006d
        L_0x006c:
            r8 = r3
        L_0x006d:
            if (r6 <= r8) goto L_0x0070
            goto L_0x0071
        L_0x0070:
            r2 = r3
        L_0x0071:
            r4.setIsOverlap(r2)
            r6 = 3
            r8 = 15
            if (r2 == 0) goto L_0x00ba
            r1.removeRule(r8)
            r9.removeRule(r8)
            r9.addRule(r6, r5)
            android.content.Context r5 = r4.getContext()
            android.content.res.Resources r5 = r5.getResources()
            int r6 = com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_addition_margin_top
            int r5 = r5.getDimensionPixelSize(r6)
            r9.topMargin = r5
            int r5 = r4.getPaddingLeft()
            android.content.Context r6 = r4.getContext()
            android.content.res.Resources r6 = r6.getResources()
            int r8 = com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_content_multiline_top_padding
            int r6 = r6.getDimensionPixelSize(r8)
            int r8 = r4.getPaddingRight()
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_content_multiline_bottom_padding
            int r0 = r0.getDimensionPixelSize(r1)
            r4.setPadding(r5, r6, r8, r0)
            goto L_0x00de
        L_0x00ba:
            r1.addRule(r8)
            r9.removeRule(r6)
            r9.addRule(r8)
            r9.topMargin = r3
            android.content.Context r5 = r4.getContext()
            android.content.res.Resources r5 = r5.getResources()
            int r6 = com.oplus.gallery.foundation.ui.R$dimen.common_top_tip_content_single_line_vertical_padding
            int r5 = r5.getDimensionPixelSize(r6)
            int r6 = r4.getPaddingLeft()
            int r8 = r4.getPaddingRight()
            r4.setPadding(r6, r5, r8, r5)
        L_0x00de:
            r7.setLayoutParams(r9)
            r4.setLayoutSetEnable(r3)
        L_0x00e4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.ui.prompt.AdditionTopTipView.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdditionTopTipView(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, int i3) {
        super(context, attributeSet, i, i2, i3);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void setIsOverlap(boolean z) {
    }
}
