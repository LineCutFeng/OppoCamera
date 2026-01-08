package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DmpQuery.kt */
/* loaded from: classes9.dex */
public final class on5 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $lastSyncTime;
    final /* synthetic */ Ref.ObjectRef<String> $limit;
    final /* synthetic */ Ref.ObjectRef<String> $order;
    final /* synthetic */ Ref.ObjectRef<String> $selection;
    final /* synthetic */ Ref.ObjectRef<String[]> $selectionArgs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public on5(Ref.LongRef longRef, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String[]> objectRef4) {
        super(0);
        this.$lastSyncTime = longRef;
        this.$limit = objectRef;
        this.$order = objectRef2;
        this.$selection = objectRef3;
        this.$selectionArgs = objectRef4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dmp query parm: lastSyncTime:" + this.$lastSyncTime.element + ", limit:" + this.$limit.element + ", order:" + this.$order.element + ", selection:" + this.$selection.element + ", selectionArgs:" + this.$selectionArgs.element;
    }
}
