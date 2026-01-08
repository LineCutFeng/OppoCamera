package com.heytap.nearx.cloudconfig.observable;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Observable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/nearx/cloudconfig/observable/Observable$Companion$just$1", "Lcom/heytap/nearx/cloudconfig/observable/OnSubscribe;", NotificationCompat.CATEGORY_CALL, "", "subscriber", "Lkotlin/Function1;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Observable$Companion$just$1 implements OnSubscribe<T> {
    final /* synthetic */ Function0 $action;

    public Observable$Companion$just$1(Function0 function0) {
        this.$action = function0;
    }

    @Override // com.heytap.nearx.cloudconfig.observable.OnSubscribe
    public void call(Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "subscriber");
        Observable.Companion.safeInvoke(function1, this.$action.invoke());
    }
}
