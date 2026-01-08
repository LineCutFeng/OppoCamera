package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabSwitchFocusStrategy.kt */
/* loaded from: classes10.dex */
public final class dfm extends Lambda implements Function0<String> {
    final /* synthetic */ jt1<?> $from;
    final /* synthetic */ int $itemOffset;
    final /* synthetic */ int $newItemOffset;
    final /* synthetic */ Rect $rectFrom;
    final /* synthetic */ Rect $rectTo;
    final /* synthetic */ aza $this_apply;
    final /* synthetic */ jt1<?> $to;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dfm(jt1<?> jt1, jt1<?> jt12, Rect rect, Rect rect2, int i, aza aza, int i2) {
        super(0);
        this.$from = jt1;
        this.$to = jt12;
        this.$rectFrom = rect;
        this.$rectTo = rect2;
        this.$itemOffset = i;
        this.$this_apply = aza;
        this.$newItemOffset = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateItemOffset. " + this.$from.i + "->" + this.$to.i + " rectFrom=" + this.$rectFrom + " rectTo=" + this.$rectTo + " offset=" + this.$itemOffset + " offsetChange=" + this.$this_apply.X + "->" + this.$newItemOffset;
    }
}
