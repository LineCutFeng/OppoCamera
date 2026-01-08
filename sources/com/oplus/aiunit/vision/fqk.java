package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.oplus.aiunit.vision.hqk;

/* compiled from: SimpleEditTextDialog.java */
/* loaded from: classes10.dex */
public final class fqk implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hqk f4243a;

    public fqk(hqk hqk) {
        this.f4243a = hqk;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        hqk hqk = this.f4243a;
        hqk.a aVar = hqk.b;
        if (!(aVar == null || editable == null)) {
            aVar.a(editable.toString());
        }
        if (editable != null) {
            hqk.f.setEnabled(!TextUtils.isEmpty(editable.toString()));
        }
        if (hqk.d != null && editable != null) {
            if (TextUtils.isEmpty(editable.toString())) {
                hqk.d.setText(hqk.g.getHint());
            } else {
                hqk.d.setText(editable);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
