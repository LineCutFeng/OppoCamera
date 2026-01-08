package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.okm;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EventDispatcher.kt */
@SourceDebugExtension({"SMAP\nEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventDispatcher.kt\ncom/oplus/gallery/cobox/systemdependencies/input/eventdispatcher/SyncEventDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,630:1\n1#2:631\n1313#3,2:632\n*S KotlinDebug\n*F\n+ 1 EventDispatcher.kt\ncom/oplus/gallery/cobox/systemdependencies/input/eventdispatcher/SyncEventDispatcher\n*L\n224#1:632,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ull implements fy8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pc7 f10860a = new pc7();
    public final ConcurrentLinkedQueue<a> b = new ConcurrentLinkedQueue<>();

    /* compiled from: EventDispatcher.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* compiled from: EventDispatcher.kt */
        /* renamed from: com.oplus.aiunit.vision.ull$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0489a implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10861a;

            public C0489a(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10861a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0489a) && Intrinsics.areEqual(this.f10861a, ((C0489a) obj).f10861a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10861a.hashCode();
            }

            public final String toString() {
                return "DoubleTapEvent(event=" + this.f10861a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class b implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10862a;

            public b(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10862a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof b) && Intrinsics.areEqual(this.f10862a, ((b) obj).f10862a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10862a.hashCode();
            }

            public final String toString() {
                return "DoubleTapEventEvent(event=" + this.f10862a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class c implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10863a;

            public c(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10863a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && Intrinsics.areEqual(this.f10863a, ((c) obj).f10863a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10863a.hashCode();
            }

            public final String toString() {
                return "DownEvent(event=" + this.f10863a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class d implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10864a;
            public final MotionEvent b;
            public final float c;
            public final float d;

            public d(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
                this.f10864a = motionEvent;
                this.b = motionEvent2;
                this.c = f;
                this.d = f2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                if (Intrinsics.areEqual(this.f10864a, dVar.f10864a) && Intrinsics.areEqual(this.b, dVar.b) && Float.compare(this.c, dVar.c) == 0 && Float.compare(this.d, dVar.d) == 0) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                MotionEvent motionEvent = this.f10864a;
                if (motionEvent == null) {
                    i = 0;
                } else {
                    i = motionEvent.hashCode();
                }
                int hashCode = this.b.hashCode();
                return Float.hashCode(this.d) + ym4.a(this.c, (hashCode + (i * 31)) * 31, 31);
            }

            public final String toString() {
                return "FlingEvent(eventStart=" + this.f10864a + ", eventEnd=" + this.b + ", velocityX=" + this.c + ", velocityY=" + this.d + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class e implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10865a;

            public e(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10865a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof e) && Intrinsics.areEqual(this.f10865a, ((e) obj).f10865a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10865a.hashCode();
            }

            public final String toString() {
                return "LongPressEvent(event=" + this.f10865a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class f implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10866a;

            public f(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10866a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof f) && Intrinsics.areEqual(this.f10866a, ((f) obj).f10866a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10866a.hashCode();
            }

            public final String toString() {
                return "MoveEvent(event=" + this.f10866a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class g implements a {

            /* renamed from: a  reason: collision with root package name */
            public final float f10867a;
            public final float b;
            public final float c;
            public final float d;
            public final float e;
            public final float f;
            public final ldj g;

            public g(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
                Intrinsics.checkNotNullParameter(ldj, "detector");
                this.f10867a = f;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = f6;
                this.g = ldj;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                if (Float.compare(this.f10867a, gVar.f10867a) == 0 && Float.compare(this.b, gVar.b) == 0 && Float.compare(this.c, gVar.c) == 0 && Float.compare(this.d, gVar.d) == 0 && Float.compare(this.e, gVar.e) == 0 && Float.compare(this.f, gVar.f) == 0 && Intrinsics.areEqual(this.g, gVar.g)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.g.hashCode() + ym4.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f10867a) * 31, 31), 31), 31), 31), 31);
            }

            public final String toString() {
                return "ScaleRotateBeginEvent(scalePivotX=" + this.f10867a + ", scalePivotY=" + this.b + ", scale=" + this.c + ", rotatePivotX=" + this.d + ", rotatePivotY=" + this.e + ", angle=" + this.f + ", detector=" + this.g + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class h implements a {

            /* renamed from: a  reason: collision with root package name */
            public final float f10868a;
            public final float b;
            public final float c;
            public final float d;
            public final float e;
            public final float f;
            public final ldj g;

            public h(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
                Intrinsics.checkNotNullParameter(ldj, "detector");
                this.f10868a = f;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = f6;
                this.g = ldj;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                if (Float.compare(this.f10868a, hVar.f10868a) == 0 && Float.compare(this.b, hVar.b) == 0 && Float.compare(this.c, hVar.c) == 0 && Float.compare(this.d, hVar.d) == 0 && Float.compare(this.e, hVar.e) == 0 && Float.compare(this.f, hVar.f) == 0 && Intrinsics.areEqual(this.g, hVar.g)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.g.hashCode() + ym4.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f10868a) * 31, 31), 31), 31), 31), 31);
            }

            public final String toString() {
                return "ScaleRotateEndEvent(scalePivotX=" + this.f10868a + ", scalePivotY=" + this.b + ", scale=" + this.c + ", rotatePivotX=" + this.d + ", rotatePivotY=" + this.e + ", angle=" + this.f + ", detector=" + this.g + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class i implements a {

            /* renamed from: a  reason: collision with root package name */
            public final float f10869a;
            public final float b;
            public final float c;
            public final float d;
            public final float e;
            public final float f;
            public final ldj g;

            public i(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
                Intrinsics.checkNotNullParameter(ldj, "detector");
                this.f10869a = f;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = f6;
                this.g = ldj;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                if (Float.compare(this.f10869a, iVar.f10869a) == 0 && Float.compare(this.b, iVar.b) == 0 && Float.compare(this.c, iVar.c) == 0 && Float.compare(this.d, iVar.d) == 0 && Float.compare(this.e, iVar.e) == 0 && Float.compare(this.f, iVar.f) == 0 && Intrinsics.areEqual(this.g, iVar.g)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.g.hashCode() + ym4.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f10869a) * 31, 31), 31), 31), 31), 31);
            }

            public final String toString() {
                return "ScaleRotateEvent(scalePivotX=" + this.f10869a + ", scalePivotY=" + this.b + ", scale=" + this.c + ", rotatePivotX=" + this.d + ", rotatePivotY=" + this.e + ", angle=" + this.f + ", detector=" + this.g + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class j implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10870a;
            public final MotionEvent b;
            public final float c;
            public final float d;

            public j(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
                this.f10870a = motionEvent;
                this.b = motionEvent2;
                this.c = f;
                this.d = f2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof j)) {
                    return false;
                }
                j jVar = (j) obj;
                if (Intrinsics.areEqual(this.f10870a, jVar.f10870a) && Intrinsics.areEqual(this.b, jVar.b) && Float.compare(this.c, jVar.c) == 0 && Float.compare(this.d, jVar.d) == 0) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                MotionEvent motionEvent = this.f10870a;
                if (motionEvent == null) {
                    i = 0;
                } else {
                    i = motionEvent.hashCode();
                }
                int hashCode = this.b.hashCode();
                return Float.hashCode(this.d) + ym4.a(this.c, (hashCode + (i * 31)) * 31, 31);
            }

            public final String toString() {
                return "ScrollEvent(eventStart=" + this.f10870a + ", eventEnd=" + this.b + ", distanceX=" + this.c + ", distanceY=" + this.d + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class k implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10871a;

            public k(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10871a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof k) && Intrinsics.areEqual(this.f10871a, ((k) obj).f10871a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10871a.hashCode();
            }

            public final String toString() {
                return "ShowPressEvent(event=" + this.f10871a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class l implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10872a;

            public l(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10872a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof l) && Intrinsics.areEqual(this.f10872a, ((l) obj).f10872a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10872a.hashCode();
            }

            public final String toString() {
                return "SingleTapConfirmedEvent(event=" + this.f10872a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class m implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10873a;

            public m(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10873a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof m) && Intrinsics.areEqual(this.f10873a, ((m) obj).f10873a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10873a.hashCode();
            }

            public final String toString() {
                return "SingleTapUpEvent(event=" + this.f10873a + ")";
            }
        }

        /* compiled from: EventDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class n implements a {

            /* renamed from: a  reason: collision with root package name */
            public final MotionEvent f10874a;

            public n(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                this.f10874a = motionEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof n) && Intrinsics.areEqual(this.f10874a, ((n) obj).f10874a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f10874a.hashCode();
            }

            public final String toString() {
                return "UpEvent(event=" + this.f10874a + ")";
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.n(obtain));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean b(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        a aVar = (a) CollectionsKt.lastOrNull(concurrentLinkedQueue);
        if (aVar instanceof a.f) {
            ((a.f) aVar).f10866a.recycle();
            concurrentLinkedQueue.remove(aVar);
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.f(obtain));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean c(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        this.b.offer(new a.h(f, f2, f3, ldj, f4, f5, f6));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean d(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        this.b.offer(new a.i(f, f2, f3, ldj, f4, f5, f6));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean e(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        this.b.offer(new a.g(f, f2, f3, ldj, f4, f5, f6));
        return true;
    }

    public final void f(Function1<? super okm.a, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        pc7 pc7 = this.f10860a;
        pc7.getClass();
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        for (Object obj : pc7.c) {
            function1.invoke(obj);
        }
    }

    public final void g() {
        pc7 pc7 = this.f10860a;
        synchronized (pc7.b) {
            synchronized (pc7.c) {
                for (okm.a aVar : pc7.b) {
                    pc7.c.remove(aVar);
                }
                Unit unit = Unit.INSTANCE;
            }
            synchronized (pc7.c) {
                for (okm.a aVar2 : pc7.b) {
                    pc7.f8428a.remove(aVar2);
                }
                Unit unit2 = Unit.INSTANCE;
            }
            pc7.b.clear();
        }
        synchronized (pc7.f8428a) {
            synchronized (pc7.c) {
                pc7.c.addAll(pc7.f8428a);
            }
            pc7.f8428a.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.C0489a(obtain));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.b(obtain));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        g();
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.c(obtain));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        MotionEvent motionEvent3;
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        if (motionEvent != null) {
            motionEvent3 = MotionEvent.obtain(motionEvent);
        } else {
            motionEvent3 = null;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent2);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.d(motionEvent3, obtain, f, f2));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.e(obtain));
        f(kml.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        MotionEvent motionEvent3;
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        if (motionEvent != null) {
            motionEvent3 = MotionEvent.obtain(motionEvent);
        } else {
            motionEvent3 = null;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent2);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.j(motionEvent3, obtain, f, f2));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.k(obtain));
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.l(obtain));
        return true;
    }

    @Override // com.oplus.aiunit.vision.fy8
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.b;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        concurrentLinkedQueue.offer(new a.m(obtain));
        return true;
    }
}
