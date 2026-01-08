package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoBeautyBaseSheet.kt */
/* loaded from: classes10.dex */
public final class o40 extends Lambda implements Function2<Bitmap, Boolean, Unit> {
    final /* synthetic */ n40 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o40(n40 n40) {
        super(2);
        this.this$0 = n40;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Boolean bool) {
        invoke(bitmap, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (z) {
            this.this$0.k(new yyl(bitmap));
        }
    }
}
