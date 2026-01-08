package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class i3i extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ p3i this$0;

    /* compiled from: PrivacyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$sectionTitle");
            String string = this.$context.getString(R$string.settings_user_agreement_13_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;
        final /* synthetic */ p3i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(p3i p3i, Context context) {
            super(1);
            this.this$0 = p3i;
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            if (this.this$0.f8328a) {
                String string = this.$context.getString(R$string.settings_user_agreement_13_0_0_gallery02_realme);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = this.$context.getString(R$string.settings_user_agreement_13_0_0_gallery02);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i3i(Context context, p3i p3i) {
        super(1);
        this.$context = context;
        this.this$0 = p3i;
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
        zk2.j(section, new a(this.$context));
        zk2.a(section, new b(this.this$0, this.$context));
    }
}
