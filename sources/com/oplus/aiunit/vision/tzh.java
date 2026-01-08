package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class tzh extends Lambda implements Function1<TextView, CharSequence> {
    public static final tzh INSTANCE = new tzh();

    public tzh() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_6_gallery03);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        wxh f = fq4.f(textView, string);
        String string2 = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_6_gallery04);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ehc.k(f, string2, context);
        String string3 = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_6_gallery05);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ehc.k(f, string3, context2);
        return f;
    }
}
