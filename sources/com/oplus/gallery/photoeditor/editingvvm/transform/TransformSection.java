package com.oplus.gallery.photoeditor.editingvvm.transform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.oplus.aiunit.eraser.data.AutoCorrectionResult;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.arm;
import com.oplus.aiunit.vision.bge;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c03;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.drm;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.ftm;
import com.oplus.aiunit.vision.g6e;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gqm;
import com.oplus.aiunit.vision.grm;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.hrm;
import com.oplus.aiunit.vision.iy0;
import com.oplus.aiunit.vision.jsh;
import com.oplus.aiunit.vision.k5j;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pth;
import com.oplus.aiunit.vision.q31;
import com.oplus.aiunit.vision.ry4;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.tyl;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.ws2;
import com.oplus.aiunit.vision.x18;
import com.oplus.aiunit.vision.yde;
import com.oplus.aiunit.vision.zva;
import com.oplus.aiunit.vision.zvh;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import com.oplus.gallery.photoeditor.editingvvm.operating.e;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewContentClipMode;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewGesture;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import com.oplus.gallery.photoeditor.editingvvm.transform.autocorrection.proxy.AutoCorrectionErrorType;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.tbl.exoplayer2.audio.WavUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: TransformSection.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0002\f\rB\u001b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/TransformSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter$a;", "Lcom/oplus/aiunit/vision/tyl;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTransformSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformSection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1953:1\n1864#2,3:1954\n350#2,7:1960\n1864#2,3:1967\n1864#2,3:1970\n1855#2,2:1973\n1864#2,3:1975\n1864#2,3:1978\n1864#2,3:1981\n1774#2,4:1984\n29#3:1957\n81#4:1958\n1#5:1959\n11065#6:1988\n11400#6,3:1989\n*S KotlinDebug\n*F\n+ 1 TransformSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformSection\n*L\n491#1:1954,3\n1301#1:1960,7\n1358#1:1967,3\n1375#1:1970,3\n1388#1:1973,2\n1430#1:1975,3\n1526#1:1978,3\n1758#1:1981,3\n1815#1:1984,4\n523#1:1957\n523#1:1958\n1938#1:1988\n1938#1:1989,3\n*E\n"})
/* loaded from: classes10.dex */
public final class TransformSection extends BaseEditingSection implements View.OnClickListener, BaseRecyclerAdapter.a<tyl>, EditorLinearListView.d {
    public static final doj g0 = new doj(TransformSection.class);
    public static final ArrayList h0;
    public final Lazy C;
    public int E;
    public final TransformSection$ratioMenuDataAdapter$1 H;
    public final Lazy O;
    public gmd<Unit> R;
    public gmd<Unit> U;
    public gmd<Unit> W;
    public RuleScrollerView q;
    public View r;
    public ImageView s;
    public View t;
    public ImageView u;
    public View v;
    public EditorLinearListView w;
    public final Lazy x = LazyKt.lazy(new n(this));
    public final float y = 1.0f;
    public final Lazy z = LazyKt.lazy(new i(this));
    public final Lazy A = LazyKt.lazy(new v(this));
    public final Lazy B = LazyKt.lazy(new z(this));
    public final arm D = new arm(this);
    public final o F = new o(this);
    public final LinkedHashMap G = new LinkedHashMap();
    public final a P = new a();
    public final int Q = this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_photo_editor_clip_ratio_menu_pop_window_width);
    public final c0 S = c0.INSTANCE;
    public final d0 T = new d0(this);
    public boolean V = true;
    public final g X = new g(this);
    public bwa Y = new bwa(null);
    public final w Z = new w(this);
    public final t a0 = new t(this);
    public final e b0 = new e(this);
    public final x c0 = new x(this);
    public final u d0 = new u(this);
    public final f e0 = new f(this);
    public final j f0 = new j(this);

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ float $horizontalDegree;
        final /* synthetic */ float $rotateDegree;
        final /* synthetic */ float $scale;
        final /* synthetic */ float $verticalDegree;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(float f, float f2, float f3, float f4) {
            super(0);
            this.$rotateDegree = f;
            this.$verticalDegree = f2;
            this.$horizontalDegree = f3;
            this.$scale = f4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rotateImageToDstDegrees, rotateDegree=" + this.$rotateDegree + ", verticalDegree=" + this.$verticalDegree + ", horizontalDegree=" + this.$horizontalDegree + ", scale=" + this.$scale;
        }
    }

    /* compiled from: TransformSection.kt */
    @SourceDebugExtension({"SMAP\nTransformSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformSection$RuleSelectValueChangeListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1953:1\n1#2:1954\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b implements RuleScrollerView.a {

        /* renamed from: a  reason: collision with root package name */
        public float f15043a;
        public int b;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $finalValue;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$finalValue = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onChangeValueComplete] value: " + this.$finalValue;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:101:0x01f7  */
        /* JADX WARNING: Removed duplicated region for block: B:102:0x0207  */
        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void B(int r28, boolean r29) {
            /*
            // Method dump skipped, instructions count: 546
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection.b.B(int, boolean):void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void S(int r4) {
            /*
                r3 = this;
                com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection$b$a r0 = new com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection$b$a
                r0.<init>(r4)
                java.lang.String r4 = "TransformSection"
                r1 = 3
                com.oplus.aiunit.vision.kg8.c(r4, r1, r0)
                com.oplus.aiunit.vision.doj r4 = com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection.g0
                com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection r3 = com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection.this
                r3.J0()
                com.oplus.gallery.photoeditor.widget.RuleScrollerView r4 = r3.q
                r0 = 0
                r1 = 1
                if (r4 == 0) goto L_0x0022
                com.coui.appcompat.scroll.SpringOverScroller r4 = r4.R
                boolean r4 = r4.isCOUIFinished()
                if (r4 != r1) goto L_0x0022
                r4 = r1
                goto L_0x0023
            L_0x0022:
                r4 = r0
            L_0x0023:
                if (r4 == 0) goto L_0x002c
                com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r4 = r3.w
                if (r4 == 0) goto L_0x002c
                r4.setTouchable(r1)
            L_0x002c:
                com.oplus.gallery.photoeditor.widget.RuleScrollerView r4 = r3.q
                if (r4 == 0) goto L_0x0045
                android.animation.AnimatorSet r2 = r4.i0
                if (r2 == 0) goto L_0x003a
                boolean r2 = r2.isRunning()
                if (r2 != 0) goto L_0x0040
            L_0x003a:
                boolean r4 = r4.u0
                if (r4 != 0) goto L_0x0040
                r4 = r1
                goto L_0x0041
            L_0x0040:
                r4 = r0
            L_0x0041:
                if (r4 != r1) goto L_0x0045
                r4 = r1
                goto L_0x0046
            L_0x0045:
                r4 = r0
            L_0x0046:
                if (r4 == 0) goto L_0x0057
                com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView r3 = r3.D0()
                r3.getClass()
                com.oplus.aiunit.vision.r5j r4 = new com.oplus.aiunit.vision.r5j
                r4.<init>(r3)
                com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.u(r3, r0, r4, r1)
            L_0x0057:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection.b.S(int):void");
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void d() {
            float f;
            RuleScrollerView ruleScrollerView = TransformSection.this.q;
            if (ruleScrollerView != null) {
                f = ruleScrollerView.getHighPrecisionValue();
            } else {
                f = 0.0f;
            }
            this.f15043a = f;
            a aVar = TransformSection.this.P;
            aVar.getClass();
            kg8.c("TransformSection", 3, b.INSTANCE);
            TransformSection transformSection = TransformSection.this;
            synchronized (aVar) {
                if (aVar.f15042a) {
                    doj doj = TransformSection.g0;
                    aVar.b = transformSection.i0().b.b().getScale();
                    aVar.f15042a = false;
                }
                Unit unit = Unit.INSTANCE;
            }
            EditorLinearListView editorLinearListView = TransformSection.this.w;
            if (editorLinearListView != null) {
                editorLinearListView.setTouchable(false);
            }
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final boolean f() {
            doj doj = TransformSection.g0;
            TransformSection transformSection = TransformSection.this;
            transformSection.z0();
            return !transformSection.i0().f.a();
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $deltaDegreeRotate;
        final /* synthetic */ float $horizontalDegree;
        final /* synthetic */ float $verticalDegree;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(int i, float f, float f2) {
            super(0);
            this.$deltaDegreeRotate = i;
            this.$verticalDegree = f;
            this.$horizontalDegree = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rotateImageToDstDegrees, deltaDegreeRotate=" + this.$deltaDegreeRotate + ", dstDegreeVertical=" + this.$verticalDegree + ", dstDegreeHorizontal=" + this.$horizontalDegree;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15044a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[AutoCorrectionErrorType.values().length];
            try {
                iArr[AutoCorrectionErrorType.ERROR_NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AutoCorrectionErrorType.ERROR_SERVICE_BUSY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AutoCorrectionErrorType.ERROR_SENSITIVE_CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AutoCorrectionErrorType.ERROR_REACH_DAY_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15044a = iArr;
            int[] iArr2 = new int[RotateOrientation.values().length];
            try {
                iArr2[RotateOrientation.ROTATE_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RotateOrientation.ROTATE_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RotateOrientation.ROTATE_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.b, Unit> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(1);
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addClipFrameView]";
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends Lambda implements Function1<ftm, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ftm $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ftm ftm) {
                super(0);
                this.$it = ftm;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[transformObserver] bean: " + this.$it;
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ RectF $drawingOutBound;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(RectF rectF) {
                super(0);
                this.$drawingOutBound = rectF;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateClipRect] displayRect, drawingOutBound: " + this.$drawingOutBound;
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[transformObserver] do nothing";
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class d {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15045a;

            static {
                int[] iArr = new int[TransformBeanId.values().length];
                try {
                    iArr[TransformBeanId.RECOVER_CLICKED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TransformBeanId.ROTATE_ORIENTATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TransformBeanId.MIRROR_ORIENTATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TransformBeanId.RATIO_ENTRY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TransformBeanId.RECOVER_UI.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[TransformBeanId.UPDATE_CLIP_RECT.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f15045a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ftm ftm) {
            invoke(ftm);
            return Unit.INSTANCE;
        }

        public final void invoke(ftm ftm) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(ftm, "it");
            kg8.c("TransformSection", 3, new a(ftm));
            int i3 = 0;
            switch (d.f15045a[ftm.f4278a.ordinal()]) {
                case 1:
                    TransformSection transformSection = this.this$0;
                    doj doj = TransformSection.g0;
                    transformSection.getClass();
                    kg8.c("TransformSection", 3, new grm(ftm));
                    transformSection.z0();
                    transformSection.U0(RotateOrientation.ROTATE_TOP, false);
                    MirrorOrientation mirrorOrientation = MirrorOrientation.MIRROR_NONE;
                    kg8.c("TransformSection", 3, new hrm(mirrorOrientation));
                    ImageView imageView = transformSection.u;
                    if (mirrorOrientation.isHorizontalMirror()) {
                        i = R$drawable.picture3d_editor_ic_mirror_second;
                    } else {
                        i = R$drawable.picture3d_editor_ic_mirror_first;
                    }
                    transformSection.P0(imageView, i, false);
                    transformSection.R0(Ratio.RATIO_FREE);
                    Iterable iterable = transformSection.C0().c;
                    Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
                    int i4 = 0;
                    for (Object obj : iterable) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        sl6 sl6 = (sl6) obj;
                        boolean z = sl6.getViewId() == R$id.picture3d_editor_id_calibration_auto;
                        sl6.setDisableStyle(z);
                        if (!z) {
                            sl6.setLoadProgress(0.0f);
                            sl6.setOldLoadProgress(0.0f);
                            sl6.setCenterText(transformSection.I0() ? "0" : "");
                        }
                        transformSection.C0().notifyItemChanged(i4);
                        i4 = i5;
                    }
                    EditorLinearListView editorLinearListView = transformSection.w;
                    if (editorLinearListView != null) {
                        editorLinearListView.smoothScrollToPosition(0);
                    }
                    RuleScrollerView ruleScrollerView = transformSection.q;
                    if (ruleScrollerView != null) {
                        ruleScrollerView.setCurrentValue(0);
                    }
                    RuleScrollerView ruleScrollerView2 = transformSection.q;
                    if (ruleScrollerView2 != null) {
                        ruleScrollerView2.setEnablePaintAlpha(true);
                    }
                    for (b bVar : transformSection.G.values()) {
                        bVar.f15043a = 0.0f;
                        bVar.b = 0;
                    }
                    transformSection.D0().setEnableChangeMaskClip(true);
                    RuleScrollerView ruleScrollerView3 = transformSection.q;
                    if (ruleScrollerView3 != null) {
                        ruleScrollerView3.p();
                    }
                    transformSection.L0(c.f.f14989a);
                    RuleScrollerView ruleScrollerView4 = transformSection.q;
                    if (ruleScrollerView4 != null) {
                        ruleScrollerView4.setCurrentValue(0);
                    }
                    transformSection.S0();
                    transformSection.A0().c(ICapsuleViewController.EnhanceEvent.ENHANCE_RESTORE);
                    Iterable iterable2 = transformSection.C0().c;
                    Intrinsics.checkNotNullExpressionValue(iterable2, "getData(...)");
                    for (Object obj2 : iterable2) {
                        int i6 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        sl6 sl62 = (sl6) obj2;
                        transformSection.Q0(i3);
                        i3 = i6;
                    }
                    return;
                case 2:
                    TransformSection transformSection2 = this.this$0;
                    RotateOrientation rotateOrientation = ftm.f;
                    boolean z2 = ftm.o;
                    doj doj2 = TransformSection.g0;
                    transformSection2.U0(rotateOrientation, z2);
                    return;
                case 3:
                    TransformSection transformSection3 = this.this$0;
                    MirrorOrientation mirrorOrientation2 = ftm.e;
                    boolean z3 = ftm.o;
                    doj doj3 = TransformSection.g0;
                    transformSection3.getClass();
                    kg8.c("TransformSection", 3, new hrm(mirrorOrientation2));
                    ImageView imageView2 = transformSection3.u;
                    if (mirrorOrientation2.isHorizontalMirror()) {
                        i2 = R$drawable.picture3d_editor_ic_mirror_second;
                    } else {
                        i2 = R$drawable.picture3d_editor_ic_mirror_first;
                    }
                    transformSection3.P0(imageView2, i2, z3);
                    TransformSection transformSection4 = this.this$0;
                    ftm ftm2 = (ftm) han.b(transformSection4.j, "TransformVM/UiState");
                    if (ftm2 == null) {
                        ftm2 = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                    }
                    Iterable iterable3 = transformSection4.C0().c;
                    Intrinsics.checkNotNullExpressionValue(iterable3, "getData(...)");
                    int i7 = 0;
                    for (Object obj3 : iterable3) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        sl6 sl63 = (sl6) obj3;
                        if (ArraysKt.contains(new int[]{R$id.picture3d_editor_id_calibration, R$id.picture3d_editor_id_calibration_horizontal}, sl63.getViewId()) && ftm2.c.get(Integer.valueOf(sl63.getViewId())) != null) {
                            gqm gqm = ftm2.c.get(Integer.valueOf(sl63.getViewId()));
                            sl63.setLoadProgress(gqm != null ? gqm.a() : 0.0f);
                            gqm gqm2 = ftm2.c.get(Integer.valueOf(sl63.getViewId()));
                            sl63.setOldLoadProgress(gqm2 != null ? gqm2.a() : 0.0f);
                            transformSection4.C0().Q(i7);
                            if (ftm2.b(ftm2.b) == i7) {
                                if (sl63.getCenterText().length() > 0) {
                                    gqm gqm3 = ftm2.c.get(Integer.valueOf(sl63.getViewId()));
                                    sl63.setCenterText(String.valueOf(gqm3 != null ? gqm3.e : 0));
                                }
                                RuleScrollerView ruleScrollerView5 = transformSection4.q;
                                if (ruleScrollerView5 != null) {
                                    ruleScrollerView5.setCurrentValue(-ruleScrollerView5.getCurrentValue());
                                }
                            }
                        }
                        i7 = i8;
                    }
                    return;
                case 4:
                    TransformSection transformSection5 = this.this$0;
                    Ratio ratio = ftm.i;
                    doj doj4 = TransformSection.g0;
                    transformSection5.R0(ratio);
                    return;
                case 5:
                    TransformSection transformSection6 = this.this$0;
                    List<? extends sl6> list = ftm.d;
                    doj doj5 = TransformSection.g0;
                    if (transformSection6.C0().c.isEmpty()) {
                        transformSection6.C0().O(list);
                    } else {
                        transformSection6.C0().c.clear();
                        transformSection6.C0().c.addAll(list);
                    }
                    this.this$0.R0(ftm.i);
                    TransformSection transformSection7 = this.this$0;
                    transformSection7.getClass();
                    int b2 = ftm.b(ftm.b);
                    if (b2 >= 0) {
                        transformSection7.K0(b2, ftm.b, true);
                        transformSection7.C0().Q(b2);
                        RuleScrollerView ruleScrollerView6 = transformSection7.q;
                        if (ruleScrollerView6 != null) {
                            ruleScrollerView6.setEnablePaintAlpha(ftm.a().f);
                            return;
                        }
                        return;
                    }
                    return;
                case 6:
                    TransformSection transformSection8 = this.this$0;
                    doj doj6 = TransformSection.g0;
                    RectF a2 = transformSection8.i0().e.a();
                    kg8.c("TransformSection", 3, new b(a2));
                    this.this$0.D0().B(a2);
                    return;
                default:
                    kg8.c("TransformSection", 3, c.INSTANCE);
                    return;
            }
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<zw0, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zw0 zw0) {
            invoke(zw0);
            return Unit.INSTANCE;
        }

        public final void invoke(zw0 zw0) {
            Intrinsics.checkNotNullParameter(zw0, "it");
            a aVar = this.this$0.P;
            synchronized (aVar) {
                Intrinsics.checkNotNullParameter(zw0, "operation");
                boolean z = true;
                boolean z2 = !(Intrinsics.areEqual(zw0, zw0.j.h) ? true : Intrinsics.areEqual(zw0, zw0.l.h) ? true : Intrinsics.areEqual(zw0, zw0.g.h));
                if (!aVar.f15042a && !z2) {
                    z = false;
                }
                aVar.f15042a = z;
            }
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasModified;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(boolean z) {
            super(0);
            this.$hasModified = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateRestoreBtnState]: hasModified=" + this.$hasModified;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            invoke(dVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            if (Intrinsics.areEqual(dVar, d.b.f14999a)) {
                TransformSection transformSection = this.this$0;
                doj doj = TransformSection.g0;
                RotateClipFrameView D0 = transformSection.D0();
                if (D0.v()) {
                    D0.A(false, false);
                    D0.t(0);
                    D0.invalidate();
                }
            } else if (!Intrinsics.areEqual(dVar, d.c.f15000a) && Intrinsics.areEqual(dVar, d.a.f14998a)) {
                TransformSection transformSection2 = this.this$0;
                doj doj2 = TransformSection.g0;
                RotateClipFrameView D02 = transformSection2.D0();
                int i = RotateClipFrameView.e0;
                D02.w(false);
            }
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ RotateOrientation $rotateOrientation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(RotateOrientation rotateOrientation) {
            super(0);
            this.$rotateOrientation = rotateOrientation;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateRotateIcon] rotateOrientation: " + this.$rotateOrientation;
        }
    }

    /* compiled from: TransformSection.kt */
    @SourceDebugExtension({"SMAP\nTransformSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformSection$autoCorrectionDoneObserver$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1953:1\n1864#2,2:1954\n1866#2:1957\n1#3:1956\n*S KotlinDebug\n*F\n+ 1 TransformSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformSection$autoCorrectionDoneObserver$1\n*L\n463#1:1954,2\n463#1:1957\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<AutoCorrectionResult, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ AutoCorrectionResult $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AutoCorrectionResult autoCorrectionResult) {
                super(0);
                this.$result = autoCorrectionResult;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("autoCorrectionDoneObserver, rotationX=");
                AutoCorrectionResult autoCorrectionResult = this.$result;
                Double d = null;
                sb.append(autoCorrectionResult != null ? Double.valueOf(autoCorrectionResult.getRotationX()) : null);
                sb.append(", rotationY=");
                AutoCorrectionResult autoCorrectionResult2 = this.$result;
                sb.append(autoCorrectionResult2 != null ? Double.valueOf(autoCorrectionResult2.getRotationY()) : null);
                sb.append(", rotationZ=");
                AutoCorrectionResult autoCorrectionResult3 = this.$result;
                if (autoCorrectionResult3 != null) {
                    d = Double.valueOf(autoCorrectionResult3.getRotationZ());
                }
                sb.append(d);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AutoCorrectionResult autoCorrectionResult) {
            invoke(autoCorrectionResult);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable, com.oplus.gallery.foundation.ui.notification.NotificationAction$ToastAction$Duration, java.lang.Integer] */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x01b5, code lost:
            if (r11 != false) goto L_0x01bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:87:0x01bb, code lost:
            if (r11 != false) goto L_0x01bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:88:0x01bd, code lost:
            r3 = -r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:91:0x01c2, code lost:
            if (r11 != false) goto L_0x01ca;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x01c8, code lost:
            if (r11 != false) goto L_0x01ca;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:95:0x01ca, code lost:
            r3 = -r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:96:0x01cb, code lost:
            r5 = r1;
            r1 = r5;
         */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x014c  */
        /* JADX WARNING: Removed duplicated region for block: B:74:0x015e A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x015f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.eraser.data.AutoCorrectionResult r27) {
            /*
            // Method dump skipped, instructions count: 708
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection.g.invoke(com.oplus.aiunit.eraser.data.AutoCorrectionResult):void");
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<ICapsuleViewController> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(TransformSection transformSection, ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.this$0 = transformSection;
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ICapsuleViewController invoke() {
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            if (!(!transformSection.I0())) {
                return new com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.a();
            }
            ala<EditingFragment, EditingVM> ala = this.$sectionBus;
            TransformSection transformSection2 = this.this$0;
            transformSection2.getClass();
            drm drm = new drm(transformSection2);
            TransformSection transformSection3 = this.this$0;
            transformSection3.getClass();
            return new c03(ala, true, drm, new erm(transformSection3));
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<COUIPopupWindow> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TransformSection transformSection) {
            super(0);
            this.this$0 = transformSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIPopupWindow invoke() {
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            COUIPopupWindow cOUIPopupWindow = new COUIPopupWindow(transformSection.f);
            TransformSection transformSection2 = this.this$0;
            cOUIPopupWindow.setBackgroundDrawable(null);
            cOUIPopupWindow.setContentView((EditorLinearListView) transformSection2.A.getValue());
            return cOUIPopupWindow;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "it");
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            RotateClipFrameView D0 = transformSection.D0();
            D0.getClass();
            Intrinsics.checkNotNullParameter(rectF, "rect");
            D0.B(rectF);
            D0.postInvalidate();
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<yde, Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(1);
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            String e = yde.e();
            AvEffect.u.f14122a.getClass();
            return Boolean.valueOf(Intrinsics.areEqual(e, AvEffect.u.b));
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ mth $animationProperties;
        final /* synthetic */ Ref.BooleanRef $cropped;
        final /* synthetic */ Size $imageOriginSize;
        final /* synthetic */ Size $imageTargetSize;
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Ref.BooleanRef booleanRef, Size size, Size size2, TransformSection transformSection, mth mth) {
            super(0);
            this.$cropped = booleanRef;
            this.$imageOriginSize = size;
            this.$imageTargetSize = size2;
            this.this$0 = transformSection;
            this.$animationProperties = mth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isCropped], cropped=" + this.$cropped.element + ", size:(" + this.$imageOriginSize + ") -> (" + this.$imageTargetSize + ") || relativeScale=" + this.this$0.y + ", clipChanged=" + this.$animationProperties.g.c();
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $cropped;
        final /* synthetic */ boolean $forceHide;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z, boolean z2) {
            super(0);
            this.$forceHide = z;
            this.$cropped = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "judgeAndNotifyImageCropped, forceHide=" + this.$forceHide + ", cropped=" + this.$cropped;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<TransformMenuAdapter> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(TransformSection transformSection) {
            super(0);
            this.this$0 = transformSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TransformMenuAdapter invoke() {
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            if (transformSection.I0()) {
                return new SpecifiedTransformMenuAdapter(this.this$0.f);
            }
            return new TransformMenuAdapter(this.this$0.f, CollectionsKt.emptyList());
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class o implements BaseRecyclerAdapter.a<sl6> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TransformSection f15046a;

        public o(TransformSection transformSection) {
            this.f15046a = transformSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("TransformSection", 3, new e(view, i));
            doj doj = TransformSection.g0;
            TransformSection transformSection = this.f15046a;
            sl6 sl62 = (sl6) transformSection.C0().c.get(i);
            if (sl62 != null) {
                sl62.setCenterText("");
            }
            transformSection.C0().Q(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("TransformSection", 3, new d(view, i));
            TransformSection transformSection = this.f15046a;
            transformSection.E = i;
            transformSection.K0(i, view.getId(), false);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            boolean z;
            float f;
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("TransformSection", 3, new c(view, i));
            TransformSection transformSection = this.f15046a;
            if (transformSection.E == i) {
                vpa vpa = transformSection.j;
                ftm ftm = (ftm) han.b(vpa, "TransformVM/UiState");
                if (ftm == null) {
                    ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                }
                if (ftm.b == R$id.picture3d_editor_id_calibration_auto) {
                    transformSection.z0();
                    if (!ftm.a().f) {
                        gmd<Unit> gmd = transformSection.R;
                        if (gmd != null) {
                            ftm.d(TransformBeanId.OPEN_AUTO_CORRECTION);
                            Unit unit = Unit.INSTANCE;
                            gmd.a(ftm);
                            return;
                        }
                        return;
                    }
                    transformSection.N0(0.0f, 0.0f, 0.0f, transformSection.i0().b.b().getScale());
                    ftm ftm2 = (ftm) han.b(vpa, "TransformVM/UiState");
                    if (ftm2 == null) {
                        ftm2 = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                    }
                    Iterable iterable = transformSection.C0().c;
                    Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
                    int i2 = 0;
                    for (Object obj : iterable) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        sl6 sl63 = (sl6) obj;
                        int viewId = sl63.getViewId();
                        if (viewId == R$id.picture3d_editor_id_calibration_auto) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gqm gqm = ftm2.c.get(Integer.valueOf(viewId));
                        if (gqm != null) {
                            gqm.f = !z;
                            gqm.e = gqm.f4708a;
                        } else {
                            gqm = null;
                        }
                        if (gqm != null) {
                            f = gqm.a();
                        } else {
                            f = 0.0f;
                        }
                        sl63.setLoadProgress(f);
                        sl63.setOldLoadProgress(f);
                        sl63.setDisableStyle(z);
                        transformSection.C0().Q(i2);
                        i2 = i3;
                    }
                    RuleScrollerView ruleScrollerView = transformSection.q;
                    if (ruleScrollerView != null) {
                        ruleScrollerView.setEnablePaintAlpha(true);
                    }
                    ftm2.d(TransformBeanId.NONE);
                    gmd<Unit> gmd2 = transformSection.R;
                    if (gmd2 != null) {
                        gmd2.a(ftm2);
                    }
                } else {
                    gqm a2 = ftm.a();
                    a2.f = !a2.f;
                    if (ftm.b(ftm.b) >= 0) {
                        boolean z2 = a2.f;
                        ftm ftm3 = (ftm) han.b(vpa, "TransformVM/UiState");
                        if (ftm3 == null) {
                            ftm3 = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                        }
                        int i4 = ftm3.b;
                        int i5 = R$id.picture3d_editor_id_calibration;
                        if (i4 == i5) {
                            transformSection.L0(new c.g((float) ftm3.c(i5, true), transformSection.i0().b.b().getScale()));
                        } else {
                            int i6 = R$id.picture3d_editor_id_calibration_horizontal;
                            if (i4 == i6) {
                                transformSection.L0(new c.i(-((float) ftm3.c(R$id.picture3d_editor_id_calibration_vertical, true)), (float) ftm3.c(i6, true), transformSection.i0().b.b().getScale()));
                            } else {
                                int i7 = R$id.picture3d_editor_id_calibration_vertical;
                                if (i4 == i7) {
                                    transformSection.L0(new c.i(-((float) ftm3.c(i7, true)), (float) ftm3.c(i6, true), transformSection.i0().b.b().getScale()));
                                }
                            }
                        }
                        transformSection.L0(c.e.f14988a);
                        if (sl62 != null) {
                            sl62.setDisableStyle(!z2);
                        }
                        if (!z2 && sl62 != null) {
                            sl62.setCenterText("");
                        }
                        transformSection.C0().Q(i);
                        RuleScrollerView ruleScrollerView2 = transformSection.q;
                        if (ruleScrollerView2 != null) {
                            ruleScrollerView2.setEnablePaintAlpha(z2);
                        }
                        transformSection.M0();
                    }
                }
                ftm.d(TransformBeanId.NONE);
                gmd<Unit> gmd3 = transformSection.R;
                if (gmd3 != null) {
                    gmd3.a(ftm);
                }
            }
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onClick] rotate, the animator is not ready, return";
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onClick] mirror, the animator is not ready, return";
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ boolean $needAnimate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i, boolean z) {
            super(0);
            this.$index = i;
            this.$needAnimate = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSelectedIndexChanged] index: " + this.$index + ", needAnimate: " + this.$needAnimate;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ ftm $bean;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(ftm ftm) {
            super(0);
            this.$bean = ftm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onUiConfigChanged] selectedIndex: ");
            ftm ftm = this.$bean;
            sb.append(ftm.b(ftm.b));
            return sb.toString();
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function1<hm5, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hm5 hm5) {
            invoke(hm5);
            return Unit.INSTANCE;
        }

        public final void invoke(hm5 hm5) {
            Intrinsics.checkNotNullParameter(hm5, "wrapper");
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            transformSection.D0().x(hm5.f5135a);
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function1<PreviewGesture, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15047a;

            static {
                int[] iArr = new int[PreviewGesture.values().length];
                try {
                    iArr[PreviewGesture.ScaleRotateStart.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PreviewGesture.OnScroll.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PreviewGesture.ScaleRotateEnd.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PreviewGesture.OnUpOrCancel.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f15047a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PreviewGesture previewGesture) {
            invoke(previewGesture);
            return Unit.INSTANCE;
        }

        public final void invoke(PreviewGesture previewGesture) {
            Intrinsics.checkNotNullParameter(previewGesture, "it");
            int i = a.f15047a[previewGesture.ordinal()];
            if (i == 1 || i == 2) {
                TransformSection transformSection = this.this$0;
                doj doj = TransformSection.g0;
                transformSection.D0().y();
            } else if (i == 3) {
                TransformSection transformSection2 = this.this$0;
                doj doj2 = TransformSection.g0;
                RotateClipFrameView D0 = transformSection2.D0();
                int i2 = RotateClipFrameView.e0;
                D0.t(200);
            } else if (i == 4) {
                TransformSection transformSection3 = this.this$0;
                doj doj3 = TransformSection.g0;
                RotateClipFrameView D02 = transformSection3.D0();
                int i3 = RotateClipFrameView.e0;
                D02.t(200);
            }
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<EditorLinearListView> {
        final /* synthetic */ TransformSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(TransformSection transformSection) {
            super(0);
            this.this$0 = transformSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorLinearListView invoke() {
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            View inflate = transformSection.n0().inflate(R$layout.picture3d_editor_rotate_clip_ratio_menu_layout, (ViewGroup) null);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView");
            EditorLinearListView editorLinearListView = (EditorLinearListView) inflate;
            editorLinearListView.setItemChangeAnimationEnable(true);
            return editorLinearListView;
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $ratioSelectorSwitch;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$ratioSelectorSwitch = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[ratioSelectorClickObserver] val: " + this.$ratioSelectorSwitch;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("TransformSection", 3, new a(z));
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            boolean z2 = false;
            if (((transformSection.E0(0) || transformSection.E0(1)) && !this.this$0.G0()) || z) {
                z2 = true;
            }
            this.this$0.A0().d(z2);
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[rememberedTransformEffectObserver] hasRemembered: " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("TransformSection", 3, new a(z));
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            transformSection.S0();
            if (!z) {
                vpa vpa = this.this$0.j;
                Boolean bool = Boolean.TRUE;
                han.e(vpa, "PreviewVM/IsTouchable", bool);
                han.e(this.this$0.j, "PreviewVM/IsScrollable", bool);
                this.this$0.D0().setEnableTouch(true);
            }
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<View> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.$sectionBus.e().findViewById(R$id.right_safe_area);
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function0<RotateClipFrameView> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Boolean> {
            public a(Object obj) {
                super(0, obj, TransformSection.class, "isEditorLandscape", "isEditorLandscape()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                doj doj = TransformSection.g0;
                return Boolean.valueOf(kw6.t(((TransformSection) this.receiver).f.k()));
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ TransformSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(TransformSection transformSection) {
                super(0);
                this.this$0 = transformSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                TransformSection transformSection = this.this$0;
                c.n nVar = c.n.f14997a;
                doj doj = TransformSection.g0;
                transformSection.L0(nVar);
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
            final /* synthetic */ TransformSection this$0;

            /* compiled from: TransformSection.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function1<f.a, Boolean> {
                final /* synthetic */ Function0<Unit> $block;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Function0<Unit> function0) {
                    super(1);
                    this.$block = function0;
                }

                public final Boolean invoke(f.a aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    this.$block.invoke();
                    return Boolean.TRUE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(TransformSection transformSection) {
                super(1);
                this.this$0 = transformSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
                invoke((Function0<Unit>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(function0, "block");
                TransformSection transformSection = this.this$0;
                doj doj = TransformSection.g0;
                han.m(transformSection.j, "PreviewVM/PreviewRenderState", false, new a(function0));
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function2<RectF, Boolean, Unit> {
            final /* synthetic */ TransformSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(TransformSection transformSection) {
                super(2);
                this.this$0 = transformSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Boolean bool) {
                invoke(rectF, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RectF rectF, boolean z) {
                Intrinsics.checkNotNullParameter(rectF, "clipRect");
                TransformSection transformSection = this.this$0;
                c.j jVar = new c.j(rectF);
                doj doj = TransformSection.g0;
                transformSection.L0(jVar);
                this.this$0.L0(c.h.f14991a);
                if (!z) {
                    this.this$0.L0(c.e.f14988a);
                }
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<Unit> {
            final /* synthetic */ TransformSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(TransformSection transformSection) {
                super(0);
                this.this$0 = transformSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                TransformSection transformSection = this.this$0;
                doj doj = TransformSection.g0;
                transformSection.z0();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(TransformSection transformSection) {
            super(0);
            this.this$0 = transformSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RotateClipFrameView invoke() {
            TransformSection transformSection = this.this$0;
            doj doj = TransformSection.g0;
            RotateClipFrameView rotateClipFrameView = new RotateClipFrameView(transformSection.f, new k5j(wp4.d.e, wp4.d.d, wp4.d.f, new a(this.this$0)));
            TransformSection transformSection2 = this.this$0;
            rotateClipFrameView.setEnableTouch(false);
            rotateClipFrameView.setForceDarkAllowed(false);
            rotateClipFrameView.setAnimationProperties(transformSection2.i0());
            rotateClipFrameView.setOnZoomToCenter(new b(transformSection2));
            rotateClipFrameView.setOnWaitNextGLFrame(new c(transformSection2));
            rotateClipFrameView.setOnClip(new d(transformSection2));
            rotateClipFrameView.setOnTouchDownDisplayArea(new e(transformSection2));
            return rotateClipFrameView;
        }
    }

    static {
        Ratio[] ratioArr = {Ratio.RATIO_FREE, Ratio.RATIO_ORIGINAL, Ratio.RATIO_1X1, Ratio.RATIO_4X3, Ratio.RATIO_3X4, Ratio.RATIO_16X9, Ratio.RATIO_9X16, Ratio.RATIO_3X2, Ratio.RATIO_2X3, Ratio.RATIO_MOVIE, Ratio.RATIO_XPAN};
        ArrayList arrayList = new ArrayList(11);
        for (int i2 = 0; i2 < 11; i2++) {
            arrayList.add(Float.valueOf(ratioArr[i2].getValue()));
        }
        h0 = arrayList;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransformSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.C = LazyKt.lazy(new y(ala));
        BaseActivity baseActivity = this.f;
        this.H = new TransformSection$ratioMenuDataAdapter$1(this, baseActivity, kw6.s(baseActivity, R$array.picture3d_editor_array_rotate_clip_ratio_id_array, R$array.picture3d_editor_array_rotate_clip_ratio_text_array));
        this.O = LazyKt.lazy(new h(this, ala));
    }

    public final ICapsuleViewController A0() {
        return (ICapsuleViewController) this.O.getValue();
    }

    public final PopupWindow B0() {
        return (PopupWindow) this.z.getValue();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_rotate_clip_toolbar_landscape;
        }
        if (I0()) {
            return R$layout.picture3d_editor_rotate_clip_toolbar_specified;
        }
        return R$layout.picture3d_editor_rotate_clip_toolbar;
    }

    public final TransformMenuAdapter C0() {
        return (TransformMenuAdapter) this.x.getValue();
    }

    public final RotateClipFrameView D0() {
        return (RotateClipFrameView) this.B.getValue();
    }

    public final boolean E0(int i2) {
        List list = (List) han.d(this.j, "OperatingVM/FindSpecificRecords", new x18(i2, RecordFindType.FIND_LAST, k.INSTANCE));
        if (list == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public final boolean F0() {
        boolean z2;
        mth i0 = i0();
        if (i0.b() <= 0 || i0.a() <= 0 || i0.i.isEmpty() || i0.j.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            return false;
        }
        if (i0().b.c() || i0().g.c() || E0(1) || Intrinsics.areEqual(han.b(this.j, "TransformVM/RememberedTransformEffect"), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final boolean G0() {
        int i2;
        boolean z2;
        mth i0 = i0();
        Size size = new Size(i0.b(), i0.a());
        Size f2 = w07.f(i0.g.a(), i0.c.a());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z3 = true;
        booleanRef.element = !g6e.a(size, f2);
        int height = size.getHeight() * size.getWidth();
        int height2 = f2.getHeight() * f2.getWidth();
        Collection<b> values = this.G.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            i2 = 0;
            for (b bVar : values) {
                if (Math.abs(bVar.f15043a % ((float) 180)) > 1.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            if (((float) Math.abs(height - height2)) / ((float) height) <= 0.05f) {
                z3 = false;
            }
            booleanRef.element = z3;
        }
        kg8.c("TransformSection", 3, new l(booleanRef, size, f2, this, i0));
        return booleanRef.element;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final /* bridge */ /* synthetic */ void H(View view, int i2, tyl tyl) {
    }

    public final boolean H0() {
        View view;
        if (!B0().isShowing()) {
            Window window = this.f.getWindow();
            if (window != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (view != null && this.e != null && this.v != null) {
                return false;
            }
        }
        return true;
    }

    public final boolean I0() {
        e9a m0 = m0();
        if (m0 == null || m0.e() != R$id.strategy_specific_transform) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final /* bridge */ /* synthetic */ void J(View view, int i2, tyl tyl) {
    }

    public final void J0() {
        boolean z2;
        Size size = new Size((int) i0().g.b().width(), (int) i0().g.b().height());
        boolean G0 = G0();
        boolean z3 = false;
        if (E0(0) || E0(1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z2 && !G0) || H0()) {
            z3 = true;
        }
        kg8.c("TransformSection", 3, new m(z3, G0));
        A0().b(new ry4(z3, size, G0));
        han.e(this.j, "TransformVM/ClickRatioSelector", Boolean.valueOf(H0()));
    }

    public final void K0(int i2, int i3, boolean z2) {
        boolean z3;
        int i4;
        kg8.c("TransformSection", 3, new r(i2, z2));
        C0().L(i2);
        EditorLinearListView editorLinearListView = this.w;
        if (editorLinearListView != null) {
            editorLinearListView.setKeepFocusItemPosition(i2);
        }
        vpa vpa = this.j;
        ftm ftm = (ftm) han.b(vpa, "TransformVM/UiState");
        if (ftm == null) {
            ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
        }
        ftm.b = i3;
        gqm a2 = ftm.a();
        RuleScrollerView ruleScrollerView = this.q;
        if (ruleScrollerView != null) {
            ftm ftm2 = (ftm) han.b(vpa, "TransformVM/UiState");
            if (ftm2 == null) {
                ftm2 = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
            }
            boolean z4 = true;
            if (ftm2.b == R$id.picture3d_editor_id_calibration_auto) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                i4 = 4;
            } else {
                i4 = 0;
            }
            ruleScrollerView.setVisibility(i4);
            if (!z3) {
                ruleScrollerView.setOnSelectValueChangeListener((RuleScrollerView.a) this.G.computeIfAbsent(Integer.valueOf(i2), new ws2(new f(this), 1)));
                int startValue = ruleScrollerView.getStartValue();
                int i5 = a2.b;
                if (startValue != i5) {
                    ruleScrollerView.setStartValue(i5);
                }
                int endValue = ruleScrollerView.getEndValue();
                int i6 = a2.c;
                if (endValue != i6) {
                    ruleScrollerView.setEndValue(i6);
                }
                ruleScrollerView.setMinScaleValue(((float) (ruleScrollerView.getEndValue() - ruleScrollerView.getStartValue())) / 30.0f);
                int currentValue = ruleScrollerView.getCurrentValue();
                int i7 = a2.e;
                if (currentValue == i7) {
                    z4 = false;
                }
                ruleScrollerView.setCurrentValue(i7);
                ruleScrollerView.setEnablePaintAlpha(a2.f);
                ruleScrollerView.p();
                if (z4 && a2.f) {
                    ruleScrollerView.r();
                }
            }
        }
    }

    public final void L0(com.oplus.gallery.photoeditor.editingvvm.preview.c cVar) {
        han.e(this.j, "Preview/AnimationCommand", cVar);
    }

    public final void M0() {
        Iterable iterable = C0().c;
        Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
        int i2 = 0;
        for (Object obj : iterable) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sl6 sl6 = (sl6) obj;
            if (sl6.getViewId() == R$id.picture3d_editor_id_calibration_auto) {
                ftm ftm = (ftm) han.b(this.j, "TransformVM/UiState");
                if (ftm == null) {
                    ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                }
                gqm gqm = ftm.c.get(Integer.valueOf(sl6.getViewId()));
                if (gqm != null && gqm.f) {
                    gqm.f = false;
                    sl6.setDisableStyle(true);
                    C0().Q(i2);
                    ftm.d(TransformBeanId.NONE);
                    gmd<Unit> gmd = this.R;
                    if (gmd != null) {
                        gmd.a(ftm);
                        return;
                    }
                    return;
                }
                return;
            }
            i2 = i3;
        }
    }

    public final void N0(float f2, float f3, float f4, float f5) {
        int i2;
        kg8.c("TransformSection", 3, new a0(f2, f3, f4, f5));
        ftm ftm = (ftm) han.b(this.j, "TransformVM/UiState");
        if (ftm == null) {
            ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
        }
        int round = Math.round(f2);
        gqm gqm = ftm.c.get(Integer.valueOf(R$id.picture3d_editor_id_calibration));
        if (gqm != null) {
            i2 = gqm.e;
        } else {
            i2 = 0;
        }
        int i3 = round - i2;
        kg8.c("TransformSection", 3, new b0(i3, f3, f4));
        L0(new c.g((float) i3, f5));
        L0(new c.i(-f3, f4, f5));
        L0(c.e.f14988a);
    }

    public final void O0(float f2, boolean z2) {
        boolean z3;
        RuleScrollerView ruleScrollerView = this.q;
        if (ruleScrollerView != null) {
            ruleScrollerView.p();
        }
        if (Float.compare(f2, -1.0f) == 0) {
            int b2 = i0().b();
            int a2 = i0().a();
            if (a2 != 0) {
                if (z2) {
                    if (D0().getClipRatio() == 0.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        D0().setFrameRatio(((float) 1) / D0().getClipRatio());
                        return;
                    }
                    return;
                }
                D0().setFrameRatio(((float) b2) / ((float) a2));
                return;
            }
            return;
        }
        D0().setFrameRatio(f2);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void P0(ImageView imageView, int i2, boolean z2) {
        Drawable mutate;
        if (imageView != null) {
            Animatable animatable = null;
            Drawable drawable = this.f.getResources().getDrawable(i2, null);
            if (drawable != null && (mutate = drawable.mutate()) != null) {
                imageView.setImageDrawable(mutate);
                if (z2) {
                    if (mutate instanceof Animatable) {
                        animatable = (Animatable) mutate;
                    }
                    if (animatable != null) {
                        animatable.stop();
                        animatable.start();
                    }
                }
            }
        }
    }

    public final void Q0(int i2) {
        int i3;
        if (I0()) {
            sl6 sl6 = (sl6) C0().c.get(i2);
            if (F0()) {
                Context context = this.c.e().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                i3 = e0m.a(context);
            } else {
                i3 = -1;
            }
            sl6.setTextColor(i3);
        }
    }

    public final void R0(Ratio ratio) {
        this.H.L(ratio.ordinal());
        O0(ratio.getValue(), false);
    }

    public final void S0() {
        boolean F0 = F0();
        kg8.c("TransformSection", 3, new e0(F0));
        T0(F0);
        if (I0()) {
            han.e(this.j, "OperatingVM/UpdateModifyStrategy", new e.a(F0));
        }
    }

    public final void T0(boolean z2) {
        vpa vpa = this.j;
        bge bge = (bge) han.b(vpa, "OperatingVM/OperatingViewState");
        if (bge != null) {
            int i2 = bge.k;
            if (l22.e(i2) != z2) {
                han.e(vpa, "OperatingVM/OperatingViewState", bge.a(bge, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, l22.h(i2, z2, false), 0, 0, 0, l22.h(bge.o, !z2, true), 0, 47615));
                return;
            }
            return;
        }
        kg8.o("EditingSubVM", "[updateRestoreBtnStateInner] can't update because can't find OperatingViewState", null);
    }

    public final void U0(RotateOrientation rotateOrientation, boolean z2) {
        int i2;
        kg8.c("TransformSection", 3, new f0(rotateOrientation));
        ImageView imageView = this.s;
        if (rotateOrientation == RotateOrientation.ROTATE_LEFT || rotateOrientation == RotateOrientation.ROTATE_RIGHT) {
            i2 = R$drawable.picture3d_editor_ic_rotate_first;
        } else {
            i2 = R$drawable.picture3d_editor_ic_rotate_second;
        }
        P0(imageView, i2, z2);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i2, View view) {
        if (this.E != i2) {
            view.performClick();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        A0().a();
        a96.b(this.e, this.w, this.q, pd6.f8441a);
        ftm ftm = (ftm) han.b(this.j, "TransformVM/UiState");
        if (ftm == null) {
            ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
        }
        kg8.c("TransformSection", 3, new s(ftm));
        if (ftm.b(ftm.b) >= 0) {
            EditorLinearListView editorLinearListView = this.w;
            if (editorLinearListView != null) {
                editorLinearListView.setPositionInCenter(ftm.b(ftm.b));
            }
            C0().notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i2, tyl tyl) {
        Ratio ratio;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.picture3d_editor_id_rotate_free) {
            ratio = Ratio.RATIO_FREE;
        } else if (id == R$id.picture3d_editor_id_rotate_ratio_original) {
            ratio = Ratio.RATIO_ORIGINAL;
        } else if (id == R$id.picture3d_editor_id_rotate_ratio_movie) {
            ratio = Ratio.RATIO_MOVIE;
        } else if (id == R$id.picture3d_editor_id_rotate_ratio_xpan) {
            ratio = Ratio.RATIO_XPAN;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_1x1) {
            ratio = Ratio.RATIO_1X1;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_4x3) {
            ratio = Ratio.RATIO_4X3;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_3x4) {
            ratio = Ratio.RATIO_3X4;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_16x9) {
            ratio = Ratio.RATIO_16X9;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_9x16) {
            ratio = Ratio.RATIO_9X16;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_3x2) {
            ratio = Ratio.RATIO_3X2;
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_2x3) {
            ratio = Ratio.RATIO_2X3;
        } else {
            ratio = Ratio.RATIO_FREE;
        }
        gmd<Unit> gmd = this.R;
        if (gmd != null) {
            gmd.a(new ftm(TransformBeanId.RATIO_ENTRY, null, null, 0, false, ratio, 0, false, 0, false, false, false, 65278));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        if (I0()) {
            return R$dimen.picture3d_transform_section_tool_bar_specified_height;
        }
        return R$dimen.picture3d_transform_section_tool_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_rotate_clip_toolbar_width_landscape;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2;
        int i3;
        MirrorOrientation mirrorOrientation;
        RotateOrientation rotateOrientation;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        int i4 = R$id.picture3d_editor_id_ratio;
        if (id != i4) {
            z0();
        }
        int id2 = view.getId();
        int i5 = R$id.picture3d_editor_id_rotate;
        vpa vpa = this.j;
        if (id2 == i5) {
            iy0 iy0 = i0().f;
            iy0.getClass();
            if (iy0.f5674a.b(zw0.i.h)) {
                kg8.H("TransformSection", 3, p.INSTANCE);
                return;
            }
            ftm ftm = (ftm) han.b(vpa, "TransformVM/UiState");
            if (ftm == null || (rotateOrientation = ftm.f) == null) {
                rotateOrientation = RotateOrientation.ROTATE_TOP;
            }
            RotateOrientation anticlockwiseRotate = rotateOrientation.anticlockwiseRotate();
            gmd<Unit> gmd = this.R;
            if (gmd != null) {
                gmd.a(new ftm(TransformBeanId.ROTATE_ORIENTATION, null, anticlockwiseRotate, 0, false, null, 0, false, 0, false, false, true, 32734));
            }
            D0().setEnableChangeMaskClip(true);
            RuleScrollerView ruleScrollerView = this.q;
            if (ruleScrollerView != null) {
                ruleScrollerView.p();
            }
            s0(new q31(this, 5));
        } else if (id2 == R$id.picture3d_editor_id_mirror) {
            iy0 iy02 = i0().f;
            iy02.getClass();
            if (iy02.f5674a.b(zw0.i.h)) {
                kg8.H("TransformSection", 3, q.INSTANCE);
                return;
            }
            ftm ftm2 = (ftm) han.b(vpa, "TransformVM/UiState");
            if (ftm2 == null || (mirrorOrientation = ftm2.e) == null) {
                mirrorOrientation = MirrorOrientation.MIRROR_NONE;
            }
            MirrorOrientation horizontalMirror = mirrorOrientation.horizontalMirror();
            gmd<Unit> gmd2 = this.R;
            if (gmd2 != null) {
                gmd2.a(new ftm(TransformBeanId.MIRROR_ORIENTATION, horizontalMirror, null, 0, false, null, 0, false, 0, false, false, true, 32750));
            }
            D0().setEnableChangeMaskClip(true);
            RuleScrollerView ruleScrollerView2 = this.q;
            if (ruleScrollerView2 != null) {
                ruleScrollerView2.p();
            }
            L0(c.d.f14987a);
            han.e(vpa, "PreviewVM/ContentClipMode", PreviewContentClipMode.ONCE_ANIMATION);
        } else if (id2 == i4) {
            boolean H0 = H0();
            han.e(vpa, "TransformVM/ClickRatioSelector", Boolean.valueOf(!H0));
            if (H0) {
                z0();
                return;
            }
            BaseActivity baseActivity = this.f;
            AppUiResponder.b k2 = baseActivity.k();
            Lazy lazy = this.A;
            Lazy lazy2 = kw6.f6492a;
            Intrinsics.checkNotNullParameter(k2, "config");
            ((EditorLinearListView) lazy.getValue()).setOrientation(kw6.t(k2) ? 1 : 0);
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                boolean t2 = kw6.t(k2);
                int i6 = 0;
                ala<EditingFragment, EditingVM> ala = this.c;
                View view2 = null;
                if (t2) {
                    i2 = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_rotate_clip_ratio_menu_margin_toolbar_right_landscape) + (ala.e().getWidth() - viewGroup.getRight());
                    B0().setWidth(-2);
                    ((EditorLinearListView) lazy.getValue()).setBackground(ResourcesCompat.getDrawable(baseActivity.getResources(), R$drawable.picture3d_edit_ratio_list_background_landscape, null));
                    i3 = 21;
                } else {
                    int height = (ala.e().getHeight() - viewGroup.getTop()) - baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_doodle_text_color_menu_divider_line_margin_start);
                    B0().setWidth(RangesKt.coerceAtMost(k2.f14055a.f14056a.intValue() - (baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_rotate_clip_ratio_menu_margin_right) * 2), this.Q));
                    ((EditorLinearListView) lazy.getValue()).setBackground(ResourcesCompat.getDrawable(baseActivity.getResources(), R$drawable.picture3d_edit_ratio_list_background, null));
                    i3 = 81;
                    i2 = 0;
                    i6 = height;
                }
                PopupWindow B0 = B0();
                Window window = baseActivity.getWindow();
                if (window != null) {
                    view2 = window.getDecorView();
                }
                B0.showAtLocation(view2, i3, i2, i6);
                View view3 = this.v;
                if (view3 != null) {
                    view3.setSelected(true);
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        EditorLinearListView editorLinearListView;
        RuleScrollerView ruleScrollerView;
        View view;
        ImageView imageView;
        View view2;
        ImageView imageView2;
        View view3;
        super.onCreate();
        zvh.b(true);
        boolean I0 = I0();
        ImageView imageView3 = null;
        vpa vpa = this.j;
        if (!I0) {
            bge bge = (bge) han.b(vpa, "OperatingVM/OperatingViewState");
            if (bge != null) {
                han.e(vpa, "OperatingVM/OperatingViewState", bge.a(bge, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, l22.h(bge.o, false, true), 0, 49151));
            } else {
                kg8.o("EditingSubVM", "[updateTitleVisible] can't update because can't find OperatingViewState", null);
            }
        }
        View view4 = this.d;
        if (view4 != null) {
            view4.setClickable(true);
        }
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setClickable(true);
        han.e(vpa, "PreviewVM/PreviewModeChanged", PhotoEditorView.PreviewMode.EDIT);
        Boolean bool = Boolean.FALSE;
        han.e(vpa, "PreviewVM/IsTouchable", bool);
        han.e(vpa, "PreviewVM/IsScrollable", bool);
        x0();
        TransformMenuAdapter C0 = C0();
        if (!I0()) {
            C0.f = this.F;
        }
        C0.l = false;
        C0.m = true;
        ViewGroup viewGroup = this.e;
        if (viewGroup == null || (editorLinearListView = (EditorLinearListView) viewGroup.findViewById(R$id.menu_item_list)) == null) {
            editorLinearListView = null;
        } else {
            editorLinearListView.setDisplayInCenter(true);
            editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
            editorLinearListView.setOverScrollEnable(true);
            editorLinearListView.setOnAdsorptionChangeListener(this);
            editorLinearListView.setAdapter(C0());
        }
        this.w = editorLinearListView;
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 == null || (ruleScrollerView = (RuleScrollerView) viewGroup2.findViewById(R$id.rotate_rule_scroll_view)) == null) {
            ruleScrollerView = null;
        } else {
            ruleScrollerView.setStartValue(-45);
            ruleScrollerView.setEndValue(45);
            ruleScrollerView.setNeedHighPrecision(true);
            ruleScrollerView.setDefaultIndex(15);
            ruleScrollerView.setMinScaleValue(0.0f);
        }
        this.q = ruleScrollerView;
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            view = viewGroup3.findViewById(R$id.picture3d_editor_id_rotate);
        } else {
            view = null;
        }
        this.r = view;
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view5 = this.r;
        if (view5 != null) {
            imageView = (ImageView) view5.findViewById(R$id.rotate_image);
        } else {
            imageView = null;
        }
        this.s = imageView;
        if (imageView != null) {
            imageView.setBackground(new jsh());
        }
        View view6 = this.r;
        if (view6 != null) {
            TextView textView = (TextView) view6.findViewById(R$id.rotate_txt);
        }
        ViewGroup viewGroup4 = this.e;
        if (viewGroup4 != null) {
            view2 = viewGroup4.findViewById(R$id.picture3d_editor_id_mirror);
        } else {
            view2 = null;
        }
        this.t = view2;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view7 = this.t;
        if (view7 != null) {
            imageView2 = (ImageView) view7.findViewById(R$id.mirror_image);
        } else {
            imageView2 = null;
        }
        this.u = imageView2;
        if (imageView2 != null) {
            imageView2.setBackground(new jsh());
        }
        View view8 = this.t;
        if (view8 != null) {
            TextView textView2 = (TextView) view8.findViewById(R$id.mirror_txt);
        }
        ViewGroup viewGroup5 = this.e;
        if (viewGroup5 != null) {
            view3 = viewGroup5.findViewById(R$id.picture3d_editor_id_ratio);
        } else {
            view3 = null;
        }
        this.v = view3;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        View view9 = this.v;
        if (view9 != null) {
            imageView3 = (ImageView) view9.findViewById(R$id.ratio_image);
        }
        if (imageView3 != null) {
            imageView3.setBackground(new jsh());
        }
        View view10 = this.v;
        if (view10 != null) {
            TextView textView3 = (TextView) view10.findViewById(R$id.ratio_txt);
        }
        TransformSection$ratioMenuDataAdapter$1 transformSection$ratioMenuDataAdapter$1 = this.H;
        transformSection$ratioMenuDataAdapter$1.l = false;
        transformSection$ratioMenuDataAdapter$1.f = this;
        transformSection$ratioMenuDataAdapter$1.f13607a = true;
        ((EditorLinearListView) this.A.getValue()).setAdapter(transformSection$ratioMenuDataAdapter$1);
        B0().setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.crm
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                doj doj = TransformSection.g0;
                TransformSection transformSection = TransformSection.this;
                Intrinsics.checkNotNullParameter(transformSection, "this$0");
                View view11 = transformSection.v;
                if (view11 != null) {
                    view11.setSelected(false);
                }
            }
        });
        B0().setWindowLayoutType(1002);
        B0().setFocusable(false);
        B0().setOutsideTouchable(false);
        B0().setWidth(-2);
        B0().setHeight(-2);
        View view11 = this.d;
        if (view11 != null) {
            view11.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.brm
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view12, MotionEvent motionEvent) {
                    doj doj = TransformSection.g0;
                    TransformSection transformSection = TransformSection.this;
                    Intrinsics.checkNotNullParameter(transformSection, "this$0");
                    transformSection.z0();
                    return false;
                }
            });
        }
        this.R = han.h(vpa, "TransformVM/UiState", this.T);
        this.W = han.k(vpa, "TransformVM/ActionTopics");
        this.U = han.k(vpa, "OperatingVM/SubPageState");
        han.l(vpa, "PreviewVM/PreviewAnimationState", this.e0);
        han.l(vpa, "PreviewVM/PreviewClipRect", this.f0);
        han.l(vpa, "TransformVM/ClickRatioSelector", this.Z);
        han.l(vpa, "PreviewVM/DisplayRectWrapper", this.a0);
        han.l(vpa, "PreviewVM/CurrentOperation", this.b0);
        han.l(vpa, "TransformVM/RememberedTransformEffect", this.c0);
        han.l(vpa, "PreviewVM/PreviewGesture", this.d0);
        han.l(vpa, "TransformVM/AutoCorrectionDone", this.X);
        gmd<Unit> gmd = this.R;
        if (gmd != null) {
            gmd.a(new ftm(TransformBeanId.RECOVER_UI, null, null, 0, false, null, 0, false, 0, false, false, false, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE));
        }
        han.e(vpa, "PreviewVM/isDoubleTapEnable", bool);
        S0();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        zvh.b(false);
        gmd<Unit> gmd = this.R;
        vpa vpa = this.j;
        han.q(vpa, "TransformVM/UiState", gmd, this.T);
        han.q(vpa, "PreviewVM/LongPressState", null, this.S);
        han.s(vpa, "OperatingVM/SubPageState", this.U);
        han.s(vpa, "TransformVM/ActionTopics", this.W);
        vpa.h("TransformVM/ClickRatioSelector", this.Z);
        vpa.h("PreviewVM/PreviewAnimationState", this.e0);
        vpa.h("PreviewVM/PreviewClipRect", this.f0);
        vpa.h("PreviewVM/DisplayRectWrapper", this.a0);
        vpa.h("PreviewVM/CurrentOperation", this.b0);
        vpa.h("TransformVM/RememberedTransformEffect", this.c0);
        vpa.h("PreviewVM/PreviewGesture", this.d0);
        vpa.h("TransformVM/AutoCorrectionDone", this.X);
        B0().dismiss();
        View view = this.d;
        if (view != null) {
            view.setClickable(false);
        }
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setClickable(false);
        View view2 = this.d;
        if (view2 != null) {
            view2.setOnTouchListener(null);
        }
        RuleScrollerView ruleScrollerView = this.q;
        if (ruleScrollerView != null) {
            ruleScrollerView.setOnSelectValueChangeListener(null);
        }
        bwa bwa = this.Y;
        if (bwa != null) {
            bwa.destroy();
        }
        this.Y = null;
        han.e(vpa, "PreviewVM/isDoubleTapEnable", Boolean.TRUE);
        han.e(vpa, "OperatingVM/UpdateModifyStrategy", e.b.f14933a);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        gmd<Unit> gmd = this.W;
        if (gmd != null) {
            gmd.a(Boolean.FALSE);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        A0().g();
        gmd<Unit> gmd = this.W;
        if (gmd != null) {
            gmd.a(Boolean.TRUE);
        }
        S0();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStart() {
        super.onStart();
        if (!this.V) {
            x0();
        }
        A0().e();
        D0().setClipOperationListener(this.P);
        han.e(this.j, "PreviewVMFinalContentTransformRegister", new pth.a(this.D));
        View view = this.v;
        if (view != null) {
            view.setClickable(true);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        u0(D0());
        A0().f();
        D0().setClipOperationListener(null);
        han.e(this.j, "PreviewVMFinalContentTransformRegister", new pth.b(this.D));
        T0(false);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.picture3d_editor_id_rotate), Integer.valueOf(R$id.picture3d_editor_id_mirror), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.picture3d_editor_id_ratio), Integer.valueOf(R$id.rotate_rule_scroll_view)});
    }

    public final void x0() {
        ala<EditingFragment, EditingVM> ala = this.c;
        if (((RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework)).indexOfChild(D0()) < 0) {
            kg8.c("TransformSection", 3, d.INSTANCE);
            this.V = false;
            f0(D0(), ala.e().findViewById(R$id.compare_button));
            if (D0().getAlpha() < 1.0f) {
                D0().setAlpha(1.0f);
            }
        }
    }

    public final void y0() {
        Iterable iterable = C0().c;
        Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
        int i2 = 0;
        for (Object obj : iterable) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sl6 sl6 = (sl6) obj;
            if (sl6.getViewId() == R$id.picture3d_editor_id_calibration_auto) {
                ftm ftm = (ftm) han.b(this.j, "TransformVM/UiState");
                if (ftm == null) {
                    ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                }
                gqm gqm = ftm.c.get(Integer.valueOf(sl6.getViewId()));
                if (gqm != null) {
                    gqm.f = false;
                    sl6.setEnable(false);
                    C0().Q(i2);
                    ftm.d(TransformBeanId.NONE);
                    gmd<Unit> gmd = this.R;
                    if (gmd != null) {
                        gmd.a(ftm);
                        return;
                    }
                    return;
                }
                return;
            }
            i2 = i3;
        }
    }

    public final void z0() {
        if (B0().isShowing()) {
            B0().dismiss();
            View view = this.v;
            if (view != null) {
                view.setSelected(false);
            }
            han.e(this.j, "TransformVM/ClickRatioSelector", Boolean.FALSE);
        }
    }

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements RotateClipFrameView.a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15042a = true;
        public float b;

        /* compiled from: TransformSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0961a extends Lambda implements Function0<String> {
            final /* synthetic */ RectF $clipFrame;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0961a(RectF rectF) {
                super(0);
                this.$clipFrame = rectF;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onClipOperateUpdate] clipFrame=" + this.$clipFrame;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            doj doj = TransformSection.g0;
            this.b = TransformSection.this.i0().b.b().getScale();
        }

        @Override // com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.a
        public final void a(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "clipFrame");
            doj doj = TransformSection.g0;
            TransformSection.this.S0();
        }

        @Override // com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.a
        public final void b(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "clipFrame");
            kg8.c("TransformSection", 3, new C0961a(rectF));
            doj doj = TransformSection.g0;
            TransformSection transformSection = TransformSection.this;
            ImageQualityEnhanceStatus imageQualityEnhanceStatus = (ImageQualityEnhanceStatus) han.b(transformSection.j, "ImageQualityEnhanceVM/EnhanceStatus");
            if (imageQualityEnhanceStatus == null) {
                imageQualityEnhanceStatus = ImageQualityEnhanceStatus.UNKNOWN_ERROR;
            }
            if (!zva.a(imageQualityEnhanceStatus)) {
                transformSection.S0();
            }
            transformSection.J0();
        }

        @Override // com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.a
        public final void c() {
        }
    }
}
