package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class fzh extends Lambda implements Function1<TextView, CharSequence> {
    public static final fzh INSTANCE = new fzh();

    public fzh() {
        super(1);
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$body");
        StringBuilder sb = new StringBuilder(textView.getContext().getString(R$string.settings_privacy_statement_1_3_0_0_gallery05));
        sb.append(textView.getContext().getString(R$string.settings_privacy_statement_1_3_0_0_gallery06));
        sb.append(textView.getContext().getString(R$string.settings_privacy_statement_1_3_0_0_gallery07));
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }
}
