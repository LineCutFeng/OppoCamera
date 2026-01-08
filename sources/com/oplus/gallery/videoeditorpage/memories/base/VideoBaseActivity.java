package com.oplus.gallery.videoeditorpage.memories.base;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.bcn;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.ccn;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.jhd;
import com.oplus.aiunit.vision.joj;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.si7;
import com.oplus.aiunit.vision.v7j;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w7j;
import com.oplus.aiunit.vision.wn4;
import com.oplus.aiunit.vision.xw1;
import com.oplus.aiunit.vision.y7j;
import com.oplus.aiunit.vision.ypc;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zta;
import com.oplus.aiunit.vision.ztc;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.activity.PermissionsGuideActivity;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity;
import java.util.Arrays;
import java.util.concurrent.FutureTask;

/* loaded from: classes11.dex */
public abstract class VideoBaseActivity extends BaseActivity implements ypc.a {
    public static final /* synthetic */ int P = 0;
    public boolean A = true;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public joj H = null;
    public FutureTask<?> O = null;

    /* loaded from: classes11.dex */
    public class a implements y7j {
        public a() {
        }
    }

    public static void i0(VideoBaseActivity videoBaseActivity, boolean z) {
        videoBaseActivity.getClass();
        z7j.b = false;
        r8j.h(zt4.f13129a, null, "pref_runtime_permission_alert_first_show", z7j.e());
        vid.h(z);
        r8j.h(videoBaseActivity, null, "use_network_remind", z);
        videoBaseActivity.onResume();
    }

