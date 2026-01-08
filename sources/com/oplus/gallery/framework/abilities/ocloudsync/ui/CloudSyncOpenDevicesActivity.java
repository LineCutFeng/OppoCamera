package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncOpenDevicesActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncOpenDevicesActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSyncOpenDevicesActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncOpenDevicesActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncOpenDevicesActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,46:1\n27#2,11:47\n*S KotlinDebug\n*F\n+ 1 CloudSyncOpenDevicesActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncOpenDevicesActivity\n*L\n34#1:47,11\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSyncOpenDevicesActivity extends BasePermissionsActivity {
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new tgd(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_fragment_layout);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        int i = R$id.settingContent;
        CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment = new CloudSyncOpenDevicesFragment();
        cloudSyncOpenDevicesFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, cloudSyncOpenDevicesFragment);
        beginTransaction.commit();
    }
}
