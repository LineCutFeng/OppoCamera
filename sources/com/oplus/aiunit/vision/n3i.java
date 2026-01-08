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
public final class n3i extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ Context $context;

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
            String string = this.$context.getString(R$string.settings_user_agreement_12_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
            String string = this.$context.getString(R$string.settings_user_agreement_12_1_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
            String string = this.$context.getString(R$string.settings_user_agreement_12_2_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
            String string = this.$context.getString(R$string.settings_user_agreement_12_3_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n3i(Context context) {
        super(1);
        this.$context = context;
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
        zk2.k(section, new b(this.$context));
        zk2.k(section, new c(this.$context));
        zk2.k(section, new d(this.$context));
    }
}
