package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class i0i extends Lambda implements Function1<TextView, CharSequence> {
    public static final i0i INSTANCE = new i0i();

    public i0i() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        String string = textView.getContext().getString(R$string.realme_settings_privacy_statement_1_3_2_4_gallery02);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
