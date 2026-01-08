package com.oplus.gallery.settingpage;

import android.content.Context;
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
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.byh;
import com.oplus.aiunit.vision.cyh;
import com.oplus.aiunit.vision.dyh;
import com.oplus.aiunit.vision.eyh;
import com.oplus.aiunit.vision.fyh;
import com.oplus.aiunit.vision.gyh;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hyh;
import com.oplus.aiunit.vision.iyh;
import com.oplus.aiunit.vision.jyh;
import com.oplus.aiunit.vision.kyh;
import com.oplus.aiunit.vision.lyh;
import com.oplus.aiunit.vision.mk2;
import com.oplus.aiunit.vision.myh;
import com.oplus.aiunit.vision.nyh;
import com.oplus.aiunit.vision.oyh;
import com.oplus.aiunit.vision.tim;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.zk2;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.settingpage.PrivacyPolicyActivity;
import com.support.appcompat.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPolicyActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/PrivacyPolicyActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PrivacyPolicyActivity extends BaseActivity {
    public static final /* synthetic */ int D = 0;
    public tim A;
    public final Lazy B = LazyKt.lazy(new b(this));
    public final Lazy C = LazyKt.lazy(new c(this));

    /* compiled from: PrivacyPolicyActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends ape {
        public final /* synthetic */ PrivacyPolicyActivity c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PrivacyPolicyActivity privacyPolicyActivity) {
            super(privacyPolicyActivity);
            this.c = privacyPolicyActivity;
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void n() {
            super.n();
            this.c.y(0);
        }
    }

    /* compiled from: PrivacyPolicyActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<COUIPrivacyPolicyView> {
        final /* synthetic */ PrivacyPolicyActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PrivacyPolicyActivity privacyPolicyActivity) {
            super(0);
            this.this$0 = privacyPolicyActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIPrivacyPolicyView invoke() {
            return (COUIPrivacyPolicyView) this.this$0.findViewById(R$id.privacy_policy);
        }
    }

    /* compiled from: PrivacyPolicyActivity.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<ScrollView> {
        final /* synthetic */ PrivacyPolicyActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PrivacyPolicyActivity privacyPolicyActivity) {
            super(0);
            this.this$0 = privacyPolicyActivity;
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
        return new a(this);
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
        cOUIToolbar.setNavigationOnClickListener(new mk2(this, 1));
        View findViewById = findViewById(R$id.appbar_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.A = new tim(findViewById);
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ScrollView) value).setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.sxh
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                int i5 = PrivacyPolicyActivity.D;
                PrivacyPolicyActivity privacyPolicyActivity = PrivacyPolicyActivity.this;
                Intrinsics.checkNotNullParameter(privacyPolicyActivity, "this$0");
                tim tim = privacyPolicyActivity.A;
                if (tim != null) {
                    tim.a(i2);
                }
            }
        });
        Object value2 = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        COUIPrivacyPolicyView cOUIPrivacyPolicyView = (COUIPrivacyPolicyView) value2;
        View rootView = cOUIPrivacyPolicyView.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        byh byh = new byh(this, rootView);
        Intrinsics.checkNotNullParameter(cOUIPrivacyPolicyView, "privacyPolicyView");
        Context context = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        zk2.l(cOUIPrivacyPolicyView, new kyh(context));
        zk2.i(cOUIPrivacyPolicyView, new lyh(context, byh));
        zk2.i(cOUIPrivacyPolicyView, new myh(context));
        zk2.i(cOUIPrivacyPolicyView, new nyh(context));
        Context context2 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new gyh(byh, context2));
        Context context3 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new oyh(context3));
        Context context4 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new jyh(context4, byh));
        Context context5 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new eyh(context5));
        Context context6 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new dyh(context6));
        Context context7 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new iyh(context7));
        Context context8 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new hyh(context8));
        Context context9 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new cyh(context9));
        Context context10 = cOUIPrivacyPolicyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        zk2.i(cOUIPrivacyPolicyView, new fyh(context10, byh));
    }
}
