package com.oplus.gallery.cobox.codec.frameprovider.impl;

import com.oplus.aiunit.vision.ib8;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.wfb;
import com.oplus.aiunit.vision.xa8;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.zfb;
import com.oplus.aiunit.vision.zhc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: AbsFrameProviderCtrl.kt */
/* loaded from: classes8.dex */
public abstract class AbsFrameProviderCtrl implements xa8 {
    public static final /* synthetic */ KProperty<Object>[] c = {it1.a(AbsFrameProviderCtrl.class, "frameHint", "getFrameHint()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl$FrameHint;", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final a f13762a = new a(this);
    public final yfb b = zfb.a(null, new Function1<xa8.b, Unit>(this) { // from class: com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl.b
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xa8.b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8.b bVar) {
            ((AbsFrameProviderCtrl) this.receiver).f();
        }
    });

    /* compiled from: AbsFrameProviderCtrl.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/impl/AbsFrameProviderCtrl$State;", "", "(Ljava/lang/String;I)V", "isIdle", "", "()Z", "isPrepared", "isReleased", "isStarted", "isStopped", "Idle", "Prepared", "Started", "Stopped", "Released", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class State extends Enum<State> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State Idle = new State("Idle", 0);
        public static final State Prepared = new State("Prepared", 1);
        public static final State Started = new State("Started", 2);
        public static final State Stopped = new State("Stopped", 3);
        public static final State Released = new State("Released", 4);

        private static final /* synthetic */ State[] $values() {
            return new State[]{Idle, Prepared, Started, Stopped, Released};
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private State(String str, int i) {
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean isIdle() {
            if (this == Idle) {
                return true;
            }
            return false;
        }

        public final boolean isPrepared() {
            if (this == Prepared) {
                return true;
            }
            return false;
        }

        public final boolean isReleased() {
            if (this == Released) {
                return true;
            }
            return false;
        }

        public final boolean isStarted() {
            if (this == Started) {
                return true;
            }
            return false;
        }

        public final boolean isStopped() {
            if (this == Stopped) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: AbsFrameProviderCtrl.kt */
    /* loaded from: classes8.dex */
    public static final class a implements xa8.a {
        public static final /* synthetic */ KProperty<Object>[] d = {it1.a(a.class, "onReady", "getOnReady()Lkotlin/jvm/functions/Function1;", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final xa8 f13763a;
        public final yfb b;
        public Function2<? super xa8, ? super com.oplus.gallery.cobox.assets.b, Unit> c;

        /* compiled from: AbsFrameProviderCtrl.kt */
        /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0708a extends FunctionReferenceImpl implements Function0<Unit> {
            public C0708a(Object obj) {
                super(0, obj, a.class, "tryCheckReady", "tryCheckReady()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                a aVar = (a) this.receiver;
                if (aVar.f13763a.isReady()) {
                    aVar.d();
                }
            }
        }

        public a(xa8 xa8) {
            Intrinsics.checkNotNullParameter(xa8, "owner");
            this.f13763a = xa8;
            C0708a aVar = new C0708a(this);
            Intrinsics.checkNotNullParameter(aVar, "observer");
            this.b = zfb.c(null, new wfb(aVar), false, false);
        }

        @Override // com.oplus.aiunit.vision.xa8.a
        public final void a(zhc.b bVar) {
            this.b.setValue(this, d[0], bVar);
        }

        @Override // com.oplus.aiunit.vision.xa8.a
        public final void b(zhc.c cVar) {
            this.c = cVar;
        }

        public final void c(com.oplus.gallery.cobox.assets.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "error");
            Function2<? super xa8, ? super com.oplus.gallery.cobox.assets.b, Unit> function2 = this.c;
            if (function2 != null) {
                function2.invoke(this.f13763a, bVar);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void d() {
            Function1 function1 = (Function1) this.b.getValue(this, d[0]);
            if (function1 != null) {
                function1.invoke(this.f13763a);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f13763a, ((a) obj).f13763a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f13763a.hashCode();
        }

        public final String toString() {
            return "FrameProviderEventPortImpl(owner=" + this.f13763a + ")";
        }
    }

    public AbsFrameProviderCtrl(ib8 ib8) {
        Intrinsics.checkNotNullParameter(ib8, "params");
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final xa8.a b() {
        return this.f13762a;
    }

    public void f() {
    }
}
