package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseDecorationDrawer.kt */
/* loaded from: classes8.dex */
public final class ro1 extends Lambda implements Function0<String> {
    public static final ro1 INSTANCE = new ro1();

    public ro1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(BaseDecorationDrawer.j.getValue(), new StringBuilder("clearTextSizeCache: size="));
    }
}
