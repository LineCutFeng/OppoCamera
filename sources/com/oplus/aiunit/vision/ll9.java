package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: HDFaceScanner.kt */
/* loaded from: classes9.dex */
public final class ll9 extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $thumbnail;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ll9(qlc qlc, Ref.ObjectRef<Bitmap> objectRef) {
        super(0);
        this.$item = qlc;
        this.$thumbnail = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getCvFaceClusters, image.path = ");
        sb.append(this.$item.b);
        sb.append(", width= ");
        mqa.a(this.$thumbnail.element, sb, ", height= ");
        sb.append(this.$thumbnail.element.getHeight());
        return sb.toString();
    }
}
