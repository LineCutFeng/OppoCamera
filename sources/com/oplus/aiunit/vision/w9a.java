package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.CancelOperation;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.FinishOperation;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.IntentType;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;

/* compiled from: IExitRule.kt */
/* loaded from: classes10.dex */
public interface w9a {
    CancelOperation a(f.h0 h0Var);

    void b(IntentType intentType, Intent intent);

    FinishOperation c();
}
