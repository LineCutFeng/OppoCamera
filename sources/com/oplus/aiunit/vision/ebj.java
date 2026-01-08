package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SaveFileTask.kt */
/* loaded from: classes11.dex */
public final class ebj extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Bitmap> $savedBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ebj(Ref.ObjectRef<Bitmap> objectRef) {
        super(0);
        this.$savedBitmap = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "savedBitmap is " + this.$savedBitmap.element;
    }
}
