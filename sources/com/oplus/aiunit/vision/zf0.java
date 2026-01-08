package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumGroupSortFragment.kt */
/* loaded from: classes8.dex */
public final class zf0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $from;
    final /* synthetic */ ArrayList<Object> $this_moveElement;
    final /* synthetic */ int $to;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zf0(int i, int i2, ArrayList<Object> arrayList) {
        super(0);
        this.$from = i;
        this.$to = i2;
        this.$this_moveElement = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("moveElement move:");
        sb.append(this.$from);
        sb.append(" -> ");
        sb.append(this.$to);
        sb.append(" size:");
        return z53.b(this.$this_moveElement, sb);
    }
}
