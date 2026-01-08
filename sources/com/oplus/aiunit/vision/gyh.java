package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class gyh extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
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
            String string = this.$context.getString(R$string.settings_privacy_statement_1_0_0_0_gallery01);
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
            String string = this.$context.getString(R$string.settings_privacy_statement_1_0_0_0_gallery02);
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
            Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
            String string = this.$context.getString(R$string.settings_privacy_statement_1_1_0_0_gallery01);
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
            Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
            String string = this.$context.getString(R$string.settings_privacy_statement_1_2_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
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
            Intrinsics.checkNotNullParameter(textView, "$this$smallTitle");
            String string = this.$context.getString(R$string.settings_privacy_statement_1_3_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gyh(byh byh, Context context) {
        super(1);
        this.this$0 = byh;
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
        zk2.a(section, new b(this.$context));
        zk2.k(section, new c(this.$context));
        zk2.k(section, new d(this.$context));
        zk2.k(section, new e(this.$context));
        byh byh = this.this$0;
        String str = byh.d;
        byh.getClass();
        zk2.k(section, new zyh(byh));
        zk2.a(section, fzh.INSTANCE);
        zk2.a(section, gzh.INSTANCE);
        zk2.a(section, hzh.INSTANCE);
        zk2.k(section, izh.INSTANCE);
        zk2.a(section, jzh.INSTANCE);
        zk2.a(section, kzh.INSTANCE);
        zk2.a(section, lzh.INSTANCE);
        zk2.k(section, mzh.INSTANCE);
        zk2.a(section, pyh.INSTANCE);
        zk2.k(section, qyh.INSTANCE);
        zk2.a(section, ryh.INSTANCE);
        zk2.k(section, syh.INSTANCE);
        zk2.a(section, tyh.INSTANCE);
        zk2.k(section, uyh.INSTANCE);
        zk2.a(section, vyh.INSTANCE);
        zk2.k(section, wyh.INSTANCE);
        zk2.a(section, xyh.INSTANCE);
        zk2.k(section, yyh.INSTANCE);
        zk2.a(section, azh.INSTANCE);
        zk2.k(section, bzh.INSTANCE);
        zk2.a(section, czh.INSTANCE);
        if (bq4.e("feature_privacy_is_support_caption", false, 6)) {
            zk2.k(section, dzh.INSTANCE);
            zk2.a(section, ezh.INSTANCE);
        }
        this.this$0.getClass();
        zk2.k(section, xzh.INSTANCE);
        zk2.k(section, b0i.INSTANCE);
        zk2.a(section, c0i.INSTANCE);
        zk2.a(section, d0i.INSTANCE);
        zk2.k(section, e0i.INSTANCE);
        zk2.a(section, f0i.INSTANCE);
        zk2.a(section, g0i.INSTANCE);
        zk2.k(section, h0i.INSTANCE);
        if (byh.e) {
            zk2.a(section, i0i.INSTANCE);
            zk2.k(section, nzh.INSTANCE);
            zk2.a(section, ozh.INSTANCE);
        } else {
            zk2.a(section, pzh.INSTANCE);
            zk2.k(section, qzh.INSTANCE);
            zk2.a(section, rzh.INSTANCE);
        }
        zk2.k(section, szh.INSTANCE);
        zk2.a(section, tzh.INSTANCE);
        zk2.k(section, uzh.INSTANCE);
        zk2.a(section, vzh.INSTANCE);
        zk2.k(section, wzh.INSTANCE);
        zk2.a(section, yzh.INSTANCE);
        zk2.k(section, zzh.INSTANCE);
        zk2.a(section, a0i.INSTANCE);
        this.this$0.getClass();
        zk2.k(section, j0i.INSTANCE);
        zk2.a(section, k0i.INSTANCE);
        zk2.a(section, l0i.INSTANCE);
        zk2.a(section, m0i.INSTANCE);
        this.this$0.getClass();
        zk2.k(section, x0i.INSTANCE);
        zk2.a(section, i1i.INSTANCE);
        zk2.k(section, t1i.INSTANCE);
        zk2.a(section, d2i.INSTANCE);
        zk2.a(section, e2i.INSTANCE);
        zk2.a(section, f2i.INSTANCE);
        zk2.a(section, g2i.INSTANCE);
        zk2.a(section, h2i.INSTANCE);
        zk2.k(section, i2i.INSTANCE);
        zk2.a(section, n0i.INSTANCE);
        zk2.a(section, o0i.INSTANCE);
        zk2.a(section, p0i.INSTANCE);
        zk2.a(section, q0i.INSTANCE);
        zk2.a(section, r0i.INSTANCE);
        zk2.k(section, s0i.INSTANCE);
        zk2.a(section, t0i.INSTANCE);
        zk2.a(section, u0i.INSTANCE);
        zk2.a(section, v0i.INSTANCE);
        zk2.a(section, w0i.INSTANCE);
        zk2.a(section, y0i.INSTANCE);
        zk2.k(section, z0i.INSTANCE);
        zk2.a(section, a1i.INSTANCE);
        zk2.a(section, b1i.INSTANCE);
        zk2.a(section, c1i.INSTANCE);
        zk2.a(section, d1i.INSTANCE);
        zk2.a(section, e1i.INSTANCE);
        zk2.a(section, f1i.INSTANCE);
        zk2.k(section, g1i.INSTANCE);
        zk2.a(section, h1i.INSTANCE);
        zk2.a(section, j1i.INSTANCE);
        zk2.a(section, k1i.INSTANCE);
        zk2.a(section, l1i.INSTANCE);
        zk2.a(section, m1i.INSTANCE);
        zk2.a(section, n1i.INSTANCE);
        zk2.k(section, o1i.INSTANCE);
        zk2.a(section, p1i.INSTANCE);
        zk2.a(section, q1i.INSTANCE);
        zk2.a(section, r1i.INSTANCE);
        zk2.a(section, s1i.INSTANCE);
        zk2.a(section, u1i.INSTANCE);
        zk2.a(section, v1i.INSTANCE);
        zk2.k(section, w1i.INSTANCE);
        zk2.a(section, x1i.INSTANCE);
        zk2.a(section, y1i.INSTANCE);
        zk2.a(section, z1i.INSTANCE);
        zk2.a(section, a2i.INSTANCE);
        zk2.a(section, b2i.INSTANCE);
        zk2.a(section, c2i.INSTANCE);
    }
}
