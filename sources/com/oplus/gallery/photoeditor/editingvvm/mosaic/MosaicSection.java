package com.oplus.gallery.photoeditor.editingvvm.mosaic;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.anj;
import com.oplus.aiunit.vision.b5d;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e3f;
import com.oplus.aiunit.vision.e5d;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.h31;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.j31;
import com.oplus.aiunit.vision.jjh;
import com.oplus.aiunit.vision.jkd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.krk;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.m5d;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.u5d;
import com.oplus.aiunit.vision.v3c;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.xs7;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.view.MosaicGestureRecognizerView;
import com.oplus.gallery.photoeditor.widget.DownloadState;
import com.oplus.gallery.photoeditor.widget.EditorDownloadProgressButton;
import com.oplus.gallery.photoeditor.widget.ScannerLineView;
import com.oplus.gallery.photoeditor.widget.ThickSizeView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: MosaicSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "f", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMosaicSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1414:1\n1#2:1415\n262#3,2:1416\n262#3,2:1418\n68#3,4:1420\n40#3:1424\n56#3:1425\n75#3:1426\n341#3,28:1427\n262#3,2:1499\n283#3,2:1501\n43#4:1455\n95#4,14:1456\n32#4:1470\n95#4,14:1471\n350#5,7:1485\n350#5,7:1492\n*S KotlinDebug\n*F\n+ 1 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection\n*L\n620#1:1416,2\n630#1:1418,2\n877#1:1420,4\n877#1:1424\n877#1:1425\n877#1:1426\n884#1:1427,28\n1020#1:1499,2\n1021#1:1501,2\n891#1:1455\n891#1:1456,14\n896#1:1470\n896#1:1471,14\n992#1:1485,7\n1008#1:1492,7\n*E\n"})
/* loaded from: classes10.dex */
public final class MosaicSection extends BaseEditingSection {
    public static final COUIEaseInterpolator m0 = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator n0 = new COUIEaseInterpolator();
    public static final doj o0 = new doj(MosaicSection.class);
    public gmd<Unit> A;
    public gmd<Unit> B;
    public gmd<Unit> C;
    public int F;
    public int G;
    public int H;
    public int O;
    public MosaicGestureRecognizerView P;
    public u5d Q;
    public ThickSizeView R;
    public ScannerLineView S;
    public jkd T;
    public ViewGroup U;
    public RelativeLayout V;
    public LinearLayout W;
    public View X;
    public EditorLinearListView Y;
    public LinearLayout Z;
    public COUILoadingButton a0;
    public EditorDownloadProgressButton b0;
    public c c0;
    public Animator j0;
    public ValueAnimator k0;
    public gmd<Unit> w;
    public gmd<Unit> x;
    public gmd<Unit> y;
    public gmd<Unit> z;
    public final i q = new i(this);
    public final n r = new n(this);
    public final o s = new o(this);
    public final p t = new p(this);
    public final k u = new k(this);
    public final h v = new h(this);
    public float D = 1.0f;
    public float E = 1.0f;
    public final v3c d0 = new v3c(this, 3);
    public final AtomicInteger e0 = new AtomicInteger(0);
    public e f0 = e.None;
    public final AtomicBoolean g0 = new AtomicBoolean(true);
    public final AtomicBoolean h0 = new AtomicBoolean(false);
    public final AtomicInteger i0 = new AtomicInteger(0);
    public final Lazy l0 = LazyKt.lazy(j.INSTANCE);

    /* compiled from: MosaicSection.kt */
    @SourceDebugExtension({"SMAP\nMosaicSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection$MosaicGestureListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1414:1\n1#2:1415\n*E\n"})
    /* loaded from: classes10.dex */
    public final class a extends BaseEditingSection.a {
        public float c;
        public float d;
        public boolean e;
        public boolean f;
        public boolean g;

