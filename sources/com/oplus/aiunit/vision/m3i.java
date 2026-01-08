package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: PrivacyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class m3i extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ p3i this$0;

    /* compiled from: PrivacyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;
        final /* synthetic */ p3i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, p3i p3i) {
            super(1);
            this.$context = context;
            this.this$0 = p3i;
        }

        public final CharSequence invoke(TextView textView) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "$this$boldBody");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.$context.getString(R$string.settings_user_agreement_title_gallery02);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            Context context = this.$context;
            if (this.this$0.f8328a) {
                i = R$string.settings_privacy_statement_company_name_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_company_name_gallery;
            }
            objArr[0] = context.getString(i);
            return gg8.b(objArr, 1, string, "format(...)");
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
            Intrinsics.checkNotNullParameter(textView, "$this$boldBody");
            String string = this.$context.getString(R$string.settings_user_agreement_title_gallery03);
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
            Intrinsics.checkNotNullParameter(textView, "$this$boldBody");
            String string = this.$context.getString(R$string.settings_user_agreement_title_gallery04);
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
            Intrinsics.checkNotNullParameter(textView, "$this$boldBody");
            String string = this.$context.getString(R$string.settings_user_agreement_title_gallery05);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m3i(Context context, p3i p3i) {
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
        zk2.b(section, new a(this.$context, this.this$0));
        zk2.b(section, new b(this.$context));
        zk2.b(section, new c(this.$context));
        zk2.b(section, new d(this.$context));
    }
}
