package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gy8;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: GestureStateMachine.kt */
/* loaded from: classes10.dex */
public final class sz8 {
    public static final /* synthetic */ KProperty<Object>[] r = {it1.a(sz8.class, "_forbidScrollHorizontally", "get_forbidScrollHorizontally()Z", 0), it1.a(sz8.class, "_forbidScrollVertically", "get_forbidScrollVertically()Z", 0), it1.a(sz8.class, "_forbidFling", "get_forbidFling()Z", 0), it1.a(sz8.class, "_forbidSwipe", "get_forbidSwipe()Z", 0), it1.a(sz8.class, "_forbidRotate", "get_forbidRotate()Z", 0), it1.a(sz8.class, "_forbidScale", "get_forbidScale()Z", 0), it1.a(sz8.class, "_forbidDoubleClick", "get_forbidDoubleClick()Z", 0), it1.a(sz8.class, "_forbidSnapBack", "get_forbidSnapBack()Z", 0), it1.a(sz8.class, "isDoublePointerGesture", "isDoublePointerGesture()Z", 0), it1.a(sz8.class, "currentOperation", "getCurrentOperation()Lcom/oplus/gallery/photopager/gesture/GestureOperation;", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f10153a;
    public final Function0<Float> b;
    public final Function0<Float> c;
    public final Function1<sz8, Unit> d;
    public final a e;
    public final a f;
    public final a g;
    public final a h;
    public final a i;
    public final a j;
    public final a k;
    public final a l;
    public final a m;
    public final LinkedList n = new LinkedList();
    public final a o;
    public gy8 p;
    public boolean q;

    /* compiled from: GestureStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class a<V> implements ReadWriteProperty<Object, V> {

        /* renamed from: a  reason: collision with root package name */
        public final Function2<V, V, Unit> f10154a;
        public V b;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super V, ? super V, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(V v, Function2<? super V, ? super V, Unit> function2) {
            Intrinsics.checkNotNullParameter(function2, "onValueChanged");
            this.f10154a = function2;
            this.b = v;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public final V getValue(Object obj, KProperty<?> kProperty) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            return this.b;
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final void setValue(Object obj, KProperty<?> kProperty, V v) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (!Intrinsics.areEqual(this.b, v)) {
                V v2 = this.b;
                this.b = v;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.photopager.gesture.GestureStateMachine");
                sz8 sz8 = (sz8) obj;
                this.f10154a.invoke(v2, this.b);
            }
        }
    }

    public sz8(nwk nwk, ez8 ez8, fz8 fz8, owk owk) {
        Intrinsics.checkNotNullParameter(nwk, "hasZoomedIn");
        Intrinsics.checkNotNullParameter(ez8, "minRotationThreshold");
        Intrinsics.checkNotNullParameter(fz8, "minScaleThreshold");
        Intrinsics.checkNotNullParameter(owk, "onStateChanged");
        this.f10153a = nwk;
        this.b = ez8;
        this.c = fz8;
        this.d = owk;
        Boolean bool = Boolean.FALSE;
        this.e = new a(bool, new xz8(this));
        this.f = new a(bool, new yz8(this));
        this.g = new a(bool, new uz8(this));
        this.h = new a(bool, new a09(this));
        this.i = new a(bool, new vz8(this));
        this.j = new a(bool, new wz8(this));
        this.k = new a(bool, new tz8(this));
        this.l = new a(bool, new zz8(this));
        this.m = new a(bool, new e09(this));
        gy8.b bVar = gy8.b.h;
        this.o = new a(bVar, new d09(this));
        this.p = bVar;
    }

    public final gy8 a() {
        return (gy8) this.o.getValue(this, r[9]);
    }

    public final boolean b() {
        return ((Boolean) this.g.getValue(this, r[2])).booleanValue();
    }

    public final void c(gy8 gy8) {
        this.o.setValue(this, r[9], gy8);
    }

    public final void d(boolean z) {
        this.g.setValue(this, r[2], Boolean.valueOf(z));
    }

    public final void e(boolean z) {
        this.h.setValue(this, r[3], Boolean.valueOf(z));
    }
}
