package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class v0i extends Lambda implements Function1<TextView, CharSequence> {
    public static final v0i INSTANCE = new v0i();

    public v0i() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_4_3_gallery03);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
