package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollagePopoutAnimationViewModel.kt */
/* loaded from: classes8.dex */
public final class cd4 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f2732a;
    public final Function1<Integer, CollageViewModel.d> b;
    public final MutableStateFlow<a> c = StateFlowKt.MutableStateFlow(new a(0));

    /* compiled from: CollagePopoutAnimationViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2733a;
        public final boolean b;
        public final float c;
        public final CollageViewModel.d d;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f2733a == (aVar = (a) obj).f2733a && this.b == aVar.b && Float.compare(this.c, aVar.c) == 0 && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + ym4.a(this.c, rd5.a(this.b, Integer.hashCode(this.f2733a) * 31, 31), 31);
        }

        public final String toString() {
            return "PopoutAnimationState(layoutSlot=" + this.f2733a + ", isRunning=" + this.b + ", popoutProgress=" + this.c + ", focusBounds=" + this.d + ')';
        }

        public a(int i, boolean z, float f, CollageViewModel.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "focusBounds");
            this.f2733a = i;
            this.b = z;
            this.c = f;
            this.d = dVar;
        }

        public /* synthetic */ a(int i) {
            this(-1, false, 0.0f, new CollageViewModel.d(new RectF(), 0.0f));
        }
    }

    public cd4(CollageViewModel collageViewModel, CollageViewModel.b0.a aVar) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        Intrinsics.checkNotNullParameter(aVar, "getAssetBoundsByLayoutSlot");
        this.f2732a = collageViewModel;
        this.b = aVar;
    }
}
