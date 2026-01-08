package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: DropProgressDialogController.kt */
/* loaded from: classes8.dex */
public final class zx5 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ay5 f13174a;

    public zx5(ay5 ay5) {
        this.f13174a = ay5;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        boolean z;
        if (keyEvent == null || keyEvent.getKeyCode() != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Function0<Unit> function0 = this.f13174a.c;
            if (function0 != null) {
                function0.invoke();
            }
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            return false;
        }
        kg8.e("DropProgressDialogController", "OnKeyListener key_code = " + keyEvent + "?.keyCode ", null);
        return true;
    }
}
