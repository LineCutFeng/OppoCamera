package com.oplus.aiunit.vision;

import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DmpSearchSyncHelper.kt */
/* loaded from: classes9.dex */
public final class fo5 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<HashSet<Long>> $selection;
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fo5(Ref.ObjectRef<HashSet<Long>> objectRef, int i) {
        super(0);
        this.$selection = objectRef;
        this.$type = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "parseBundle size:" + this.$selection.element.size() + ", type:" + this.$type;
    }
}
