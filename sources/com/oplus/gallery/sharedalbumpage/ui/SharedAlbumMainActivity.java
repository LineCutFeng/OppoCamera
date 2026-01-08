package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMainActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumMainActivity extends BasePermissionsActivity {
    public boolean C;

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (bundle != null) {
            z = bundle.getBoolean("is_config_change", false);
        } else {
            z = false;
        }
        this.C = z;
        setContentView(R$layout.activity_shared_album_main);
        if (this.C) {
            this.C = false;
            Intent intent = getIntent();
            if (intent != null) {
                intent.removeExtra("bundle_is_choose");
                intent.removeExtra("bundle_current_album");
                intent.putExtra("bundle_main_tab", 0);
            }
        }
        r0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        r0();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_config_change", isChangingConfigurations());
    }

    public final void r0() {
        Bundle bundle;
        String name = SharedAlbumMainFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        u(1, name);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i = R$id.base_fragment_container;
        pkh pkh = new pkh("router://shared_album/main_fragment");
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        } else {
            bundle = null;
        }
        Intrinsics.checkNotNull(supportFragmentManager);
        i58.e(supportFragmentManager, null, i, pkh, null, null, bundle, this, true, null, 1, 281);
    }
}
