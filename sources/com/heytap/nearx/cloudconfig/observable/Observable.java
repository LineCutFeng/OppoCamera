package com.heytap.nearx.cloudconfig.observable;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.channel.client.data.Action;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Observable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 %*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001%B'\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\r\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0002\b\u0013J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0000\"\u0004\b\u0001\u0010\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00150\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\rJ\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\u001a\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0017J2\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00172\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017J\u001e\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\rJ\u001a\u0010$\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0017J2\u0010$\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00172\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\nX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Observable;", ExifInterface.GPS_DIRECTION_TRUE, "", "onSubscribe", "Lcom/heytap/nearx/cloudconfig/observable/OnSubscribe;", "onDispose", "Lkotlin/Function0;", "", "(Lcom/heytap/nearx/cloudconfig/observable/OnSubscribe;Lkotlin/jvm/functions/Function0;)V", "innerSubscribers", "", "Lcom/heytap/nearx/cloudconfig/observable/Subscriber;", "subscriberScheduler", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "dispose", "dispose$com_heytap_nearx_cloudconfig", "invoke", "", "result", "invoke$com_heytap_nearx_cloudconfig", "map", "R", "transformer", "Lkotlin/Function1;", "observeOn", "scheduler", "onError", "e", "", "onError$com_heytap_nearx_cloudconfig", "subscribe", "Lcom/heytap/nearx/cloudconfig/observable/Disposable;", "subscriber", "error", "once", "subscribeOn", "subscribeOnce", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Observable<T> {
    public static final Companion Companion = new Companion(null);
    private final List<Subscriber<T>> innerSubscribers;
    private final Function0<Unit> onDispose;
    private final OnSubscribe<T> onSubscribe;
    private Scheduler subscriberScheduler;

    /* compiled from: Observable.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007J\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u0005J \u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ-\u0010\u000e\u001a\u00020\n\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u0002H\u0005H\u0002¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Observable$Companion;", "", "()V", Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/heytap/nearx/cloudconfig/observable/Observable;", ExifInterface.GPS_DIRECTION_TRUE, "onSubscribe", "Lcom/heytap/nearx/cloudconfig/observable/OnSubscribe;", "onDispose", "Lkotlin/Function0;", "", "empty", "just", TrackHelper.KEY_ACTION_NAME, "safeInvoke", "Lkotlin/Function1;", "result", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.heytap.nearx.cloudconfig.observable.Observable$Companion */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Observable create$default(Companion companion, OnSubscribe onSubscribe, Function0 function0, int i, Object obj) {
            if ((i & 2) != 0) {
                function0 = null;
            }
            return companion.create(onSubscribe, function0);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* access modifiers changed from: private */
        public final <T> void safeInvoke(Function1<? super T, Unit> function1, T t) {
            if (t != 0 && function1 != null) {
                function1.invoke(t);
            }
        }

        @JvmOverloads
        public final <T> Observable<T> create(OnSubscribe<T> onSubscribe) {
            return create$default(this, onSubscribe, null, 2, null);
        }

        public final <T> Observable<T> empty() {
            return new Observable<>(new Observable$Companion$empty$1(), null, 2, null);
        }

        public final <T> Observable<T> just(Function0<? extends T> function0) {
            Intrinsics.checkParameterIsNotNull(function0, TrackHelper.KEY_ACTION_NAME);
            return new Observable<>(new Observable$Companion$just$1(function0), null, 2, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmOverloads
        public final <T> Observable<T> create(OnSubscribe<T> onSubscribe, Function0<Unit> function0) {
            Intrinsics.checkParameterIsNotNull(onSubscribe, "onSubscribe");
            return new Observable<>(onSubscribe, function0, null);
        }
    }

    private Observable(OnSubscribe<T> onSubscribe, Function0<Unit> function0) {
        this.onSubscribe = onSubscribe;
        this.onDispose = function0;
        this.innerSubscribers = new CopyOnWriteArrayList();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.heytap.nearx.cloudconfig.observable.Observable */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Disposable subscribe$default(Observable observable, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 2) != 0) {
            function12 = null;
        }
        return observable.subscribe(function1, function12);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.heytap.nearx.cloudconfig.observable.Observable */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Disposable subscribeOnce$default(Observable observable, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 2) != 0) {
            function12 = null;
        }
        return observable.subscribeOnce(function1, function12);
    }

    public final void dispose$com_heytap_nearx_cloudconfig() {
        this.innerSubscribers.clear();
        Function0<Unit> function0 = this.onDispose;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean invoke$com_heytap_nearx_cloudconfig(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "result");
        List<Subscriber<T>> list = this.innerSubscribers;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Companion.safeInvoke((Subscriber) it.next(), obj);
        }
        return !list.isEmpty();
    }

    public final <R> Observable<R> map(Function1<? super T, ? extends R> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "transformer");
        Observable<R> create = Companion.create(new Observable$map$1(this, function1), new Function0<Unit>(this) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$map$2
            final /* synthetic */ Observable this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.dispose$com_heytap_nearx_cloudconfig();
            }
        });
        Scheduler scheduler = this.subscriberScheduler;
        if (scheduler != null) {
            if (scheduler == null) {
                Intrinsics.throwNpe();
            }
            create.subscribeOn(scheduler);
        }
        return create;
    }

    public final Observable<T> observeOn(Scheduler scheduler) {
        Intrinsics.checkParameterIsNotNull(scheduler, "scheduler");
        Observable<T> create = Companion.create(new Observable$observeOn$1(this, scheduler), new Function0<Unit>(this) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$observeOn$2
            final /* synthetic */ Observable this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.dispose$com_heytap_nearx_cloudconfig();
            }
        });
        Scheduler scheduler2 = this.subscriberScheduler;
        if (scheduler2 != null) {
            if (scheduler2 == null) {
                Intrinsics.throwNpe();
            }
            create.subscribeOn(scheduler2);
        }
        return create;
    }

    public final void onError$com_heytap_nearx_cloudconfig(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
        Iterator<T> it = this.innerSubscribers.iterator();
        while (it.hasNext()) {
            ((Subscriber) it.next()).onError(th);
        }
    }

    public final Disposable subscribe(Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "subscriber");
        return subscribe$default((Observable) this, (Subscriber) new RealSubscriber(function1, null), false, 2, (Object) null);
    }

    public final Observable<T> subscribeOn(Scheduler scheduler) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(scheduler, "scheduler");
        if (this.subscriberScheduler == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.subscriberScheduler = scheduler;
            return Companion.create(new Observable$subscribeOn$2(this), new Function0<Unit>(this) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$subscribeOn$3
                final /* synthetic */ Observable this$0;

                {
                    this.this$0 = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.dispose$com_heytap_nearx_cloudconfig();
                }
            });
        }
        throw new IllegalArgumentException("you already had set target scheduler for subscriber!!".toString());
    }

    public final Disposable subscribeOnce(Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "subscriber");
        return subscribe((Subscriber) new RealSubscriber(function1, null), true);
    }

    public static /* synthetic */ Disposable subscribe$default(Observable observable, Subscriber subscriber, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return observable.subscribe(subscriber, z);
    }

    public final Disposable subscribe(Function1<? super T, Unit> function1, Function1<? super Throwable, Unit> function12) {
        Intrinsics.checkParameterIsNotNull(function1, "subscriber");
        return subscribe$default((Observable) this, (Subscriber) new RealSubscriber(function1, function12), false, 2, (Object) null);
    }

    public final Disposable subscribeOnce(Function1<? super T, Unit> function1, Function1<? super Throwable, Unit> function12) {
        Intrinsics.checkParameterIsNotNull(function1, "subscriber");
        return subscribe((Subscriber) new RealSubscriber(function1, function12), true);
    }

    public /* synthetic */ Observable(OnSubscribe onSubscribe, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(onSubscribe, function0);
    }

    public final Disposable subscribe(Subscriber<T> subscriber, boolean z) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        if (!this.innerSubscribers.contains(subscriber)) {
            this.innerSubscribers.add(subscriber);
        }
        try {
            this.onSubscribe.call(subscriber);
        } catch (Exception e) {
            onError$com_heytap_nearx_cloudconfig(e);
        }
        Observable$subscribe$$inlined$let$lambda$1 observable$subscribe$$inlined$let$lambda$1 = new Disposable(this, this, subscriber, z) { // from class: com.heytap.nearx.cloudconfig.observable.Observable$subscribe$$inlined$let$lambda$1
            final /* synthetic */ Observable $it;
            final /* synthetic */ boolean $once$inlined;
            final /* synthetic */ Subscriber $subscriber$inlined;
            final /* synthetic */ Observable this$0;

            {
                this.$it = r1;
                this.this$0 = r2;
                this.$subscriber$inlined = r3;
                this.$once$inlined = r4;
            }

            @Override // com.heytap.nearx.cloudconfig.observable.Disposable
            public void dispose() {
                Function0 function0;
                List list = this.$it.innerSubscribers;
                synchronized (list) {
                    if (list.indexOf(this.$subscriber$inlined) > 0) {
                        list.remove(this.$subscriber$inlined);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (list.isEmpty() && (function0 = this.$it.onDispose) != null) {
                    Unit unit2 = (Unit) function0.invoke();
                }
            }
        };
        if (z) {
            if (subscriber instanceof RealSubscriber) {
                ((RealSubscriber) subscriber).bind(observable$subscribe$$inlined$let$lambda$1);
            } else {
                observable$subscribe$$inlined$let$lambda$1.dispose();
            }
        }
        return observable$subscribe$$inlined$let$lambda$1;
    }

    public /* synthetic */ Observable(OnSubscribe onSubscribe, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(onSubscribe, (i & 2) != 0 ? null : function0);
    }
}
