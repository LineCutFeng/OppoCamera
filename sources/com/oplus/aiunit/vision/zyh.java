package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.byh;
import com.oplus.gallery.settingpage.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class zyh extends Lambda implements Function1<TextView, CharSequence> {
    final /* synthetic */ byh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zyh(byh byh) {
        super(1);
        this.this$0 = byh;
    }

    public static final void invoke$lambda$0(byh byh, View view) {
        Intrinsics.checkNotNullParameter(byh, "this$0");
        byh.a aVar = (byh.a) byh.c.getValue();
        aVar.getClass();
        new a7l.a((Object) aVar.f2588a, new Bundle(), new pkh("router://setting/collection_of_personal_collect_info"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    public final CharSequence invoke(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
        String string = textView.getContext().getString(R$string.settings_privacy_statement_1_3_0_0_gallery02);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        wxh f = fq4.f(textView, string);
        Context context = textView.getContext();
        int i = R$string.settings_privacy_statement_collection_of_person_info_gallery;
        f.append((CharSequence) context.getString(i)).append((CharSequence) textView.getContext().getString(R$string.settings_privacy_statement_1_3_0_0_gallery03)).append((CharSequence) textView.getContext().getString(R$string.settings_privacy_statement_1_3_0_0_gallery04));
        String string2 = textView.getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        wxh.a(f, string2, new vk2(this.this$0, 2));
        return f;
    }
}
