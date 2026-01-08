package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class d0i extends Lambda implements Function1<TextView, CharSequence> {
    public static final d0i INSTANCE = new d0i();

    public d0i() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_2_2_gallery03);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
