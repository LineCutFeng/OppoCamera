package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class lb2 extends Lambda implements Function0<String> {
    final /* synthetic */ oa1<BottomNavigationView> $asyncObj;
    final /* synthetic */ int $menuResId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lb2(oa1<BottomNavigationView> oa1, int i) {
        super(0);
        this.$asyncObj = oa1;
        this.$menuResId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBottomNavAsyncObj]cache is null , create asyncObj : " + this.$asyncObj + " , menuResId : " + this.$menuResId;
    }
}
