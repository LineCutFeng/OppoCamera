package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: BaseReloadTask.kt */
/* loaded from: classes8.dex */
public final class iu1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $newEnd;
    final /* synthetic */ List<obb<Object>> $newItemInfos;
    final /* synthetic */ vei $this_apply;
    final /* synthetic */ BaseReloadTask<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iu1(vei vei, int i, BaseReloadTask<Object, Object> baseReloadTask, List<obb<Object>> list) {
        super(0);
        this.$this_apply = vei;
        this.$newEnd = i;
        this.this$0 = baseReloadTask;
        this.$newItemInfos = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("calculateDiff, range=");
        sb.append(new IntRange(this.$this_apply.f11210a, this.$newEnd));
        sb.append(", lastRange: ");
        sb.append(this.$this_apply);
        sb.append(", oldSize: ");
        u4c.b(this.this$0.s, sb, ", newSize: ");
        return dic.a(this.$newItemInfos, sb);
    }
}
