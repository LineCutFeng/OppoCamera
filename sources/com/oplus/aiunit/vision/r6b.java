package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntentRouter.kt */
@SourceDebugExtension({"SMAP\nIntentRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentRouter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/IntentRouter$reorderRouteTable$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n1855#2,2:255\n*S KotlinDebug\n*F\n+ 1 IntentRouter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/IntentRouter$reorderRouteTable$1\n*L\n178#1:255,2\n*E\n"})
/* loaded from: classes9.dex */
public final class r6b extends Lambda implements Function2<Integer, List<l6b>, Boolean> {
    final /* synthetic */ Ref.IntRef $actualOrder;
    final /* synthetic */ p6b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r6b(p6b p6b, Ref.IntRef intRef) {
        super(2);
        this.this$0 = p6b;
        this.$actualOrder = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, List<l6b> list) {
        return invoke(num.intValue(), list);
    }

    public final Boolean invoke(int i, List<l6b> list) {
        Intrinsics.checkNotNullParameter(list, "filterList");
        if (list.isEmpty()) {
            this.this$0.f8357a.remove(i);
        }
        Ref.IntRef intRef = this.$actualOrder;
        for (l6b l6b : list) {
            intRef.element++;
            l6b.getClass();
        }
        return Boolean.FALSE;
    }
}
