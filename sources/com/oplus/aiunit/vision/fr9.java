package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageEditorTransition.kt */
/* loaded from: classes10.dex */
public final class fr9 extends Lambda implements Function0<mc3> {
    final /* synthetic */ xq9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fr9(xq9 xq9) {
        super(0);
        this.this$0 = xq9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final mc3 invoke() {
        mc3 mc3 = new mc3(this.this$0.f12226a);
        xq9 xq9 = this.this$0;
        Rect rect = new Rect(0, 0, xq9.c.getWidth(), xq9.c.getHeight());
        Intrinsics.checkNotNullParameter(rect, "rect");
        mc3.d.set(rect);
        Rect rect2 = xq9.d;
        Intrinsics.checkNotNullParameter(rect2, "rect");
        mc3.c.set(rect2);
        Iterator<ypa> it = mc3.b.iterator();
        while (it.hasNext()) {
            it.next().onUpdate();
        }
        return mc3;
    }
}
