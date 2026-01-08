package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.gallery.settingpage.R$string;
import com.oplus.gallery.settingpage.ThirdPartyInfoSharingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThirdPartyInfoSharingActivity.kt */
/* loaded from: classes10.dex */
public final class m0m extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ ThirdPartyInfoSharingActivity this$0;

    /* compiled from: ThirdPartyInfoSharingActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ ThirdPartyInfoSharingActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity) {
            super(1);
            this.this$0 = thirdPartyInfoSharingActivity;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            StringBuilder sb = new StringBuilder(this.this$0.getString(R$string.pip_update_data_title));
            sb.append(this.this$0.getString(R$string.pip_update_data));
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            return sb;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0m(ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity) {
        super(1);
        this.this$0 = thirdPartyInfoSharingActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIPrivacyPolicyView.Section section) {
        invoke(section);
        return Unit.INSTANCE;
    }

    public final void invoke(COUIPrivacyPolicyView.Section section) {
        Intrinsics.checkNotNullParameter(section, "$this$section");
        zk2.a(section, new a(this.this$0));
    }
}
