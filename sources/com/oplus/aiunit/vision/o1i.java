package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class o1i extends Lambda implements Function1<TextView, CharSequence> {
    public static final o1i INSTANCE = new o1i();

    public o1i() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_4_6_gallery00);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
