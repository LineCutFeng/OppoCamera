package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class yyh extends Lambda implements Function1<TextView, CharSequence> {
    public static final yyh INSTANCE = new yyh();

    public yyh() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_1_7_gallery01);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
