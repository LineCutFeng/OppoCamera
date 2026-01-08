package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.oplus.aiunit.vision.joj;
import com.oplus.aiunit.vision.v7j;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.PermissionsGuideActivity;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RuntimePermissionAlert.java */
/* loaded from: classes8.dex */
public final class v7j {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f11127a = false;

    /* compiled from: RuntimePermissionAlert.java */
    /* loaded from: classes8.dex */
    public interface a {
        void a();

        void onClick();
    }

    public static void a(Activity activity, boolean z) {
        r8j.h(activity, null, "key_show_manager_external_guide", true);
        Intent intent = new Intent(activity, PermissionsGuideActivity.class);
        intent.putExtra("from_camera_keyguard", z);
        intent.putExtra("key_permission_guide_type", 1);
        activity.startActivityForResult(intent, 0);
    }

    public static joj b(Activity activity, boolean z, joj joj, a aVar) {
        if (activity == null) {
            return null;
        }
        if (z7j.c()) {
            r8j.h(activity, null, "key_show_manager_external_guide", false);
            if (joj != null) {
                joj.b();
            }
            if (aVar != null) {
                aVar.a();
            }
        } else if (r8j.b(activity, null, "key_show_manager_external_guide", false)) {
            a(activity, z);
        } else {
            String string = activity.getResources().getString(R$string.base_all_file_permission_title);
            String string2 = activity.getResources().getString(R$string.base_all_file_permission_detail);
            String string3 = activity.getResources().getString(R$string.base_all_file_permission_open);
            String string4 = activity.getResources().getString(R$string.base_all_file_permission_refuse);
            joj.a aVar2 = new joj.a(activity, R$style.COUIAlertDialog_Security);
            COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = aVar2.e;
            cOUISecurityAlertDialogBuilder.setPositiveString(string3);
            cOUISecurityAlertDialogBuilder.setNegativeString(string4);
            cOUISecurityAlertDialogBuilder.setHasCheckBox(false);
            cOUISecurityAlertDialogBuilder.setShowStatementText(false);
            t7j t7j = new COUISecurityAlertDialogBuilder.OnSelectedListener(z, aVar, activity) { // from class: com.oplus.aiunit.vision.t7j

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f10241a;
                public final /* synthetic */ v7j.a b;
                public final /* synthetic */ Activity c;

                {
                    this.f10241a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.OnSelectedListener
                public final void onSelected(int i, boolean z2) {
                    v7j.a aVar3 = this.b;
                    if (aVar3 != null) {
                        aVar3.onClick();
                    }
                    Activity activity2 = this.c;
                    if (i == -1) {
                        Intent intent = new Intent();
                        intent.setAction("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                        intent.setData(Uri.parse("package:" + activity2.getPackageName()));
                        intent.setPackage("com.android.settings");
                        activity2.startActivity(intent);
                        return;
                    }
                    v7j.a(activity2, this.f10241a);
                }
            };
            Intrinsics.checkNotNullParameter(t7j, "listener");
            cOUISecurityAlertDialogBuilder.setOnSelectedListener(t7j);
            cOUISecurityAlertDialogBuilder.setMessage((CharSequence) string2);
            aVar2.f(false);
            aVar2.h(new DialogInterface.OnKeyListener(activity, aVar) { // from class: com.oplus.aiunit.vision.u7j

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Activity f10690a;
                public final /* synthetic */ v7j.a b;

                {
                    this.f10690a = r1;
                    this.b = r2;
                }

                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getKeyCode() != 4) {
                        return false;
                    }
                    Activity activity2 = this.f10690a;
                    if (activity2.isFinishing() || activity2.isDestroyed()) {
                        return false;
                    }
                    v7j.a aVar3 = this.b;
                    if (aVar3 != null) {
                        aVar3.onClick();
                    }
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                    activity2.finish();
                    return false;
                }
            });
            aVar2.j(string);
            joj joj2 = (joj) aVar2.a();
            joj2.k();
            return joj2;
        }
        return null;
    }
}
