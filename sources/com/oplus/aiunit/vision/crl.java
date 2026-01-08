package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.tab.TabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class crl extends Lambda implements Function0<String> {
    final /* synthetic */ TabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public crl(TabFragment tabFragment) {
        super(0);
        this.this$0 = tabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[OnClick] Not invoked for: isTopOrBottomAnimating = ");
        TabFragment tabFragment = this.this$0;
        int i = TabFragment.f1;
        sb.append(tabFragment.Q3());
        sb.append(" / isPageChangeAnimating = ");
        return lg2.c(sb, this.this$0.R0, '!');
    }
}
