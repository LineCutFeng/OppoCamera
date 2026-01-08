package com.oplus.gallery.concisephotopage.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.coui.appcompat.panel.COUIPanelBarView;
import com.support.panel.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIConcisePhotoPanelBarView.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/concisephotopage/widget/COUIConcisePhotoPanelBarView;", "Lcom/coui/appcompat/panel/COUIPanelBarView;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class COUIConcisePhotoPanelBarView extends COUIPanelBarView {
    @JvmOverloads
    public COUIConcisePhotoPanelBarView() {
        throw null;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIConcisePhotoPanelBarView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bar_width), (getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bar_margin_top) * 2) + getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bar_height));
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIConcisePhotoPanelBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIConcisePhotoPanelBarView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public COUIConcisePhotoPanelBarView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.concisephotopage.widget.COUIConcisePhotoPanelBarView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
