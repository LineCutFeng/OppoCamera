package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditingSubVM.kt */
/* loaded from: classes10.dex */
public abstract class s96 implements kna, CoroutineScope {

    /* renamed from: a */
    public final EditingVM f9810a;
    public final String b = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
    public final xpa c;
    public final Application d;
    public boolean e;

    /* compiled from: EditingSubVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ Function1<d4a, Unit> $callback;
        final /* synthetic */ s96 this$0;

        /* compiled from: EditingSubVM.kt */
        /* renamed from: com.oplus.aiunit.vision.s96$a$a */
        /* loaded from: classes10.dex */
        public static final class C0451a extends Lambda implements Function0<String> {
            final /* synthetic */ d4a $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0451a(d4a d4a) {
                super(0);
                this.$it = d4a;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[notifyConfirm] emitRecord usage requestCode: ");
                d4a d4a = this.$it;
                sb.append(d4a != null ? Integer.valueOf(d4a.b()) : null);
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.d4a, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super d4a, Unit> function1, Function0<Unit> function0, s96 s96) {
            super(1);
            this.$callback = function1;
            this.$block = function0;
            this.this$0 = s96;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Unit unit;
            kg8.x("EditingSubVM", 3, new C0451a(d4a));
            Function1<d4a, Unit> function1 = this.$callback;
            if (function1 != null) {
                function1.invoke(d4a);
            }
            if (d4a == null) {
                this.$block.invoke();
                return;
            }
            s96 s96 = this.this$0;
            int b = d4a.b();
            Function0<Unit> function0 = this.$block;
            s96.getClass();
            Intrinsics.checkNotNullParameter(function0, "block");
            xpa xpa = s96.c;
            if (xpa != null) {
                han.m(xpa, "PreviewVM/PreviewRenderState", false, new t96(b, function0));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: EditingSubVM.kt */
    /* loaded from: classes10.dex */
    public static final class b implements IAvSink {

        /* renamed from: a */
        public final IAvSink.AvSinkType f9811a = IAvSink.AvSinkType.EMPTY;
        public final wh1 b;
        public final /* synthetic */ s96 c;
        public final /* synthetic */ Function0<Unit> d;

        public b(s96 s96, Function0<Unit> function0) {
            this.c = s96;
            this.d = function0;
            int i = wp4.b.d;
            this.b = new wh1(i, i);
        }

        @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
        public final String b() {
            return IAvSink.a.a(this);
        }

        @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
        public final IAvSink.AvSinkType c() {
            return this.f9811a;
        }

        @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
        public final void f(IAvSink.b bVar, int i) {
            Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
            IAvSink.c.a.a(bVar.h, bVar.f, bVar.f14128a);
            this.c.f9810a.b.K(IAvSink.AvSinkType.EMPTY, this);
            this.d.invoke();
        }

        @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
        public final wh1 g() {
            return this.b;
        }

        public final String toString() {
            return "OnceFrameEmptySink(presentResolution=" + this.b + ')';
        }
    }

    public s96(EditingVM editingVM) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.f9810a = editingVM;
        this.c = editingVM.x;
        this.d = editingVM.getApplication();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.s96 */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(s96 s96, yde yde, OperatingType operatingType, boolean z, Function1 function1, int i) {
        if ((i & 2) != 0) {
            operatingType = OperatingType.RECORD_AND_EFFECT;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        s96.f(yde, operatingType, z, function1);
    }

    public static void l(s96 s96, yde yde, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        s96.getClass();
        Intrinsics.checkNotNullParameter(yde, "record");
        xpa xpa = s96.c;
        if (xpa != null) {
            han.e(xpa, "Pipeline/EffectOnlyUndo", yde, Boolean.valueOf(z), false);
        }
    }

    public final void a(yde yde, boolean z) {
        Intrinsics.checkNotNullParameter(yde, "record");
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "OperatingVM/CancelEffect", yde, Boolean.valueOf(z));
        }
    }

    public final void d(yde yde, OperatingType operatingType, Function1<? super d4a, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(yde, "record");
        Intrinsics.checkNotNullParameter(operatingType, "operatingType");
        Intrinsics.checkNotNullParameter(function0, "block");
        g(this, yde, operatingType, false, new a(function1, function0, this), 4);
    }

    public final void f(yde yde, OperatingType operatingType, boolean z, Function1<? super d4a, Unit> function1) {
        d4a d4a;
        Intrinsics.checkNotNullParameter(yde, "record");
        Intrinsics.checkNotNullParameter(operatingType, "operatingType");
        xpa xpa = this.c;
        if (xpa != null) {
            d4a = (d4a) han.d(xpa, "OperatingVM/RecordStep", new zde(yde, operatingType, z));
        } else {
            d4a = null;
        }
        kg8.e("EditingSubVM", "emitRecord effectUsage: " + d4a + ", record = " + yde, null);
        if (function1 != null) {
            function1.invoke(d4a);
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f9810a.getCoroutineContext();
    }

    public final e9a h() {
        Integer num;
        xpa xpa = this.c;
        if (xpa != null) {
            num = (Integer) han.b(xpa, "PageManagementVM/StrategyID");
        } else {
            num = null;
        }
        return (e9a) this.f9810a.p.get(num);
    }

    public final xpa i() {
        return this.c;
    }

    public final void j(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        this.f9810a.b.c(IAvSink.AvSinkType.EMPTY, new b(this, function0));
    }

    public final void m(boolean z, boolean z2, boolean z3) {
        bge bge;
        boolean z4;
        int i;
        xpa xpa = this.c;
        if (xpa == null || (bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState")) == null) {
            kg8.o("EditingSubVM", "[updateOperatingViewState] can't update because can't find OperatingViewState", null);
            return;
        }
        int i2 = bge.d;
        int g = l22.g(i2, z, true);
        boolean z5 = false;
        if (z || l22.e(i2)) {
            z4 = true;
        } else {
            z4 = false;
        }
        int h = l22.h(g, z4, true);
        int i3 = bge.c;
        int g2 = l22.g(i3, z, true);
        if (z || l22.e(i3)) {
            z5 = true;
        }
        int h2 = l22.h(g2, z5, true);
        int h3 = l22.h(l22.g(bge.h, z, true), z, true);
        int h4 = l22.h(bge.f2357a, z2, true);
        int g3 = l22.g(bge.g, z, true);
        int g4 = l22.g(bge.e, z3, true);
        if (z3) {
            i = g4 & -1048577;
        } else {
            i = g4 | 1048576;
        }
        han.e(xpa, "OperatingVM/OperatingViewState", bge.a(bge, h4, 0, h2, h, i, 0, g3, h3, 0, 0, 0, 0, 0, 0, 0, 0, 65314));
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onCreate() {
        this.e = false;
        zr2.e(new StringBuilder("onCreate "), this.b, "EditingSubVM", null);
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onDestroy() {
        this.e = true;
        zr2.e(new StringBuilder("onDestroy "), this.b, "EditingSubVM", null);
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onPause() {
        zr2.e(new StringBuilder("onPause "), this.b, "EditingSubVM", null);
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onResume() {
        zr2.e(new StringBuilder("onResume "), this.b, "EditingSubVM", null);
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onStart() {
        zr2.e(new StringBuilder("onStart "), this.b, "EditingSubVM", null);
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onStop() {
        zr2.e(new StringBuilder("onStop "), this.b, "EditingSubVM", null);
    }

    @Override // com.oplus.aiunit.vision.fpa
    public void G() {
    }

    @Override // com.oplus.aiunit.vision.fpa
    public void b() {
    }
}
