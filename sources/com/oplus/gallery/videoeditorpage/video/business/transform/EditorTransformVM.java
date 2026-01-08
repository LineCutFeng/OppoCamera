package com.oplus.gallery.videoeditorpage.video.business.transform;

import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.aji;
import com.oplus.aiunit.vision.atk;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bth;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.dth;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.is4;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ksh;
import com.oplus.aiunit.vision.kth;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.lth;
import com.oplus.aiunit.vision.mx0;
import com.oplus.aiunit.vision.pc3;
import com.oplus.aiunit.vision.qsh;
import com.oplus.aiunit.vision.rsh;
import com.oplus.aiunit.vision.sqm;
import com.oplus.aiunit.vision.ush;
import com.oplus.aiunit.vision.vu6;
import com.oplus.aiunit.vision.vv6;
import com.oplus.aiunit.vision.zx0;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.IdentityMatrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorTransformVM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformVM;", "Landroidx/lifecycle/ViewModel;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorTransformVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorTransformVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,671:1\n288#2,2:672\n1855#2,2:675\n1#3:674\n*S KotlinDebug\n*F\n+ 1 EditorTransformVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformVM\n*L\n125#1:672,2\n504#1:675,2\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorTransformVM extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15834a;
    public final ipa b;
    public final ksh c;
    public final jge d;
    public final MutableLiveData<EditorTransformVMState> e = new MutableLiveData<>(EditorTransformVMState.STARTING);
    public final MutableLiveData<Double> f = new MutableLiveData<>(C(Double.valueOf(0.0d), "rotation_degree"));
    public final MutableLiveData<RotationOrientation> g = new MutableLiveData<>(RotationOrientation.valueOf((String) C("TOP", "rotation_orientation")));
    public final MutableLiveData<Boolean> h = new MutableLiveData<>(C(Boolean.FALSE, "mirror_horizontal"));
    public final Size i;
    public final float j;
    public final List<dfi> k;
    public final MutableLiveData<dfi> l;
    public final MediatorLiveData<Float> m;
    public final MediatorLiveData n;
    public final MutableLiveData<RectF> o;
    public final MediatorLiveData<Boolean> p;
    public final MutableLiveData q;
    public final ITimeline r;
    public c3d s;
    public float t;

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15835a;

        static {
            int[] iArr = new int[RotationOrientation.values().length];
            try {
                iArr[RotationOrientation.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RotationOrientation.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RotationOrientation.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RotationOrientation.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15835a = iArr;
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<float[], Unit> {
        final /* synthetic */ MediatorLiveData<Boolean> $this_apply;
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorTransformVM editorTransformVM, MediatorLiveData<Boolean> mediatorLiveData) {
            super(1);
            this.this$0 = editorTransformVM;
            this.$this_apply = mediatorLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(float[] fArr) {
            invoke(fArr);
            return Unit.INSTANCE;
        }

        public final void invoke(float[] fArr) {
            EditorTransformVM.y(this.this$0, this.$this_apply);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ MediatorLiveData<Boolean> $this_apply;
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorTransformVM editorTransformVM, MediatorLiveData<Boolean> mediatorLiveData) {
            super(1);
            this.this$0 = editorTransformVM;
            this.$this_apply = mediatorLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            EditorTransformVM.y(this.this$0, this.$this_apply);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ MediatorLiveData<Boolean> $this_apply;
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorTransformVM editorTransformVM, MediatorLiveData<Boolean> mediatorLiveData) {
            super(1);
            this.this$0 = editorTransformVM;
            this.$this_apply = mediatorLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            EditorTransformVM.y(this.this$0, this.$this_apply);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function1<dfi, Unit> {
        final /* synthetic */ MediatorLiveData<Float> $this_apply;
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorTransformVM editorTransformVM, MediatorLiveData<Float> mediatorLiveData) {
            super(1);
            this.this$0 = editorTransformVM;
            this.$this_apply = mediatorLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dfi dfi) {
            invoke(dfi);
            return Unit.INSTANCE;
        }

        public final void invoke(dfi dfi) {
            EditorTransformVM.z(this.this$0, this.$this_apply);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function1<RotationOrientation, Unit> {
        final /* synthetic */ MediatorLiveData<Float> $this_apply;
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditorTransformVM editorTransformVM, MediatorLiveData<Float> mediatorLiveData) {
            super(1);
            this.this$0 = editorTransformVM;
            this.$this_apply = mediatorLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RotationOrientation rotationOrientation) {
            invoke(rotationOrientation);
            return Unit.INSTANCE;
        }

        public final void invoke(RotationOrientation rotationOrientation) {
            EditorTransformVM.z(this.this$0, this.$this_apply);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $cropRectInTimeline;
        final /* synthetic */ float[] $transformMatrixInTimeline;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(RectF rectF, float[] fArr) {
            super(0);
            this.$cropRectInTimeline = rectF;
            this.$transformMatrixInTimeline = fArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertTimelineTransformToDisplay] cropRectInTimeline=" + this.$cropRectInTimeline + ", transformMatrixInTimeline=" + ehc.d(this.$transformMatrixInTimeline);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doTransformStopProcess] >>>>>>>>开始裁剪旋转页UI停止流程>>>>>>>>";
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ EditorTransformVM this$0;

        /* compiled from: EditorTransformVM.kt */
        /* loaded from: classes11.dex */
        public /* synthetic */ class a implements pc3, FunctionAdapter {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ EditorTransformVM f15836a;

            public a(EditorTransformVM editorTransformVM) {
                this.f15836a = editorTransformVM;
            }

            @Override // com.oplus.aiunit.vision.pc3
            public final void a(RectF rectF) {
                Intrinsics.checkNotNullParameter(rectF, "p0");
                this.f15836a.H(rectF);
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof pc3) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(1, this.f15836a, EditorTransformVM.class, "onClipRectChanged", "onClipRectChanged(Landroid/graphics/RectF;)V", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* compiled from: EditorTransformVM.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ EditorTransformVM this$0;

            /* compiled from: EditorTransformVM.kt */
            /* loaded from: classes11.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[doTransformStopProcess] <<<<<<<<结束裁剪旋转页UI停止流程<<<<<<<";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(EditorTransformVM editorTransformVM) {
                super(0);
                this.this$0 = editorTransformVM;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.c("EditorTransformVM", 3, a.INSTANCE);
                bd2.f(this.this$0.e, EditorTransformVMState.STOPPED);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(EditorTransformVM editorTransformVM) {
            super(0);
            this.this$0 = editorTransformVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            EditorTransformVM editorTransformVM = this.this$0;
            ksh ksh = editorTransformVM.c;
            a aVar = new a(editorTransformVM);
            rsh rsh = (rsh) ksh;
            rsh.getClass();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            kg8.c("PreviewAnimControllerImpl", 3, bth.INSTANCE);
            mx0 mx0 = rsh.d;
            mx0.getClass();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            zx0.c(mx0.n, aVar);
            EditorTransformVM editorTransformVM2 = this.this$0;
            b bVar = new b(editorTransformVM2);
            ch6 ch6 = editorTransformVM2.f15834a;
            ch6.g0(1.0f, -1.0f);
            rsh rsh2 = (rsh) editorTransformVM2.c;
            rsh2.i.set(false);
            kg8.c("PreviewAnimControllerImpl", 3, qsh.INSTANCE);
            rsh2.f = false;
            ch6.W(editorTransformVM2.r, false);
            rsh2.e(false);
            RectF value = rsh2.m.getValue();
            mx0 mx02 = rsh2.d;
            if (value != null) {
                float D = editorTransformVM2.D();
                float centerX = value.centerX();
                float centerY = value.centerY();
                kg8.c("PreviewAnimControllerImpl", 3, new dth(D, centerX, centerY, false));
                mx02.m(D, centerX, centerY);
                mx02.e();
            }
            rsh2.c(mx02.r, false, true);
            ch6.a0(0, ch6.B());
            long currentTimeMillis = System.currentTimeMillis();
            kg8.c("EditorTransformVM", 3, vv6.INSTANCE);
            ch6.j0(new vu6(currentTimeMillis, editorTransformVM2, bVar));
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ MediatorLiveData<RectF> $this_apply;
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(MediatorLiveData<RectF> mediatorLiveData, EditorTransformVM editorTransformVM) {
            super(1);
            this.$this_apply = mediatorLiveData;
            this.this$0 = editorTransformVM;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            MediatorLiveData<RectF> mediatorLiveData = this.$this_apply;
            Intrinsics.checkNotNull(rectF);
            mediatorLiveData.setValue(aji.b(this.this$0.j, rectF));
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ EditorTransformVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(EditorTransformVM editorTransformVM) {
            super(0);
            this.this$0 = editorTransformVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] not running, state=" + this.this$0.e.getValue();
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ float[] $contentTransform;
        final /* synthetic */ RectF $cropRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(float[] fArr, RectF rectF) {
            super(0);
            this.$contentTransform = fArr;
            this.$cropRect = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] \ncontentTransform=\n" + ehc.d(this.$contentTransform) + "\ncropRect=" + this.$cropRect;
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $rectF;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(RectF rectF) {
            super(0);
            this.$rectF = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onClipRectChanged] rect=" + this.$rectF;
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class n implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15837a;

        public n(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15837a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15837a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15837a;
        }

        public final int hashCode() {
            return this.f15837a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15837a.invoke(obj);
        }
    }

    /* compiled from: EditorTransformVM.kt */
    /* loaded from: classes11.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ float $it;
        final /* synthetic */ RectF $newClipSize;
        final /* synthetic */ RectF $preClipSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(RectF rectF, RectF rectF2, float f) {
            super(0);
            this.$preClipSize = rectF;
            this.$newClipSize = rectF2;
            this.$it = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "preClipSize: " + this.$preClipSize + ", newClipSize: " + this.$newClipSize + ", scale: " + this.$it;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0150, code lost:
        if (r7 == null) goto L_0x0152;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditorTransformVM(com.oplus.aiunit.vision.ch6 r4, com.oplus.aiunit.vision.ipa r5, com.oplus.aiunit.vision.ksh r6, com.oplus.aiunit.vision.jge r7) {
        /*
        // Method dump skipped, instructions count: 447
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM.<init>(com.oplus.aiunit.vision.ch6, com.oplus.aiunit.vision.ipa, com.oplus.aiunit.vision.ksh, com.oplus.aiunit.vision.jge):void");
    }

    public static final void y(EditorTransformVM editorTransformVM, MediatorLiveData mediatorLiveData) {
        RectF rectF;
        boolean z;
        RectF value = editorTransformVM.o.getValue();
        if (value != null && (rectF = (RectF) editorTransformVM.n.getValue()) != null) {
            boolean a2 = aji.a(value, rectF, 0.5f);
            boolean z2 = true;
            boolean z3 = !a2;
            is4 is4 = ((rsh) editorTransformVM.c).d.b;
            Pose pose = is4.g;
            Pose pose2 = is4.e;
            AxisAngleTransform compositeRotate = pose.getCompositeRotate();
            if (!pose.equalsRzTSTransform(pose2) || !compositeRotate.getAllPastTransform().equalsTransform(IdentityMatrix.INSTANCE) || Float.compare(compositeRotate.getFormatAngle(), 0.0f) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !z3) {
                z2 = false;
            }
            mediatorLiveData.setValue(Boolean.valueOf(z2));
        }
    }

    public static final void z(EditorTransformVM editorTransformVM, MediatorLiveData mediatorLiveData) {
        RotationOrientation value;
        dfi value2 = editorTransformVM.l.getValue();
        if (value2 != null && (value = editorTransformVM.g.getValue()) != null) {
            float f2 = value2.b;
            int i2 = value2.f3248a;
            if (i2 == 0 || i2 == 9) {
                int i3 = a.f15835a[value.ordinal()];
                boolean z = true;
                if (!(i3 == 1 || i3 == 2)) {
                    if (i3 == 3 || i3 == 4) {
                        if (f2 != 0.0f) {
                            z = false;
                        }
                        f2 = z ? 0.0f : 1.0f / f2;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if (!Intrinsics.areEqual(f2, (Float) mediatorLiveData.getValue())) {
                mediatorLiveData.setValue(Float.valueOf(f2));
            }
        }
    }

    public final void A(RectF rectF, float[] fArr, boolean z) {
        RectF rectF2;
        AxisAngleTransform axisAngleTransform;
        float f2;
        Map<String, Object> map;
        Object obj;
        String obj2;
        Object obj3;
        T value = this.n.getValue();
        if (value != 0) {
            Intrinsics.checkNotNullExpressionValue(value, "checkNotNull(...)");
            RectF rectF3 = (RectF) value;
            c3d c3d = this.s;
            if (c3d != null) {
                kg8.c("EditorTransformVM", 3, new g(rectF, fArr));
                RectF rectF4 = aji.f1957a;
                Intrinsics.checkNotNullParameter(rectF, "<this>");
                Intrinsics.checkNotNullParameter(rectF3, "referenceRect");
                float width = rectF3.width();
                float height = rectF3.height();
                if (width <= 0.0f || height <= 0.0f) {
                    rectF2 = new RectF();
                } else {
                    float f3 = (float) 2;
                    float f4 = width / f3;
                    float f5 = height / f3;
                    float f6 = (float) 1;
                    float f7 = rectF3.left;
                    float f8 = rectF3.top;
                    rectF2 = new RectF(((rectF.left + f6) * f4) + f7, ((f6 - rectF.top) * f5) + f8, ((rectF.right + f6) * f4) + f7, kw5.a(f6, rectF.bottom, f5, f8));
                }
                Intrinsics.checkNotNullParameter(fArr, "modelMatrix");
                float[] fArr2 = (float[]) c3d.c.getValue();
                Intrinsics.checkNotNullParameter(fArr, "modelMatrix");
                Intrinsics.checkNotNullParameter(fArr2, "result");
                Matrix.multiplyMM(fArr2, 0, c3d.b, 0, fArr, 0);
                Matrix.multiplyMM(fArr2, 0, fArr2, 0, c3d.f2632a, 0);
                rsh rsh = (rsh) this.c;
                rsh.getClass();
                Intrinsics.checkNotNullParameter(rectF2, "clipRect");
                kg8.c("PreviewAnimControllerImpl", 3, new ush(rectF2, z));
                mx0 mx0 = rsh.d;
                mx0.x(rectF2);
                if (!z) {
                    mx0.e();
                }
                sqm b2 = this.b.b();
                if (b2 == null || (map = b2.b) == null || (obj = map.get("mirror_rotation")) == null || (obj2 = obj.toString()) == null) {
                    axisAngleTransform = null;
                } else {
                    Gson gson = dh6.b().f;
                    try {
                        Result.Companion companion = Result.Companion;
                        obj3 = Result.m99constructorimpl((AxisAngleTransform) gson.fromJson(obj2, (Class<Object>) AxisAngleTransform.class));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj3 = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r5 = Result.m102exceptionOrNullimpl(obj3);
                    if (r5 != null) {
                        kg8.l("EditorTransformVM", 3, "Failed to parse mirror rotation: ".concat(obj2), r5);
                    }
                    Object obj4 = AxisAngleTransform.Empty.INSTANCE;
                    boolean r52 = Result.m105isFailureimpl(obj3);
                    Object obj5 = obj3;
                    if (r52) {
                        obj5 = obj4;
                    }
                    axisAngleTransform = (AxisAngleTransform) obj5;
                }
                if (axisAngleTransform == null) {
                    axisAngleTransform = AxisAngleTransform.Empty.INSTANCE;
                }
                Intrinsics.checkNotNullParameter(rectF2, "<this>");
                PointF pointF = new PointF(rectF2.centerX(), rectF2.centerY());
                Intrinsics.checkNotNullParameter(fArr2, "matrix");
                Intrinsics.checkNotNullParameter(axisAngleTransform, "axisAngleTransform");
                Intrinsics.checkNotNullParameter(pointF, "cropCenter");
                kg8.c("PreviewAnimControllerImpl", 3, new kth(z, axisAngleTransform, pointF, fArr2));
                float[] fArr3 = new float[32];
                for (int i2 = 0; i2 < 32; i2++) {
                    if (i2 < fArr2.length) {
                        f2 = fArr2[i2];
                    } else {
                        f2 = 0.0f;
                    }
                    fArr3[i2] = f2;
                }
                CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
                com.oplus.gallery.foundation.opengl.transform.Matrix matrix = new com.oplus.gallery.foundation.opengl.transform.Matrix(fArr3);
                matrix.preConcat(rsh.n);
                compoundMatrixProxy.set(matrix);
                compoundMatrixProxy.setAxisAngleTransform(axisAngleTransform);
                compoundMatrixProxy.makeFinalMatrix(pointF.x, pointF.y);
                compoundMatrixProxy.set(compoundMatrixProxy.getFinalMatrix());
                mx0 mx02 = rsh.d;
                mx02.y(compoundMatrixProxy);
                if (!z) {
                    mx02.e();
                }
                kg8.c("PreviewAnimControllerImpl", 3, new lth(z));
                mx02.z();
                if (!z) {
                    mx02.e();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void B(boolean z) {
        float[] fArr;
        kg8.c("EditorTransformVM", 3, h.INSTANCE);
        bd2.f(this.e, EditorTransformVMState.STOPPING);
        i iVar = new i(this);
        if (!z) {
            iVar.invoke();
            return;
        }
        ipa ipa = this.b;
        sqm b2 = ipa.b();
        ksh ksh = this.c;
        if (b2 == null || (fArr = b2.f10042a) == null) {
            ((rsh) ksh).e(true);
        } else {
            RectF M0 = ipa.M0();
            if (M0 == null) {
                M0 = aji.f1957a;
            }
            Intrinsics.checkNotNull(M0);
            A(M0, fArr, true);
        }
        ((rsh) ksh).b(iVar);
    }

    public final Object C(Object obj, String str) {
        Object obj2;
        Map<String, Object> map;
        sqm b2 = this.b.b();
        Object obj3 = null;
        if (b2 == null || (map = b2.b) == null) {
            obj2 = null;
        } else {
            obj2 = map.get(str);
        }
        if (obj2 != null) {
            obj3 = obj2;
        }
        if (obj3 == null) {
            return obj;
        }
        return obj3;
    }

    public final float D() {
        RectF value = ((rsh) this.c).m.getValue();
        if (value == null) {
            return 1.0f;
        }
        ipa ipa = this.b;
        Size W = ipa.W();
        if (W == null) {
            W = new Size(ipa.getWidth(), ipa.getHeight());
        }
        ITimeline iTimeline = this.r;
        RectF b2 = aji.b(atk.a(W), aji.b((((float) iTimeline.getWidth()) / 1.0f) / ((float) iTimeline.getHeight()), value));
        RectF b3 = aji.b(atk.a(W), value);
        float width = b3.width() / b2.width();
        kg8.c("EditorTransformVM", 3, new o(b2, b3, width));
        return width;
    }

    public final boolean E() {
        if (this.e.getValue() == EditorTransformVMState.RUNNING) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:78:0x01ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F() {
        /*
        // Method dump skipped, instructions count: 732
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM.F():void");
    }

    public final void H(RectF rectF) {
        kg8.c("EditorTransformVM", 3, new m(rectF));
        this.o.setValue(rectF);
    }
}
