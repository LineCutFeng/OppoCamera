package com.oplus.aiunit.vision;

import android.os.Looper;
import com.oplus.aiunit.vision.mf2;
import com.oplus.aiunit.vision.ul5;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrSdrManagerOs13.kt */
@SourceDebugExtension({"SMAP\nHdrSdrManagerOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrSdrManagerOs13.kt\ncom/oplus/gallery/addon/graphics/display/HdrSdrManagerOs13\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1855#2,2:149\n*S KotlinDebug\n*F\n+ 1 HdrSdrManagerOs13.kt\ncom/oplus/gallery/addon/graphics/display/HdrSdrManagerOs13\n*L\n54#1:149,2\n*E\n"})
/* loaded from: classes6.dex */
public final class ys9 implements uba {
    public static final Lazy<Boolean> f = LazyKt.lazy(a.INSTANCE);
    public ul5 c;
    public final Object e;

    /* renamed from: a  reason: collision with root package name */
    public int f12696a = -1;
    public float b = -1.0f;
    public final HashSet<vba> d = new HashSet<>();

    /* compiled from: HdrSdrManagerOs13.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            Lazy<Integer> lazy = ul5.b;
            if (ul5.f.a() != null) {
                mf2.b.getClass();
                if (mf2.c.getValue() != null) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: HdrSdrManagerOs13.kt */
    /* loaded from: classes6.dex */
    public static final class b {
        public static boolean a() {
            return ys9.f.getValue().booleanValue();
        }
    }

    public ys9() {
        Object obj;
        mf2.b bVar = mf2.b;
        ht7 ht7 = new ht7(this);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(ht7, "listener");
        Class<?> value = mf2.c.getValue();
        if (value == null || (obj = Proxy.newProxyInstance(value.getClassLoader(), new Class[]{value}, new mf2(ht7))) == null) {
            q8j.f("BrightnessScaleListenerWrapper", "[createBrightnessScaleListenerInstance], class IBrightnessScaleListener is null", null);
            obj = null;
        }
        this.e = obj;
    }

    @Override // com.oplus.aiunit.vision.uba
    public final Integer a() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.uba
    public final void b(vba vba) {
        Intrinsics.checkNotNullParameter(vba, "listener");
        synchronized (this.d) {
            this.d.remove(vba);
            if (this.d.isEmpty()) {
                ul5 ul5 = this.c;
                if (ul5 != null) {
                    ul5.b(null);
                }
                synchronized (this) {
                    ul5 ul52 = this.c;
                    if (ul52 != null) {
                        ul52.a();
                    }
                    this.c = null;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.uba
    public final void c(vba vba) {
        boolean z;
        Intrinsics.checkNotNullParameter(vba, "listener");
        synchronized (this.d) {
            if (this.d.isEmpty()) {
                e();
                ul5 ul5 = this.c;
                if (ul5 != null) {
                    ul5.b(this.e);
                }
            }
            this.d.add(vba);
        }
        if (this.f12696a != -1) {
            boolean z2 = false;
            if (this.b == -1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                q8j.e("DisplayEventReceiverManager", "[registerBrightnessScaleListener]emit last brighten info , toggle = " + this.f12696a + " scale = " + this.b + ' ');
                if (this.f12696a == 1) {
                    z2 = true;
                }
                vba.a(z2, this.b, 1);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uba
    public final boolean d() {
        if (this.f12696a == 1) {
            return true;
        }
        return false;
    }

    public final synchronized void e() {
        if (this.c == null) {
            Looper mainLooper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
            Lazy<Integer> lazy = ul5.b;
            this.c = new ul5(mainLooper, ul5.b.getValue().intValue(), ul5.c.getValue().intValue());
            Unit unit = Unit.INSTANCE;
        }
    }
}
