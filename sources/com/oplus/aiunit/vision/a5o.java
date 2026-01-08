package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WindowStateMachine.kt */
@SourceDebugExtension({"SMAP\nWindowStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowStateMachine.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowStateMachine$invalidateSlotContent$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,867:1\n1549#2:868\n1620#2,3:869\n*S KotlinDebug\n*F\n+ 1 WindowStateMachine.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowStateMachine$invalidateSlotContent$1\n*L\n275#1:868\n275#1:869,3\n*E\n"})
/* loaded from: classes10.dex */
public final class a5o extends Lambda implements Function0<String> {
    final /* synthetic */ r4o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a5o(r4o r4o) {
        super(0);
        this.this$0 = r4o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[invalidateSlotContent] exceptStateSequence=");
        ArrayDeque<r4o.e> arrayDeque = this.this$0.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayDeque, 10));
        Iterator<r4o.e> it = arrayDeque.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f9279a);
        }
        sb.append(arrayList);
        sb.append(", state=");
        sb.append(this.this$0);
        return sb.toString();
    }
}
