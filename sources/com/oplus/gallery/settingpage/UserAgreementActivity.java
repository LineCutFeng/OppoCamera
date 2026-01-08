package com.oplus.gallery.settingpage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.R;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.aiunit.vision.a3i;
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.b3i;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c3i;
import com.oplus.aiunit.vision.d3i;
import com.oplus.aiunit.vision.e3i;
import com.oplus.aiunit.vision.g3i;
import com.oplus.aiunit.vision.h3i;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i3i;
import com.oplus.aiunit.vision.j3i;
import com.oplus.aiunit.vision.k3i;
import com.oplus.aiunit.vision.l3i;
import com.oplus.aiunit.vision.m3i;
import com.oplus.aiunit.vision.n3i;
import com.oplus.aiunit.vision.o3i;
import com.oplus.aiunit.vision.p3i;
import com.oplus.aiunit.vision.tim;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y2i;
import com.oplus.aiunit.vision.z2i;
import com.oplus.aiunit.vision.zaf;
import com.oplus.aiunit.vision.zk2;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.settingpage.UserAgreementActivity;
import com.support.appcompat.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UserAgreementActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/UserAgreementActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class UserAgreementActivity extends BaseActivity {
    public static final /* synthetic */ int D = 0;
    public tim A;
    public final Lazy B = LazyKt.lazy(new a(this));
    public final Lazy C = LazyKt.lazy(new b(this));

    /* compiled from: UserAgreementActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<COUIPrivacyPolicyView> {
        final /* synthetic */ UserAgreementActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(UserAgreementActivity userAgreementActivity) {
            super(0);
            this.this$0 = userAgreementActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIPrivacyPolicyView invoke() {
            return (COUIPrivacyPolicyView) this.this$0.findViewById(R$id.privacy_policy);
        }
    }

    /* compiled from: UserAgreementActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ScrollView> {
        final /* synthetic */ UserAgreementActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(UserAgreementActivity userAgreementActivity) {
            super(0);
            this.this$0 = userAgreementActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ScrollView invoke() {
            return (ScrollView) this.this$0.findViewById(R$id.privacy_scrollview);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        int i;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        if (W()) {
            i = getResources().getDimensionPixelSize(R$dimen.setting_privacy_policy_container_padding_bottom);
        } else {
            i = getResources().getDimensionPixelSize(R$dimen.setting_privacy_policy_container_padding_bottom) + i1(true);
        }
        Object value = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        COUIPrivacyPolicyView cOUIPrivacyPolicyView = (COUIPrivacyPolicyView) value;
        cOUIPrivacyPolicyView.setPadding(cOUIPrivacyPolicyView.getPaddingLeft(), cOUIPrivacyPolicyView.getPaddingTop(), cOUIPrivacyPolicyView.getPaddingRight(), i);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new ape(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewParent viewParent;
        super.onCreate(bundle);
        setContentView(R$layout.setting_privacy_policy_activity_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.root_view);
        ViewGroup viewGroup = null;
        if (linearLayout != null) {
            viewParent = linearLayout.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        }
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
        cOUIToolbar.setNavigationContentDescription(R.string.abc_action_bar_up_description);
        cOUIToolbar.setNavigationIcon(R$drawable.coui_back_arrow);
        cOUIToolbar.setNavigationOnClickListener(new zaf(this, 3));
        View findViewById = findViewById(R$id.appbar_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.A = new tim(findViewById);
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ScrollView) value).setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.o8n
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                int i5 = UserAgreementActivity.D;
                UserAgreementActivity userAgreementActivity = UserAgreementActivity.this;
                Intrinsics.checkNotNullParameter(userAgreementActivity, "this$0");
                tim tim = userAgreementActivity.A;
                if (tim != null) {
                    tim.a(i2);
                }
            }
        });
        Lazy lazy = this.B;
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        COUIPrivacyPolicyView cOUIPrivacyPolicyView = (COUIPrivacyPolicyView) value2;
        p3i p3i = new p3i();
        Object value3 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        COUIPrivacyPolicyView cOUIPrivacyPolicyView2 = (COUIPrivacyPolicyView) value3;
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter(cOUIPrivacyPolicyView2, "privacyPolicyView");
        bq4.e("is_show_special_company_name", false, 6);
        p3i.f8328a = bq4.e("is_realme_brand", false, 6);
        zk2.l(cOUIPrivacyPolicyView2, new k3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new l3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new m3i(this, p3i));
        zk2.i(cOUIPrivacyPolicyView2, new d3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new o3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new j3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new b3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new a3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new g3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new e3i(this, p3i));
        zk2.i(cOUIPrivacyPolicyView2, new y2i(this));
        zk2.i(cOUIPrivacyPolicyView2, new c3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new h3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new z2i(this));
        zk2.i(cOUIPrivacyPolicyView2, new n3i(this));
        zk2.i(cOUIPrivacyPolicyView2, new i3i(this, p3i));
    }
}
