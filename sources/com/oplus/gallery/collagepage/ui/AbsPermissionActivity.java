package com.oplus.gallery.collagepage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.si7;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.txh;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.xnh;
import com.oplus.aiunit.vision.z7j;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.activity.PermissionsGuideActivity;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class AbsPermissionActivity extends BaseActivity {
    public static final /* synthetic */ int C = 0;
    public boolean A = false;
    public boolean B = false;

    /* loaded from: classes8.dex */
    public class a implements txh {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.txh
        public final void b() {
            kg8.d("AbsPermissionActivity", "onPermittedAccessMedia: ");
        }

        @Override // com.oplus.aiunit.vision.txh
        public final void c() {
            kg8.d("AbsPermissionActivity", "onDialogShow: ");
        }

        @Override // com.oplus.aiunit.vision.txh
        public final void d(DialogInterface dialogInterface) {
            int i = AbsPermissionActivity.C;
            ((Handler) AbsPermissionActivity.this.k.getValue()).postDelayed(new xnh(1, this, dialogInterface), 100);
        }

        @Override // com.oplus.aiunit.vision.txh
        public final void e() {
            AbsPermissionActivity absPermissionActivity = AbsPermissionActivity.this;
            absPermissionActivity.A = false;
            AbsPermissionActivity.i0(absPermissionActivity, true);
        }

        @Override // com.oplus.aiunit.vision.txh
        public final void onCanceled() {
            AbsPermissionActivity absPermissionActivity = AbsPermissionActivity.this;
            absPermissionActivity.A = false;
            AbsPermissionActivity.i0(absPermissionActivity, false);
        }
    }

    public static void i0(AbsPermissionActivity absPermissionActivity, boolean z) {
        absPermissionActivity.getClass();
        qi8.d("AbsPermissionActivity#checkPermission");
        z7j.b = false;
        r8j.h(absPermissionActivity.getApplicationContext(), null, "pref_runtime_permission_alert_first_show", z7j.e());
        vid.h(z);
        r8j.h(absPermissionActivity, null, "use_network_remind", z);
        if (z7j.d(absPermissionActivity.getApplicationContext())) {
            kg8.e("AbsPermissionActivity", "doAfterGrandPermission", null);
            e01.f().v();
        }
        absPermissionActivity.onResume();
        qi8.g();
    }

    public final void j0(Context context) {
        boolean d = z7j.d(context);
        kg8.d("AbsPermissionActivity", "requestStoragePermission, mIsDeniedPermission = " + this.B + ", mIsExportPermissionDialogShowing = " + this.A + ", isNecessaryPermissionGranted = " + d);
        String[] a2 = z7j.a(context);
        if (this.B || this.A || d || a2 == null || a2.length == 0) {
            kg8.d("AbsPermissionActivity", "requestStoragePermission, return");
        } else {
            requestPermissions(a2, 0);
        }
    }

    public void k0() {
        this.A = true;
        new si7(this, new a()).c();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        sum.a("onActivityResult, requestCode=", i, "AbsPermissionActivity", null);
        super.onActivityResult(i, i2, intent);
        if (i == 133) {
            boolean d = z7j.d(this);
            nl.f("onActivityResult isStoragePermissionGranted = ", d, "AbsPermissionActivity", null);
            if (d) {
                onResume();
                kg8.e("AbsPermissionActivity", "doAfterGrandPermission", null);
                e01.f().v();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!ps7.h() && z7j.e()) {
            k0();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        StringBuilder a2 = be8.a("onRequestPermissionsResult, requestCode = ", i, ", permissions = ");
        a2.append(Arrays.toString(strArr));
        a2.append(", grantResults = ");
        a2.append(Arrays.toString(iArr));
        kg8.F("AbsPermissionActivity", a2.toString());
        if (strArr != null && strArr.length != 0 && i == 0) {
            String[] strArr2 = z7j.f12874a;
            int length = iArr.length;
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else if (iArr[i2] != 0) {
                    break;
                } else {
                    i2++;
                }
            }
            nl.f("onRequestPermissionsResult, isRequestPermissionAllGranted = ", z, "AbsPermissionActivity", null);
            if (z) {
                kg8.e("AbsPermissionActivity", "doAfterGrandPermission", null);
                e01.f().v();
                return;
            }
            this.B = true;
            startActivityForResult(new Intent(this, PermissionsGuideActivity.class), AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
        }
    }
}
