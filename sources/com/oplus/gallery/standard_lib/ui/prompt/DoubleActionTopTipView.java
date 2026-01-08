package com.oplus.gallery.standard_lib.ui.prompt;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.foundation.ui.R$id;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DoubleActionTopTipView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/prompt/DoubleActionTopTipView;", "Lcom/oplus/gallery/standard_lib/ui/prompt/ActionTopTipView;", "", "overlapping", "", "setIsOverlap", "", "color", "setActionTextColor", "Landroidx/lifecycle/LiveData;", "getCloudSyncHeaderViewIsOverlap", "()Landroidx/lifecycle/LiveData;", "cloudSyncHeaderViewIsOverlap", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class DoubleActionTopTipView extends ActionTopTipView {
    public static final Integer[] d = {Integer.valueOf(R$id.tv_top_tip_action_btn_1), Integer.valueOf(R$id.tv_top_tip_action_btn_2)};
    public final MutableLiveData<Boolean> c;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DoubleActionTopTipView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final LiveData<Boolean> getCloudSyncHeaderViewIsOverlap() {
        return this.c;
    }

    public final void setActionTextColor(int i) {
        TextView textView = (TextView) findViewById(d[0].intValue());
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.prompt.AdditionTopTipView
    public void setIsOverlap(boolean z) {
        this.c.postValue(Boolean.valueOf(z));
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DoubleActionTopTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DoubleActionTopTipView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DoubleActionTopTipView(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10) {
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
            int r5 = com.oplus.gallery.foundation.ui.R$layout.common_top_tips_double_action
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.lifecycle.MutableLiveData r7 = new androidx.lifecycle.MutableLiveData
            r7.<init>()
            r6.c = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.ui.prompt.DoubleActionTopTipView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
