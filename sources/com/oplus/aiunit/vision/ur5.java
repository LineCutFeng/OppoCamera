package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.oplus.aiunit.vision.wp4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DoodleVM.kt */
/* loaded from: classes10.dex */
public final class ur5 extends s96 {
    public k8i<tr5> f;
    public ie7 g;
    public int h;
    public int i;
    public final c j;
    public final a k = new a(this);
    public final f l = new f(this);
    public final g m = new g(this);
    public final com.oplus.gallery.framework.abilities.editing.sink.a n;

    /* compiled from: DoodleVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ur5 f10944a;

        public a(ur5 ur5) {
            this.f10944a = ur5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            tr5 tr5;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            ur5 ur5 = this.f10944a;
            xpa xpa = ur5.c;
            if (xpa == null || (tr5 = (tr5) han.b(xpa, "DoodleVM/UiState")) == null) {
                tr5 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
            }
            tr5.a(DoodleBeanId.GENERATE_BITMAP);
            k8i<tr5> k8i = ur5.f;
            if (k8i != null) {
                k8i.a(tr5);
            }
            ur5.g = ie72;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DoodleVM.kt */
    @SourceDebugExtension({"SMAP\nDoodleVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoodleVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleVM$doodleRep$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,373:1\n1#2:374\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends irk<tr5, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ur5 f10945a;
        public final /* synthetic */ EditingVM b;

        /* compiled from: DoodleVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f10946a;

            static {
                int[] iArr = new int[DoodleBeanId.values().length];
                try {
                    iArr[DoodleBeanId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DoodleBeanId.REFRESH_PAINT_VIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DoodleBeanId.UPDATE_DOODLE_CANVAS_BITMAP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DoodleBeanId.CHANGE_UI_CONFIG.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DoodleBeanId.GENERATE_BITMAP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DoodleBeanId.RENDER_END.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DoodleBeanId.REFRESH_PAINT_VIEW_SCALE_DATA.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f10946a = iArr;
            }
        }

        public c(ur5 ur5, EditingVM editingVM) {
            this.f10945a = ur5;
            this.b = editingVM;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(tr5 tr5) {
            float[] fArr;
            Matrix matrix;
            Float f;
            Float f2;
            tr5 tr52;
            tr5 tr53;
            tr5 tr54;
            tr5 tr55;
            float[] fArr2;
            Matrix matrix2;
            Float f3;
            Float f4;
            tr5 tr56;
            boolean z;
            tr5 tr57;
            boolean z2;
            tr5 tr58 = tr5;
            Intrinsics.checkNotNullParameter(tr58, BusinessConstants.PARAM_ARG);
            int i = a.f10946a[tr58.f10481a.ordinal()];
            boolean z3 = true;
            ur5 ur5 = this.f10945a;
            Float f5 = null;
            switch (i) {
                case 1:
                    kg8.i("DoodleVM", new vr5(tr58), 2);
                    ur5.getClass();
                    dre dre = tr58.h;
                    if (dre != null) {
                        fArr = dre.f3386a;
                    } else {
                        fArr = null;
                    }
                    dre dre2 = new dre(false, false, null, 127);
                    dre dre3 = tr58.h;
                    if (dre3 != null) {
                        matrix = dre3.g;
                    } else {
                        matrix = null;
                    }
                    dre2.g = matrix;
                    if (matrix != null) {
                        matrix.getValues(fArr);
                    }
                    if (fArr != null) {
                        f = Float.valueOf(fArr[0]);
                    } else {
                        f = null;
                    }
                    dre2.b = f;
                    if (fArr != null) {
                        f2 = Float.valueOf(fArr[2]);
                    } else {
                        f2 = null;
                    }
                    dre2.c = f2;
                    if (fArr != null) {
                        f5 = Float.valueOf(fArr[5]);
                    }
                    dre2.d = f5;
                    if (fArr != null) {
                        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
                        dre2.f3386a = fArr;
                    }
                    xpa xpa = ur5.c;
                    if (xpa == null || (tr52 = (tr5) han.b(xpa, "DoodleVM/UiState")) == null) {
                        tr52 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                    }
                    tr52.a(DoodleBeanId.INIT);
                    tr52.e = ur5.h;
                    tr52.f = ur5.i;
                    tr52.h = dre2;
                    k8i<tr5> k8i = ur5.f;
                    if (k8i != null) {
                        k8i.a(tr52);
                        break;
                    }
                    break;
                case 2:
                    kg8.i("DoodleVM", new wr5(tr58), 2);
                    xpa xpa2 = ur5.c;
                    if (xpa2 == null || (tr53 = (tr5) han.b(xpa2, "DoodleVM/UiState")) == null) {
                        tr53 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                    }
                    tr53.a(DoodleBeanId.REFRESH_PAINT_VIEW);
                    tr53.g = false;
                    k8i<tr5> k8i2 = ur5.f;
                    if (k8i2 != null) {
                        k8i2.a(tr53);
                        break;
                    }
                    break;
                case 3:
                    kg8.i("DoodleVM", new xr5(tr58), 2);
                    Bitmap bitmap = tr58.k;
                    if (bitmap != null) {
                        xpa xpa3 = ur5.c;
                        if (xpa3 == null || (tr54 = (tr5) han.b(xpa3, "DoodleVM/UiState")) == null) {
                            tr54 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                        }
                        tr54.k = bitmap;
                    }
                    this.b.B(new aqi(3, tr58.k, ur5));
                    break;
                case 4:
                    kg8.i("DoodleVM", new yr5(tr58), 2);
                    xpa xpa4 = ur5.c;
                    if (xpa4 == null || (tr55 = (tr5) han.b(xpa4, "DoodleVM/UiState")) == null) {
                        tr55 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                    }
                    tr55.i = tr58.i;
                    tr55.j = tr58.j;
                    break;
                case 5:
                    kg8.i("DoodleVM", new zr5(tr58), 2);
                    ur5.getClass();
                    if (tr58.l) {
                        ur5.f9810a.B(new np(1, tr58.k, ur5));
                        break;
                    } else {
                        kg8.i("DoodleVM", new ds5(tr58), 2);
                        ie7 ie7 = ur5.g;
                        if (ie7 != null) {
                            ie7.a(false, true);
                            break;
                        }
                    }
                    break;
                case 6:
                    kg8.i("DoodleVM", new as5(tr58), 2);
                    ur5.getClass();
                    dre dre4 = tr58.h;
                    if (dre4 != null) {
                        fArr2 = dre4.f3386a;
                    } else {
                        fArr2 = null;
                    }
                    dre dre5 = new dre(false, false, null, 127);
                    dre dre6 = tr58.h;
                    if (dre6 != null) {
                        matrix2 = dre6.g;
                    } else {
                        matrix2 = null;
                    }
                    dre5.g = matrix2;
                    if (matrix2 != null) {
                        matrix2.getValues(fArr2);
                    }
                    if (fArr2 != null) {
                        f3 = Float.valueOf(fArr2[0]);
                    } else {
                        f3 = null;
                    }
                    dre5.b = f3;
                    if (fArr2 != null) {
                        f4 = Float.valueOf(fArr2[2]);
                    } else {
                        f4 = null;
                    }
                    dre5.c = f4;
                    if (fArr2 != null) {
                        f5 = Float.valueOf(fArr2[5]);
                    }
                    dre5.d = f5;
                    if (fArr2 != null) {
                        Intrinsics.checkNotNullParameter(fArr2, "<set-?>");
                        dre5.f3386a = fArr2;
                    }
                    xpa xpa5 = ur5.c;
                    if (xpa5 == null || (tr56 = (tr5) han.b(xpa5, "DoodleVM/UiState")) == null) {
                        tr56 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                    }
                    tr56.a(DoodleBeanId.RENDER_END);
                    dre dre7 = tr56.h;
                    if (dre7 == null || !dre7.e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    dre5.e = z;
                    if (dre7 == null || !dre7.f) {
                        z3 = false;
                    }
                    dre5.f = z3;
                    tr56.h = dre5;
                    k8i<tr5> k8i3 = ur5.f;
                    if (k8i3 != null) {
                        k8i3.a(tr56);
                        break;
                    }
                    break;
                case 7:
                    kg8.c("DoodleVM", 3, new bs5(tr58));
                    xpa xpa6 = ur5.c;
                    if (xpa6 == null || (tr57 = (tr5) han.b(xpa6, "DoodleVM/UiState")) == null) {
                        tr57 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                    }
                    dre dre8 = tr57.h;
                    if (dre8 != null) {
                        dre dre9 = tr58.h;
                        if (dre9 == null || !dre9.e) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        dre8.e = z2;
                    }
                    if (dre8 != null) {
                        dre dre10 = tr58.h;
                        if (dre10 == null || !dre10.f) {
                            z3 = false;
                        }
                        dre8.f = z3;
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DoodleVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate]";
        }
    }

    /* compiled from: DoodleVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleVM$onCreate$3", f = "DoodleVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ur5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ur5 ur5, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = ur5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ur5 ur5 = this.this$0;
                ur5.f9810a.b.c(IAvSink.AvSinkType.BITMAP, ur5.n);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DoodleVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ur5 f10947a;

        public f(ur5 ur5) {
            this.f10947a = ur5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            tr5 tr5;
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            ur5 ur5 = this.f10947a;
            ur5.getClass();
            kg8.i("DoodleVM", gs5.INSTANCE, 2);
            xpa xpa = ur5.c;
            if (xpa == null || (tr5 = (tr5) han.b(xpa, "DoodleVM/UiState")) == null) {
                tr5 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
            }
            tr5.a(DoodleBeanId.OPERATING_REDO);
            k8i<tr5> k8i = ur5.f;
            if (k8i != null) {
                k8i.a(tr5);
            }
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DoodleVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ur5 f10948a;

        public g(ur5 ur5) {
            this.f10948a = ur5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            tr5 tr5;
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            ur5 ur5 = this.f10948a;
            ur5.getClass();
            kg8.i("DoodleVM", hs5.INSTANCE, 2);
            xpa xpa = ur5.c;
            if (xpa == null || (tr5 = (tr5) han.b(xpa, "DoodleVM/UiState")) == null) {
                tr5 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
            }
            tr5.a(DoodleBeanId.OPERATING_UNDO);
            k8i<tr5> k8i = ur5.f;
            if (k8i != null) {
                k8i.a(tr5);
            }
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ur5(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.j = new c(this, editingVM);
        int i = wp4.b.d;
        this.n = new com.oplus.gallery.framework.abilities.editing.sink.a(i, i, new Function4<Bitmap, Integer, Integer, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.ur5.b
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
                invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(bitmap, "p0");
                ur5 ur5 = (ur5) this.receiver;
                ur5.getClass();
                kg8.c("DoodleVM", 3, new is5(bitmap, i2, i3, i4));
                xk4.a(bitmap);
                ur5.f9810a.b.K(IAvSink.AvSinkType.BITMAP, ur5.n);
                Job unused = BuildersKt__Builders_commonKt.launch$default(ur5, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new js5(ur5, bitmap, null), 2, null);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        k8i<tr5> k8i;
        ioa ioa;
        super.onCreate();
        kg8.i("DoodleVM", d.INSTANCE, 2);
        xpa xpa = this.c;
        if (xpa != null) {
            k8i = xpa.k("DoodleVM/UiState", this.j);
        } else {
            k8i = null;
        }
        this.f = k8i;
        if (!(xpa == null || (ioa = (ioa) han.b(xpa, "PreviewVM/CurrentTexture")) == null)) {
            this.h = ioa.getWidth();
            this.i = ioa.getHeight();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new e(this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "DoodleVM/UiState", this.j, this.f);
        }
        this.f9810a.b.K(IAvSink.AvSinkType.BITMAP, this.n);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.k);
            xpa.b("OperatingAction/Redo", this.l);
            xpa.b("OperatingAction/Undo", this.m);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.k);
            xpa.o("OperatingAction/Redo", this.l);
            xpa.o("OperatingAction/Undo", this.m);
        }
    }
}
