package com.heytap.nearx.cloudconfig.observable;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Observable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Observable$subscribeOn$2$call$1 extends Lambda implements Function1<T, Unit> {
    final /* synthetic */ Function1 $subscriber;
    final /* synthetic */ Observable$subscribeOn$2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public Observable$subscribeOn$2$call$1(Observable$subscribeOn$2 observable$subscribeOn$2, Function1 function1) {
        super(1);
        this.this$0 = observable$subscribeOn$2;
        this.$subscriber = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final void invoke(final T t) {
        Scheduler scheduler = this.this$0.this$0.subscriberScheduler;
        if (scheduler == null) {
            Intrinsics.throwNpe();
        }
        scheduler.createWorker().schedule(new Runnable(this) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$subscribeOn$2$call$1.1
            final /* synthetic */ Observable$subscribeOn$2$call$1 this$0;

            {
                this.this$0 = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Observable.Companion.safeInvoke(this.this$0.$subscriber, t);
            }
        });
    }
}
