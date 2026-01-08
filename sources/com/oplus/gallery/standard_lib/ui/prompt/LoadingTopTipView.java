package com.oplus.gallery.standard_lib.ui.prompt;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.oplus.gallery.foundation.ui.R$id;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoadingTopTipView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/prompt/LoadingTopTipView;", "Lcom/oplus/gallery/standard_lib/ui/prompt/TopTipView;", "", "color", "", "setLoadingViewForegroundColor", "setLoadingViewBackgroundColor", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LoadingTopTipView extends TopTipView {
    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoadingTopTipView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setLoadingViewBackgroundColor(int i) {
        COUILoadingView cOUILoadingView = (COUILoadingView) findViewById(R$id.loading_view);
        if (cOUILoadingView != null) {
            cOUILoadingView.setLoadingViewBgCircleColor(i);
        }
    }

    public final void setLoadingViewForegroundColor(int i) {
        COUILoadingView cOUILoadingView = (COUILoadingView) findViewById(R$id.loading_view);
        if (cOUILoadingView != null) {
            cOUILoadingView.setLoadingViewColor(i);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoadingTopTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoadingTopTipView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LoadingTopTipView(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10) {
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
            int r5 = com.oplus.gallery.foundation.ui.R$layout.common_top_tips_loading
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.ui.prompt.LoadingTopTipView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
