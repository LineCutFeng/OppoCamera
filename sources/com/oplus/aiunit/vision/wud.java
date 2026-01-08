package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import com.oplus.gallery.pictureeditorpage.app.enhance.OcrResultActivity;

/* compiled from: OcrResultActivity.java */
/* loaded from: classes10.dex */
public final class wud implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrResultActivity f11866a;

    public wud(OcrResultActivity ocrResultActivity) {
        this.f11866a = ocrResultActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        if (editable.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        Menu menu = this.f11866a.B.getMenu();
        if (menu != null) {
            int size = menu.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = menu.getItem(i);
                if (item != null) {
                    item.setEnabled(z);
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        OcrResultActivity ocrResultActivity = this.f11866a;
        if ((i3 == 0 && ocrResultActivity.E != 0) || (i3 > 0 && ocrResultActivity.E <= 0)) {
            ocrResultActivity.E = i3;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
