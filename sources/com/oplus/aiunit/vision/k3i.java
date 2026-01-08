package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class k3i extends Lambda implements Function1<TextView, CharSequence> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k3i(Context context) {
        super(1);
        this.$context = context;
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$title");
        String string = this.$context.getString(R$string.settings_user_agreement_title_gallery);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
