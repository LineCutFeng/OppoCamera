package com.oplus.gallery.settingpage;

import android.content.res.Configuration;
import android.widget.ScrollView;
import androidx.core.view.WindowInsetsCompat;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.tim;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.dialog.ui.DialogSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThirdPartyInfoSharingActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/ThirdPartyInfoSharingActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nThirdPartyInfoSharingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdPartyInfoSharingActivity.kt\ncom/oplus/gallery/settingpage/ThirdPartyInfoSharingActivity\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,221:1\n29#2:222\n81#3:223\n*S KotlinDebug\n*F\n+ 1 ThirdPartyInfoSharingActivity.kt\ncom/oplus/gallery/settingpage/ThirdPartyInfoSharingActivity\n*L\n113#1:222\n113#1:223\n*E\n"})
/* loaded from: classes10.dex */
public final class ThirdPartyInfoSharingActivity extends BaseActivity {
    public static final /* synthetic */ int E = 0;
    public tim A;
    public boolean B;
    public final Lazy C = LazyKt.lazy(new a(this));
    public final Lazy D = LazyKt.lazy(new b(this));

    /* compiled from: ThirdPartyInfoSharingActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<COUIPrivacyPolicyView> {
        final /* synthetic */ ThirdPartyInfoSharingActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity) {
            super(0);
            this.this$0 = thirdPartyInfoSharingActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIPrivacyPolicyView invoke() {
            return (COUIPrivacyPolicyView) this.this$0.findViewById(R$id.privacy_policy);
        }
    }

    /* compiled from: ThirdPartyInfoSharingActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ScrollView> {
        final /* synthetic */ ThirdPartyInfoSharingActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity) {
            super(0);
            this.this$0 = thirdPartyInfoSharingActivity;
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
        boolean z = true;
        if (W()) {
            i = getResources().getDimensionPixelSize(R$dimen.setting_privacy_policy_container_padding_bottom);
        } else {
            i = getResources().getDimensionPixelSize(R$dimen.setting_privacy_policy_container_padding_bottom) + i1(true);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.setting_privacy_policy_container_padding_left);
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        COUIPrivacyPolicyView cOUIPrivacyPolicyView = (COUIPrivacyPolicyView) value;
        DialogSizeForm.a aVar = DialogSizeForm.Companion;
        AppUiResponder.b k = k();
        aVar.getClass();
        if (DialogSizeForm.a.a(k) != DialogSizeForm.MEDIUM_SCREEN_BROAD) {
            z = false;
        }
        if (z) {
            cOUIPrivacyPolicyView.setPadding(dimensionPixelSize, cOUIPrivacyPolicyView.getPaddingTop(), dimensionPixelSize, i);
        } else {
            cOUIPrivacyPolicyView.setPadding(cOUIPrivacyPolicyView.getPaddingLeft(), cOUIPrivacyPolicyView.getPaddingTop(), cOUIPrivacyPolicyView.getPaddingRight(), i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        Configuration configuration = getWindow().getDecorView().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        if (v28.b(configuration)) {
            return new tgd(this);
        }
        return new ape(this);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, android.content.res.Resources$Theme] */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x017b, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.getString(com.oplus.gallery.settingpage.R$string.pip_third_party_sdk_name_001), r11[r15]) != false) goto L_0x018e;
     */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r36) {
        /*
        // Method dump skipped, instructions count: 582
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.ThirdPartyInfoSharingActivity.onCreate(android.os.Bundle):void");
    }
}
