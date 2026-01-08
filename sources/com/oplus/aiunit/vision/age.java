package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class age extends Lambda implements Function1<Boolean, Boolean> {
    final /* synthetic */ Function0<Unit> $block;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public age(Function0<Unit> function0) {
        super(1);
        this.$block = function0;
    }

    public final Boolean invoke(boolean z) {
        boolean z2;
        u4c.a("[waitOliveEdited] TOPIC_OLIVE_IS_EDITING is ", z, "OperatingVM", 3);
        if (z) {
            z2 = false;
        } else {
            this.$block.invoke();
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
