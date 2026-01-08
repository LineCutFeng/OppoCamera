package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationTopMenu.kt */
/* loaded from: classes9.dex */
public final class jkm extends Lambda implements Function1<COUIToolbar, Unit> {
    public static final jkm INSTANCE = new jkm();

    public jkm() {
        super(1);
    }

    public final void invoke(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIToolbar cOUIToolbar) {
        invoke(cOUIToolbar);
        return Unit.INSTANCE;
    }
}
