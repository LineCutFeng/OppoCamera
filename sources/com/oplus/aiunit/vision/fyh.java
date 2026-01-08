package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.aiunit.vision.byh;
import com.oplus.gallery.settingpage.R$string;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class fyh extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ byh this$0;

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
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
            String string = this.$context.getString(R$string.settings_privacy_statement_9_0_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;
        final /* synthetic */ byh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, byh byh) {
            super(1);
            this.$context = context;
            this.this$0 = byh;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(byh byh, View view) {
            Intrinsics.checkNotNullParameter(byh, "this$0");
            byh.a aVar = (byh.a) byh.c.getValue();
            aVar.getClass();
            Intent d = e01.j().d();
            if (d != null) {
                aVar.f2588a.startActivity(d);
            }
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.$context.getString(R$string.settings_privacy_statement_9_0_0_0_gallery02);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Context context = this.$context;
            int i = R$string.setting_pref_personanl_privacy_policy_title;
            String format = String.format(string, Arrays.copyOf(new Object[]{context.getString(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            wxh f = fq4.f(textView, format);
            String string2 = this.$context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            wxh.a(f, string2, new j60(this.this$0, 4));
            return f;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_privacy_statement_9_0_0_0_gallery05);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String str = bq4.e("is_realme_brand", false, 6) ? "https://www.realme.com/cn/privacy-feedback" : "https://www.oppo.com/cn/privacy-feedback/";
            if (byh.e) {
                i = R$string.settings_privacy_statement_130_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_130_gallery;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.$context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            wxh f = fq4.f(textView, format);
            f.b(str);
            return f;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_privacy_statement_9_0_0_0_gallery06);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            Context context = this.$context;
            if (byh.e) {
                i = R$string.settings_privacy_statement_company_name_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_company_name_gallery;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            Context context = this.$context;
            if (byh.e) {
                i = R$string.settings_privacy_statement_company_address_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_company_address_gallery;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            Context context = this.$context;
            if (byh.e) {
                i = R$string.settings_privacy_statement_post_code_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_post_code_gallery;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fyh(Context context, byh byh) {
        super(1);
        this.$context = context;
        this.this$0 = byh;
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
        zk2.a(section, new b(this.$context, this.this$0));
        zk2.a(section, new c(this.$context));
        zk2.a(section, new d(this.$context));
        zk2.a(section, new e(this.$context));
        zk2.a(section, new f(this.$context));
        zk2.a(section, new g(this.$context));
        zk2.a(section, new h(this.$context));
    }
}
