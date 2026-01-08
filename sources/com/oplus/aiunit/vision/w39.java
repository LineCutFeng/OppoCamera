package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;

/* compiled from: GifSynthesisPreviewSheet.kt */
/* loaded from: classes10.dex */
public final class w39 extends ljk {
    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        super.D();
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        kg8.e("GifSynthesisPreviewSheet", "onSave, mIsSaving = " + this.j + ", this = " + this, null);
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
        return "GifSynthesisPreviewSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
