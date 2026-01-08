package com.oplus.gallery.basebiz.uikit.activity;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewStub;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.lm2;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.qt;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.v7j;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.z7j;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes8.dex */
public class PermissionsGuideActivity extends BaseActivity {
    public static final /* synthetic */ int F = 0;
    public PermissionEmptyView C;
    public int D;
    public boolean A = false;
    public boolean B = false;
    public final a E = new a();

    /* loaded from: classes8.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String str;
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = "";
            }
            kg8.e("PermissionGuideActivity", "onReceive, action = " + str, null);
            if ("android.intent.action.SCREEN_OFF".equals(str)) {
                int i = PermissionsGuideActivity.F;
                PermissionsGuideActivity permissionsGuideActivity = PermissionsGuideActivity.this;
                if (permissionsGuideActivity.A && !permissionsGuideActivity.isFinishing() && !skh.c()) {
                    kg8.d("PermissionGuideActivity", "tryFinish");
                    permissionsGuideActivity.finish();
                }
            }
        }
    }

    /* loaded from: classes8.dex */
    public class b extends KeyguardManager.KeyguardDismissCallback {
        public b() {
        }

        @Override // android.app.KeyguardManager.KeyguardDismissCallback
        public final void onDismissSucceeded() {
            super.onDismissSucceeded();
            kg8.d("PermissionGuideActivity", "onDismissSucceeded, go info page.");
            int i = PermissionsGuideActivity.F;
            PermissionsGuideActivity.this.j0();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        kg8.d("PermissionGuideActivity", "finish");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new ape(this);
    }

    public final void i0() {
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService("keyguard");
        if (!this.A || keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
            j0();
        } else {
            keyguardManager.requestDismissKeyguard(this, new b());
        }
    }

    public final void j0() {
        int i = this.D;
        if (i == 0) {
            z7j.b(this, owe.a(this));
        } else if (i == 1) {
            String[] strArr = z7j.f12874a;
            Intent intent = new Intent();
            intent.setAction("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent.setData(Uri.parse("package:" + getPackageName()));
            intent.setPackage("com.android.settings");
            startActivity(intent);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = this.D;
        y41 y41 = y41.f12395a;
        if (i == 0) {
            if (!z7j.d(this)) {
                nt ntVar = nt.f7752a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new qt(null), 2, null);
                return;
            }
        } else if (i == 1) {
            v7j.f11127a = false;
            if (!z7j.c()) {
                nt ntVar2 = nt.f7752a;
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new qt(null), 2, null);
                return;
            }
        }
        a0();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        int i2;
        int i3;
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_permission_guide);
        int d = p7b.d(0, getIntent(), "key_permission_guide_type");
        this.D = d;
        if (d == 0 || d == 1) {
            PermissionEmptyView permissionEmptyView = (PermissionEmptyView) ((ViewStub) findViewById(R$id.empty_view_for_storage)).inflate().findViewById(R$id.empty_page_view);
            this.C = permissionEmptyView;
            int i4 = this.D;
            if (i4 == 0) {
                i = R$string.authorizing_setting_subTitle;
            } else if (i4 == 1) {
                i = R$string.authorizing_setting_subTitle_look_all_file;
            } else {
                i = com.oplus.gallery.basebiz.R$string.base_permission_lack_storage;
            }
            permissionEmptyView.setTitleText(getString(i));
            PermissionEmptyView permissionEmptyView2 = this.C;
            int i5 = this.D;
            if (i5 == 0) {
                i2 = R$string.authorizing_setting_description_manage_media_content;
            } else if (i5 == 1) {
                i2 = R$string.authorizing_setting_description_need_photo_video_manager;
            } else {
                i2 = com.oplus.gallery.basebiz.R$string.base_permission_request_storage_statement;
            }
            permissionEmptyView2.setSubtitleText(getString(i2));
            PermissionEmptyView permissionEmptyView3 = this.C;
            int i6 = this.D;
            if (i6 == 0) {
                i3 = com.oplus.gallery.basebiz.R$string.base_permission_setting;
            } else if (i6 == 1) {
                i3 = com.oplus.gallery.basebiz.R$string.base_all_file_permission_open;
            } else {
                i3 = com.oplus.gallery.basebiz.R$string.base_permission_setting;
            }
            permissionEmptyView3.setActionText(getString(i3));
            int i7 = this.D;
            if (i7 == 0) {
                this.C.setImageRes(R$drawable.authority_photo_video_icon);
            } else if (i7 == 1) {
                this.C.setImageRes(R$drawable.authority_photo_video_find_all_file_icon);
            }
            this.C.setOnButtonClickListener(new km2(this, 1));
        } else {
            ((COUIEmptyStateView) ((ViewStub) findViewById(R$id.empty_view_for_save)).inflate().findViewById(R$id.empty_view)).setOnButtonClickListener(new lm2(this, 1));
        }
        this.A = p7b.b("from_camera_keyguard", false, getIntent());
        k3c.a(new StringBuilder("onCreate: mIsFromCameraKeyguard = "), this.A, "PermissionGuideActivity", null);
        if (this.A) {
            setShowWhenLocked(true);
            this.B = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            nf2.f7573a.getClass();
            nf2.h(this, this.E, intentFilter);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        kg8.e("PermissionGuideActivity", "onDestroy", null);
        if (this.B) {
            nf2.f7573a.getClass();
            nf2.i(this, this.E);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        kg8.d("PermissionGuideActivity", "onPause");
        v7j.f11127a = false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        int i = this.D;
        if (i == 0) {
            if (z7j.d(this)) {
                kg8.d("PermissionGuideActivity", "onResume, return from setting and get base runtime permission");
                setResult(AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
                finish();
            }
        } else if (i == 1 && z7j.c()) {
            kg8.d("PermissionGuideActivity", "onResume, hasManageExternalStorage true ");
            if (r8j.b(this, null, "key_show_manager_external_guide", false)) {
                r8j.h(this, null, "key_show_manager_external_guide", false);
            }
            setResult(AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        kg8.e("PermissionGuideActivity", "onStop", null);
        if (this.A && !isFinishing() && !skh.c()) {
            kg8.d("PermissionGuideActivity", "tryFinish");
            finish();
        }
    }
}
