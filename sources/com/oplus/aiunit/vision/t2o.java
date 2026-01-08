package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.s2o;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: WidgetImageFileLoader.kt */
/* loaded from: classes11.dex */
public final class t2o extends Lambda implements Function1<String, List<s2o.a>> {
    final /* synthetic */ Ref.BooleanRef $taskExists;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t2o(Ref.BooleanRef booleanRef) {
        super(1);
        this.$taskExists = booleanRef;
    }

    public final List<s2o.a> invoke(String str) {
        this.$taskExists.element = false;
        return new ArrayList();
    }
}
