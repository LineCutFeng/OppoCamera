package com.oplus.aiunit.vision;

import android.text.Editable;
import com.google.android.material.textfield.TextInputLayout;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bwl implements TextInputLayout.LengthCounter, bkl, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2560a;

    public /* synthetic */ bwl(int i) {
        this.f2560a = i;
    }

    @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
    public final int countLength(Editable editable) {
        return TextInputLayout.b(editable);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        switch (this.f2560a) {
            case 1:
                cqe cqe = yhe.f12559a;
                return "onPause...";
            default:
                return IOUtils.a();
        }
    }
}