        /* compiled from: MosaicSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0928a extends Lambda implements Function0<String> {
            public static final C0928a INSTANCE = new C0928a();

            public C0928a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onLongPress]";
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super();
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0046  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00b4  */
        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean a(float r10, float r11) {
            /*
                r9 = this;
                r0 = 0
                r9.e = r0
                r9.c = r10
                r9.d = r11
                com.coui.appcompat.animation.COUIEaseInterpolator r10 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.m0
                com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection r10 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.this
                r10.W0()
                float r11 = r9.c
                float r1 = r9.d
                com.oplus.gallery.photoeditor.editingvvm.mosaic.view.MosaicGestureRecognizerView r2 = r10.P
                r3 = 0
                if (r2 != 0) goto L_0x001d
                java.lang.String r2 = "mosaicGestureRecognizerView"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r2 = r3
            L_0x001d:
                android.graphics.RectF r2 = r2.getCurrentDrawingOutBound()
                android.graphics.PointF r2 = com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.m(r11, r1, r2)
                float r4 = r2.x
                r5 = 0
                int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                r7 = 1065353216(0x3f800000, float:1.0)
                r8 = 1
                if (r6 < 0) goto L_0x003f
                int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r4 > 0) goto L_0x003f
                float r4 = r2.y
                int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r5 < 0) goto L_0x003f
                int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r4 > 0) goto L_0x003f
                r4 = r8
                goto L_0x0040
            L_0x003f:
                r4 = r0
            L_0x0040:
                if (r4 == 0) goto L_0x0043
                goto L_0x0044
            L_0x0043:
                r2 = r3
            L_0x0044:
                if (r2 == 0) goto L_0x00b2
                r9.g = r8
                android.graphics.PointF r4 = new android.graphics.PointF
                r4.<init>(r11, r1)
                boolean r11 = r10.H0()
                if (r11 == 0) goto L_0x0054
                goto L_0x00b0
            L_0x0054:
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$OperationMode r11 = r10.E0()
                boolean r11 = r11.isManualMode()
                if (r11 == 0) goto L_0x00a8
                com.oplus.aiunit.vision.u5d r11 = r10.Q
                if (r11 != 0) goto L_0x0068
                java.lang.String r11 = "mosaicStrokeWidthWindow"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r11)
                goto L_0x0069
            L_0x0068:
                r3 = r11
            L_0x0069:
                com.oplus.aiunit.vision.mth r11 = r10.i0()
                com.oplus.aiunit.vision.j3a<android.graphics.RectF> r11 = r11.e
                java.lang.Object r11 = r11.a()
                android.graphics.RectF r11 = (android.graphics.RectF) r11
                float r1 = r11.width()
                float r11 = r11.height()
                float r11 = java.lang.Math.min(r1, r11)
                r1 = 1000593162(0x3ba3d70a, float:0.005)
                int r5 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
                if (r5 >= 0) goto L_0x0094
                com.oplus.aiunit.vision.f5d r3 = new com.oplus.aiunit.vision.f5d
                r3.<init>(r11)
                java.lang.String r11 = "MosaicSection"
                r5 = 3
                com.oplus.aiunit.vision.kg8.H(r11, r5, r3)
                goto L_0x00a0
            L_0x0094:
                float r3 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.y0(r3)
                r5 = 2
                float r5 = (float) r5
                float r3 = r3 * r5
                float r3 = r3 / r11
                float r1 = kotlin.ranges.RangesKt.coerceIn(r3, r1, r7)
            L_0x00a0:
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$e r11 = new com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$e
                r11.<init>(r1)
                r10.M0(r11, r0)
            L_0x00a8:
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$b$a r11 = new com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$b$a
                r11.<init>(r2, r4)
                r10.M0(r11, r0)
            L_0x00b0:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
            L_0x00b2:
                if (r3 == 0) goto L_0x00b5
                r0 = r8
            L_0x00b5:
                r10 = r0 ^ 1
                r9.f = r10
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.a.a(float, float):boolean");
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean b(float f, float f2, float f3, float f4) {
            this.e = false;
            return false;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean c(float f, float f2) {
            float f3 = this.c + (-f);
            this.c = f3;
            float f4 = this.d + (-f2);
            this.d = f4;
            if (this.e) {
                super.c(f, f2);
                return true;
            } else if (this.f) {
                return false;
            } else {
                MosaicSection mosaicSection = MosaicSection.this;
                MosaicGestureRecognizerView mosaicGestureRecognizerView = mosaicSection.P;
                PointF pointF = null;
                if (mosaicGestureRecognizerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
                    mosaicGestureRecognizerView = null;
                }
                PointF m = GestureRecognizerView2.m(f3, f4, mosaicGestureRecognizerView.getCurrentDrawingOutBound());
                if (this.g) {
                    pointF = m;
                }
                if (pointF != null) {
                    PointF pointF2 = new PointF(f3, f4);
                    if (!mosaicSection.H0()) {
                        mosaicSection.M0(new a.b.d(pointF, pointF2), true);
                    }
                }
                return false;
            }
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean e(float f, float f2) {
            this.c = f;
            this.d = f2;
            MosaicSection mosaicSection = MosaicSection.this;
            if (mosaicSection.h0.compareAndSet(true, false)) {
                han.e(mosaicSection.j, "PreviewVM/HighlightTexture", new Object[0]);
            }
            g(this.c, this.d);
            super.e(f, f2);
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean f(float f, float f2, float f3, float f4) {
            this.e = true;
            g(this.c, this.d);
            this.f14685a = f4;
            return false;
        }

        public final void g(float f, float f2) {
            MosaicSection mosaicSection = MosaicSection.this;
            MosaicGestureRecognizerView mosaicGestureRecognizerView = mosaicSection.P;
            PointF pointF = null;
            if (mosaicGestureRecognizerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
                mosaicGestureRecognizerView = null;
            }
            PointF m = GestureRecognizerView2.m(f, f2, mosaicGestureRecognizerView.getCurrentDrawingOutBound());
            if (this.g) {
                pointF = m;
            }
            if (pointF != null) {
                PointF pointF2 = new PointF(f, f2);
                if (!mosaicSection.H0()) {
                    mosaicSection.M0(new a.b.C0931b(pointF, pointF2), false);
                }
                this.g = false;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onLongPress(android.view.MotionEvent r9) {
            /*
                r8 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection$a$a r9 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.a.C0928a.INSTANCE
                java.lang.String r0 = "MosaicSection"
                r1 = 3
                com.oplus.aiunit.vision.kg8.c(r0, r1, r9)
                float r9 = r8.c
                float r0 = r8.d
                com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection r8 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.this
                com.oplus.gallery.photoeditor.editingvvm.mosaic.view.MosaicGestureRecognizerView r1 = r8.P
                r2 = 0
                if (r1 != 0) goto L_0x001e
                java.lang.String r1 = "mosaicGestureRecognizerView"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r1 = r2
            L_0x001e:
                android.graphics.RectF r1 = r1.getCurrentDrawingOutBound()
                android.graphics.PointF r1 = com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.m(r9, r0, r1)
                float r3 = r1.x
                r4 = 0
                int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                r6 = 1
                r7 = 0
                if (r5 < 0) goto L_0x0041
                r5 = 1065353216(0x3f800000, float:1.0)
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 > 0) goto L_0x0041
                float r3 = r1.y
                int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r4 < 0) goto L_0x0041
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 > 0) goto L_0x0041
                r3 = r6
                goto L_0x0042
            L_0x0041:
                r3 = r7
            L_0x0042:
                if (r3 == 0) goto L_0x0045
                goto L_0x0046
            L_0x0045:
                r1 = r2
            L_0x0046:
                if (r1 == 0) goto L_0x005f
                android.graphics.PointF r3 = new android.graphics.PointF
                r3.<init>(r9, r0)
                boolean r9 = r8.H0()
                if (r9 == 0) goto L_0x0054
                goto L_0x005c
            L_0x0054:
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$b$c r9 = new com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$b$c
                r9.<init>(r1, r3)
                r8.M0(r9, r7)
            L_0x005c:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                goto L_0x0060
            L_0x005f:
                r9 = r2
            L_0x0060:
                if (r9 == 0) goto L_0x0064
                r9 = r6
                goto L_0x0065
            L_0x0064:
                r9 = r7
            L_0x0065:
                if (r9 == 0) goto L_0x00a9
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$SensitiveDetection r0 = r8.G0()
                boolean r1 = r0 instanceof com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection.i
                if (r1 == 0) goto L_0x0072
                r2 = r0
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$SensitiveDetection$i r2 = (com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection.i) r2
            L_0x0072:
                if (r2 != 0) goto L_0x0076
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$SensitiveDetection$i r2 = com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection.i.e
            L_0x0076:
                android.graphics.Bitmap r0 = r2.f14838a
                if (r0 != 0) goto L_0x007b
                goto L_0x00a9
            L_0x007b:
                boolean r1 = r8.I0()
                if (r1 != 0) goto L_0x0082
                goto L_0x00a9
            L_0x0082:
                boolean r1 = r8.L0()
                if (r1 == 0) goto L_0x0089
                goto L_0x00a9
            L_0x0089:
                boolean r1 = r8.K0()
                if (r1 != 0) goto L_0x0090
                goto L_0x00a9
            L_0x0090:
                java.util.concurrent.atomic.AtomicBoolean r1 = r8.h0
                boolean r1 = r1.compareAndSet(r7, r6)
                if (r1 != 0) goto L_0x0099
                goto L_0x00a9
            L_0x0099:
                com.oplus.aiunit.vision.r52 r1 = new com.oplus.aiunit.vision.r52
                r1.<init>(r0, r7)
                java.lang.Object[] r0 = new java.lang.Object[]{r1}
                com.oplus.aiunit.vision.vpa r8 = r8.j
                java.lang.String r1 = "PreviewVM/HighlightTexture"
                com.oplus.aiunit.vision.han.e(r8, r1, r0)
            L_0x00a9:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.a.onLongPress(android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public final class b implements COUISeekBar.OnSeekBarChangeListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
            MosaicSection mosaicSection = MosaicSection.this;
            ThickSizeView thickSizeView = mosaicSection.R;
            u5d u5d = null;
            if (thickSizeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
                thickSizeView = null;
            }
            u5d u5d2 = mosaicSection.Q;
            if (u5d2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            } else {
                u5d = u5d2;
            }
            thickSizeView.setSize(MosaicSection.y0(u5d));
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
            MosaicSection mosaicSection = MosaicSection.this;
            ThickSizeView thickSizeView = mosaicSection.R;
            ThickSizeView thickSizeView2 = null;
            if (thickSizeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
                thickSizeView = null;
            }
            u5d u5d = mosaicSection.Q;
            if (u5d == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
                u5d = null;
            }
            thickSizeView.setSize(MosaicSection.y0(u5d));
            ThickSizeView thickSizeView3 = mosaicSection.R;
            if (thickSizeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
            } else {
                thickSizeView2 = thickSizeView3;
            }
            thickSizeView2.getMainHandler().sendEmptyMessage(2);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
            ThickSizeView thickSizeView = MosaicSection.this.R;
            if (thickSizeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
                thickSizeView = null;
            }
            thickSizeView.w();
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public final class c extends EditorMenuAdapter<sl6> {
        public final int q = this.d.getColor(R$color.base_editor_menu_item_mask);
        public final float r = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / ((float) 255);

        /* JADX WARN: Incorrect args count in method signature: ()V */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MosaicSection mosaicSection) {
            super(mosaicSection.f, CollectionsKt.emptyList());
            COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final BaseRecycleViewHolder C(int i, View view) {
            Intrinsics.checkNotNullParameter(view, "itemView");
            EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
            V(editorMenuItemBorderAnimViewHolder);
            ((TextView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_name)).setVisibility(8);
            editorMenuItemBorderAnimViewHolder.v(true);
            editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
            editorMenuItemBorderAnimViewHolder.m(0.0f);
            editorMenuItemBorderAnimViewHolder.C(0.0f);
            editorMenuItemBorderAnimViewHolder.s(this.r);
            EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
            if (editorMenuItemView != null) {
                editorMenuItemView.setForceDrawOutBorder(true);
            }
            editorMenuItemBorderAnimViewHolder.f(new e5d(this, editorMenuItemView));
            return editorMenuItemBorderAnimViewHolder;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
        /* renamed from: R */
        public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
            int i2;
            Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
            if (sl6.isEnable()) {
                baseRecycleViewHolder.itemView.setVisibility(0);
            } else {
                baseRecycleViewHolder.itemView.setVisibility(4);
            }
            super.z(baseRecycleViewHolder, i, sl6);
            EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
            String name = sl6.getName();
            if (name != null) {
                editorMenuItemView.setContentDescription(name);
            }
            editorMenuItemView.setSelectedDrawFlag(119);
            if (editorMenuItemView.isSelected()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            zt1.b(baseRecycleViewHolder, i2);
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public final class d implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, sl6 sl6) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            MosaicStatus.BrushStyle brushStyle;
            kg8.c("MosaicSection", 3, new b(i));
            MosaicSection mosaicSection = MosaicSection.this;
            c cVar = mosaicSection.c0;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
                cVar = null;
            }
            int viewId = ((sl6) cVar.c.get(i)).getViewId();
            if (viewId == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_pixel) {
                brushStyle = MosaicStatus.BrushStyle.Pixel;
            } else if (viewId == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_blur) {
                brushStyle = MosaicStatus.BrushStyle.Blur;
            } else if (viewId == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_dot) {
                brushStyle = MosaicStatus.BrushStyle.Dot;
            } else if (viewId == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_burnished) {
                brushStyle = MosaicStatus.BrushStyle.Burnished;
            } else if (viewId == com.oplus.gallery.photoeditor.R$id.picture3d_icon_mosaic_style_polka_dot) {
                brushStyle = MosaicStatus.BrushStyle.PolkaDot;
            } else if (viewId == com.oplus.gallery.photoeditor.R$id.picture3d_icon_mosaic_style_camouflage) {
                brushStyle = MosaicStatus.BrushStyle.Camouflage;
            } else {
                throw new IllegalStateException(bic.a("Unknown selectedId ", viewId));
            }
            mosaicSection.M0(new a.C0929a(brushStyle), false);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
            if (r3.F() == r4) goto L_0x003a;
         */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void i(android.view.View r3, int r4, com.oplus.aiunit.vision.sl6 r5) {
            /*
                r2 = this;
                com.oplus.aiunit.vision.sl6 r5 = (com.oplus.aiunit.vision.sl6) r5
                com.oplus.gallery.photoeditor.editingvvm.mosaic.a r3 = new com.oplus.gallery.photoeditor.editingvvm.mosaic.a
                r3.<init>(r4)
                java.lang.String r5 = "MosaicSection"
                r0 = 3
                com.oplus.aiunit.vision.kg8.c(r5, r0, r3)
                com.coui.appcompat.animation.COUIEaseInterpolator r3 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.m0
                com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection r2 = com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.this
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$SensitiveDetection r3 = r2.G0()
                com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$SensitiveDetection$NotSupport r5 = com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice
                r0 = 1
                r1 = 0
                if (r3 != r5) goto L_0x001d
                r3 = r0
                goto L_0x001e
            L_0x001d:
                r3 = r1
            L_0x001e:
                if (r3 == 0) goto L_0x0021
                goto L_0x003a
            L_0x0021:
                boolean r3 = r2.I0()
                if (r3 == 0) goto L_0x0028
                goto L_0x0039
            L_0x0028:
                com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection$c r3 = r2.c0
                if (r3 != 0) goto L_0x0032
                java.lang.String r3 = "mosaicStyleAdapter"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r3 = 0
            L_0x0032:
                int r3 = r3.F()
                if (r3 != r4) goto L_0x0039
                goto L_0x003a
            L_0x0039:
                r0 = r1
            L_0x003a:
                if (r0 == 0) goto L_0x0040
                r2.S0()
                goto L_0x0043
            L_0x0040:
                r2.W0()
            L_0x0043:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.d.i(android.view.View, int, java.lang.Object):void");
        }
    }

    /* compiled from: MosaicSection.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class e extends Enum<e> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e None = new e("None", 0);
        public static final e Scanned = new e("Scanned", 1);
        public static final e Scanning = new e("Scanning", 2);

        private static final /* synthetic */ e[] $values() {
            return new e[]{None, Scanned, Scanning};
        }

        static {
            e[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private e(String str, int i) {
        }

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* compiled from: MosaicSection.kt */
    @SourceDebugExtension({"SMAP\nMosaicSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection$ScannerAnimatorListener\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1414:1\n262#2,2:1415\n*S KotlinDebug\n*F\n+ 1 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection$ScannerAnimatorListener\n*L\n1248#1:1415,2\n*E\n"})
    /* loaded from: classes10.dex */
    public final class f extends AnimatorListenerAdapter {

        /* compiled from: MosaicSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ MosaicSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MosaicSection mosaicSection) {
                super(0);
                this.this$0 = mosaicSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onAnimationEnd] isScanning=");
                MosaicSection mosaicSection = this.this$0;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                sb.append(mosaicSection.L0());
                return sb.toString();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            MosaicSection mosaicSection = MosaicSection.this;
            kg8.c("MosaicSection", 3, new a(mosaicSection));
            ScannerLineView scannerLineView = mosaicSection.S;
            jkd jkd = null;
            if (scannerLineView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
                scannerLineView = null;
            }
            scannerLineView.setVisibility(8);
            if (mosaicSection.L0()) {
                jkd jkd2 = mosaicSection.T;
                if (jkd2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mosaicDetectingDialog");
                    jkd2 = null;
                }
                if (!jkd2.b()) {
                    jkd jkd3 = mosaicSection.T;
                    if (jkd3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mosaicDetectingDialog");
                    } else {
                        jkd = jkd3;
                    }
                    jkd.e(0);
                }
            }
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14829a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[MosaicStatus.OperationMode.values().length];
            try {
                iArr[MosaicStatus.OperationMode.Auto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MosaicStatus.OperationMode.Manual.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14829a = iArr;
            int[] iArr2 = new int[MosaicStatus.BrushStyle.values().length];
            try {
                iArr2[MosaicStatus.BrushStyle.Pixel.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[MosaicStatus.BrushStyle.Blur.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MosaicStatus.BrushStyle.Dot.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MosaicStatus.BrushStyle.Burnished.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MosaicStatus.BrushStyle.PolkaDot.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MosaicStatus.BrushStyle.Camouflage.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<MosaicStatus.BrushStyle, Unit> {
        public h(Object obj) {
            super(1, obj, MosaicSection.class, "onAutoBrushStyleStatus", "onAutoBrushStyleStatus(Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$BrushStyle;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MosaicStatus.BrushStyle brushStyle) {
            invoke(brushStyle);
            return Unit.INSTANCE;
        }

        public final void invoke(MosaicStatus.BrushStyle brushStyle) {
            Intrinsics.checkNotNullParameter(brushStyle, "p0");
            COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
            ((MosaicSection) this.receiver).N0(brushStyle);
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<MosaicStatus.a, Unit> {
        public i(Object obj) {
            super(1, obj, MosaicSection.class, "onMenuConfigStatus", "onMenuConfigStatus(Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$BrushStyles;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MosaicStatus.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(MosaicStatus.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
            ((MosaicSection) this.receiver).getClass();
            kg8.c("MosaicSection", 3, new m5d(aVar));
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<MosaicStatus.BrushStyle, Unit> {
        public k(Object obj) {
            super(1, obj, MosaicSection.class, "onManualBrushStyleStatus", "onManualBrushStyleStatus(Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$BrushStyle;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MosaicStatus.BrushStyle brushStyle) {
            invoke(brushStyle);
            return Unit.INSTANCE;
        }

        public final void invoke(MosaicStatus.BrushStyle brushStyle) {
            Intrinsics.checkNotNullParameter(brushStyle, "p0");
            COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
            ((MosaicSection) this.receiver).O0(brushStyle);
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a aVar) {
            super(0);
            this.$event = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyMosaicEvent] " + this.$event.b() + '=' + this.$event;
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a aVar) {
            super(0);
            this.$event = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyMosaicEvent] no event channel, failed to notify event(" + this.$event + ')';
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class n extends FunctionReferenceImpl implements Function1<MosaicStatus.OperationMode, Unit> {
        public n(Object obj) {
            super(1, obj, MosaicSection.class, "onOperationModeStatus", "onOperationModeStatus(Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$OperationMode;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MosaicStatus.OperationMode operationMode) {
            invoke(operationMode);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:114:0x0227  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x007e  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0094  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a6  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00af  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00d7  */
        /* JADX WARNING: Removed duplicated region for block: B:97:0x01ca  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.OperationMode r11) {
            /*
            // Method dump skipped, instructions count: 566
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection.n.invoke(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$OperationMode):void");
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class o extends FunctionReferenceImpl implements Function1<MosaicStatus.PrivacyMosaic, Unit> {
        public o(Object obj) {
            super(1, obj, MosaicSection.class, "onPrivacyMosaicStatus", "onPrivacyMosaicStatus(Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$PrivacyMosaic;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MosaicStatus.PrivacyMosaic privacyMosaic) {
            invoke(privacyMosaic);
            return Unit.INSTANCE;
        }

        public final void invoke(MosaicStatus.PrivacyMosaic privacyMosaic) {
            Intrinsics.checkNotNullParameter(privacyMosaic, "p0");
            MosaicSection mosaicSection = (MosaicSection) this.receiver;
            COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
            mosaicSection.U0();
            View view = mosaicSection.X;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPrivacyMosaic");
                view = null;
            }
            view.setSelected(privacyMosaic.isUsing());
        }
    }

    /* compiled from: MosaicSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class p extends FunctionReferenceImpl implements Function1<MosaicStatus.SensitiveDetection, Unit> {
        public p(Object obj) {
            super(1, obj, MosaicSection.class, "onSensitiveDetectionStatus", "onSensitiveDetectionStatus(Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$SensitiveDetection;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MosaicStatus.SensitiveDetection sensitiveDetection) {
            invoke(sensitiveDetection);
            return Unit.INSTANCE;
        }

        public final void invoke(MosaicStatus.SensitiveDetection sensitiveDetection) {
            Intrinsics.checkNotNullParameter(sensitiveDetection, "p0");
            MosaicSection mosaicSection = (MosaicSection) this.receiver;
            LinearLayout linearLayout = mosaicSection.Z;
            EditorDownloadProgressButton editorDownloadProgressButton = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llMosaicModeLayout");
                linearLayout = null;
            }
            linearLayout.setVisibility((sensitiveDetection == MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice) ^ true ? 0 : 8);
            LinearLayout linearLayout2 = mosaicSection.W;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(!sensitiveDetection.isSupport() || !mosaicSection.I0() ? 4 : 0);
            mosaicSection.U0();
            if (!((Boolean) mosaicSection.l0.getValue()).booleanValue()) {
                mosaicSection.X0(sensitiveDetection, false);
            }
            if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.NotSupport) {
                mosaicSection.R0(false);
            } else if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.g) {
                mosaicSection.R0(true);
            } else if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.c) {
                MosaicStatus.SensitiveDetection.c cVar = (MosaicStatus.SensitiveDetection.c) sensitiveDetection;
                EditorDownloadProgressButton editorDownloadProgressButton2 = mosaicSection.b0;
                if (editorDownloadProgressButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                    editorDownloadProgressButton2 = null;
                }
                editorDownloadProgressButton2.setEnabled(true);
                EditorDownloadProgressButton editorDownloadProgressButton3 = mosaicSection.b0;
                if (editorDownloadProgressButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                    editorDownloadProgressButton3 = null;
                }
                editorDownloadProgressButton3.setAlpha(mosaicSection.D);
                EditorDownloadProgressButton editorDownloadProgressButton4 = mosaicSection.b0;
                if (editorDownloadProgressButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                    editorDownloadProgressButton4 = null;
                }
                editorDownloadProgressButton4.setState(DownloadState.STATE_DOWNLOADING);
                EditorDownloadProgressButton editorDownloadProgressButton5 = mosaicSection.b0;
                if (editorDownloadProgressButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                    editorDownloadProgressButton5 = null;
                }
                editorDownloadProgressButton5.setCompoundDrawables(null, null, null, null);
                EditorDownloadProgressButton editorDownloadProgressButton6 = mosaicSection.b0;
                if (editorDownloadProgressButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                    editorDownloadProgressButton6 = null;
                }
                float f = cVar.f14832a;
                editorDownloadProgressButton6.setProgress(f);
                EditorDownloadProgressButton editorDownloadProgressButton7 = mosaicSection.b0;
                if (editorDownloadProgressButton7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                } else {
                    editorDownloadProgressButton = editorDownloadProgressButton7;
                }
                editorDownloadProgressButton.setText(mosaicSection.f.getString(R$string.picture3d_percentage, Integer.valueOf((int) (f * ((float) 100)))));
            } else if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.d) {
                mosaicSection.Q0(true);
            } else if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.b) {
                mosaicSection.Q0(false);
            } else {
                mosaicSection.Q0(false);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MosaicSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static void Z0(ViewGroup viewGroup, Rect rect) {
        zln.o(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
    }

    public static float y0(u5d u5d) {
        int progress = u5d.b.getProgress();
        COUISeekBar cOUISeekBar = u5d.b;
        return ((((float) 99) * (((float) (progress - cOUISeekBar.getMin())) / ((float) (cOUISeekBar.getMax() - cOUISeekBar.getMin())))) + ((float) 21)) / ((float) 2);
    }

    public final int A0(boolean z) {
        int i2;
        int i3;
        List<sl6> list = C0().f14839a.get(MosaicStatus.OperationMode.Manual);
        if (list != null) {
            i2 = list.size();
        } else {
            i2 = 0;
        }
        EditorLinearListView editorLinearListView = this.Y;
        EditorLinearListView editorLinearListView2 = null;
        if (editorLinearListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView = null;
        }
        int itemSpacing = editorLinearListView.getItemSpacing();
        EditorLinearListView editorLinearListView3 = this.Y;
        if (z) {
            if (editorLinearListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            } else {
                editorLinearListView2 = editorLinearListView3;
            }
            i3 = editorLinearListView2.getItemHeight();
        } else {
            if (editorLinearListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            } else {
                editorLinearListView2 = editorLinearListView3;
            }
            i3 = editorLinearListView2.getItemWidth();
        }
        return ((i2 - 1) * itemSpacing) + (i3 * i2);
    }

    public final <T extends View> T B0(int i2) {
        T t = (T) F0().findViewById(i2);
        if (t != null) {
            return t;
        }
        throw new Resources.NotFoundException(onb.a("View(", i2, ") not found"));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.photo_editor_mosaic_landscape;
        }
        return R$layout.photo_editor_mosaic;
    }

    public final MosaicStatus.a C0() {
        MosaicStatus.a aVar = (MosaicStatus.a) han.b(this.j, "MosaicVM/BrushStylesStatus");
        if (aVar != null) {
            return aVar;
        }
        MosaicStatus.a aVar2 = MosaicStatus.a.c;
        return MosaicStatus.a.c;
    }

    public final int D0(int i2) {
        return this.f.getResources().getDimensionPixelSize(i2);
    }

    public final MosaicStatus.OperationMode E0() {
        MosaicStatus.OperationMode operationMode = (MosaicStatus.OperationMode) han.b(this.j, "MosaicVM/OperationModeStatus");
        if (operationMode == null) {
            return MosaicStatus.OperationMode.Manual;
        }
        return operationMode;
    }

    public final View F0() {
        return this.c.e();
    }

    public final MosaicStatus.SensitiveDetection G0() {
        MosaicStatus.SensitiveDetection sensitiveDetection = (MosaicStatus.SensitiveDetection) han.b(this.j, "MosaicVM/SensitiveDetectionStatus");
        if (sensitiveDetection == null) {
            return MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice;
        }
        return sensitiveDetection;
    }

    public final boolean H0() {
        if (!I0()) {
            return false;
        }
        if (!K0() || L0()) {
            return true;
        }
        return false;
    }

    public final boolean I0() {
        return E0().isAutoMode();
    }

    public final boolean J0() {
        return kw6.t(this.c.Y().k());
    }

    public final boolean K0() {
        if (this.f0 == e.Scanned) {
            return true;
        }
        return false;
    }

    public final boolean L0() {
        if (this.f0 == e.Scanning) {
            return true;
        }
        return false;
    }

    public final void M0(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a aVar, boolean z) {
        gmd<Unit> gmd;
        gmd<Unit> gmd2;
        if (!z) {
            kg8.c("MosaicSection", 3, new l(aVar));
        }
        Unit unit = null;
        if (aVar instanceof a.e) {
            gmd<Unit> gmd3 = this.y;
            if (gmd3 != null) {
                unit = gmd3.a(aVar);
            }
        } else if (aVar instanceof a.d) {
            gmd<Unit> gmd4 = this.B;
            if (gmd4 != null) {
                unit = gmd4.a(aVar);
            }
        } else if (aVar instanceof a.c) {
            gmd<Unit> gmd5 = this.w;
            if (gmd5 != null) {
                unit = gmd5.a(aVar);
            }
        } else if (aVar instanceof a.C0929a) {
            if (I0()) {
                gmd2 = this.A;
            } else {
                gmd2 = this.x;
            }
            if (gmd2 != null) {
                unit = gmd2.a(aVar);
            }
        } else if (aVar instanceof a.b) {
            if (I0()) {
                gmd = this.C;
            } else {
                gmd = this.z;
            }
            if (gmd != null) {
                unit = gmd.a(aVar);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (unit == null) {
            kg8.H("MosaicSection", 3, new m(aVar));
        }
    }

    public final void N0(MosaicStatus.BrushStyle brushStyle) {
        int i2;
        boolean z;
        switch (g.b[brushStyle.ordinal()]) {
            case 1:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_pixel;
                break;
            case 2:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_blur;
                break;
            case 3:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_dot;
                break;
            case 4:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_burnished;
                break;
            case 5:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_icon_mosaic_style_polka_dot;
                break;
            case 6:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_icon_mosaic_style_camouflage;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        c cVar = this.c0;
        c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
            cVar = null;
        }
        List<T> list = cVar.c;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (it.hasNext()) {
                if (((sl6) it.next()).getViewId() == i2) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i3++;
                }
            } else {
                i3 = -1;
            }
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i3, 0);
        c cVar3 = this.c0;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
            cVar3 = null;
        }
        int coerceAtMost = RangesKt.coerceAtMost(coerceAtLeast, cVar3.c.size() - 1);
        c cVar4 = this.c0;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
        } else {
            cVar2 = cVar4;
        }
        cVar2.L(coerceAtMost);
    }

    public final void O0(MosaicStatus.BrushStyle brushStyle) {
        int i2;
        boolean z;
        switch (g.b[brushStyle.ordinal()]) {
            case 1:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_pixel;
                break;
            case 2:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_blur;
                break;
            case 3:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_dot;
                break;
            case 4:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_mosaic_style_burnished;
                break;
            case 5:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_icon_mosaic_style_polka_dot;
                break;
            case 6:
                i2 = com.oplus.gallery.photoeditor.R$id.picture3d_icon_mosaic_style_camouflage;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        c cVar = this.c0;
        c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
            cVar = null;
        }
        List<T> list = cVar.c;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (it.hasNext()) {
                if (((sl6) it.next()).getViewId() == i2) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i3++;
                }
            } else {
                i3 = -1;
            }
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i3, 0);
        c cVar3 = this.c0;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
            cVar3 = null;
        }
        int coerceAtMost = RangesKt.coerceAtMost(coerceAtLeast, cVar3.c.size() - 1);
        c cVar4 = this.c0;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
        } else {
            cVar2 = cVar4;
        }
        cVar2.L(coerceAtMost);
    }

    public final void P0() {
        Y0();
        V0();
        U0();
        MosaicStatus.SensitiveDetection G0 = G0();
        if (I0()) {
            if (G0.isInvalidContent()) {
                X0(G0, false);
            } else if (G0.isNotSensitive()) {
                X0(G0, false);
            } else if (G0.isSensitive()) {
                X0(G0, false);
            } else if (G0.isDetecting()) {
                X0(MosaicStatus.SensitiveDetection.h.f14837a, true);
            }
        }
        if (G0.isSensitive()) {
            T0();
        }
    }

    public final void Q0(boolean z) {
        int i2;
        EditorDownloadProgressButton editorDownloadProgressButton = this.b0;
        EditorDownloadProgressButton editorDownloadProgressButton2 = null;
        if (editorDownloadProgressButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton = null;
        }
        editorDownloadProgressButton.setEnabled(true);
        EditorDownloadProgressButton editorDownloadProgressButton3 = this.b0;
        if (editorDownloadProgressButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton3 = null;
        }
        editorDownloadProgressButton3.setAlpha(this.D);
        EditorDownloadProgressButton editorDownloadProgressButton4 = this.b0;
        if (editorDownloadProgressButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton4 = null;
        }
        editorDownloadProgressButton4.setState(DownloadState.STATE_DOWNLOAD_FINISH);
        EditorDownloadProgressButton editorDownloadProgressButton5 = this.b0;
        if (editorDownloadProgressButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton5 = null;
        }
        editorDownloadProgressButton5.setCompoundDrawables(null, null, null, null);
        BaseActivity baseActivity = this.f;
        if (z) {
            EditorDownloadProgressButton editorDownloadProgressButton6 = this.b0;
            if (editorDownloadProgressButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            } else {
                editorDownloadProgressButton2 = editorDownloadProgressButton6;
            }
            editorDownloadProgressButton2.setText(baseActivity.getString(com.oplus.gallery.basebiz.R$string.common_installing));
            return;
        }
        EditorDownloadProgressButton editorDownloadProgressButton7 = this.b0;
        if (editorDownloadProgressButton7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton7 = null;
        }
        editorDownloadProgressButton7.setText(baseActivity.getString(R$string.picture3d_auto));
        EditorDownloadProgressButton editorDownloadProgressButton8 = this.b0;
        if (editorDownloadProgressButton8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton8 = null;
        }
        if (I0()) {
            i2 = this.F;
        } else {
            i2 = this.G;
        }
        editorDownloadProgressButton8.setDrawableColor(i2);
        EditorDownloadProgressButton editorDownloadProgressButton9 = this.b0;
        if (editorDownloadProgressButton9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
        } else {
            editorDownloadProgressButton2 = editorDownloadProgressButton9;
        }
        editorDownloadProgressButton2.invalidate();
    }

    public final void R0(boolean z) {
        float f2;
        int i2;
        Resources resources = this.g;
        if (resources != null) {
            EditorDownloadProgressButton editorDownloadProgressButton = null;
            Drawable drawable = ResourcesCompat.getDrawable(resources, R$drawable.picture3d_editor_ic_download, null);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                EditorDownloadProgressButton editorDownloadProgressButton2 = this.b0;
                if (editorDownloadProgressButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                    editorDownloadProgressButton2 = null;
                }
                editorDownloadProgressButton2.setCompoundDrawables(drawable, null, null, null);
            }
            EditorDownloadProgressButton editorDownloadProgressButton3 = this.b0;
            if (editorDownloadProgressButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                editorDownloadProgressButton3 = null;
            }
            editorDownloadProgressButton3.setText(resources.getString(R$string.picture3d_auto));
            EditorDownloadProgressButton editorDownloadProgressButton4 = this.b0;
            if (editorDownloadProgressButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                editorDownloadProgressButton4 = null;
            }
            editorDownloadProgressButton4.setState(DownloadState.STATE_DOWNLOAD_WAIT);
            EditorDownloadProgressButton editorDownloadProgressButton5 = this.b0;
            if (editorDownloadProgressButton5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                editorDownloadProgressButton5 = null;
            }
            editorDownloadProgressButton5.setCompoundDrawablePadding(resources.getDimensionPixelSize(R$dimen.picture3d_mosaic_download_btn_drawable_padding));
            EditorDownloadProgressButton editorDownloadProgressButton6 = this.b0;
            if (editorDownloadProgressButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                editorDownloadProgressButton6 = null;
            }
            editorDownloadProgressButton6.setEnabled(z);
            EditorDownloadProgressButton editorDownloadProgressButton7 = this.b0;
            if (editorDownloadProgressButton7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                editorDownloadProgressButton7 = null;
            }
            if (z) {
                f2 = this.D;
            } else {
                f2 = this.E;
            }
            editorDownloadProgressButton7.setAlpha(f2);
            EditorDownloadProgressButton editorDownloadProgressButton8 = this.b0;
            if (editorDownloadProgressButton8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
                editorDownloadProgressButton8 = null;
            }
            if (I0()) {
                i2 = this.F;
            } else {
                i2 = this.G;
            }
            editorDownloadProgressButton8.setDrawableColor(i2);
            EditorDownloadProgressButton editorDownloadProgressButton9 = this.b0;
            if (editorDownloadProgressButton9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            } else {
                editorDownloadProgressButton = editorDownloadProgressButton9;
            }
            editorDownloadProgressButton.invalidate();
        }
    }

    public final void S0() {
        int i2;
        int i3;
        Point point;
        u5d u5d = this.Q;
        u5d u5d2 = null;
        if (u5d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d = null;
        }
        if (!u5d.isShowing()) {
            boolean J0 = J0();
            RelativeLayout relativeLayout = this.V;
            if (J0) {
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                    relativeLayout = null;
                }
                i2 = relativeLayout.getHeight();
            } else {
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                    relativeLayout = null;
                }
                i2 = relativeLayout.getWidth();
            }
            int D0 = D0(R$dimen.picture3d_seek_bar_pop_window_height);
            u5d u5d3 = this.Q;
            if (u5d3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
                u5d3 = null;
            }
            if (J0) {
                i3 = D0;
            } else {
                i3 = i2;
            }
            u5d3.setWidth(i3);
            u5d u5d4 = this.Q;
            if (u5d4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
                u5d4 = null;
            }
            if (!J0) {
                i2 = D0;
            }
            u5d4.setHeight(i2);
            int[] iArr = {0, 0};
            EditorLinearListView editorLinearListView = this.Y;
            if (editorLinearListView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
                editorLinearListView = null;
            }
            editorLinearListView.getLocationInWindow(iArr);
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (J0()) {
                int D02 = D0(R$dimen.picture3d_mosaic_seekbarwindow_margin_from_listview_landscape);
                u5d u5d5 = this.Q;
                if (u5d5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
                    u5d5 = null;
                }
                int width = (i4 - u5d5.getWidth()) - D02;
                RelativeLayout relativeLayout2 = this.V;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                    relativeLayout2 = null;
                }
                point = new Point(width, (int) relativeLayout2.getY());
            } else {
                int D03 = D0(R$dimen.picture3d_mosaic_seekbarwindow_margin_from_listview_portrait);
                RelativeLayout relativeLayout3 = this.V;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                    relativeLayout3 = null;
                }
                int x = (int) relativeLayout3.getX();
                u5d u5d6 = this.Q;
                if (u5d6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
                    u5d6 = null;
                }
                point = new Point(x, (i5 - u5d6.getHeight()) - D03);
            }
            boolean J02 = J0();
            u5d u5d7 = this.Q;
            if (u5d7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
                u5d7 = null;
            }
            u5d7.c.setOrientation(J02 ? 1 : 0);
            u5d u5d8 = this.Q;
            if (u5d8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            } else {
                u5d2 = u5d8;
            }
            View F0 = F0();
            int i6 = point.x;
            int i7 = point.y;
            Intrinsics.checkNotNullParameter(u5d2, "<this>");
            BaseActivity baseActivity = this.f;
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            Intrinsics.checkNotNullParameter(F0, "parent");
            if (baseActivity.isDestroyed() || baseActivity.isFinishing()) {
                kg8.H("PopupWindow", 3, jjh.INSTANCE);
            } else {
                u5d2.showAtLocation(F0, 8388659, i6, i7);
            }
        }
    }

    public final void T0() {
        boolean z;
        if (!K0() || L0()) {
            z = true;
        } else {
            z = false;
        }
        boolean I0 = I0();
        AtomicBoolean atomicBoolean = this.g0;
        if (!I0) {
            atomicBoolean.set(z);
        } else if (!z) {
            MosaicStatus.PrivacyMosaic privacyMosaic = (MosaicStatus.PrivacyMosaic) han.b(this.j, "MosaicVM/PrivacyMosaicStatus");
            if (privacyMosaic == null) {
                privacyMosaic = MosaicStatus.PrivacyMosaic.NotSupport;
            }
            if (privacyMosaic.isSupported() && atomicBoolean.compareAndSet(true, false)) {
                M0(new a.d(true), false);
            }
        }
    }

    public final void U0() {
        boolean z;
        View view = this.X;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPrivacyMosaic");
            view = null;
        }
        if (K0()) {
            MosaicStatus.PrivacyMosaic privacyMosaic = (MosaicStatus.PrivacyMosaic) han.b(this.j, "MosaicVM/PrivacyMosaicStatus");
            if (privacyMosaic == null) {
                privacyMosaic = MosaicStatus.PrivacyMosaic.NotSupport;
            }
            if (privacyMosaic.isSupported()) {
                z = true;
                view.setEnabled(z);
            }
        }
        z = false;
        view.setEnabled(z);
    }

    public final void V0() {
        jkd jkd = this.T;
        jkd jkd2 = null;
        if (jkd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicDetectingDialog");
            jkd = null;
        }
        if (jkd.b()) {
            jkd jkd3 = this.T;
            if (jkd3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicDetectingDialog");
            } else {
                jkd2 = jkd3;
            }
            jkd2.a(0);
        }
    }

    public final void W0() {
        u5d u5d = this.Q;
        u5d u5d2 = null;
        if (u5d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d = null;
        }
        if (u5d.isShowing()) {
            u5d u5d3 = this.Q;
            if (u5d3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            } else {
                u5d2 = u5d3;
            }
            u5d2.dismiss();
        }
    }

    public final void X0(MosaicStatus.SensitiveDetection sensitiveDetection, boolean z) {
        int i2;
        if (K0() && !L0()) {
            if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.e) {
                i2 = R$string.picture_editor_text_auto_mosaic_failed_tips;
            } else {
                boolean z2 = false;
                if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.i) {
                    if (((MosaicStatus.SensitiveDetection.i) sensitiveDetection).b.isEmpty()) {
                        i2 = R$string.picture3d_editor_text_mosaic_not_detect_privacy_content;
                    }
                    i2 = 0;
                } else {
                    if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.h) {
                        if (!z) {
                            i2 = R$string.picture3d_editor_text_mosaic_not_detect_auto_mosaic_content;
                        } else {
                            if (this.i0.getAndIncrement() >= 3) {
                                z2 = true;
                            }
                            if (z2) {
                                i2 = R$string.picture_editor_text_auto_mosaic_manual_tips;
                            } else {
                                i2 = R$string.picture_editor_text_auto_mosaic_failed_try_tips;
                            }
                        }
                    }
                    i2 = 0;
                }
            }
            if (i2 != 0) {
                kim.g(i2);
            }
        }
    }

    public final void Y0() {
        if (L0()) {
            this.f0 = e.Scanned;
            ScannerLineView scannerLineView = this.S;
            ScannerLineView scannerLineView2 = null;
            if (scannerLineView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
                scannerLineView = null;
            }
            scannerLineView.setVisibility(8);
            ScannerLineView scannerLineView3 = this.S;
            if (scannerLineView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
            } else {
                scannerLineView2 = scannerLineView3;
            }
            scannerLineView2.a(false);
            F0().removeCallbacks(this.d0);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        b1(true);
        c1(true);
        a1();
        u5d u5d = this.Q;
        if (u5d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d = null;
        }
        if (u5d.isShowing()) {
            W0();
            F0().postOnAnimation(new krk(this, 4));
        }
    }

    public final void a1() {
        int i2;
        ViewGroup viewGroup = this.U;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicModeViewContainer");
            viewGroup = null;
        }
        ViewGroup viewGroup3 = this.U;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicModeViewContainer");
        } else {
            viewGroup2 = viewGroup3;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (J0()) {
            i2 = D0(R$dimen.picture3d_mosaic_button_margin_bottom_landscape);
        } else {
            i2 = D0(R$dimen.picture3d_mosaic_button_margin_bottom_portrait);
        }
        layoutParams2.bottomMargin = i2;
        viewGroup.setLayoutParams(layoutParams2);
    }

    public final void b1(boolean z) {
        EditorLinearListView editorLinearListView = this.Y;
        EditorLinearListView editorLinearListView2 = null;
        if (editorLinearListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView = null;
        }
        editorLinearListView.setOrientation(J0() ? 1 : 0);
        if (!z) {
            EditorLinearListView editorLinearListView3 = this.Y;
            if (editorLinearListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            } else {
                editorLinearListView2 = editorLinearListView3;
            }
            Z0(editorLinearListView2, z0(E0(), J0()));
            return;
        }
        EditorLinearListView editorLinearListView4 = this.Y;
        if (editorLinearListView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
        } else {
            editorLinearListView2 = editorLinearListView4;
        }
        editorLinearListView2.postOnAnimation(new j31(this, 4));
    }

    public final void c1(boolean z) {
        LinearLayout linearLayout = this.W;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
            linearLayout = null;
        }
        linearLayout.setOrientation(J0() ? 1 : 0);
        if (!z) {
            LinearLayout linearLayout3 = this.W;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
            } else {
                linearLayout2 = linearLayout3;
            }
            Z0(linearLayout2, x0(J0()));
            return;
        }
        LinearLayout linearLayout4 = this.W;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
        } else {
            linearLayout2 = linearLayout4;
        }
        linearLayout2.postOnAnimation(new h31(this, 7));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_mosaic_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return com.oplus.gallery.photoeditor.R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_toolbar_width_landscape_default;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        String str;
        Resources resources;
        super.onCreate();
        BaseActivity baseActivity = this.f;
        this.D = baseActivity.getResources().getFloat(com.oplus.gallery.basebiz.R$dimen.base_editor_menu_state_default_alpha);
        this.E = baseActivity.getResources().getFloat(com.oplus.gallery.basebiz.R$dimen.base_editor_menu_state_disable_alpha);
        this.H = baseActivity.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_mosaic_button_selected_color);
        this.O = baseActivity.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_mosaic_button_unselected_color);
        this.F = baseActivity.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_mosaic_selected_icon_background_color);
        this.G = baseActivity.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_mosaic_auto_mosaic_normal_background_color);
        View inflate = n0().inflate(R$layout.photo_editor_mosaic_mode_layout, (ViewGroup) B0(com.oplus.gallery.photoeditor.R$id.photo_editor_ui_framework), false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) inflate;
        this.U = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicModeViewContainer");
            viewGroup = null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        int i2 = com.oplus.gallery.photoeditor.R$id.title_bar_container;
        layoutParams.addRule(2, i2);
        viewGroup.setLayoutParams(layoutParams);
        a1();
        ViewGroup viewGroup2 = this.U;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicModeViewContainer");
            viewGroup2 = null;
        }
        f0(viewGroup2, B0(i2));
        ViewGroup viewGroup3 = (ViewGroup) B0(i2);
        ViewGroup viewGroup4 = (ViewGroup) B0(com.oplus.gallery.photoeditor.R$id.toolbar_container);
        this.V = (RelativeLayout) B0(com.oplus.gallery.photoeditor.R$id.rl_mosaic_root);
        this.W = (LinearLayout) B0(com.oplus.gallery.photoeditor.R$id.ll_privacy_mosaic);
        this.X = B0(com.oplus.gallery.photoeditor.R$id.btn_privacy_mosaic);
        this.Y = (EditorLinearListView) B0(com.oplus.gallery.photoeditor.R$id.lv_mosaic_style);
        this.Z = (LinearLayout) B0(com.oplus.gallery.photoeditor.R$id.ll_mosaic_mode);
        this.a0 = (COUILoadingButton) B0(com.oplus.gallery.photoeditor.R$id.btn_mosaic_manual);
        this.b0 = (EditorDownloadProgressButton) B0(com.oplus.gallery.photoeditor.R$id.btn_mosaic_auto);
        c cVar = new c(this);
        this.c0 = cVar;
        cVar.l = false;
        cVar.f = new d();
        EditorLinearListView editorLinearListView = this.Y;
        if (editorLinearListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView = null;
        }
        editorLinearListView.setDisplayInCenter(false);
        EditorLinearListView editorLinearListView2 = this.Y;
        if (editorLinearListView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView2 = null;
        }
        editorLinearListView2.setHorizontalFlingFriction(4.0f);
        EditorLinearListView editorLinearListView3 = this.Y;
        if (editorLinearListView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView3 = null;
        }
        editorLinearListView3.setOverScrollEnable(true);
        EditorLinearListView editorLinearListView4 = this.Y;
        if (editorLinearListView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView4 = null;
        }
        editorLinearListView4.setClipToPadding(false);
        EditorLinearListView editorLinearListView5 = this.Y;
        if (editorLinearListView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView5 = null;
        }
        c cVar2 = this.c0;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStyleAdapter");
            cVar2 = null;
        }
        editorLinearListView5.setAdapter(cVar2);
        EditorDownloadProgressButton editorDownloadProgressButton = this.b0;
        if (editorDownloadProgressButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicAuto");
            editorDownloadProgressButton = null;
        }
        editorDownloadProgressButton.setOnClickListener(new b5d(this, 0));
        COUILoadingButton cOUILoadingButton = this.a0;
        if (cOUILoadingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMosaicManual");
            cOUILoadingButton = null;
        }
        cOUILoadingButton.setOnClickListener(new anj(this, 3));
        View view = this.X;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPrivacyMosaic");
            view = null;
        }
        view.setOnClickListener(new e3f(this, 2));
        View view2 = this.X;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPrivacyMosaic");
            view2 = null;
        }
        int dimensionPixelSize = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_privacy_mosaic_icon_animation_size);
        xs7 xs7 = new xs7(view2, 0);
        xs7.i = dimensionPixelSize;
        xs7.h = dimensionPixelSize;
        bt7.d(xs7, view2);
        MosaicGestureRecognizerView mosaicGestureRecognizerView = new MosaicGestureRecognizerView(baseActivity);
        this.P = mosaicGestureRecognizerView;
        mosaicGestureRecognizerView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        MosaicGestureRecognizerView mosaicGestureRecognizerView2 = this.P;
        if (mosaicGestureRecognizerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView2 = null;
        }
        mosaicGestureRecognizerView2.setVisibility(0);
        MosaicGestureRecognizerView mosaicGestureRecognizerView3 = this.P;
        if (mosaicGestureRecognizerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView3 = null;
        }
        mosaicGestureRecognizerView3.setLongClickable(true);
        MosaicGestureRecognizerView mosaicGestureRecognizerView4 = this.P;
        if (mosaicGestureRecognizerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView4 = null;
        }
        mosaicGestureRecognizerView4.setForceDarkAllowed(false);
        MosaicGestureRecognizerView mosaicGestureRecognizerView5 = this.P;
        if (mosaicGestureRecognizerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView5 = null;
        }
        Context context = this.h;
        if (context == null || (resources = context.getResources()) == null) {
            str = null;
        } else {
            str = resources.getString(R$string.picture3d_editor_text_mosaic);
        }
        mosaicGestureRecognizerView5.setContentDescription(str);
        MosaicGestureRecognizerView mosaicGestureRecognizerView6 = this.P;
        if (mosaicGestureRecognizerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView6 = null;
        }
        mosaicGestureRecognizerView6.setAnimationProperties(i0());
        MosaicGestureRecognizerView mosaicGestureRecognizerView7 = this.P;
        if (mosaicGestureRecognizerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView7 = null;
        }
        mosaicGestureRecognizerView7.setSimpleGestureListener(new a());
        MosaicGestureRecognizerView mosaicGestureRecognizerView8 = this.P;
        if (mosaicGestureRecognizerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView8 = null;
        }
        int i3 = com.oplus.gallery.photoeditor.R$id.default_preview_area;
        f0(mosaicGestureRecognizerView8, B0(i3));
        ThickSizeView thickSizeView = new ThickSizeView(baseActivity);
        this.R = thickSizeView;
        thickSizeView.w();
        ThickSizeView thickSizeView2 = this.R;
        if (thickSizeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
            thickSizeView2 = null;
        }
        thickSizeView2.setForceDarkAllowed(false);
        ThickSizeView thickSizeView3 = this.R;
        if (thickSizeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
            thickSizeView3 = null;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(18, i3);
        layoutParams2.addRule(6, i3);
        layoutParams2.addRule(19, i3);
        layoutParams2.addRule(8, i3);
        thickSizeView3.setLayoutParams(layoutParams2);
        ThickSizeView thickSizeView4 = this.R;
        if (thickSizeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
            thickSizeView4 = null;
        }
        f0(thickSizeView4, null);
        u5d u5d = new u5d(baseActivity);
        this.Q = u5d;
        u5d.b.setProgress(baseActivity.getResources().getInteger(R$integer.picture3d_bubble_seekbar_default_progress));
        u5d u5d2 = this.Q;
        if (u5d2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d2 = null;
        }
        u5d2.setWindowLayoutType(1002);
        u5d u5d3 = this.Q;
        if (u5d3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d3 = null;
        }
        u5d3.setFocusable(false);
        u5d u5d4 = this.Q;
        if (u5d4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d4 = null;
        }
        u5d4.setBackgroundDrawable(null);
        u5d u5d5 = this.Q;
        if (u5d5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d5 = null;
        }
        u5d5.setDismissTouchOutside(false);
        u5d u5d6 = this.Q;
        if (u5d6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeWidthWindow");
            u5d6 = null;
        }
        b bVar = new b();
        u5d6.getClass();
        u5d6.b.setOnSeekBarChangeListener(bVar);
        ScannerLineView scannerLineView = new ScannerLineView(baseActivity, null, 6, 0);
        this.S = scannerLineView;
        scannerLineView.setPreviewAnimationProperties(i0());
        ScannerLineView scannerLineView2 = this.S;
        if (scannerLineView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
            scannerLineView2 = null;
        }
        scannerLineView2.setBounds(i0().e.a());
        ScannerLineView scannerLineView3 = this.S;
        if (scannerLineView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
            scannerLineView3 = null;
        }
        scannerLineView3.setRepeatCount(-1);
        ScannerLineView scannerLineView4 = this.S;
        if (scannerLineView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
            scannerLineView4 = null;
        }
        scannerLineView4.setListener(new f());
        ScannerLineView scannerLineView5 = this.S;
        if (scannerLineView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
            scannerLineView5 = null;
        }
        f0(scannerLineView5, null);
        this.T = new jkd(baseActivity, i0().i, 0, 4);
        vpa vpa = this.j;
        han.l(vpa, "MosaicVM/BrushStylesStatus", this.q);
        han.l(vpa, "MosaicVM/OperationModeStatus", this.r);
        han.l(vpa, "MosaicVM/PrivacyMosaicStatus", this.s);
        han.l(vpa, "MosaicVM/SensitiveDetectionStatus", this.t);
        han.l(vpa, "MosaicVM/ManualBrushStyleStatus", this.u);
        han.l(vpa, "MosaicVM/AutoBrushStyleStatus", this.v);
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.n5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).w;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).w = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/OperationModeEvent"));
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.o5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).x;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).x = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/ManualBrushStyleEvent"));
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.p5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).y;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).y = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/ManualStrokeWidthEvent"));
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.q5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).z;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).z = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/ManualDrawPositionEvent"));
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.r5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).A;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).A = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/AutoBrushStyleEvent"));
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.s5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).B;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).B = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/PrivacyMosaicEvent"));
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.t5d
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MosaicSection) this.receiver).C;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MosaicSection) this.receiver).C = (gmd) obj;
            }
        }.set(han.k(vpa, "MosaicVM/AutoDrawPositionEvent"));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        vpa vpa = this.j;
        vpa.h("MosaicVM/BrushStylesStatus", this.q);
        vpa.h("MosaicVM/OperationModeStatus", this.r);
        vpa.h("MosaicVM/PrivacyMosaicStatus", this.s);
        vpa.h("MosaicVM/SensitiveDetectionStatus", this.t);
        vpa.h("MosaicVM/ManualBrushStyleStatus", this.u);
        vpa.h("MosaicVM/AutoBrushStyleStatus", this.v);
        han.s(vpa, "MosaicVM/OperationModeEvent", this.w);
        han.s(vpa, "MosaicVM/ManualBrushStyleEvent", this.x);
        han.s(vpa, "MosaicVM/ManualStrokeWidthEvent", this.y);
        han.s(vpa, "MosaicVM/ManualDrawPositionEvent", this.z);
        han.s(vpa, "MosaicVM/AutoBrushStyleEvent", this.A);
        han.s(vpa, "MosaicVM/PrivacyMosaicEvent", this.B);
        han.s(vpa, "MosaicVM/AutoDrawPositionEvent", this.C);
        F0().removeCallbacks(this.d0);
        W0();
        Y0();
        V0();
        ViewGroup viewGroup = this.U;
        ThickSizeView thickSizeView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicModeViewContainer");
            viewGroup = null;
        }
        u0(viewGroup);
        MosaicGestureRecognizerView mosaicGestureRecognizerView = this.P;
        if (mosaicGestureRecognizerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicGestureRecognizerView");
            mosaicGestureRecognizerView = null;
        }
        u0(mosaicGestureRecognizerView);
        ScannerLineView scannerLineView = this.S;
        if (scannerLineView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicScannerLineView");
            scannerLineView = null;
        }
        u0(scannerLineView);
        ThickSizeView thickSizeView2 = this.R;
        if (thickSizeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicStrokeThickSizeView");
        } else {
            thickSizeView = thickSizeView2;
        }
        u0(thickSizeView);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.oplus.gallery.photoeditor.R$id.title_bar_container), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.toolbar_container), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.rl_mosaic_root), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.ll_privacy_mosaic), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.btn_privacy_mosaic), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.vv_privacy_mosaic_divider), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.lv_mosaic_style), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.ll_mosaic_mode), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.btn_mosaic_manual), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.btn_mosaic_auto)});
    }

    public final Rect x0(boolean z) {
        int i2;
        int i3;
        int i4;
        RelativeLayout relativeLayout = this.V;
        if (z) {
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                relativeLayout = null;
            }
            i2 = relativeLayout.getHeight();
        } else {
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                relativeLayout = null;
            }
            i2 = relativeLayout.getWidth();
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i2 - A0(z), 0) / 2;
        boolean e2 = ResourceUtils.e(this.f);
        if (!z && !e2) {
            i3 = coerceAtLeast;
        } else {
            i3 = 0;
        }
        if (!z && e2) {
            i4 = coerceAtLeast;
        } else {
            i4 = 0;
        }
        if (!z) {
            coerceAtLeast = 0;
        }
        return new Rect(i3, coerceAtLeast, i4, 0);
    }

    public final Rect z0(MosaicStatus.OperationMode operationMode, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        RelativeLayout relativeLayout = this.V;
        LinearLayout linearLayout = null;
        if (z) {
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                relativeLayout = null;
            }
            i2 = relativeLayout.getHeight();
        } else {
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlMosaicRootLayout");
                relativeLayout = null;
            }
            i2 = relativeLayout.getWidth();
        }
        LinearLayout linearLayout2 = this.W;
        if (z) {
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
            } else {
                linearLayout = linearLayout2;
            }
            i3 = linearLayout.getHeight();
        } else {
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
            } else {
                linearLayout = linearLayout2;
            }
            i3 = linearLayout.getWidth();
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i2 - A0(z), 0) / 2;
        int i6 = g.f14829a[operationMode.ordinal()];
        if (i6 == 1) {
            coerceAtLeast += i3;
        } else if (i6 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int coerceAtLeast2 = RangesKt.coerceAtLeast(coerceAtLeast, 0);
        boolean e2 = ResourceUtils.e(this.f);
        if (!z && !e2) {
            i4 = coerceAtLeast2;
        } else {
            i4 = 0;
        }
        if (!z && e2) {
            i5 = coerceAtLeast2;
        } else {
            i5 = 0;
        }
        if (!z) {
            coerceAtLeast2 = 0;
        }
        return new Rect(i4, coerceAtLeast2, i5, 0);
    }
}
