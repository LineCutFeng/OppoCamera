package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.sxk;
import com.oplus.gallery.photopager.strategy.windowstrategy.FailureAction;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: WindowStateMachine.kt */
@VisibleForTesting(otherwise = 3)
@SourceDebugExtension({"SMAP\nWindowStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowStateMachine.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowStateMachine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,867:1\n1549#2:868\n1620#2,3:869\n2333#2,14:872\n1726#2,3:886\n1726#2,3:889\n766#2:892\n857#2,2:893\n1603#2,9:895\n1855#2:904\n1856#2:906\n1612#2:907\n766#2:908\n857#2,2:909\n1855#2,2:911\n1855#2,2:913\n766#2:915\n857#2:916\n1726#2,3:917\n858#2:920\n1549#2:921\n1620#2,3:922\n766#2:925\n857#2:926\n1726#2,3:927\n858#2:930\n1549#2:931\n1620#2,3:932\n1#3:905\n1#3:935\n*S KotlinDebug\n*F\n+ 1 WindowStateMachine.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowStateMachine\n*L\n385#1:868\n385#1:869,3\n424#1:872,14\n458#1:886,3\n461#1:889,3\n506#1:892\n506#1:893,2\n507#1:895,9\n507#1:904\n507#1:906\n507#1:907\n515#1:908\n515#1:909,2\n532#1:911,2\n549#1:913,2\n611#1:915\n611#1:916\n614#1:917,3\n611#1:920\n615#1:921\n615#1:922,3\n646#1:925\n646#1:926\n653#1:927,3\n646#1:930\n654#1:931\n654#1:932,3\n507#1:905\n*E\n"})
/* loaded from: classes10.dex */
public final class r4o extends vxk implements u7l<q4o> {
    public static final /* synthetic */ int n = 0;
    public c d;
    public com.oplus.gallery.photopager.d e;
    public bxk f;
    public Function1<? super r4o, Unit> g;
    public pum h;
    public final ArrayDeque<e> i;
    public final ArrayDeque<q4o> j;
    public final AtomicBoolean k;
    public final txk l;
    public final chm<q4o> m;

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class a implements c {

        /* compiled from: WindowStateMachine.kt */
        @DebugMetadata(c = "com.oplus.gallery.photopager.strategy.windowstrategy.WindowStateMachine$CoroutineEventExecutor$execute$1", f = "WindowStateMachine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.r4o$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0421a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Runnable $runnable;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0421a(Runnable runnable, Continuation<? super C0421a> continuation) {
                super(2, continuation);
                this.$runnable = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0421a(this.$runnable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$runnable.run();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0421a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Override // com.oplus.aiunit.vision.r4o.c
        public final void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new C0421a(runnable, null), 2, null);
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f9277a;
        public final sxk b;
        public final sxk c;
        public final sxk d;

        public b(boolean z, sxk sxk, sxk sxk2, sxk sxk3) {
            Intrinsics.checkNotNullParameter(sxk, "expectState");
            Intrinsics.checkNotNullParameter(sxk2, "fromState");
            Intrinsics.checkNotNullParameter(sxk3, "toState");
            this.f9277a = z;
            this.b = sxk;
            this.c = sxk2;
            this.d = sxk3;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f9277a == (bVar = (b) obj).f9277a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            boolean z = this.f9277a;
            if (z) {
                z = true;
            }
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            return this.d.hashCode() + ((hashCode2 + ((hashCode + (i * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DirtyState(isTurnOn=" + this.f9277a + ", expectState=" + this.b + ", fromState=" + this.c + ", toState=" + this.d + ')';
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public interface c {
        void execute(Runnable runnable);
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class d implements c {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f9278a = new Handler(Looper.getMainLooper());

        @Override // com.oplus.aiunit.vision.r4o.c
        public final void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f9278a.post(runnable);
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final sxk f9279a;

        public e(sxk sxk) {
            Intrinsics.checkNotNullParameter(sxk, "state");
            this.f9279a = sxk;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.areEqual(this.f9279a, ((e) obj).f9279a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f9279a.hashCode();
        }

        public final String toString() {
            return "SlotStateNode(state=" + this.f9279a + ')';
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9280a;

        static {
            int[] iArr = new int[FailureAction.values().length];
            try {
                iArr[FailureAction.WAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FailureAction.IGNORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FailureAction.RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9280a = iArr;
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class g extends vv7 {

        /* renamed from: a  reason: collision with root package name */
        public final sxk f9281a;
        public final sxk b;
        public final e c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(sxk sxk, sxk sxk2, e eVar) {
            super(sxk, sxk2);
            Intrinsics.checkNotNullParameter(sxk, "actualState");
            Intrinsics.checkNotNullParameter(sxk2, "exceptState");
            Intrinsics.checkNotNullParameter(eVar, "nodeInExceptNode");
            this.f9281a = sxk;
            this.b = sxk2;
            this.c = eVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (Intrinsics.areEqual(this.f9281a, gVar.f9281a) && Intrinsics.areEqual(this.b, gVar.b) && Intrinsics.areEqual(this.c, gVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f9281a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "WindowReplyFor(actualState=" + this.f9281a + ", exceptState=" + this.b + ", nodeInExceptNode=" + this.c + ')';
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ b $dirtyState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(b bVar) {
            super(0);
            this.$dirtyState = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doHandleDirtyState] processing, dirtyState=" + this.$dirtyState;
        }
    }

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $actionLog;
        final /* synthetic */ b $dirtyState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, b bVar) {
            super(0);
            this.$actionLog = str;
            this.$dirtyState = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doHandleDirtyState] " + this.$actionLog + ", dirtyState=" + this.$dirtyState;
        }
    }

    public r4o() {
        this(3, false);
    }

    @Override // com.oplus.aiunit.vision.u7l
    public final void a(q4o q4o) {
        Intrinsics.checkNotNullParameter(q4o, "reply");
        chm<q4o> chm = this.m;
        chm.getClass();
        Intrinsics.checkNotNullParameter(q4o, NotificationCompat.CATEGORY_EVENT);
        chm.b.removeCallbacksAndMessages(q4o);
        this.d.execute(new vwn(1, this, q4o));
    }

    public final void f(b bVar, e eVar) {
        sxk sxk;
        sxk sxk2;
        q4o q4o;
        String str;
        com.oplus.gallery.photopager.d dVar;
        q4o q4o2;
        long j;
        boolean z;
        boolean z2 = bVar.f9277a;
        ArrayDeque<q4o> arrayDeque = this.j;
        Iterator<q4o> it = arrayDeque.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            sxk = bVar.c;
            sxk2 = bVar.d;
            if (!hasNext) {
                q4o = null;
                break;
            }
            q4o = it.next();
            q4o q4o3 = q4o;
            if (!Intrinsics.areEqual(q4o3.e, sxk) || !Intrinsics.areEqual(q4o3.f, sxk2)) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        if (q4o != null) {
            n85.b("WindowStateMachine", new h(bVar));
            return;
        }
        if (z2) {
            str = "upgrading";
        } else {
            str = "downgrading";
        }
        n85.b("WindowStateMachine", new i(str, bVar));
        if (Intrinsics.areEqual(sxk, sxk2)) {
            n85.c("WindowStateMachine", "[fireStateEvent] fromState can't equal toState", null);
            return;
        }
        bxk bxk = this.f;
        if (bxk != null && (dVar = this.e) != null) {
            g gVar = new g(sxk, sxk2, eVar);
            Intrinsics.checkNotNullParameter(sxk, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(sxk2, TypedValues.TransitionType.S_TO);
            Intrinsics.checkNotNullParameter(bxk, "loadingProxy");
            Intrinsics.checkNotNullParameter(this, "replyObserver");
            Intrinsics.checkNotNullParameter(gVar, "replyFor");
            Intrinsics.checkNotNullParameter(dVar, "slot");
            sxk.c cVar = sxk.c.b;
            boolean areEqual = Intrinsics.areEqual(sxk, cVar);
            sxk.b bVar2 = sxk.b.b;
            sxk.d dVar2 = sxk.d.b;
            sxk.a aVar = sxk.a.b;
            sxk.e eVar2 = sxk.e.b;
            sxk.f fVar = sxk.f.b;
            if (areEqual && Intrinsics.areEqual(sxk2, bVar2)) {
                q4o2 = new u22(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, bVar2) && Intrinsics.areEqual(sxk2, fVar)) {
                q4o2 = new fnh(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, fVar) && Intrinsics.areEqual(sxk2, eVar2)) {
                q4o2 = new bnh(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, eVar2) && Intrinsics.areEqual(sxk2, aVar)) {
                q4o2 = new zmh(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, aVar) && Intrinsics.areEqual(sxk2, dVar2)) {
                q4o2 = new z6l(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, dVar2) && Intrinsics.areEqual(sxk2, aVar)) {
                q4o2 = new jcl(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, aVar) && Intrinsics.areEqual(sxk2, eVar2)) {
                q4o2 = new bpi(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, eVar2) && Intrinsics.areEqual(sxk2, fVar)) {
                q4o2 = new oki(bxk, this, gVar, dVar);
            } else if (Intrinsics.areEqual(sxk, fVar) && Intrinsics.areEqual(sxk2, bVar2)) {
                q4o2 = new gpi(bxk, this, gVar, dVar);
            } else if (!Intrinsics.areEqual(sxk, bVar2) || !Intrinsics.areEqual(sxk2, cVar)) {
                q4o2 = null;
            } else {
                q4o2 = new c4n(bxk, this, gVar, dVar);
            }
            if (q4o2 != null) {
                arrayDeque.offer(q4o2);
                sxk sxk3 = q4o2.e;
                Intrinsics.checkNotNullParameter(sxk3, TypedValues.TransitionType.S_FROM);
                sxk sxk4 = q4o2.f;
                Intrinsics.checkNotNullParameter(sxk4, TypedValues.TransitionType.S_TO);
                if (!Intrinsics.areEqual(sxk3, cVar) || !Intrinsics.areEqual(sxk4, bVar2)) {
                    if ((!Intrinsics.areEqual(sxk3, bVar2) || !Intrinsics.areEqual(sxk4, fVar)) && (!Intrinsics.areEqual(sxk3, fVar) || !Intrinsics.areEqual(sxk4, eVar2))) {
                        if (!Intrinsics.areEqual(sxk3, eVar2) || !Intrinsics.areEqual(sxk4, aVar)) {
                            if ((Intrinsics.areEqual(sxk3, aVar) && Intrinsics.areEqual(sxk4, dVar2)) || (Intrinsics.areEqual(sxk3, dVar2) && Intrinsics.areEqual(sxk4, aVar))) {
                                j = 3000;
                            } else if (!Intrinsics.areEqual(sxk3, aVar) || !Intrinsics.areEqual(sxk4, eVar2)) {
                                if ((!Intrinsics.areEqual(sxk3, eVar2) || !Intrinsics.areEqual(sxk4, fVar)) && (!Intrinsics.areEqual(sxk3, fVar) || !Intrinsics.areEqual(sxk4, bVar2))) {
                                    if (!Intrinsics.areEqual(sxk3, bVar2) || !Intrinsics.areEqual(sxk4, cVar)) {
                                        j = 0;
                                    }
                                }
                            }
                            chm<q4o> chm = this.m;
                            chm.getClass();
                            Intrinsics.checkNotNullParameter(q4o2, NotificationCompat.CATEGORY_EVENT);
                            mu0 mu0 = new mu0(2, chm, q4o2);
                            Handler handler = chm.b;
                            Message obtain = Message.obtain(handler, mu0);
                            obtain.obj = q4o2;
                            handler.sendMessageDelayed(obtain, j);
                            this.d.execute(new yd8(q4o2, 3));
                            n85.b("WindowStateMachine", new y4o(q4o2));
                            return;
                        }
                    }
                    j = SDKConfig.CWR_TIME;
                    chm<q4o> chm = this.m;
                    chm.getClass();
                    Intrinsics.checkNotNullParameter(q4o2, NotificationCompat.CATEGORY_EVENT);
                    mu0 mu0 = new mu0(2, chm, q4o2);
                    Handler handler = chm.b;
                    Message obtain = Message.obtain(handler, mu0);
                    obtain.obj = q4o2;
                    handler.sendMessageDelayed(obtain, j);
                    this.d.execute(new yd8(q4o2, 3));
                    n85.b("WindowStateMachine", new y4o(q4o2));
                    return;
                }
                j = 5000;
                chm<q4o> chm = this.m;
                chm.getClass();
                Intrinsics.checkNotNullParameter(q4o2, NotificationCompat.CATEGORY_EVENT);
                mu0 mu0 = new mu0(2, chm, q4o2);
                Handler handler = chm.b;
                Message obtain = Message.obtain(handler, mu0);
                obtain.obj = q4o2;
                handler.sendMessageDelayed(obtain, j);
                this.d.execute(new yd8(q4o2, 3));
                n85.b("WindowStateMachine", new y4o(q4o2));
                return;
            }
            n85.c("WindowStateMachine", "[fireStateEvent] Cannot create state event for " + sxk + " -> " + sxk2 + ", check your code", null);
        }
    }

    public final void g(sxk sxk) {
        sxk sxk2;
        ArrayDeque<e> arrayDeque = this.i;
        if (arrayDeque.isEmpty()) {
            sxk2 = this.b;
        } else {
            sxk2 = ((e) CollectionsKt.last(arrayDeque)).f9279a;
        }
        arrayDeque.offer(new e(sxk));
        arrayDeque.offer(new e(sxk2));
        h();
    }

    public final void h() {
        if (this.k.compareAndSet(false, true)) {
            this.d.execute(new kkk(this, 4));
        }
    }

    @Override // com.oplus.aiunit.vision.vxk
    public final String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder("PhotoSlot(slot: ");
        com.oplus.gallery.photopager.d dVar = this.e;
        if (dVar != null) {
            num = Integer.valueOf(dVar.b);
        } else {
            num = null;
        }
        sb.append(num);
        sb.append("), ");
        sb.append(super.toString());
        return sb.toString();
    }

    public r4o(int i2, boolean z) {
        c cVar;
        z = (i2 & 1) != 0 ? false : z;
        long j = (i2 & 2) != 0 ? 3000 : 0;
        if (z) {
            cVar = new a();
        } else {
            cVar = new d();
        }
        this.d = cVar;
        this.g = z4o.INSTANCE;
        this.i = new ArrayDeque<>();
        this.j = new ArrayDeque<>();
        this.k = new AtomicBoolean(false);
        this.l = txk.f10568a;
        this.m = new chm<>();
        if (z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new d5o(j, this, null), 3, null);
        }
    }
}
