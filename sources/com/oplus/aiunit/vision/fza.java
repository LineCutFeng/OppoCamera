package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.immersivedecoration.ImmersiveDecorationSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImmersiveDecorationSection.kt */
/* loaded from: classes9.dex */
public final class fza extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ImmersiveDecorationSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fza(ImmersiveDecorationSection immersiveDecorationSection) {
        super(1);
        this.this$0 = immersiveDecorationSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            this.this$0.a0();
        }
    }
}
