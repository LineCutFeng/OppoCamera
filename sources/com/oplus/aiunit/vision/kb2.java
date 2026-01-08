package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class kb2 extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<Integer, oa1<BottomNavigationView>> $cache;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kb2(Pair<Integer, oa1<BottomNavigationView>> pair) {
        super(0);
        this.$cache = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBottomNavAsyncObj]menuResId is null , use curr obj : " + this.$cache.getSecond() + " , menuResId : " + this.$cache.getFirst().intValue();
    }
}
