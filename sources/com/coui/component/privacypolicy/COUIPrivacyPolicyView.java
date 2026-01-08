package com.coui.component.privacypolicy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.oplus.aiunit.vision.zk2;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIPrivacyPolicyView.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/coui/component/privacypolicy/COUIPrivacyPolicyView;", "Landroid/widget/LinearLayout;", "Section", "privacypolicy_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public class COUIPrivacyPolicyView extends LinearLayout {

    /* compiled from: COUIPrivacyPolicyView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/coui/component/privacypolicy/COUIPrivacyPolicyView$Section;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "privacypolicy_release"}, k = 1, mv = {1, 5, 1})
    /* loaded from: classes5.dex */
    public static final class Section extends LinearLayout {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Section(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // android.view.ViewGroup
        public final void addView(View view) {
            LinearLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(view, "child");
            if (getChildCount() == 0) {
                layoutParams = zk2.d(this, null);
            } else if (zk2.c(view) == 2) {
                layoutParams = zk2.d(this, Integer.valueOf(R$dimen.coui_component_privacy_policy_small_title_margin_top));
            } else {
                if (zk2.c(view) != 3 || getChildCount() <= 0) {
                    int i = -1;
                    if (getChildCount() != 0) {
                        i = zk2.c(ViewGroupKt.get(this, getChildCount() - 1));
                    }
                    if (i != 3) {
                        layoutParams = zk2.d(this, Integer.valueOf(R$dimen.coui_component_privacy_policy_body_margin_top));
                    }
                }
                layoutParams = zk2.d(this, Integer.valueOf(R$dimen.coui_component_privacy_policy_table_margin_vertical));
            }
            view.setLayoutParams(layoutParams);
            super.addView(view);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIPrivacyPolicyView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIPrivacyPolicyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIPrivacyPolicyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public COUIPrivacyPolicyView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            r2 = 1
            r1.setOrientation(r2)
            com.coui.appcompat.darkmode.COUIDarkModeUtil.setForceDarkAllow(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.component.privacypolicy.COUIPrivacyPolicyView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
