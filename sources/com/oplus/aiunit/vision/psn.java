package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: WatermarkInfoEditorUtil.kt */
/* loaded from: classes10.dex */
public final class psn extends Lambda implements Function0<String> {
    final /* synthetic */ CancellableContinuation<Pair<? extends RectF, ? extends RectF>> $continuation;
    final /* synthetic */ long $startTime;
    final /* synthetic */ Object $value;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.Pair<? extends android.graphics.RectF, ? extends android.graphics.RectF>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public psn(long j, Object obj, CancellableContinuation<? super Pair<? extends RectF, ? extends RectF>> cancellableContinuation) {
        super(0);
        this.$startTime = j;
        this.$value = obj;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getDisplayRectF] parse time: ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ". value: ");
        sb.append(this.$value);
        sb.append(", isActive: ");
        sb.append(this.$continuation.isActive());
        return sb.toString();
    }
}
