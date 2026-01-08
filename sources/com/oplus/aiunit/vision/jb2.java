package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class jb2 extends Lambda implements Function0<String> {
    final /* synthetic */ oa1<BottomNavigationView> $asyncObj;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jb2(oa1<BottomNavigationView> oa1) {
        super(0);
        this.$asyncObj = oa1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBottomNavAsyncObj]menuResId is null , create tmp obj without cache: " + this.$asyncObj;
    }
}
