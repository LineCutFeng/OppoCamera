package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class w45 extends Lambda implements Function1<Pair<? extends ContentValues, ? extends ContentValues>, Boolean> {
    final /* synthetic */ Function2<OperationType, ContentValues, Boolean> $filter;
    final /* synthetic */ OperationType $type;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.foundation.database.trigger.operator.OperationType, ? super android.content.ContentValues, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w45(Function2<? super OperationType, ? super ContentValues, Boolean> function2, OperationType operationType) {
        super(1);
        this.$filter = function2;
        this.$type = operationType;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends ContentValues, ? extends ContentValues> pair) {
        return invoke((Pair<ContentValues, ContentValues>) pair);
    }

    public final Boolean invoke(Pair<ContentValues, ContentValues> pair) {
        Intrinsics.checkNotNullParameter(pair, "row");
        return Boolean.valueOf(this.$filter.invoke(this.$type, pair.getFirst()).booleanValue());
    }
}
