package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreviewAnimControllerImpl.kt */
@SourceDebugExtension({"SMAP\nPreviewAnimControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewAnimControllerImpl.kt\ncom/oplus/gallery/videoeditorpage/video/business/preview/PreviewAnimControllerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,563:1\n1#2:564\n*E\n"})
/* loaded from: classes11.dex */
public final class rsh implements ksh {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9604a;
    public final View b;
    public final MutableLiveData<Boolean> c;
    public final mx0 d;
    public final ktn j;
    public final MutableLiveData<RectF> k;
    public final MutableLiveData<RectF> m;
    public final Matrix n;
    public final Matrix o;
    public final MutableLiveData<float[]> p;
    public final ith q;
    public final xsh r;
    public Size s;
    public c3d t;
    public final Lazy u;
    public final Lazy v;
    public final MutableLiveData<Boolean> w;
    public PointF x;
    public final hge y;
    public final MutableLiveData<Triple<float[], Boolean, Boolean>> e = new MutableLiveData<>(null);
    public boolean f = true;
    public final Lazy g = LazyKt.lazy(new ath(this));
    public final jth h = new jth(this);
    public final AtomicBoolean i = new AtomicBoolean(true);
    public RectF l = new RectF();

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rsh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rsh rsh) {
            super(0);
            this.this$0 = rsh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doOnOperationEnd] current operation: " + this.this$0.d.t;
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Matrix $contentTransform;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Matrix matrix) {
            super(0);
            this.$contentTransform = matrix;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[publishDisplayMatrix] contentTransform=" + this.$contentTransform;
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ rsh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(rsh rsh) {
            super(0);
            this.this$0 = rsh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[rebaseInitialContentTransformMatrix] initialContentTransformMatrix=" + this.this$0.n + "\ninvertedInitialContentTransformMatrix=" + this.this$0.o;
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $withAnimation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$withAnimation = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[revert] withAnimation=" + this.$withAnimation;
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $margins;
        final /* synthetic */ boolean $withAnimation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(RectF rectF, boolean z) {
            super(0);
            this.$margins = rectF;
            this.$withAnimation = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setPreviewAreaMargins] margins=" + this.$margins + " withAnimation=" + this.$withAnimation;
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function1<mx0, Unit> {
        final /* synthetic */ RectF $newPreviewArea;
        final /* synthetic */ boolean $withAnimation;
        final /* synthetic */ rsh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(RectF rectF, rsh rsh, boolean z) {
            super(1);
            this.$newPreviewArea = rectF;
            this.this$0 = rsh;
            this.$withAnimation = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mx0 mx0) {
            invoke(mx0);
            return Unit.INSTANCE;
        }

        public final void invoke(mx0 mx0) {
            Intrinsics.checkNotNullParameter(mx0, "$this$runAnimationWithPublishControl");
            mx0.t(this.$newPreviewArea);
            rsh rsh = this.this$0;
            rsh.d.h();
            rsh.d();
            if (!this.$withAnimation) {
                mx0.e();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x008d, code lost:
        if (r2 == null) goto L_0x008f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public rsh(android.content.Context r11, android.view.ViewGroup r12) {
        /*
        // Method dump skipped, instructions count: 316
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rsh.<init>(android.content.Context, android.view.ViewGroup):void");
    }

    public final float[] a() {
        float[] fArr = new float[16];
        System.arraycopy(this.d.s.getMatrix(), 0, fArr, 0, 16);
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr, 0, this.o.getMatrix(), 0);
        return fArr;
    }

    public final void b(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
        kg8.c("PreviewAnimControllerImpl", 3, new a(this));
        if (this.d.t instanceof zw0.g) {
            function0.invoke();
            return;
        }
        hge hge = this.y;
        hge.getClass();
        Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
        CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = hge.f5057a;
        if (copyOnWriteArrayList.contains(function0)) {
            kg8.c("OperationEndActionsHandler", 3, fge.INSTANCE);
            return;
        }
        copyOnWriteArrayList.add(function0);
        kg8.c("OperationEndActionsHandler", 3, new gge(hge));
    }

    public final void c(Matrix matrix, boolean z, boolean z2) {
        c3d c3d = this.t;
        if (c3d != null) {
            kg8.c("PreviewAnimControllerImpl", 3, new b(matrix));
            PointF pointF = this.x;
            matrix.translate(-pointF.x, -pointF.y);
            MutableLiveData<Triple<float[], Boolean, Boolean>> mutableLiveData = this.e;
            float[] matrix2 = matrix.getMatrix();
            Intrinsics.checkNotNullExpressionValue(matrix2, "getMatrix(...)");
            mutableLiveData.setValue(new Triple<>(c3d.a(matrix2), Boolean.valueOf(z), Boolean.valueOf(z2)));
        }
    }

    public final void d() {
        Matrix matrix = this.n;
        mx0 mx0 = this.d;
        if (!Intrinsics.areEqual(matrix, mx0.s)) {
            matrix.set(mx0.s);
            matrix.invert(this.o);
            this.p.setValue(a());
            kg8.c("PreviewAnimControllerImpl", 3, new c(this));
        }
    }

    public final void e(boolean z) {
        kg8.c("PreviewAnimControllerImpl", 3, new d(z));
        mx0 mx0 = this.d;
        mx0.h();
        d();
        if (!z) {
            mx0.e();
        }
    }

    public final void f(Function1 function1, boolean z) {
        AtomicBoolean atomicBoolean = this.i;
        boolean andSet = atomicBoolean.getAndSet(false);
        mx0 mx0 = this.d;
        function1.invoke(mx0);
        if (andSet) {
            atomicBoolean.set(true);
        }
        if (z) {
            this.j.a(mx0.r);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0033, code lost:
        if (r4 != null) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(android.graphics.RectF r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "margins"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.graphics.RectF r0 = r3.l
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L_0x000e
            return
        L_0x000e:
            com.oplus.aiunit.vision.rsh$e r0 = new com.oplus.aiunit.vision.rsh$e
            r0.<init>(r4, r5)
            java.lang.String r1 = "PreviewAnimControllerImpl"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            r3.l = r4
            androidx.lifecycle.MutableLiveData<android.graphics.RectF> r0 = r3.k
            java.lang.Object r1 = r0.getValue()
            android.graphics.RectF r1 = (android.graphics.RectF) r1
            if (r1 == 0) goto L_0x0036
            android.graphics.RectF r4 = com.oplus.aiunit.vision.aji.c(r1, r4)
            boolean r1 = r4.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L_0x0032
            goto L_0x0033
        L_0x0032:
            r4 = 0
        L_0x0033:
            if (r4 == 0) goto L_0x0036
            goto L_0x003f
        L_0x0036:
            java.lang.Object r4 = r0.getValue()
            android.graphics.RectF r4 = (android.graphics.RectF) r4
            if (r4 != 0) goto L_0x003f
            return
        L_0x003f:
            r0 = r5 ^ 1
            com.oplus.aiunit.vision.rsh$f r1 = new com.oplus.aiunit.vision.rsh$f
            r1.<init>(r4, r3, r5)
            r3.f(r1, r0)
            androidx.lifecycle.MutableLiveData<android.graphics.RectF> r4 = r3.m
            com.oplus.aiunit.vision.mx0 r3 = r3.d
            android.graphics.RectF r3 = r3.u
            r4.setValue(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rsh.g(android.graphics.RectF, boolean):void");
    }

    public final void h(Size size, Size size2) {
        boolean z;
        Size size3;
        boolean z2;
        float a2 = atk.a(size2);
        boolean z3 = true;
        if (a2 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            size3 = size;
        } else {
            size3 = atk.d(a2, size);
        }
        this.x = new PointF(((float) (size.getWidth() - size3.getWidth())) / 2.0f, ((float) (size.getHeight() - size3.getHeight())) / 2.0f);
        Intrinsics.checkNotNullParameter(size, "viewSize");
        Intrinsics.checkNotNullParameter(size, "timelineSize");
        float width = (float) size.getWidth();
        float height = (float) size.getHeight();
        float width2 = (float) size.getWidth();
        float height2 = (float) size.getHeight();
        float[] fArr = new float[16];
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (width == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (height != 0.0f) {
                z3 = false;
            }
            if (!z3) {
                fArr[0] = width2 / width;
                fArr[5] = (-height2) / height;
                fArr[12] = (-width2) / 2.0f;
                fArr[13] = height2 / 2.0f;
            }
        }
        this.t = new c3d(fArr);
    }
}
