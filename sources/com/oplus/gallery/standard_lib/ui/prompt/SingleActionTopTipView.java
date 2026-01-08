package com.oplus.gallery.standard_lib.ui.prompt;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import com.oplus.gallery.foundation.ui.R$id;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleActionTopTipView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/prompt/SingleActionTopTipView;", "Lcom/oplus/gallery/standard_lib/ui/prompt/ActionTopTipView;", "", "color", "", "setActionTextColor", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SingleActionTopTipView extends ActionTopTipView {
    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleActionTopTipView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setActionTextColor(int i) {
        TextView textView = (TextView) findViewById(R$id.tv_top_tip_action_btn);
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleActionTopTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleActionTopTipView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SingleActionTopTipView(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10) {
        /*
            r6 = this;
            r0 = r10 & 2
            if (r0 == 0) goto L_0x0005
            r8 = 0
        L_0x0005:
            r2 = r8
            r8 = r10 & 4
            if (r8 == 0) goto L_0x000b
            r9 = 0
        L_0x000b:
            r3 = r9
            r4 = 0
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            int r5 = com.oplus.gallery.foundation.ui.R$layout.common_top_tips_single_action
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.ui.prompt.SingleActionTopTipView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
