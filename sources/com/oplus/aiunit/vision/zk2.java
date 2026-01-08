package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.coui.component.privacypolicy.R$dimen;
import com.coui.component.privacypolicy.R$layout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIPrivacyPolicyView.kt */
/* loaded from: classes5.dex */
public final class zk2 {
    public static final void a(COUIPrivacyPolicyView.Section section, Function1 function1) {
        Intrinsics.checkNotNullParameter(section, "<this>");
        Intrinsics.checkNotNullParameter(function1, "init");
        TextView f = f(R$layout.coui_component_privacy_policy_article_body, section);
        f.setText((CharSequence) function1.invoke(f));
        section.addView(f);
    }

    public static final void b(COUIPrivacyPolicyView.Section section, Function1 function1) {
        Intrinsics.checkNotNullParameter(section, "<this>");
        Intrinsics.checkNotNullParameter(function1, "init");
        TextView f = f(R$layout.coui_component_privacy_policy_section_heading, section);
        f.setText((CharSequence) function1.invoke(f));
        section.addView(f);
    }

    public static final int c(View view) {
        Integer num;
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            num = (Integer) tag;
        } else {
            num = null;
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public static final LinearLayout.LayoutParams d(View view, Integer num) {
        int i;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (num == null) {
            i = 0;
        } else {
            i = rk5.d(view, num.intValue());
        }
        layoutParams.topMargin = i;
        return layoutParams;
    }

    public static int[] e(int i, Context context) {
        TypedArray obtainTypedArray = context.getResources().obtainTypedArray(i);
        int length = obtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = obtainTypedArray.getResourceId(i2, 0);
        }
        obtainTypedArray.recycle();
        return iArr;
    }

    public static final TextView f(int i, View view) {
        View inflate = View.inflate(view.getContext(), i, null);
        if (inflate != null) {
            return (TextView) inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    public static final byte[] g(fue fue, long j, String str, String str2, String str3) {
        boolean z;
        String str4 = fue.d;
        StringBuilder sb = new StringBuilder(fue.toString());
        if (str4 == null || str4.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            sb.append("+" + str4.hashCode());
        }
        if (str != null) {
            sb.append("+".concat(str));
        }
        sb.append("+" + j);
        if (str2 != null) {
            sb.append("+".concat(str2));
        }
        if (str3 != null) {
            sb.append("+".concat(str3));
        }
        byte[] e = xw4.e(sb.toString());
        Intrinsics.checkNotNullExpressionValue(e, "getBytes(...)");
        return e;
    }

    public static /* synthetic */ byte[] h(fue fue, long j, String str, String str2, int i) {
        String str3;
        String str4;
        if ((i & 4) != 0) {
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i & 8) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        return g(fue, j, str3, str4, null);
    }

    public static final void i(COUIPrivacyPolicyView cOUIPrivacyPolicyView, Function1 function1) {
        int i;
        Intrinsics.checkNotNullParameter(cOUIPrivacyPolicyView, "<this>");
        Intrinsics.checkNotNullParameter(function1, "init");
        Context context = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        COUIPrivacyPolicyView.Section section = new COUIPrivacyPolicyView.Section(context);
        section.setOrientation(1);
        int i2 = -1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i3 = R$dimen.coui_component_privacy_policy_section_margin_top;
        layoutParams.topMargin = rk5.d(cOUIPrivacyPolicyView, i3);
        int i4 = R$dimen.coui_component_privacy_policy_content_margin_side;
        layoutParams.setMarginStart(rk5.d(cOUIPrivacyPolicyView, i4));
        layoutParams.setMarginEnd(rk5.d(cOUIPrivacyPolicyView, i4));
        if (cOUIPrivacyPolicyView.getChildCount() != 0) {
            i2 = c(ViewGroupKt.get(cOUIPrivacyPolicyView, cOUIPrivacyPolicyView.getChildCount() - 1));
        }
        if (i2 == 1) {
            i = rk5.d(cOUIPrivacyPolicyView, R$dimen.coui_component_privacy_policy_section_margin_top_0);
        } else {
            i = rk5.d(cOUIPrivacyPolicyView, i3);
        }
        layoutParams.topMargin = i;
        Unit unit = Unit.INSTANCE;
        section.setLayoutParams(layoutParams);
        function1.invoke(section);
        cOUIPrivacyPolicyView.addView(section);
    }

    public static final TextView j(COUIPrivacyPolicyView.Section section, Function1 function1) {
        Intrinsics.checkNotNullParameter(section, "<this>");
        Intrinsics.checkNotNullParameter(function1, "init");
        TextView f = f(R$layout.coui_component_privacy_policy_section_heading, section);
        f.setText((CharSequence) function1.invoke(f));
        section.addView(f);
        return f;
    }

    public static final void k(COUIPrivacyPolicyView.Section section, Function1 function1) {
        Intrinsics.checkNotNullParameter(section, "<this>");
        Intrinsics.checkNotNullParameter(function1, "init");
        TextView f = f(R$layout.coui_component_privacy_policy_article_body, section);
        f.setText((CharSequence) function1.invoke(f));
        f.setTag(2);
        section.addView(f);
    }

    public static final void l(COUIPrivacyPolicyView cOUIPrivacyPolicyView, Function1 function1) {
        Intrinsics.checkNotNullParameter(cOUIPrivacyPolicyView, "<this>");
        Intrinsics.checkNotNullParameter(function1, "init");
        TextView f = f(R$layout.coui_component_privacy_policy_article_heading, cOUIPrivacyPolicyView);
        int d = rk5.d(f, R$dimen.coui_component_privacy_policy_title_padding);
        f.setPadding(d, d, d, d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = rk5.d(cOUIPrivacyPolicyView, R$dimen.coui_component_privacy_policy_title_margin_top);
        f.setLayoutParams(layoutParams);
        f.setTag(1);
        f.setText((CharSequence) function1.invoke(f));
        cOUIPrivacyPolicyView.addView(f);
    }
}
