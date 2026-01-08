package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class a0i extends Lambda implements Function1<TextView, CharSequence> {
    public static final a0i INSTANCE = new a0i();

    public a0i() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        String str;
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        if (bq4.e("feature_is_support_ai_composition", false, 6)) {
            if (!bq4.e("feature_is_support_ai_lighting", false, 6)) {
                str = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_9_gallery03_v2);
            } else if (bq4.e("feature_is_support_live_photo_slow_motion", false, 6)) {
                str = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_9_gallery02_v5);
            } else {
                str = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_9_gallery03_v4);
            }
        } else if (bq4.e("feature_is_support_ai_lighting", false, 6)) {
            str = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_9_gallery03_v3);
        } else {
            str = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_9_gallery03);
        }
        Intrinsics.checkNotNull(str);
        wxh f = fq4.f(textView, str);
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_9_gallery04);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ehc.k(f, string, context);
        return f;
    }
}
