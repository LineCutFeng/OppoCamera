package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ChooseDefinitionDialog.kt */
/* loaded from: classes10.dex */
public final class ab3 extends Lambda implements Function3<Size, Size, Size, Unit> {
    final /* synthetic */ za3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ab3(za3 za3) {
        super(3);
        this.this$0 = za3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Size size, Size size2, Size size3) {
        invoke(size, size2, size3);
        return Unit.INSTANCE;
    }

    public final void invoke(Size size, Size size2, Size size3) {
        Intrinsics.checkNotNullParameter(size, "standardDefinitionSize");
        Intrinsics.checkNotNullParameter(size2, "highDefinitionSize");
        Intrinsics.checkNotNullParameter(size3, "superDefinitionSize");
        za3 za3 = this.this$0;
        za3.i = size;
        za3.j = size2;
        za3.k = size3;
    }
}
