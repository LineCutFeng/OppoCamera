package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class x92 implements DialogInterface.OnKeyListener {
    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            q9j.b();
            q9j.f();
        }
        return true;
    }
}
