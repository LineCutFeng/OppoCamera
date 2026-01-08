package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.sxk;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: WindowStrategyLookup.kt */
/* loaded from: classes10.dex */
public class h5o implements edl {

    /* renamed from: a  reason: collision with root package name */
    public final int f4928a = 1;
    public Lifecycle.State b = Lifecycle.State.INITIALIZED;

    /* compiled from: WindowStrategyLookup.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4929a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f4929a = iArr;
            int[] iArr2 = new int[Lifecycle.State.values().length];
            try {
                iArr2[Lifecycle.State.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Lifecycle.State.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    @Override // com.oplus.aiunit.vision.edl
    public final void a(Lifecycle.State state, Lifecycle.Event event) {
        Lifecycle.State state2;
        Intrinsics.checkNotNullParameter(state, "lifecycleState");
        Intrinsics.checkNotNullParameter(event, "lifecycleEvent");
        switch (a.f4929a[event.ordinal()]) {
            case 1:
                state2 = Lifecycle.State.CREATED;
                break;
            case 2:
                state2 = Lifecycle.State.STARTED;
                break;
            case 3:
                state2 = Lifecycle.State.RESUMED;
                break;
            case 4:
                state2 = Lifecycle.State.STARTED;
                break;
            case 5:
                state2 = Lifecycle.State.CREATED;
                break;
            case 6:
                state2 = Lifecycle.State.DESTROYED;
                break;
            default:
                state2 = this.b;
                break;
        }
        this.b = state2;
    }

    @Override // com.oplus.aiunit.vision.edl
    public final sxk c(int i, int i2, int i3) {
        sxk sxk;
        sxk d = d(i, i2, i3, this.b);
        if (Math.abs(i) <= Math.abs(i2)) {
            sxk = sxk.d.b;
        } else if (Math.abs(i) <= Math.abs(i2 + this.f4928a)) {
            sxk = sxk.a.b;
        } else if (Math.abs(i) <= Math.abs(i3)) {
            sxk = sxk.f.b;
        } else {
            sxk = sxk.b.b;
        }
        return (sxk) RangesKt___RangesKt.coerceAtMost(sxk, d);
    }

    public sxk d(int i, int i2, int i3, Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "lifecycleState");
        int i4 = a.b[state.ordinal()];
        if (i4 == 1) {
            return sxk.f.b;
        }
        if (i4 == 2) {
            return sxk.a.b;
        }
        if (i4 != 3) {
            return sxk.b.b;
        }
        return sxk.d.b;
    }

    @Override // com.oplus.aiunit.vision.edl
    public void b() {
    }
}
