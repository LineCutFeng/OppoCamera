package com.oplus.aiunit.vision;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PrivacyPolicySpanBuilder.kt */
/* loaded from: classes5.dex */
public final class wxh extends SpannableStringBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f11899a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wxh(TextView textView, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(str, "str");
        this.f11899a = textView;
    }

    public static void a(wxh wxh, String str, View.OnClickListener onClickListener) {
        wxh.getClass();
        Intrinsics.checkNotNullParameter(str, TypedValues.AttributesType.S_TARGET);
        qcd qcd = new qcd();
        TextView textView = wxh.f11899a;
        textView.setMovementMethod(qcd);
        textView.setHighlightColor(0);
        int i = StringsKt__StringsKt.indexOf$default((CharSequence) wxh, str, 0, false, 6, (Object) null);
        if (i >= 0) {
            wxh.setSpan(new vxh(onClickListener, textView.getContext()), i, str.length() + i, 33);
        }
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "link");
        this.f11899a.setMovementMethod(new qcd());
        a(this, str, new uxh(0, str, this));
    }
}
