package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.widget.EditText;
import com.oplus.aiunit.vision.hqk;

/* compiled from: SimpleEditTextDialog.java */
/* loaded from: classes10.dex */
public final class dqk implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hqk f3380a;

    public dqk(hqk hqk) {
        this.f3380a = hqk;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        EditText editText;
        hqk hqk = this.f3380a;
        hqk.a aVar = hqk.b;
        if (aVar != null && (editText = hqk.g) != null) {
            aVar.e(editText.getText().toString());
        }
    }
}
