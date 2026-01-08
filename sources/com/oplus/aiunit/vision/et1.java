package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasePictureFragment.kt */
/* loaded from: classes10.dex */
public final class et1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BasePictureFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public et1(BasePictureFragment basePictureFragment) {
        super(0);
        this.this$0 = basePictureFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        BasePictureFragment basePictureFragment = this.this$0;
        if (basePictureFragment.D) {
            basePictureFragment.a1().e();
            this.this$0.getClass();
            j45.k();
            this.this$0.D = false;
        }
        this.this$0.a1().i();
    }
}
