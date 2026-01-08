package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class e3i extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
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
            String string = this.$context.getString(R$string.settings_user_agreement_7_0_0_gallery01);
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
        public b(Context context, p3i p3i) {
            super(1);
            this.$context = context;
            this.this$0 = p3i;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(p3i p3i, Context context, View view) {
            Intrinsics.checkNotNullParameter(p3i, "this$0");
            Intrinsics.checkNotNullParameter(context, "$context");
            p3i.getClass();
            new a7l.a((Object) context, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_user_agreement_7_1_0_gallery02);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            wxh f = fq4.f(textView, string);
            Context context = this.$context;
            p3i p3i = this.this$0;
            int i = R$string.settings_privacy_statement_title_gallery;
            f.append((CharSequence) context.getString(i));
            f.append((CharSequence) context.getString(R$string.settings_user_agreement_7_2_0_gallery03));
            String string2 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            wxh.a(f, string2, new f3i(0, p3i, context));
            return f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e3i(Context context, p3i p3i) {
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
        zk2.a(section, new b(this.$context, this.this$0));
    }
}
