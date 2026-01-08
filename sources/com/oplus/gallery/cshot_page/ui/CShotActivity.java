package com.oplus.gallery.cshot_page.ui;

import android.app.KeyguardManager;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cn2;
import com.oplus.aiunit.vision.dn2;
import com.oplus.aiunit.vision.ft;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.zya;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CShotActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cshot_page/ui/CShotActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
/* loaded from: classes8.dex */
public final class CShotActivity extends BaseActivity {

    /* compiled from: CShotActivity.kt */
    /* loaded from: classes8.dex */
    public static final class a extends zya {
        public final /* synthetic */ CShotActivity b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CShotActivity cShotActivity) {
            super(cShotActivity);
            this.b = cShotActivity;
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void n() {
            super.n();
            CShotActivity cShotActivity = this.b;
            cShotActivity.y(0);
            cShotActivity.f13991a.f14016a.b.d(2);
            cShotActivity.t();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R$anim.business_lib_close_slide_enter_no_alpha, R$anim.business_lib_close_slide_exit_no_alpha);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        KeyguardManager keyguardManager;
        boolean z;
        super.onCreate(bundle);
        int a2 = ft.a(p7b.d(2, getIntent(), "init_screen_orientation"));
        kg8.i("BaseActivity", new cn2(this, a2), 2);
        if (getRequestedOrientation() != a2) {
            setRequestedOrientation(a2);
        }
        f0();
        this.e = StringsKt__StringsJVMKt.equals("from_camera", p7b.g(getIntent(), "media-from"), true);
        Object systemService = getSystemService("keyguard");
        if (systemService instanceof KeyguardManager) {
            keyguardManager = (KeyguardManager) systemService;
        } else {
            keyguardManager = null;
        }
        if (keyguardManager != null) {
            z = keyguardManager.isKeyguardLocked();
        } else {
            z = false;
        }
        this.f = z;
        StringBuilder sb = new StringBuilder("isFromCamera ");
        sb.append(this.e);
        sb.append(", isDisplayOnLock ");
        k3c.a(sb, this.f, "BaseActivity", null);
        if (this.e && this.f) {
            setShowWhenLocked(true);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        i58.f(supportFragmentManager, null, R$id.base_fragment_container, CShotFragment.class, null, null, getIntent().getExtras(), this, null, 793);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        boolean z = false;
        boolean e = bq4.e("is_multi_display", false, 6);
        boolean c = yt4.c(this);
        if (!e || c) {
            z = true;
        }
        if (!z) {
            kg8.i("BaseActivity", dn2.INSTANCE, 2);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.e && this.f && !skh.c()) {
            kg8.e("BaseActivity", "screen off in keyguard, finish.", null);
            finish();
        }
    }
}
