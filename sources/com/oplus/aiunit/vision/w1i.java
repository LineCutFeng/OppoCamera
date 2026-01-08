package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class w1i extends Lambda implements Function1<TextView, CharSequence> {
    public static final w1i INSTANCE = new w1i();

    public w1i() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_4_7_gallery00);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