    @Override // androidx.core.app.ComponentActivity, com.oplus.aiunit.vision.ypc.a
    public final void M0() {
        kg8.d("VideoBaseActivity", "limitNow");
        this.B = true;
        finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean g0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        return getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    public abstract void j0();

    public final void m0() {
        kg8.e("VideoBaseActivity", "onPermissionResult: ", null);
        if (this.E && !z7j.d(this)) {
            kg8.e("VideoBaseActivity", "onPermissionResult, mHasGoInfoPage = true, permission not granted, finish.", null);
            finish();
        }
        if (z7j.d(this)) {
            this.A = true;
            kg8.d("VideoBaseActivity", "onPermissionEnable");
            if (!this.C) {
                this.C = true;
                k0();
                o0();
            }
        } else {
            boolean d = z7j.d(this);
            k3c.a(ddo.a("checkPermission, isNecessaryPermissionGranted = ", d, ", mIsExportPermissionDialogShowing = "), this.F, "VideoBaseActivity", null);
            if (this.F) {
                kg8.e("VideoBaseActivity", "checkPermission, mIsExportPermissionDialogShowing return.", null);
            } else if (!d && !this.D) {
                kg8.e("VideoBaseActivity", "checkPermission, requestPermissions storage", null);
                this.D = true;
                qi8.d("requestPermissions");
                String[] a2 = z7j.a(this);
                if (!(a2 == null || a2.length == 0)) {
                    requestPermissions(a2, 0);
                    qi8.g();
                }
            } else if (d && !this.D) {
                kg8.e("VideoBaseActivity", "checkPermission, requestPermissions READ_PHONE_STATE", null);
                this.D = true;
            }
        }
        if (!isFinishing() && !isDestroyed() && !this.F && !this.G && z7j.d(this)) {
            joj b = v7j.b(this, false, this.H, new ccn(this));
            this.H = b;
            if (b != null) {
                this.G = true;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        hx2.b("onActivityResult: requestCode = ", i, "VideoBaseActivity");
        super.onActivityResult(i, i2, intent);
        if (i == 133) {
            this.D = false;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        mz4.c(new StringBuilder("onConfigurationChanged, mHasPermission="), this.A, "VideoBaseActivity");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CpuFrequencyManager.a(CpuFrequencyManager.Action.ACTIVITY_START, 1000);
        super.onCreate(bundle);
        zta.c().d = O();
        kg8.e("VideoBaseActivity", "onCreate", null);
        if (!ps7.h() && z7j.e()) {
            this.F = true;
            new si7(this, new bcn(this)).c();
        }
        this.A = z7j.d(this);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        j0();
        if (this.A) {
            this.C = true;
            k0();
        }
        ResourceUtils.f();
        jhd a2 = jhd.a();
        this.O = (FutureTask) a2.f5898a.submit(new wn4(this, 7));
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        jhd a2 = jhd.a();
        a2.f5898a.remove(this.O);
        zta c = zta.c();
        xw1.a(c.b);
        xw1.a(c.c);
        c.f12295a.clear();
        c.f.removeCallbacksAndMessages(null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        mz4.c(new StringBuilder("onPause, mHasPermission="), this.A, "VideoBaseActivity");
        if (this.A) {
            l0();
        }
        this.G = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        String[] strArr2 = z7j.f12874a;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = true;
                break;
            } else if (iArr[i2] != 0) {
                z = false;
                break;
            } else {
                i2++;
            }
        }
        StringBuilder a2 = be8.a("onRequestPermissionsResult, requestCode = ", i, ", permissions = ");
        a2.append(Arrays.toString(strArr));
        a2.append(", grantResults = ");
        a2.append(Arrays.toString(iArr));
        kg8.F("VideoBaseActivity", a2.toString());
        if (strArr != null && strArr.length != 0) {
            if (i != 0) {
                if (i == 1) {
                    if (z) {
                        this.D = false;
                        kg8.d("VideoBaseActivity", "onPermissionEnable");
                        if (!this.C) {
                            this.C = true;
                            k0();
                            o0();
                            return;
                        }
                        return;
                    }
                    this.D = true;
                    a aVar = new a();
                    if (!isFinishing() && !isDestroyed()) {
                        er4.a aVar2 = new er4.a(this);
                        int i3 = R$string.base_permission_setting;
                        w7j w7j = new DialogInterface.OnClickListener(aVar) { // from class: com.oplus.aiunit.vision.w7j

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ y7j f11593a;

                            {
                                this.f11593a = r1;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i4) {
                                VideoBaseActivity videoBaseActivity = VideoBaseActivity.this;
                                videoBaseActivity.E = true;
                                z7j.b(videoBaseActivity, "android.permission.READ_PHONE_STATE");
                            }
                        };
                        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar2.f8573a;
                        cOUIAlertDialogBuilder.setPositiveButton(i3, (DialogInterface.OnClickListener) w7j);
                        cOUIAlertDialogBuilder.setNegativeButton(R$string.base_permission_statement_cancel, (DialogInterface.OnClickListener) new ztc(aVar, 1));
                        cOUIAlertDialogBuilder.setMessage(R$string.base_permission_request_read_photo_state_statement);
                        aVar2.i(R$string.base_permission_request_read_photo_state);
                        aVar2.e(false);
                        aVar2.h(new DialogInterface.OnKeyListener(aVar) { // from class: com.oplus.aiunit.vision.x7j

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ y7j f12004a;

                            {
                                this.f12004a = r1;
                            }

                            @Override // android.content.DialogInterface.OnKeyListener
                            public final boolean onKey(DialogInterface dialogInterface, int i4, KeyEvent keyEvent) {
                                if (i4 != 4 || keyEvent.getAction() != 0) {
                                    return false;
                                }
                                dialogInterface.dismiss();
                                VideoBaseActivity.this.finish();
                                return false;
                            }
                        });
                        aVar2.a().k();
                    }
                }
            } else if (z) {
                this.D = false;
                e01.f().v();
                m0();
            } else {
                this.D = true;
                startActivityForResult(new Intent(this, PermissionsGuideActivity.class), AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
            }
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        mz4.c(new StringBuilder("onRestart, mHasPermission="), this.A, "VideoBaseActivity");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        kg8.e("VideoBaseActivity", "onResume, mHasPermission=" + this.A, null);
        m0();
        if (this.A) {
            n0();
        }
        ResourceUtils.f();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        mz4.c(new StringBuilder("onStart, mHasPermission="), this.A, "VideoBaseActivity");
        if (this.A) {
            o0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        mz4.c(new StringBuilder("onStop, mHasPermission="), this.A, "VideoBaseActivity");
        if (this.A) {
            p0();
        }
    }

    public void k0() {
    }

    public void l0() {
    }

    public void n0() {
    }

    public void o0() {
    }

    public void p0() {
    }
}
