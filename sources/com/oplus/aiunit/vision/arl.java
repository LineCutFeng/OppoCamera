package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.tab.TabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class arl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $backFromItem;
    final /* synthetic */ int $index;
    final /* synthetic */ TabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public arl(TabFragment tabFragment, int i, boolean z) {
        super(0);
        this.this$0 = tabFragment;
        this.$index = i;
        this.$backFromItem = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[refresh] index:");
        sb.append(this.this$0.w0);
        sb.append("->");
        sb.append(this.$index);
        sb.append(" ,backFromItem = ");
        sb.append(this.$backFromItem);
        sb.append(" , createViewPager=");
        sb.append(this.this$0.g0 != null);
        return sb.toString();
    }
}
