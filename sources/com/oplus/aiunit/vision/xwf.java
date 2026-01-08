package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class xwf extends Lambda implements Function0<String> {
    final /* synthetic */ oa1<BottomNavigationView> $navViewAsyncObj;
    final /* synthetic */ zwf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xwf(oa1<BottomNavigationView> oa1, zwf zwf) {
        super(0);
        this.$navViewAsyncObj = oa1;
        this.this$0 = zwf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getNavViewAsync] use asyncObj : " + this.$navViewAsyncObj + " , resId :" + this.this$0.e;
    }
}
