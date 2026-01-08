package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class jc6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ rc6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jc6(rc6 rc6) {
        super(0);
        this.this$0 = rc6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        pe6 pe6 = this.this$0.h;
        if (pe6 instanceof uc6) {
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController");
            ((uc6) pe6).C0();
        }
    }
}
