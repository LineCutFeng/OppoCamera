package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.tab.TabFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class pql extends Lambda implements Function0<Unit> {
    final /* synthetic */ TabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pql(TabFragment tabFragment) {
        super(0);
        this.this$0 = tabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TabFragment tabFragment = this.this$0;
        int i = TabFragment.f1;
        xna D3 = tabFragment.D3();
        if (D3 != null) {
            D3.J();
        }
    }
}
