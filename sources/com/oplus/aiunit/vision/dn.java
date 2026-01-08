package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.b3b;
import java.util.LinkedList;

/* compiled from: GxDispensersImpl.kt */
/* loaded from: classes8.dex */
public abstract class dn {
    public final Integer a(Integer num) {
        int intValue = num.intValue();
        LinkedList<b3b> linkedList = b3b.b;
        return Integer.valueOf(b3b.a.a(0, new an(this, intValue)));
    }

    public final Object b() {
        LinkedList<b3b> linkedList = b3b.b;
        return Integer.valueOf(b3b.a.a(0, new bn(this)));
    }

    public abstract void c(b3b b3b, int... iArr);

    public abstract void d(b3b b3b);

    public final void e(Object obj) {
        int intValue = ((Number) obj).intValue();
        LinkedList<b3b> linkedList = b3b.b;
        b3b.a.a(intValue, new cn(this));
    }
}
