package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class mb2 extends Lambda implements Function0<String> {
    final /* synthetic */ oa1<BottomNavigationView> $asyncObj;
    final /* synthetic */ Pair<Integer, oa1<BottomNavigationView>> $cache;
    final /* synthetic */ int $menuResId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mb2(oa1<BottomNavigationView> oa1, int i, Pair<Integer, oa1<BottomNavigationView>> pair) {
        super(0);
        this.$asyncObj = oa1;
        this.$menuResId = i;
        this.$cache = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBottomNavAsyncObj]cache not match , create asyncObj : " + this.$asyncObj + " , menuResId : " + this.$menuResId + " , destroy last : " + this.$cache.getSecond();
    }
}
