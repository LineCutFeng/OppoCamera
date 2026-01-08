package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: BaseReloadTask.kt */
/* loaded from: classes8.dex */
public final class pu1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $newEnd;
    final /* synthetic */ int $newStart;
    final /* synthetic */ vei $this_apply;
    final /* synthetic */ BaseReloadTask<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(int i, int i2, BaseReloadTask<Object, Object> baseReloadTask, vei vei) {
        super(0);
        this.$newStart = i;
        this.$newEnd = i2;
        this.this$0 = baseReloadTask;
        this.$this_apply = vei;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("saveOldCacheData, range=");
        sb.append(new IntRange(this.$newStart, this.$newEnd));
        sb.append(", size: ");
        u4c.b(this.this$0.s, sb, ", ");
        sb.append(this.$this_apply);
        return sb.toString();
    }
}
