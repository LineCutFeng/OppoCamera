package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SceneDispatcher.kt */
/* loaded from: classes10.dex */
public final class ifj extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<uka> $receivers;
    final /* synthetic */ int $scene;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ifj(int i, ArrayList<uka> arrayList) {
        super(0);
        this.$scene = i;
        this.$receivers = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("dispatch: scene=");
        sb.append(this.$scene);
        sb.append(" size=");
        return z53.b(this.$receivers, sb);
    }
}
