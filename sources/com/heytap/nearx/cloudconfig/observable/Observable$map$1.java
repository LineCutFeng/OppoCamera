package com.heytap.nearx.cloudconfig.observable;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Observable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/nearx/cloudconfig/observable/Observable$map$1", "Lcom/heytap/nearx/cloudconfig/observable/OnSubscribe;", NotificationCompat.CATEGORY_CALL, "", "subscriber", "Lkotlin/Function1;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Observable$map$1 implements OnSubscribe<R> {
    final /* synthetic */ Function1 $transformer;
    final /* synthetic */ Observable this$0;

    public Observable$map$1(Observable observable, Function1 function1) {
        this.this$0 = observable;
        this.$transformer = function1;
    }

    @Override // com.heytap.nearx.cloudconfig.observable.OnSubscribe
    public void call(Function1<? super R, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "subscriber");
        this.this$0.subscribe(new Function1<T, Unit>(this, function1) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$map$1$call$1
            final /* synthetic */ Function1 $subscriber;
            final /* synthetic */ Observable$map$1 this$0;

            {
                this.this$0 = r1;
                this.$subscriber = r2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final void invoke(T t) {
                Observable.Companion.safeInvoke(this.$subscriber, this.this$0.$transformer.invoke(t));
            }
        }, new Function1<Throwable, Unit>(function1) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$map$1$call$2
            final /* synthetic */ Function1 $subscriber;

            {
                this.$subscriber = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke(th);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                Intrinsics.checkParameterIsNotNull(th, "it");
                Function1 function12 = this.$subscriber;
                if (function12 instanceof OnErrorSubscriber) {
                    ((OnErrorSubscriber) function12).onError(th);
                }
            }
        });
    }
}
