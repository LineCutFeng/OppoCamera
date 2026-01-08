package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class yzh extends Lambda implements Function1<TextView, CharSequence> {
    public static final yzh INSTANCE = new yzh();

    public yzh() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_8_gallery03);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        wxh f = fq4.f(textView, string);
        String string2 = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_8_gallery04);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ehc.k(f, string2, context);
        return f;
    }
}
