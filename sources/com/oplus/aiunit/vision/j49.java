package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisRatioSheet.kt */
/* loaded from: classes10.dex */
public final class j49 extends ljk {

    /* compiled from: GifSynthesisRatioSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ j49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j49 j49) {
            super(0);
            this.this$0 = j49;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSave, mIsSaving = " + this.this$0.j + ", this = " + this.this$0;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        kg8.i("GifSynthesisRatioSheet", new a(this), 2);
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
        return "GifSynthesisRatioSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
