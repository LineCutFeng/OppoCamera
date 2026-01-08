package com.oplus.gallery.sharepage;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.et8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q72;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tt;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ScreenShotShareActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/ScreenShotShareActivity;", "Lcom/oplus/gallery/sharepage/GalleryShareActivity;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ScreenShotShareActivity extends GalleryShareActivity {

    /* compiled from: ScreenShotShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initializeByIntent, cta dialog showing";
        }
    }

    /* compiled from: ScreenShotShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initializeByIntent, has call initializeByIntent, return";
        }
    }

    /* compiled from: ScreenShotShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "darkMode changed, shareContentView fallbackToDefaultBackground";
        }
    }

    @Override // com.oplus.gallery.sharepage.GalleryShareActivity, android.app.Activity
    public final void finish() {
        if (!isFinishing() && !isDestroyed()) {
            super.finish();
        }
    }

    @Override // com.oplus.gallery.sharepage.GalleryShareActivity, com.oplus.gallery.sharepage.view.BasePermissionBindingActivity, com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        q72 q72;
        super.onCreate(bundle);
        if (bundle != null && COUIDarkModeUtil.isNightMode(this) != bundle.getBoolean("isDarkMode")) {
            ShareViewBinding shareViewBinding = (ShareViewBinding) this.C;
            if (!(shareViewBinding == null || (q72 = shareViewBinding.h0) == null)) {
                q72.e = true;
            }
            kg8.c("ScreenShotShareActivity", 3, c.INSTANCE);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        recreate();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("isDarkMode", COUIDarkModeUtil.isNightMode(this));
    }

    @Override // com.oplus.gallery.sharepage.GalleryShareActivity
    public final void t0() {
        if (CTAHelper.j()) {
            kg8.c("ScreenShotShareActivity", 5, a.INSTANCE);
        } else if (this.P) {
            kg8.c("ScreenShotShareActivity", 5, b.INSTANCE);
        } else {
            this.P = true;
            if (!getPackageName().equals(tt.b(this))) {
                tt.e(this);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.f(Dispatchers.INSTANCE), null, new et8(this, null), 2, null);
        }
    }
}
