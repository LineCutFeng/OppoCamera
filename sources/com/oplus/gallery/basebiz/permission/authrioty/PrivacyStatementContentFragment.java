package com.oplus.gallery.basebiz.permission.authrioty;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.j2i;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.o2i;
import com.oplus.aiunit.vision.p2i;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.qxi;
import com.oplus.aiunit.vision.rg0;
import com.oplus.aiunit.vision.umn;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyStatementContentFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/basebiz/permission/authrioty/PrivacyStatementContentFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "<init>", "()V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPrivacyStatementContentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyStatementContentFragment.kt\ncom/oplus/gallery/basebiz/permission/authrioty/PrivacyStatementContentFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,370:1\n260#2:371\n260#2:372\n260#2:373\n260#2:374\n315#2:375\n329#2,4:376\n316#2:380\n*S KotlinDebug\n*F\n+ 1 PrivacyStatementContentFragment.kt\ncom/oplus/gallery/basebiz/permission/authrioty/PrivacyStatementContentFragment\n*L\n171#1:371\n173#1:372\n198#1:373\n230#1:374\n256#1:375\n256#1:376,4\n256#1:380\n*E\n"})
/* loaded from: classes8.dex */
public class PrivacyStatementContentFragment extends BaseFragment {
    public static final /* synthetic */ int X = 0;
    public umn<View> C;
    public umn<View> D;
    public View E;
    public View F;
    public View G;
    public TextView H;
    public TextView O;
    public COUIButton P;
    public TextView Q;
    public final Lazy R = LazyKt.lazy(c.INSTANCE);
    public final Lazy S = LazyKt.lazy(new d(this));
    public final Lazy T = LazyKt.lazy(new b(this));
    public final Lazy U = LazyKt.lazy(new a(this));
    public final Lazy V = LazyKt.lazy(new e(this));
    public final j2i W = new j2i(this);

    /* compiled from: PrivacyStatementContentFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<n2l> {
        final /* synthetic */ PrivacyStatementContentFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PrivacyStatementContentFragment privacyStatementContentFragment) {
            super(0);
            this.this$0 = privacyStatementContentFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(PrivacyStatementContentFragment privacyStatementContentFragment) {
            Intrinsics.checkNotNullParameter(privacyStatementContentFragment, "this$0");
            int i = PrivacyStatementContentFragment.X;
            privacyStatementContentFragment.getClass();
        }

        @Override // kotlin.jvm.functions.Function0
        public final n2l invoke() {
            return new n2l(R$string.authorizing_privacy_full_statement_v6, new int[]{R$string.authorizing_basic_functions}, new n2l.a[]{new o2i(this.this$0)}, 8);
        }
    }

    /* compiled from: PrivacyStatementContentFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PrivacyStatementContentFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PrivacyStatementContentFragment privacyStatementContentFragment) {
            super(0);
            this.this$0 = privacyStatementContentFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = this.this$0.getContext();
            if (context == null) {
                return Boolean.TRUE;
            }
            PrivacyStatementContentFragment privacyStatementContentFragment = this.this$0;
            return Boolean.valueOf(ps7.e(context, (String) privacyStatementContentFragment.S.getValue(), (String) privacyStatementContentFragment.S.getValue()));
        }
    }

    /* compiled from: PrivacyStatementContentFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: PrivacyStatementContentFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ PrivacyStatementContentFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PrivacyStatementContentFragment privacyStatementContentFragment) {
            super(0);
            this.this$0 = privacyStatementContentFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(com.oplus.gallery.foundation.util.R$string.sys_feature_product_light_h, this.this$0.getContext());
        }
    }

    /* compiled from: PrivacyStatementContentFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<n2l> {
        final /* synthetic */ PrivacyStatementContentFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PrivacyStatementContentFragment privacyStatementContentFragment) {
            super(0);
            this.this$0 = privacyStatementContentFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(PrivacyStatementContentFragment privacyStatementContentFragment) {
            Intrinsics.checkNotNullParameter(privacyStatementContentFragment, "this$0");
            int i = PrivacyStatementContentFragment.X;
            privacyStatementContentFragment.getClass();
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1(PrivacyStatementContentFragment privacyStatementContentFragment) {
            Intrinsics.checkNotNullParameter(privacyStatementContentFragment, "this$0");
            int i = PrivacyStatementContentFragment.X;
            privacyStatementContentFragment.getClass();
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2(PrivacyStatementContentFragment privacyStatementContentFragment) {
            Intrinsics.checkNotNullParameter(privacyStatementContentFragment, "this$0");
            int i = PrivacyStatementContentFragment.X;
            privacyStatementContentFragment.getClass();
        }

        @Override // kotlin.jvm.functions.Function0
        public final n2l invoke() {
            PrivacyStatementContentFragment privacyStatementContentFragment = this.this$0;
            int i = PrivacyStatementContentFragment.X;
            if (!((Boolean) privacyStatementContentFragment.R.getValue()).booleanValue()) {
                return new n2l(R$string.authorizing_check_details_msg_1, new int[]{R$string.authorizing_user_agreement}, new n2l.a[]{new rg0(this.this$0, 1)}, 8);
            }
            int i2 = R$string.authorizing_check_details_msg_2;
            int[] iArr = {R$string.authorizing_privacy_policy, R$string.authorizing_user_agreement};
            PrivacyStatementContentFragment privacyStatementContentFragment2 = this.this$0;
            return new n2l(i2, iArr, new n2l.a[]{new p2i(privacyStatementContentFragment2), new q2i(privacyStatementContentFragment2, 0)}, 8);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0193, code lost:
        if (com.oplus.aiunit.vision.ogj.l(r14) != false) goto L_0x01a1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G2(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r14) {
        /*
        // Method dump skipped, instructions count: 616
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment.G2(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        View view2 = this.v;
        if (view2 != null) {
            View findViewById = view2.findViewById(R$id.content_vertical);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.C = new umn<>((ViewStub) findViewById);
            View findViewById2 = view2.findViewById(R$id.content_horizontal);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.D = new umn<>((ViewStub) findViewById2);
        }
        G2(k());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.privacy_statement_content_wrapper;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        G2(bVar);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        View view = this.F;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this.W);
        }
    }
}
