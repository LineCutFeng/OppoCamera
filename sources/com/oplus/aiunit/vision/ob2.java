package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class ob2 extends Lambda implements Function1<BottomNavigationView, Unit> {
    public static final ob2 INSTANCE = new ob2();

    public ob2() {
        super(1);
    }

    public final void invoke(BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BottomNavigationView bottomNavigationView) {
        invoke(bottomNavigationView);
        return Unit.INSTANCE;
    }
}
