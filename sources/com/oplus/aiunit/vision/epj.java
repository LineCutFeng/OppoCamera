package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: SecurityShareHelper.kt */
/* loaded from: classes8.dex */
public final class epj implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cpj f3793a;

    public epj(cpj cpj) {
        this.f3793a = cpj;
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
            cpj cpj = this.f3793a;
            cpj.e();
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            cpj.k = null;
            return false;
        }
        kg8.e("SecurityShareHelper", "OnKeyListener key_code = " + keyEvent + "?.keyCode ", null);
        return true;
    }
}
