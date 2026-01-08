package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;

/* compiled from: GifSynthesisPlayOrderSheet.kt */
/* loaded from: classes10.dex */
public final class f39 extends ljk {
    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        kg8.e("GifSynthesisPlayOrderSheet", "onSave, mIsSaving = " + this.j + ", this = " + this, null);
        if (this.j) {
            return 1;
        }
        this.j = this.c.n(bVar);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void X() {
        this.e.H(false, false);
        W();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "GifSynthesisPlayOrderSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
