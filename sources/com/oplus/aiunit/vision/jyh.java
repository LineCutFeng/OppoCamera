package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.byh;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class jyh extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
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
            String string = this.$context.getString(R$string.settings_privacy_statement_3_0_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_privacy_statement_3_0_0_0_gallery02);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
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
            String string = this.$context.getString(R$string.settings_privacy_statement_3_0_0_0_gallery03);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;
        final /* synthetic */ byh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, byh byh) {
            super(1);
            this.$context = context;
            this.this$0 = byh;
        }

        public static final void invoke$lambda$0(byh byh, View view) {
            Intrinsics.checkNotNullParameter(byh, "this$0");
            byh.a aVar = (byh.a) byh.c.getValue();
            aVar.getClass();
            new a7l.a((Object) aVar.f2588a, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            wxh wxh = new wxh(textView, "");
            SpannableStringBuilder append = wxh.append((CharSequence) this.$context.getString(R$string.settings_privacy_statement_3_0_0_0_gallery04));
            Context context = this.$context;
            int i = R$string.settings_privacy_statement_thrid_party_info_sharing_gallery;
            append.append((CharSequence) context.getString(i)).append((CharSequence) this.$context.getString(R$string.settings_privacy_statement_3_0_0_0_gallery05));
            String string = this.$context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            wxh.a(wxh, string, new im2(this.this$0, 2));
            return wxh;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jyh(Context context, byh byh) {
        super(1);
        this.$context = context;
        this.this$0 = byh;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIPrivacyPolicyView.Section section) {
        invoke(section);
        return Unit.INSTANCE;
    }

    public final void invoke(COUIPrivacyPolicyView.Section section) {
        Intrinsics.checkNotNullParameter(section, "$this$section");
        zk2.j(section, new a(this.$context));
        zk2.a(section, new b(this.$context));
        zk2.a(section, new c(this.$context));
        zk2.a(section, new d(this.$context, this.this$0));
    }
}
