package com.oplus.gallery.photoeditor.editingvvm.aibesttake;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.a6;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.b5;
import com.oplus.aiunit.vision.b6;
import com.oplus.aiunit.vision.bge;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c5;
import com.oplus.aiunit.vision.c6;
import com.oplus.aiunit.vision.d5;
import com.oplus.aiunit.vision.d6;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e4;
import com.oplus.aiunit.vision.e5;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.eb3;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.el7;
import com.oplus.aiunit.vision.f1;
import com.oplus.aiunit.vision.f4;
import com.oplus.aiunit.vision.f5;
import com.oplus.aiunit.vision.fla;
import com.oplus.aiunit.vision.g1;
import com.oplus.aiunit.vision.g5;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gn7;
import com.oplus.aiunit.vision.h1;
import com.oplus.aiunit.vision.h22;
import com.oplus.aiunit.vision.h5;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.ioj;
import com.oplus.aiunit.vision.j3a;
import com.oplus.aiunit.vision.j5;
import com.oplus.aiunit.vision.k5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.m12;
import com.oplus.aiunit.vision.ma5;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.n2n;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.o4;
import com.oplus.aiunit.vision.p4;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.q4;
import com.oplus.aiunit.vision.q5;
import com.oplus.aiunit.vision.r4;
import com.oplus.aiunit.vision.r5;
import com.oplus.aiunit.vision.r6;
import com.oplus.aiunit.vision.s5;
import com.oplus.aiunit.vision.t4;
import com.oplus.aiunit.vision.t5;
import com.oplus.aiunit.vision.t6;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u4;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.u5;
import com.oplus.aiunit.vision.um7;
import com.oplus.aiunit.vision.uw;
import com.oplus.aiunit.vision.v0;
import com.oplus.aiunit.vision.v4;
import com.oplus.aiunit.vision.v5;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.w4;
import com.oplus.aiunit.vision.w5;
import com.oplus.aiunit.vision.wn7;
import com.oplus.aiunit.vision.x0;
import com.oplus.aiunit.vision.x4;
import com.oplus.aiunit.vision.y12;
import com.oplus.aiunit.vision.yk4;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.yok;
import com.oplus.aiunit.vision.z5;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.FaceFrameState;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeFaceFrameView;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeMaskView;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewGesture;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.preview.h;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AIBestTakeSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIBestTakeSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1697:1\n1#2:1698\n1747#3,3:1699\n766#3:1702\n857#3,2:1703\n350#3,7:1705\n766#3:1712\n857#3,2:1713\n1549#3:1715\n1620#3,3:1716\n766#3:1719\n857#3,2:1720\n766#3:1727\n857#3,2:1728\n1549#3:1730\n1620#3,3:1731\n1549#3:1734\n1620#3,3:1735\n50#4:1722\n29#4:1723\n29#4:1725\n81#5:1724\n81#5:1726\n*S KotlinDebug\n*F\n+ 1 AIBestTakeSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSection\n*L\n597#1:1699,3\n601#1:1702\n601#1:1703,2\n618#1:1705,7\n620#1:1712\n620#1:1713,2\n622#1:1715\n622#1:1716,3\n701#1:1719\n701#1:1720,2\n1431#1:1727\n1431#1:1728,2\n1431#1:1730\n1431#1:1731,3\n1401#1:1734\n1401#1:1735,3\n810#1:1722\n810#1:1723\n1228#1:1725\n810#1:1724\n1228#1:1726\n*E\n"})
/* loaded from: classes10.dex */
public final class AIBestTakeSection extends BaseEditingSection {
    public static final doj l0 = new doj(AIBestTakeSection.class);
    public PointF A;
    public wn7 B;
    public View D;
    public ImageButton E;
    public v0 F;
    public AIBestTakeMaskView G;
    public AIBestTakeCapsuleStateView H;
    public boolean O;
    public boolean P;
    public RectF Q;
    public long R;
    public boolean S;
    public final Lazy T;
    public BestTakeChoosePopView U;
    public AIBestTakeFaceFrameView V;
    public long a0;
    public boolean f0;
    public Job h0;
    public final c0 i0;
    public gmd<Unit> q;
    public gmd<Unit> r;
    public gmd<Unit> s;
    public gmd<Unit> t;
    public gn7 z;
    public final Lazy u = LazyKt.lazy(new i0(this));
    public final Lazy v = LazyKt.lazy(n0.INSTANCE);
    public final l w = new l(this);
    public final j x = new j(this);
    public final k y = new k(this);
    public boolean C = true;
    public final Lazy W = LazyKt.lazy(new t(this));
    public final m X = new m(this);
    public final b Y = new b(this);
    public final c Z = new c(this);
    public final z b0 = new z(this);
    public final y c0 = new y(this);
    public final b0 d0 = new b0(this);
    public final h e0 = new h(this);
    public final a0 g0 = new a0(this);
    public final d0 j0 = new d0(this);
    public final i k0 = new i(this);

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14701a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[um7.values().length];
            try {
                iArr[um7.Central.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[um7.LeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[um7.RightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[um7.RightBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[um7.LeftBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f14701a = iArr;
            int[] iArr2 = new int[AIBestTakeState.values().length];
            try {
                iArr2[AIBestTakeState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AIBestTakeState.RECOGNIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AIBestTakeState.RECOGNIZING_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AIBestTakeState.REPLACING.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AIBestTakeState.COMPLETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AIBestTakeState.RECOGNIZING_FAIL.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[AIBestTakeState.RECOGNIZING_FAIL_FACE_SMALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[AIBestTakeState.RECOGNIZING_FAIL_FACE_INCOMPLETE.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AIBestTakeState.RECOGNIZING_FAIL_EXCEED_LIMIT.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_SENSITIVE_CONTENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_BAN.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_BUSY.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_TIMEOUT.ordinal()] = 13;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_NO_NETWORK.ordinal()] = 14;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_NETWORK_ERROR.ordinal()] = 15;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL_DAILY_REQUEST_LIMIT.ordinal()] = 16;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[AIBestTakeState.OPTIMIZING_FAIL.ordinal()] = 17;
            } catch (NoSuchFieldError unused22) {
            }
            b = iArr2;
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function1<PointF, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
            invoke(pointF);
            return Unit.INSTANCE;
        }

        public final void invoke(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            aIBestTakeSection.A = pointF;
            AIBestTakeFaceFrameView aIBestTakeFaceFrameView = aIBestTakeSection.V;
            if (Intrinsics.areEqual(aIBestTakeFaceFrameView != null ? Boolean.valueOf(aIBestTakeFaceFrameView.f(pointF.x, pointF.y)) : null, Boolean.TRUE)) {
                this.this$0.f0 = true;
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<AIBestTakeState, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AIBestTakeState aIBestTakeState) {
            invoke(aIBestTakeState);
            return Unit.INSTANCE;
        }

        public final void invoke(AIBestTakeState aIBestTakeState) {
            ArrayList<RectF> arrayList;
            Intrinsics.checkNotNullParameter(aIBestTakeState, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection.getClass();
            kg8.c("AIBestTakeSection", 3, new v4(aIBestTakeState));
            int[] iArr = a.b;
            int i = iArr[aIBestTakeState.ordinal()];
            vpa vpa = aIBestTakeSection.j;
            switch (i) {
                case 1:
                    AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = aIBestTakeSection.H;
                    if (aIBestTakeCapsuleStateView != null) {
                        aIBestTakeCapsuleStateView.d();
                        return;
                    }
                    return;
                case 2:
                    aIBestTakeSection.L0(false);
                    Bitmap bitmap = (Bitmap) han.b(vpa, "AIBestTakeVM/AIBestTakeThumbnail");
                    if (bitmap == null) {
                        kg8.H("AIBestTakeSection", 3, f5.INSTANCE);
                        return;
                    }
                    v0 v0Var = new v0();
                    View findViewById = aIBestTakeSection.c.e().findViewById(R$id.photo_editor_ui_framework);
                    Intrinsics.checkNotNull(findViewById);
                    ColorSpace colorSpace = bitmap.getColorSpace();
                    Intrinsics.checkNotNullParameter(findViewById, TtmlNode.RUBY_CONTAINER);
                    int i2 = Intrinsics.areEqual(colorSpace, yk4.c()) ? 2 : 0;
                    v0Var.d(findViewById);
                    AIBestTakeCOEView aIBestTakeCOEView = v0Var.b;
                    if (aIBestTakeCOEView == null) {
                        Context context = findViewById.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        aIBestTakeCOEView = new AIBestTakeCOEView(context, i2);
                        aIBestTakeCOEView.setEngineListener(new x0());
                        aIBestTakeCOEView.setAutoGC(false);
                        aIBestTakeCOEView.load("face-recognize.coz", false);
                        COERenderer renderer = aIBestTakeCOEView.getRenderer();
                        if (renderer != null) {
                            renderer.setEnable(false);
                            renderer.setAnimListenedList(v0Var.d);
                            renderer.setAnimListener(v0Var.j);
                        }
                    }
                    v0Var.b = aIBestTakeCOEView;
                    FrameLayout frameLayout = v0Var.f11046a;
                    if (frameLayout != null) {
                        frameLayout.addView(aIBestTakeCOEView);
                    }
                    aIBestTakeSection.F = v0Var;
                    e5 e5Var = new e5(aIBestTakeSection, bitmap.copy(a42.f(bitmap), true));
                    if (((Boolean) aIBestTakeSection.W.getValue()).booleanValue()) {
                        e5Var.invoke();
                        return;
                    }
                    d5 d5Var = new d5(e5Var);
                    if (Intrinsics.areEqual((com.oplus.gallery.photoeditor.editingvvm.preview.d) han.b(vpa, "PreviewVM/PreviewAnimationState"), d.a.f14998a)) {
                        kg8.c("AIBestTakeSection", 3, w5.INSTANCE);
                        d5Var.invoke();
                        return;
                    }
                    z5 z5Var = new z5(aIBestTakeSection, d5Var);
                    aIBestTakeSection.getClass();
                    Intrinsics.checkNotNull(z5Var, "null cannot be cast to non-null type kotlin.Function1<com.oplus.gallery.photoeditor.editingvvm.preview.PreviewAnimationState, kotlin.Unit>{ com.oplus.gallery.photoeditor.editingvvm.VVMBusExtKt.TObserver<com.oplus.gallery.photoeditor.editingvvm.preview.PreviewAnimationState> }");
                    han.l(vpa, "PreviewVM/PreviewAnimationState", (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(z5Var, 1));
                    return;
                case 3:
                    Bitmap bitmap2 = (Bitmap) han.b(vpa, "AIBestTakeVM/AIBestTakeThumbnail");
                    if (bitmap2 == null || bitmap2.isRecycled()) {
                        kg8.H("AIBestTakeSection", 3, g5.INSTANCE);
                        return;
                    }
                    long coerceAtMost = RangesKt.coerceAtMost(8000 - (System.currentTimeMillis() - aIBestTakeSection.R), 8000L);
                    kg8.c("AIBestTakeSection", 3, new h5(coerceAtMost));
                    aIBestTakeSection.t0(new o4(0, aIBestTakeSection, bitmap2), coerceAtMost);
                    return;
                case 4:
                    Bitmap bitmap3 = (Bitmap) han.b(vpa, "AIBestTakeVM/AIBestTakeThumbnail");
                    if (bitmap3 == null || bitmap3.isRecycled()) {
                        kg8.H("AIBestTakeSection", 3, j5.INSTANCE);
                        return;
                    }
                    List list = (List) han.b(vpa, "AIBestTakeVM/AIBestTakeFaceFrames");
                    Context context2 = null;
                    if (list != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list) {
                            if (((wn7) obj).g) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(r6.e(((wn7) it.next()).c, aIBestTakeSection.C0(), a42.r(bitmap3), aIBestTakeSection.i0().e.b()));
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        return;
                    }
                    if (CollectionsKt.contains(arrayList, aIBestTakeSection.Q)) {
                        kg8.H("AIBestTakeSection", 3, k5.INSTANCE);
                        return;
                    } else if (!aIBestTakeSection.D0()) {
                        v0 v0Var2 = aIBestTakeSection.F;
                        if (v0Var2 != null) {
                            boolean D0 = aIBestTakeSection.D0();
                            if (arrayList.isEmpty()) {
                                kg8.H("AIBestTakeCoreViewManager", 3, f1.INSTANCE);
                            } else {
                                FrameLayout frameLayout2 = v0Var2.f11046a;
                                if (frameLayout2 != null) {
                                    context2 = frameLayout2.getContext();
                                }
                                if (context2 == null) {
                                    kg8.H("AIBestTakeCoreViewManager", 3, h1.INSTANCE);
                                } else {
                                    for (RectF rectF : arrayList) {
                                        v0Var2.c(rectF, context2, D0, g1.INSTANCE);
                                    }
                                }
                            }
                        }
                        aIBestTakeSection.Q = (RectF) arrayList.get(0);
                        return;
                    } else {
                        return;
                    }
                case 5:
                    aIBestTakeSection.L0(true);
                    AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView2 = aIBestTakeSection.H;
                    if (aIBestTakeCapsuleStateView2 != null) {
                        aIBestTakeCapsuleStateView2.d();
                    }
                    aIBestTakeSection.N0(false);
                    ImageButton imageButton = aIBestTakeSection.E;
                    if (imageButton != null) {
                        imageButton.setEnabled(true);
                    }
                    AIBestTakeMaskView aIBestTakeMaskView = aIBestTakeSection.G;
                    if (aIBestTakeMaskView != null) {
                        aIBestTakeSection.u0(aIBestTakeMaskView);
                    }
                    v0 v0Var3 = aIBestTakeSection.F;
                    if (v0Var3 != null) {
                        AIBestTakeCOEView aIBestTakeCOEView2 = v0Var3.b;
                        if (aIBestTakeCOEView2 != null) {
                            aIBestTakeCOEView2.setVisibility(8);
                            aIBestTakeCOEView2.releaseEngine();
                            aIBestTakeCOEView2.onDestroy();
                        }
                        v0Var3.i();
                        return;
                    }
                    return;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    aIBestTakeSection.t0(new n2n(3, aIBestTakeSection, aIBestTakeState), 2000);
                    return;
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                    if (iArr[aIBestTakeState.ordinal()] == 17) {
                        gmd<Unit> gmd = aIBestTakeSection.t;
                        if (gmd != null) {
                            gmd.a(new Object[0]);
                        }
                        aIBestTakeSection.I0(AIBestTakeSection.A0(aIBestTakeState));
                        aIBestTakeSection.G0();
                        kg8.H("AIBestTakeSection", 3, w4.INSTANCE);
                        return;
                    }
                    aIBestTakeSection.I0(AIBestTakeSection.A0(aIBestTakeState));
                    aIBestTakeSection.G0();
                    kg8.H("AIBestTakeSection", 3, new x4(aIBestTakeState));
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends Lambda implements Function1<PointF, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
            invoke(pointF);
            return Unit.INSTANCE;
        }

        public final void invoke(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection.z0();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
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
            AIBestTakeMaskView aIBestTakeMaskView = this.this$0.G;
            if (aIBestTakeMaskView != null) {
                aIBestTakeMaskView.setHollowRect(rectF);
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function1<PointF, Unit> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$previewOnUpObserver$1$1", f = "AIBestTakeSection.kt", i = {0}, l = {406}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nAIBestTakeSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSection$previewOnUpObserver$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1697:1\n1#2:1698\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AIBestTakeSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AIBestTakeSection aIBestTakeSection, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = aIBestTakeSection;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope;
                wn7 wn7;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                boolean z = true;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    if (DelayKt.delay(400, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                } else if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AIBestTakeSection aIBestTakeSection = this.this$0;
                BestTakeChoosePopView bestTakeChoosePopView = aIBestTakeSection.U;
                if (bestTakeChoosePopView == null || !bestTakeChoosePopView.v) {
                    z = false;
                }
                if (!z && !aIBestTakeSection.f0 && (wn7 = aIBestTakeSection.B) != null) {
                    aIBestTakeSection.H0(JobKt.getJob(coroutineScope.getCoroutineContext()), wn7, false);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(AIBestTakeSection aIBestTakeSection, ala<EditingFragment, EditingVM> ala) {
            super(1);
            this.this$0 = aIBestTakeSection;
            this.$sectionBus = ala;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
            invoke(pointF);
            return Unit.INSTANCE;
        }

        public final void invoke(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "it");
            PointF pointF2 = this.this$0.A;
            boolean z = true;
            if (pointF2 != null && !pointF2.equals(pointF)) {
                AIBestTakeSection aIBestTakeSection = this.this$0;
                aIBestTakeSection.f0 = false;
                aIBestTakeSection.y0();
                this.this$0.h0 = BuildersKt__Builders_commonKt.launch$default(this.$sectionBus.X(), tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
            } else {
                AIBestTakeFaceFrameView aIBestTakeFaceFrameView = this.this$0.V;
                if (aIBestTakeFaceFrameView == null || !aIBestTakeFaceFrameView.f(pointF.x, pointF.y)) {
                    z = false;
                }
                if (!z) {
                    this.this$0.f0 = false;
                }
            }
            this.this$0.A = pointF;
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "internalHide: isChoosePopViewShow is false.";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.h, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[previewSingleTapStateObserver] is not inside face rect";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.h hVar) {
            invoke(hVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.h hVar) {
            boolean z;
            Intrinsics.checkNotNullParameter(hVar, "it");
            if (hVar instanceof h.b) {
                AIBestTakeSection aIBestTakeSection = this.this$0;
                aIBestTakeSection.f0 = true;
                AIBestTakeFaceFrameView aIBestTakeFaceFrameView = aIBestTakeSection.V;
                if (aIBestTakeFaceFrameView != null) {
                    PointF pointF = hVar.f15003a;
                    z = aIBestTakeFaceFrameView.h(pointF.x, pointF.y);
                } else {
                    z = false;
                }
                u4c.a("previewSingleTapStateObserver: SingleTapUp, isHandled = ", z, "AIBestTakeSection", 3);
                if (!z) {
                    AIBestTakeFaceFrameView aIBestTakeFaceFrameView2 = this.this$0.V;
                    if (aIBestTakeFaceFrameView2 != null) {
                        aIBestTakeFaceFrameView2.g(-1);
                    }
                    AIBestTakeSection.x0(this.this$0, null);
                    kg8.c("AIBestTakeSection", 3, a.INSTANCE);
                }
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ gn7 $selectedFace;
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AIBestTakeSection aIBestTakeSection, gn7 gn7) {
            super(0);
            this.this$0 = aIBestTakeSection;
            this.$selectedFace = gn7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("internalHide  currentFace[");
            gn7 gn7 = this.this$0.z;
            Long l = null;
            sb.append(gn7 != null ? Long.valueOf(gn7.b) : null);
            sb.append("] and selectedFace[");
            gn7 gn72 = this.$selectedFace;
            if (gn72 != null) {
                l = Long.valueOf(gn72.b);
            }
            sb.append(l);
            sb.append("] are not the same.");
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ gn7 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(gn7 gn7) {
            super(0);
            this.$it = gn7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreCurrentFaceContent  currentFaceContent:" + this.$it.f4667a + " - " + this.$it.b;
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("internalHide: ");
            BestTakeChoosePopView bestTakeChoosePopView = this.this$0.U;
            sb.append(bestTakeChoosePopView != null ? Boolean.valueOf(bestTakeChoosePopView.v) : null);
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("showChoosePopView isShow: ");
            BestTakeChoosePopView bestTakeChoosePopView = this.this$0.U;
            sb.append(bestTakeChoosePopView != null ? Boolean.valueOf(bestTakeChoosePopView.v) : null);
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ BestTakeChoosePopView $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BestTakeChoosePopView bestTakeChoosePopView) {
            super(0);
            this.$this_apply = bestTakeChoosePopView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BestTakeChoosePopView bestTakeChoosePopView = this.$this_apply;
            if (!bestTakeChoosePopView.v) {
                bestTakeChoosePopView.setVisibility(8);
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        public static final g0 INSTANCE = new g0();

        public g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showChoosePopView: face is out of bound.";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<CompareTarget, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompareTarget compareTarget) {
            invoke(compareTarget);
            return Unit.INSTANCE;
        }

        public final void invoke(CompareTarget compareTarget) {
            Intrinsics.checkNotNullParameter(compareTarget, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection.z0();
            AIBestTakeSection.x0(this.this$0, null);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$showChoosePopView$3", f = "AIBestTakeSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class h0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RectF $currentBoundRectF;
        final /* synthetic */ RectF $fullContentVisibleArea;
        final /* synthetic */ Job $job;
        final /* synthetic */ RectF $previewRect;
        final /* synthetic */ wn7 $selectedFrame;
        final /* synthetic */ boolean $shouldRecreate;
        int label;
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<Bitmap, Unit> {
            final /* synthetic */ RectF $currentBoundRectF;
            final /* synthetic */ RectF $fullContentVisibleArea;
            final /* synthetic */ Job $job;
            final /* synthetic */ RectF $previewRect;
            final /* synthetic */ wn7 $selectedFrame;
            final /* synthetic */ boolean $shouldRecreate;
            final /* synthetic */ AIBestTakeSection this$0;

            /* compiled from: AIBestTakeSection.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$showChoosePopView$3$1$1", f = "AIBestTakeSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$h0$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0908a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ RectF $currentBoundRectF;
                final /* synthetic */ RectF $fullContentVisibleArea;
                final /* synthetic */ Bitmap $it;
                final /* synthetic */ Job $job;
                final /* synthetic */ RectF $previewRect;
                final /* synthetic */ wn7 $selectedFrame;
                final /* synthetic */ boolean $shouldRecreate;
                int label;
                final /* synthetic */ AIBestTakeSection this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0908a(AIBestTakeSection aIBestTakeSection, Job job, boolean z, wn7 wn7, RectF rectF, RectF rectF2, RectF rectF3, Bitmap bitmap, Continuation<? super C0908a> continuation) {
                    super(2, continuation);
                    this.this$0 = aIBestTakeSection;
                    this.$job = job;
                    this.$shouldRecreate = z;
                    this.$selectedFrame = wn7;
                    this.$currentBoundRectF = rectF;
                    this.$previewRect = rectF2;
                    this.$fullContentVisibleArea = rectF3;
                    this.$it = bitmap;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0908a(this.this$0, this.$job, this.$shouldRecreate, this.$selectedFrame, this.$currentBoundRectF, this.$previewRect, this.$fullContentVisibleArea, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        Job job = this.this$0.h0;
                        if (job != null && Intrinsics.areEqual(job, this.$job)) {
                            this.this$0.E0(this.$shouldRecreate, this.$selectedFrame, this.$currentBoundRectF, this.$previewRect, this.$fullContentVisibleArea, this.$it);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0908a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AIBestTakeSection aIBestTakeSection, Job job, boolean z, wn7 wn7, RectF rectF, RectF rectF2, RectF rectF3) {
                super(1);
                this.this$0 = aIBestTakeSection;
                this.$job = job;
                this.$shouldRecreate = z;
                this.$selectedFrame = wn7;
                this.$currentBoundRectF = rectF;
                this.$previewRect = rectF2;
                this.$fullContentVisibleArea = rectF3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                invoke(bitmap);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "it");
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.c.X(), tfj.i(Dispatchers.INSTANCE), null, new C0908a(this.this$0, this.$job, this.$shouldRecreate, this.$selectedFrame, this.$currentBoundRectF, this.$previewRect, this.$fullContentVisibleArea, bitmap, null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(AIBestTakeSection aIBestTakeSection, Job job, boolean z, wn7 wn7, RectF rectF, RectF rectF2, RectF rectF3, Continuation<? super h0> continuation) {
            super(2, continuation);
            this.this$0 = aIBestTakeSection;
            this.$job = job;
            this.$shouldRecreate = z;
            this.$selectedFrame = wn7;
            this.$currentBoundRectF = rectF;
            this.$previewRect = rectF2;
            this.$fullContentVisibleArea = rectF3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h0(this.this$0, this.$job, this.$shouldRecreate, this.$selectedFrame, this.$currentBoundRectF, this.$previewRect, this.$fullContentVisibleArea, continuation);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: android.graphics.Bitmap */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0087  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0090  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0093  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                if (r0 != 0) goto L_0x00d6
                kotlin.ResultKt.throwOnFailure(r10)
                com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection r10 = r9.this$0
                com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$h0$a r0 = new com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$h0$a
                kotlinx.coroutines.Job r3 = r9.$job
                boolean r4 = r9.$shouldRecreate
                com.oplus.aiunit.vision.wn7 r5 = r9.$selectedFrame
                android.graphics.RectF r6 = r9.$currentBoundRectF
                android.graphics.RectF r7 = r9.$previewRect
                android.graphics.RectF r8 = r9.$fullContentVisibleArea
                r1 = r0
                r2 = r10
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                com.oplus.aiunit.vision.doj r9 = com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection.l0
                com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r9 = r10.c
                android.view.View r9 = r9.e()
                int r10 = com.oplus.gallery.photoeditor.R$id.picture_gl_root_view
                android.view.View r9 = r9.findViewById(r10)
                com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView r9 = (com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView) r9
                android.content.Context r10 = r9.getContext()
                java.lang.String r1 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r1)
                android.content.Context r10 = r10.getApplicationContext()
                boolean r1 = r10 instanceof com.oplus.gallery.framework.app.GalleryApplication
                r2 = 0
                if (r1 == 0) goto L_0x0044
                com.oplus.gallery.framework.app.GalleryApplication r10 = (com.oplus.gallery.framework.app.GalleryApplication) r10
                goto L_0x0045
            L_0x0044:
                r10 = r2
            L_0x0045:
                if (r10 == 0) goto L_0x004e
                java.lang.Class<com.oplus.aiunit.vision.vaa> r1 = com.oplus.aiunit.vision.vaa.class
                java.lang.AutoCloseable r10 = r10.a(r1)
                goto L_0x004f
            L_0x004e:
                r10 = r2
            L_0x004f:
                r1 = r10
                com.oplus.aiunit.vision.vaa r1 = (com.oplus.aiunit.vision.vaa) r1     // Catch: all -> 0x00cf
                android.view.SurfaceControl r3 = r9.getSurfaceControl()     // Catch: all -> 0x00cf
                if (r3 == 0) goto L_0x0081
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: all -> 0x00cf
                if (r1 == 0) goto L_0x0081
                android.graphics.Rect r4 = new android.graphics.Rect     // Catch: all -> 0x00cf
                int r5 = r9.getWidth()     // Catch: all -> 0x00cf
                int r6 = r9.getHeight()     // Catch: all -> 0x00cf
                r7 = 0
                r4.<init>(r7, r7, r5, r6)     // Catch: all -> 0x00cf
                android.util.Size r5 = new android.util.Size     // Catch: all -> 0x00cf
                int r6 = r9.getWidth()     // Catch: all -> 0x00cf
                int r9 = r9.getHeight()     // Catch: all -> 0x00cf
                r5.<init>(r6, r9)     // Catch: all -> 0x00cf
                int r9 = com.oplus.aiunit.vision.xsk.c(r5)     // Catch: all -> 0x00cf
                android.graphics.Bitmap r9 = r1.U4(r3, r4, r9)     // Catch: all -> 0x00cf
                goto L_0x0082
            L_0x0081:
                r9 = r2
            L_0x0082:
                kotlin.jdk7.AutoCloseableKt.closeFinally(r10, r2)
                if (r9 != 0) goto L_0x0090
                com.oplus.aiunit.vision.s4 r9 = com.oplus.aiunit.vision.s4.INSTANCE
                java.lang.String r10 = "AIBestTakeSection"
                r1 = 3
                com.oplus.aiunit.vision.kg8.H(r10, r1, r9)
                goto L_0x0091
            L_0x0090:
                r2 = r9
            L_0x0091:
                if (r2 == 0) goto L_0x00cc
                android.graphics.Bitmap$Config r9 = r2.getConfig()
                android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.HARDWARE
                if (r9 != r10) goto L_0x00c9
                java.lang.String r9 = "hardwareBitmap"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r9)
                int r9 = r2.getWidth()
                int r10 = r2.getHeight()
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565
                android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r9, r10, r1)
                java.lang.String r10 = "createBitmap(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
                android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.RGB_565
                r1 = 1
                android.graphics.Bitmap r10 = r2.copy(r10, r1)
                android.graphics.Canvas r1 = new android.graphics.Canvas
                r1.<init>(r9)
                android.graphics.Paint r2 = new android.graphics.Paint
                r2.<init>()
                r3 = 0
                r1.drawBitmap(r10, r3, r3, r2)
                r2 = r9
            L_0x00c9:
                r0.invoke(r2)
            L_0x00cc:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L_0x00cf:
                r9 = move-exception
                throw r9     // Catch: all -> 0x00d1
            L_0x00d1:
                r0 = move-exception
                kotlin.jdk7.AutoCloseableKt.closeFinally(r10, r9)
                throw r0
            L_0x00d6:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection.h0.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.a, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doubleTapStateObserver] is not inside face rect";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.a aVar) {
            PointF pointF;
            Intrinsics.checkNotNullParameter(aVar, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            AIBestTakeFaceFrameView aIBestTakeFaceFrameView = aIBestTakeSection.V;
            if (aIBestTakeFaceFrameView != null && (pointF = aIBestTakeSection.A) != null && !aIBestTakeFaceFrameView.f(pointF.x, pointF.y)) {
                aIBestTakeFaceFrameView.g(-1);
                AIBestTakeSection.x0(aIBestTakeSection, null);
                kg8.c("AIBestTakeSection", 3, a.INSTANCE);
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class i0 extends Lambda implements Function0<Integer> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            return Integer.valueOf(aIBestTakeSection.f.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_best_take_target_face_rect_size));
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<gn7, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(gn7 gn7) {
            invoke(gn7);
            return Unit.INSTANCE;
        }

        public final void invoke(gn7 gn7) {
            gn7 selectedFaceContent;
            Intrinsics.checkNotNullParameter(gn7, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            BestTakeChoosePopView bestTakeChoosePopView = aIBestTakeSection.U;
            if (bestTakeChoosePopView != null && (selectedFaceContent = bestTakeChoosePopView.getSelectedFaceContent()) != null && gn7.f4667a == selectedFaceContent.f4667a && gn7.b == selectedFaceContent.b) {
                BestTakeChoosePopView bestTakeChoosePopView2 = aIBestTakeSection.U;
                if (bestTakeChoosePopView2 != null) {
                    Iterator<el7> it = bestTakeChoosePopView2.d.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        el7 next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        el7 el7 = next;
                        if (el7.f3741a.c && el7.b) {
                            kg8.c("BestTakeChoosePopView", 3, new y12(el7));
                            el7.c = true;
                            BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter = bestTakeChoosePopView2.c;
                            if (expressionItemAdapter != null) {
                                expressionItemAdapter.notifyItemChanged(i);
                            }
                        }
                        i = i2;
                    }
                }
                kg8.c("AIBestTakeSection", 3, new u4(gn7));
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class j0 extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateCurrentFaceContent  currentFaceContent:");
            gn7 gn7 = this.this$0.z;
            Long l = null;
            sb.append(gn7 != null ? Long.valueOf(gn7.f4667a) : null);
            sb.append(" - ");
            gn7 gn72 = this.this$0.z;
            if (gn72 != null) {
                l = Long.valueOf(gn72.b);
            }
            sb.append(l);
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<gn7, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(gn7 gn7) {
            invoke(gn7);
            return Unit.INSTANCE;
        }

        public final void invoke(gn7 gn7) {
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection.J0(gn7);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class k0 extends Lambda implements Function0<String> {
        public static final k0 INSTANCE = new k0();

        public k0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateInteractiveViewPosition] update interactive pos fail";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<List<? extends wn7>, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends wn7> list) {
            invoke((List<wn7>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<wn7> list) {
            boolean z;
            long j;
            AIBestTakeFaceFrameView aIBestTakeFaceFrameView;
            boolean z2;
            Intrinsics.checkNotNullParameter(list, "it");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection.getClass();
            List<wn7> list2 = list;
            boolean z3 = true;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (wn7 wn7 : list2) {
                    if (wn7.e == FaceFrameState.ANIMATING) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (z) {
                kg8.c("AIBestTakeSection", 3, t5.INSTANCE);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((wn7) obj).g) {
                    arrayList.add(obj);
                }
            }
            wn7 wn72 = (wn7) CollectionsKt.singleOrNull((List<? extends Object>) arrayList);
            boolean z4 = !Intrinsics.areEqual(aIBestTakeSection.B, wn72);
            aIBestTakeSection.B = wn72;
            kg8.c("AIBestTakeSection", 3, new u5(aIBestTakeSection, z4));
            int i = -1;
            if (aIBestTakeSection.B == null && (aIBestTakeFaceFrameView = aIBestTakeSection.V) != null) {
                aIBestTakeFaceFrameView.g(-1);
            }
            if (aIBestTakeSection.C) {
                aIBestTakeSection.C = false;
                aIBestTakeSection.F0();
                Iterator<wn7> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    wn7 next = it.next();
                    wn7 wn73 = aIBestTakeSection.B;
                    if (wn73 != null && next.f11778a == wn73.f11778a) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                Iterable withIndex = CollectionsKt.withIndex(list);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : withIndex) {
                    if (((wn7) ((IndexedValue) obj2).getValue()).e == FaceFrameState.INVISIBLE) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf(((IndexedValue) it2.next()).getIndex()));
                }
                AIBestTakeFaceFrameView aIBestTakeFaceFrameView2 = aIBestTakeSection.V;
                if (aIBestTakeFaceFrameView2 != null) {
                    aIBestTakeFaceFrameView2.setDisabledFaceIndices(arrayList3);
                }
                AIBestTakeFaceFrameView aIBestTakeFaceFrameView3 = aIBestTakeSection.V;
                if (aIBestTakeFaceFrameView3 != null) {
                    aIBestTakeFaceFrameView3.g(i);
                }
                kg8.c("AIBestTakeSection", 3, new v5(i));
            }
            if (wn72 == null) {
                aIBestTakeSection.z0();
                return;
            }
            if (aIBestTakeSection.S) {
                j = 300;
            } else {
                BestTakeChoosePopView bestTakeChoosePopView = aIBestTakeSection.U;
                j = !(bestTakeChoosePopView != null && bestTakeChoosePopView.v) ? 0 : 50;
            }
            kg8.c("AIBestTakeSection", 3, new q5(aIBestTakeSection, z4, j));
            BestTakeChoosePopView bestTakeChoosePopView2 = aIBestTakeSection.U;
            if (bestTakeChoosePopView2 == null || !bestTakeChoosePopView2.v) {
                z3 = false;
            }
            ala<EditingFragment, EditingVM> ala = aIBestTakeSection.c;
            if (z3) {
                aIBestTakeSection.z0();
                if (z4) {
                    aIBestTakeSection.y0();
                    aIBestTakeSection.h0 = BuildersKt__Builders_commonKt.launch$default(ala.X(), tfj.i(Dispatchers.INSTANCE), null, new r5(j, aIBestTakeSection, wn72, null), 2, null);
                    return;
                }
                return;
            }
            aIBestTakeSection.y0();
            aIBestTakeSection.h0 = BuildersKt__Builders_commonKt.launch$default(ala.X(), tfj.i(Dispatchers.INSTANCE), null, new s5(j, aIBestTakeSection, wn72, null), 2, null);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class l0 extends Lambda implements Function0<String> {
        public static final l0 INSTANCE = new l0();

        public l0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateStateViewPosition] can't not calculate topMargin because drawingOutBound is null";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $modified;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$modified = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[hasModifyObserver] is change :" + this.$modified;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("AIBestTakeSection", 3, new a(z));
            AIBestTakeSection aIBestTakeSection = this.this$0;
            if (aIBestTakeSection.O != z) {
                aIBestTakeSection.O = z;
                aIBestTakeSection.N0(false);
            }
            ((fla) this.this$0.T.getValue()).setVisible(z);
            ((fla) this.this$0.T.getValue()).b();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class m0 extends Lambda implements Function0<String> {
        public static final m0 INSTANCE = new m0();

        public m0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTitleBarEnableState] can't update because can't find OperatingViewState";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "internalShow: create new instance.";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class n0 extends Lambda implements Function0<Boolean> {
        public static final n0 INSTANCE = new n0();

        public n0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light_low", false, 6));
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "internalShow: isChoosePopViewShow is true already.";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class o0 extends Lambda implements Function0<fla> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ AIBestTakeSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AIBestTakeSection aIBestTakeSection) {
                super(1);
                this.this$0 = aIBestTakeSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.f0(view, null);
            }
        }

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ AIBestTakeSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AIBestTakeSection aIBestTakeSection) {
                super(1);
                this.this$0 = aIBestTakeSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                AIBestTakeSection aIBestTakeSection = this.this$0;
                doj doj = AIBestTakeSection.l0;
                aIBestTakeSection.u0(view);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(AIBestTakeSection aIBestTakeSection, ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.this$0 = aIBestTakeSection;
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fla invoke() {
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            e9a m0 = aIBestTakeSection.m0();
            return ioj.a(m0 != null ? Integer.valueOf(m0.e()) : null, this.$sectionBus, this.this$0.n0(), new a(this.this$0), new b(this.this$0));
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function1<gn7, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(gn7 gn7) {
            invoke(gn7);
            return Unit.INSTANCE;
        }

        public final void invoke(gn7 gn7) {
            Intrinsics.checkNotNullParameter(gn7, "faceContent");
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection.getClass();
            han.e(this.this$0.j, "AIBestTakeVM/ManualFaceContent", gn7);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function1<gn7, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(gn7 gn7) {
            invoke(gn7);
            return Unit.INSTANCE;
        }

        public final void invoke(gn7 gn7) {
            Intrinsics.checkNotNullParameter(gn7, "faceContent");
            v0 v0Var = this.this$0.F;
            if (v0Var != null) {
                v0Var.i();
            }
            AIBestTakeSection aIBestTakeSection = this.this$0;
            aIBestTakeSection.Q = null;
            han.e(aIBestTakeSection.j, "AIBestTakeVM/AIBestTakeReplaceFace", gn7);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ BestTakeChoosePopView $this_apply;
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ BestTakeChoosePopView $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BestTakeChoosePopView bestTakeChoosePopView) {
                super(0);
                this.$this_apply = bestTakeChoosePopView;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "internalShow: isChoosePopViewShow = " + this.$this_apply.v;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(AIBestTakeSection aIBestTakeSection, BestTakeChoosePopView bestTakeChoosePopView) {
            super(0);
            this.this$0 = aIBestTakeSection;
            this.$this_apply = bestTakeChoosePopView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f0 = false;
            kg8.c("AIBestTakeSection", 3, new a(this.$this_apply));
            BestTakeChoosePopView bestTakeChoosePopView = this.$this_apply;
            if (bestTakeChoosePopView.v) {
                bestTakeChoosePopView.g();
                Handler handler = bestTakeChoosePopView.getHandler();
                if (handler != null) {
                    handler.postDelayed(new ef8(bestTakeChoosePopView, 4), 75);
                }
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("internalShow isShow: ");
            BestTakeChoosePopView bestTakeChoosePopView = this.this$0.U;
            sb.append(bestTakeChoosePopView != null ? Boolean.valueOf(bestTakeChoosePopView.v) : null);
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<Boolean> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.AI_BESTTAKE.getTag();
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            return Boolean.valueOf(Intrinsics.areEqual(tag, han.b(aIBestTakeSection.j, "InputArgumentsVM/EditType")));
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "mapAndSetFaceRectangles: bitmap is recycled or null";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<String> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "mapAndSetFaceRectangles: faceFrameList is null or empty";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v10 */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            Context context = aIBestTakeSection.h;
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                Throwable th = null;
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                yla yla = (yla) (galleryApplication != 0 ? galleryApplication.a(yla.class) : th);
                if (yla != null) {
                    try {
                        yla.R4();
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(yla, th2);
                        }
                    }
                }
            }
            gmd<Unit> gmd = this.this$0.q;
            if (gmd != null) {
                gmd.a(new Object[0]);
            }
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$onUiConfigChanged$1", f = "AIBestTakeSection.kt", i = {}, l = {1069}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class x extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$onUiConfigChanged$1$1", f = "AIBestTakeSection.kt", i = {0}, l = {1061}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AIBestTakeSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AIBestTakeSection aIBestTakeSection, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = aIBestTakeSection;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    if (DelayKt.delay(600, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                } else if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AIBestTakeSection aIBestTakeSection = this.this$0;
                wn7 wn7 = aIBestTakeSection.B;
                if (wn7 != null) {
                    aIBestTakeSection.F0();
                    aIBestTakeSection.H0(JobKt.getJob(coroutineScope.getCoroutineContext()), wn7, true);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(AIBestTakeSection aIBestTakeSection, Continuation<? super x> continuation) {
            super(2, continuation);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new x(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIBestTakeSection aIBestTakeSection = this.this$0;
                if (aIBestTakeSection.U != null) {
                    aIBestTakeSection.z0();
                    BestTakeChoosePopView bestTakeChoosePopView = aIBestTakeSection.U;
                    if (bestTakeChoosePopView != null) {
                        aIBestTakeSection.u0(bestTakeChoosePopView);
                        aIBestTakeSection.U = null;
                    }
                    AIBestTakeFaceFrameView aIBestTakeFaceFrameView = this.this$0.V;
                    if (aIBestTakeFaceFrameView != null) {
                        aIBestTakeFaceFrameView.b();
                    }
                    this.this$0.y0();
                    AIBestTakeSection aIBestTakeSection2 = this.this$0;
                    aIBestTakeSection2.h0 = BuildersKt__Builders_commonKt.launch$default(aIBestTakeSection2.c.X(), tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
                    return Unit.INSTANCE;
                }
                AIBestTakeFaceFrameView aIBestTakeFaceFrameView2 = aIBestTakeSection.V;
                if (aIBestTakeFaceFrameView2 != null) {
                    aIBestTakeFaceFrameView2.b();
                }
                this.label = 1;
                if (DelayKt.delay(600, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AIBestTakeSection aIBestTakeSection3 = this.this$0;
            doj doj = AIBestTakeSection.l0;
            aIBestTakeSection3.F0();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((x) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class y implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AIBestTakeSection f14702a;

        public y(AIBestTakeSection aIBestTakeSection) {
            this.f14702a = aIBestTakeSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.d dVar2 = dVar;
            Intrinsics.checkNotNullParameter(dVar2, "state");
            long currentTimeMillis = System.currentTimeMillis();
            doj doj = AIBestTakeSection.l0;
            AIBestTakeSection aIBestTakeSection = this.f14702a;
            if (!aIBestTakeSection.D0()) {
                aIBestTakeSection.F0();
            } else if (currentTimeMillis - aIBestTakeSection.a0 >= 16) {
                aIBestTakeSection.a0 = currentTimeMillis;
                aIBestTakeSection.F0();
            }
            if (Intrinsics.areEqual(dVar2, d.a.f14998a)) {
                han.e(aIBestTakeSection.j, "Preview/AnimationCommand", new c.l(new ma5()));
                aIBestTakeSection.S = false;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function1<PreviewGesture, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14703a;

            static {
                int[] iArr = new int[PreviewGesture.values().length];
                try {
                    iArr[PreviewGesture.ScaleRotateStart.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PreviewGesture.OnCancel.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14703a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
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
            long currentTimeMillis = System.currentTimeMillis();
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            if (!aIBestTakeSection.D0()) {
                this.this$0.F0();
            } else {
                AIBestTakeSection aIBestTakeSection2 = this.this$0;
                if (currentTimeMillis - aIBestTakeSection2.a0 >= 16) {
                    aIBestTakeSection2.a0 = currentTimeMillis;
                    aIBestTakeSection2.F0();
                }
            }
            int i = a.f14703a[previewGesture.ordinal()];
            if (i == 1) {
                this.this$0.z0();
            } else if (i == 2) {
                this.this$0.A = new PointF(0.0f, 0.0f);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIBestTakeSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.T = LazyKt.lazy(new o0(this, ala));
        this.i0 = new c0(this, ala);
    }

    public static int A0(AIBestTakeState aIBestTakeState) {
        switch (a.b[aIBestTakeState.ordinal()]) {
            case 6:
                return R$string.photoeditorpage_best_take_no_similar_photo_available;
            case 7:
                return R$string.photoeditorpage_best_take_face_size_too_small;
            case 8:
                return R$string.photoeditorpage_best_take_face_incomplete;
            case 9:
                return R$string.photoeditorpage_best_take_portraits_has_reached_the_uppper_limit;
            case 10:
                return R$string.photoeditorpage_refuse_error_general;
            case 11:
            default:
                return R$string.photoeditorpage_best_take_no_similar_photo_available;
            case 12:
                return R$string.picture3d_editor_text_function_is_too_many_people_using;
            case 13:
                return vb.b(R$string.picture3d_editor_text_network_error);
            case 14:
                return vb.b(R$string.picture3d_editor_text_network_error);
            case 15:
                return vb.b(R$string.picture3d_editor_text_network_error);
            case 16:
                return R$string.picture3d_editor_text_function_use_frequently_tips;
            case 17:
                return R$string.photoeditorpage_best_take_emoji_replacement_failed;
        }
    }

    public static final void x0(AIBestTakeSection aIBestTakeSection, wn7 wn7) {
        um7 um7;
        boolean z2;
        float f2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        v0 v0Var = aIBestTakeSection.F;
        if (v0Var != null) {
            v0Var.i();
        }
        vpa vpa = aIBestTakeSection.j;
        if (wn7 == null) {
            han.e(vpa, "AIBestTakeVM/UnselectTarget", new Object[0]);
        } else if (wn7.e == FaceFrameState.INVISIBLE) {
            aIBestTakeSection.z0();
            kg8.c("AIBestTakeSection", 3, b5.INSTANCE);
        } else if (aIBestTakeSection.D0()) {
            han.e(vpa, "AIBestTakeVM/SelectTarget", wn7);
        } else {
            c5 c5Var = new c5(aIBestTakeSection, wn7);
            Bitmap bitmap = (Bitmap) han.b(vpa, "AIBestTakeVM/AIBestTakeThumbnail");
            if (bitmap == null) {
                kg8.H("AIBestTakeSection", 3, d6.INSTANCE);
                c5Var.invoke();
                return;
            }
            Size C0 = aIBestTakeSection.C0();
            Rect rect = wn7.c;
            RectF e2 = r6.e(rect, C0, a42.r(bitmap), aIBestTakeSection.i0().e.b());
            kg8.c("AIBestTakeSection", 3, new c6(wn7, e2));
            Rect rect2 = new Rect(0, 0, C0.getWidth(), C0.getHeight());
            int B0 = (int) (((float) aIBestTakeSection.B0()) * (((float) rect2.width()) / aIBestTakeSection.i0().j.width()));
            int width = rect2.width() / 2;
            int height = rect2.height() / 2;
            Rect rect3 = new Rect(rect2.left + B0, rect2.top + B0, rect2.right - B0, rect2.bottom - B0);
            Rect rect4 = new Rect(rect2.left, rect2.top, rect2.right - width, rect2.bottom - height);
            Rect rect5 = new Rect(rect2.left + width, rect2.top, rect2.right, rect2.bottom - height);
            Rect rect6 = new Rect(rect2.left + width, rect2.top + height, rect2.right, rect2.bottom);
            Rect rect7 = new Rect(rect2.left, rect2.top + height, rect2.right - width, rect2.bottom);
            if (rect3.contains(rect.centerX(), rect.centerY())) {
                um7 = um7.Central;
            } else if (rect4.contains(rect.centerX(), rect.centerY())) {
                um7 = um7.LeftTop;
            } else if (rect5.contains(rect.centerX(), rect.centerY())) {
                um7 = um7.RightTop;
            } else if (rect6.contains(rect.centerX(), rect.centerY())) {
                um7 = um7.RightBottom;
            } else if (rect7.contains(rect.centerX(), rect.centerY())) {
                um7 = um7.LeftBottom;
            } else {
                um7 = um7.Central;
            }
            if (e2.width() < ((float) (aIBestTakeSection.B0() - 1)) || e2.height() < ((float) (aIBestTakeSection.B0() - 1))) {
                z2 = true;
            } else {
                z2 = false;
            }
            mth i02 = aIBestTakeSection.i0();
            mth i03 = aIBestTakeSection.i0();
            RectF b2 = aIBestTakeSection.i0().e.b();
            RectF rectF = i02.j;
            RectF rectF2 = i03.i;
            kg8.c("AIBestTakeSection", 3, new a6(um7, rectF, rectF2));
            float coerceAtMost = RangesKt.coerceAtMost(e2.width(), e2.height());
            if (z2) {
                f2 = ((float) aIBestTakeSection.B0()) / coerceAtMost;
            } else {
                f2 = 1.0f;
            }
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            float centerX2 = e2.centerX();
            float centerY2 = e2.centerY();
            int i2 = a.f14701a[um7.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    float f12 = e2.left;
                    float f13 = e2.top;
                    f3 = (float) 2;
                    float centerX3 = rectF2.centerX() - ((e2.width() * f2) / f3);
                    float centerY3 = rectF2.centerY();
                    f5 = e2.width();
                    centerX2 = f12;
                    f6 = f13;
                    centerX = centerX3;
                    f4 = centerY3;
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        f11 = e2.right;
                        float f14 = e2.bottom;
                        f7 = (float) 2;
                        float width2 = ((e2.width() * f2) / f7) + rectF2.centerX();
                        float centerY4 = rectF2.centerY();
                        f10 = e2.width();
                        f9 = f14;
                        centerX = width2;
                        f8 = centerY4;
                    } else if (i2 == 5) {
                        f11 = e2.left;
                        float f15 = e2.bottom;
                        f7 = (float) 2;
                        float centerX4 = rectF2.centerX() - ((e2.width() * f2) / f7);
                        f8 = rectF2.centerY();
                        f10 = e2.width();
                        f9 = f15;
                        centerX = centerX4;
                    }
                    float f16 = ((f10 * f2) / f7) + f8;
                    centerX2 = f11;
                    centerY2 = f9;
                    centerY = f16;
                } else {
                    float f17 = e2.right;
                    float f18 = e2.top;
                    f3 = (float) 2;
                    float width3 = ((e2.width() * f2) / f3) + rectF2.centerX();
                    f4 = rectF2.centerY();
                    f5 = e2.width();
                    centerX2 = f17;
                    f6 = f18;
                    centerX = width3;
                }
                centerY = f4 - ((f5 * f2) / f3);
                centerY2 = f6;
            } else {
                centerX2 = e2.centerX();
                centerY2 = e2.centerY();
                centerX = rectF2.centerX();
                centerY = rectF2.centerY();
            }
            han.e(vpa, "Preview/AnimationCommand", new c.l(new uw()));
            if (z2) {
                han.e(vpa, "Preview/AnimationCommand", new c.b(f2, centerX2, centerY2));
            }
            float f19 = centerX2 - centerX;
            float f20 = centerY2 - centerY;
            if (f19 <= 0.0f ? Math.round(rectF2.left) != Math.round(b2.left) : Math.round(rectF2.right) != Math.round(b2.right)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (Math.round(rectF2.right) == Math.round(b2.right) && Math.round(rectF2.left) == Math.round(b2.left)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (Math.abs(f19) > 1.0f || Math.abs(f20) > 1.0f) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                han.e(vpa, "Preview/AnimationCommand", new c.C0956c(f19, f20));
            }
            kg8.c("AIBestTakeSection", 3, new b6(f19, f20, z5, z2, z3, z4));
            if (z5 || z2) {
                aIBestTakeSection.z0();
                if (!z3 || (z4 && z2)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                aIBestTakeSection.S = z6;
            }
            c5Var.invoke();
        }
    }

    public final int B0() {
        return ((Number) this.u.getValue()).intValue();
    }

    public final Size C0() {
        Size size = (Size) han.b(this.j, "AIBestTakeVM/AIBestTakeTargetSize");
        if (size == null) {
            return new Size(0, 0);
        }
        return size;
    }

    public final boolean D0() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    public final void E0(boolean z2, wn7 wn7, RectF rectF, RectF rectF2, RectF rectF3, Bitmap bitmap) {
        boolean z3;
        AppUiResponder.b k2 = this.c.Y().k();
        if (k2.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean t2 = kw6.t(k2);
        if (z2 || this.U == null) {
            kg8.c("AIBestTakeSection", 3, n.INSTANCE);
            View view = this.U;
            if (view != null) {
                u0(view);
            }
            BestTakeChoosePopView bestTakeChoosePopView = new BestTakeChoosePopView(this.f, t2, z3);
            f0(bestTakeChoosePopView, null);
            bestTakeChoosePopView.setVisibility(4);
            this.U = bestTakeChoosePopView;
        }
        BestTakeChoosePopView bestTakeChoosePopView2 = this.U;
        if (bestTakeChoosePopView2 != null) {
            if (bestTakeChoosePopView2.v) {
                kg8.c("AIBestTakeSection", 3, o.INSTANCE);
                return;
            }
            bestTakeChoosePopView2.setChoosePopViewShow(true);
            bestTakeChoosePopView2.setItemClickListener(new p(this));
            bestTakeChoosePopView2.setReplaceFaceListener(new q(this));
            if (bitmap != null) {
                bestTakeChoosePopView2.setSurfaceBitmap(bitmap);
            }
            eb3 eb3 = new eb3(wn7, rectF, C0(), t2, z3, rectF2, rectF3);
            BestTakeChoosePopView bestTakeChoosePopView3 = this.U;
            if (bestTakeChoosePopView3 != null) {
                bestTakeChoosePopView3.setVisibility(4);
            }
            bestTakeChoosePopView2.h(eb3, new r(this, bestTakeChoosePopView2));
            J0(bestTakeChoosePopView2.getSelectedFaceContent());
        }
        kg8.c("AIBestTakeSection", 3, new s(this));
    }

    public final void F0() {
        boolean z2;
        if (this.P) {
            vpa vpa = this.j;
            Bitmap bitmap = (Bitmap) han.b(vpa, "AIBestTakeVM/AIBestTakeThumbnail");
            if (bitmap == null || bitmap.isRecycled()) {
                kg8.H("AIBestTakeSection", 3, u.INSTANCE);
                return;
            }
            List<wn7> list = (List) han.b(vpa, "AIBestTakeVM/AIBestTakeFaceFrames");
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.H("AIBestTakeSection", 3, v.INSTANCE);
                return;
            }
            Size C0 = C0();
            Size r2 = a42.r(bitmap);
            RectF b2 = i0().e.b();
            Intrinsics.checkNotNullParameter(list, "faceFrameList");
            Intrinsics.checkNotNullParameter(C0, "targetSize");
            Intrinsics.checkNotNullParameter(r2, "thumbnailSize");
            Intrinsics.checkNotNullParameter(b2, "displayRect");
            float width = ((float) r2.getWidth()) / ((float) C0.getWidth());
            float height = ((float) r2.getHeight()) / ((float) C0.getHeight());
            float width2 = b2.width() / ((float) r2.getWidth());
            float height2 = b2.height() / ((float) r2.getHeight());
            ArrayList arrayList = new ArrayList(list.size());
            for (wn7 wn7 : list) {
                float f2 = b2.left;
                Rect rect = wn7.c;
                float a2 = hx2.a((float) rect.left, width, width2, f2);
                float f3 = b2.top;
                arrayList.add(t6.a(new RectF(a2, hx2.a((float) rect.top, height, height2, f3), hx2.a((float) rect.right, width, width2, f2), hx2.a((float) rect.bottom, height, height2, f3))));
            }
            AIBestTakeFaceFrameView aIBestTakeFaceFrameView = this.V;
            if (aIBestTakeFaceFrameView != null) {
                aIBestTakeFaceFrameView.setFaceRectangles(arrayList);
            }
        }
    }

    public final void G0() {
        gn7 gn7 = this.z;
        if (gn7 != null) {
            kg8.c("AIBestTakeSection", 3, new e0(gn7));
            BestTakeChoosePopView bestTakeChoosePopView = this.U;
            if (bestTakeChoosePopView != null) {
                Iterator<el7> it = bestTakeChoosePopView.d.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    el7 next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    el7 el7 = next;
                    if (el7.f3741a.c && el7.b) {
                        kg8.c("BestTakeChoosePopView", 3, new h22(el7));
                        el7.d = true;
                        el7.b = false;
                        el7.f3741a.c = false;
                        BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter = bestTakeChoosePopView.c;
                        if (expressionItemAdapter != null) {
                            expressionItemAdapter.notifyItemChanged(i2);
                        }
                    }
                    i2 = i3;
                }
                bestTakeChoosePopView.setSelectedFaceContent(gn7);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H0(kotlinx.coroutines.Job r18, com.oplus.aiunit.vision.wn7 r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 257
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection.H0(kotlinx.coroutines.Job, com.oplus.aiunit.vision.wn7, boolean):void");
    }

    public final void I0(int i2) {
        han.e(this.j, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(i2), null, null, 6));
    }

    public final void J0(gn7 gn7) {
        if (!Intrinsics.areEqual(this.z, gn7)) {
            this.z = gn7;
            kg8.c("AIBestTakeSection", 3, new j0(this));
        }
    }

    public final void K0() {
        View view = this.D;
        if (view == null) {
            kg8.H("AIBestTakeSection", 3, k0.INSTANCE);
            return;
        }
        AppUiResponder.b k2 = this.c.Y().k();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        AppUiResponder.ScreenMode screenMode = k2.g.f14056a;
        AppUiResponder.ScreenMode screenMode2 = AppUiResponder.ScreenMode.SMALL;
        BaseActivity baseActivity = this.f;
        if (screenMode == screenMode2 && k2.e.f14056a.intValue() == 2) {
            WindowSizeForm.Companion.getClass();
            if (WindowSizeForm.a.a(k2) != WindowSizeForm.TABLET_LANDSCAPE) {
                layoutParams.addRule(19, R$id.default_preview_area);
                layoutParams.setMarginEnd(baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_end_small_landscape));
                layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_top_small_landscape);
                view.setLayoutParams(layoutParams);
            }
        }
        layoutParams.setMarginEnd(baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_end));
        layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_tips_margin_top);
        if (kw6.t(k2)) {
            layoutParams.addRule(19, R$id.toolbar_container);
        } else {
            layoutParams.addRule(21);
        }
        view.setLayoutParams(layoutParams);
    }

    public final void L0(boolean z2) {
        vpa vpa = this.j;
        han.e(vpa, "PreviewVM/IsTouchable", Boolean.valueOf(z2));
        han.e(vpa, "PreviewVM/IsScrollable", Boolean.valueOf(z2));
    }

    public final void M0() {
        j3a<RectF> j3a;
        RectF a2;
        mth mth = (mth) han.b(this.j, "PreviewVM/PreviewAnimationProperties");
        Unit unit = null;
        RelativeLayout.LayoutParams layoutParams = null;
        unit = null;
        unit = null;
        unit = null;
        if (!(mth == null || (j3a = mth.e) == null || (a2 = j3a.a()) == null)) {
            ala<EditingFragment, EditingVM> ala = this.c;
            AppUiResponder.b k2 = ala.Y().k();
            View e2 = ala.e();
            int i2 = R$id.default_preview_area;
            RelativeLayout relativeLayout = (RelativeLayout) e2.findViewById(i2);
            AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = this.H;
            if (aIBestTakeCapsuleStateView != null) {
                Intrinsics.checkNotNull(relativeLayout);
                View findViewById = ala.e().findViewById(R$id.title_bar_container);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                Intrinsics.checkNotNullParameter(k2, "config");
                Intrinsics.checkNotNullParameter(relativeLayout, "preview");
                Intrinsics.checkNotNullParameter(findViewById, "titleBar");
                Resources resources = aIBestTakeCapsuleStateView.getContext().getResources();
                int i3 = R$dimen.picture3d_editor_ai_best_take_state_view_margin;
                int dimensionPixelSize = resources.getDimensionPixelSize(i3) + ((int) a2.bottom);
                Resources resources2 = aIBestTakeCapsuleStateView.getContext().getResources();
                Rect rect = new Rect();
                findViewById.getGlobalVisibleRect(rect);
                int dimensionPixelSize2 = resources2.getDimensionPixelSize(R$dimen.picture3d_editor_ai_best_take_watermark_height);
                int min = Math.min(dimensionPixelSize, ((rect.top - dimensionPixelSize2) - resources2.getDimensionPixelSize(i3)) - resources2.getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_progress_capsule_state_layout_height));
                boolean t2 = kw6.t(k2);
                ViewGroup.LayoutParams layoutParams2 = aIBestTakeCapsuleStateView.getLayoutParams();
                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                    layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                }
                if (layoutParams != null) {
                    layoutParams.width = AIBestTakeCapsuleStateView.o(k2);
                    layoutParams.topMargin = min;
                    if (t2) {
                        layoutParams.removeRule(14);
                        layoutParams.addRule(5, i2);
                        layoutParams.leftMargin = (relativeLayout.getWidth() - layoutParams.width) / 2;
                    } else {
                        layoutParams.removeRule(5);
                        layoutParams.addRule(14);
                        layoutParams.leftMargin = 0;
                    }
                    aIBestTakeCapsuleStateView.setLayoutParams(layoutParams);
                }
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            kg8.H("AIBestTakeSection", 3, l0.INSTANCE);
        }
    }

    public final void N0(boolean z2) {
        vpa vpa = this.j;
        bge bge = (bge) han.b(vpa, "OperatingVM/OperatingViewState");
        if (bge != null) {
            han.e(vpa, "OperatingVM/OperatingViewState", bge.a(bge, 0, 0, 0, 0, l22.g(bge.e, !z2, true), 0, l22.g(bge.g, this.O, true), 0, 0, 0, 0, 0, 0, 0, 0, 0, 65455));
            return;
        }
        kg8.s("AIBestTakeSection", 3, null, m0.INSTANCE, 4);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        boolean z2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        AppUiResponder.b bVar = pd6.f8441a;
        if (bVar.f14055a.b() || bVar.b.b() || bVar.g.b()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ala<EditingFragment, EditingVM> ala = this.c;
            RelativeLayout.LayoutParams layoutParams = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(ala.X(), tfj.i(Dispatchers.INSTANCE), null, new x(this, null), 2, null);
            View findViewById = ala.e().findViewById(R$id.photo_editor_ui_framework);
            findViewById.post(new yok(2, this, findViewById));
            K0();
            AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = this.H;
            if (aIBestTakeCapsuleStateView != null) {
                aIBestTakeCapsuleStateView.post(new kkl(this, 5));
            }
            View findViewById2 = ala.e().findViewById(R$id.compare_button);
            ViewGroup.LayoutParams layoutParams2 = findViewById2.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            if (layoutParams != null) {
                layoutParams.removeRule(8);
                layoutParams.removeRule(3);
                layoutParams.addRule(2, R$id.editor_image_quality_enhance_watermark_root_view);
                layoutParams.topMargin = 0;
                layoutParams.setMarginEnd(ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_compare_button_margin_end_portrait));
                layoutParams.bottomMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_editor_toolbar_container_margin_end);
                findViewById2.setLayoutParams(layoutParams);
            }
            ((fla) this.T.getValue()).a();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_editor_ai_best_take_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_ai_best_take_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        ViewParent viewParent;
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        View inflate = n0().inflate(R$layout.picture3d_editor_tips_interactive_view, (RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework), false);
        Intrinsics.checkNotNull(inflate);
        f0(inflate, null);
        this.D = inflate;
        ImageButton imageButton = (ImageButton) inflate.findViewById(R$id.tips_button);
        if (imageButton != null) {
            imageButton.setEnabled(false);
            imageButton.setOnClickListener(new t4(this));
        } else {
            imageButton = null;
        }
        this.E = imageButton;
        K0();
        nd6.d(this.D, true, AIProtocol.PROTOCOL_VERSION_AIGC_EXP, EventType.SCENE_MODE_LEARNING, vx0.c, null);
        AIBestTakeFaceFrameView aIBestTakeFaceFrameView = this.V;
        if (aIBestTakeFaceFrameView != null) {
            viewParent = aIBestTakeFaceFrameView.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent != null) {
            kg8.H("AIBestTakeSection", 3, p4.INSTANCE);
        } else {
            Context context = ala.e().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AIBestTakeFaceFrameView aIBestTakeFaceFrameView2 = new AIBestTakeFaceFrameView(context, null, 6, 0);
            aIBestTakeFaceFrameView2.setForceDarkAllowed(false);
            aIBestTakeFaceFrameView2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            aIBestTakeFaceFrameView2.setOnFaceSelectedListener(new q4(this));
            f0(aIBestTakeFaceFrameView2, null);
            kg8.c("AIBestTakeSection", 3, r4.INSTANCE);
            this.V = aIBestTakeFaceFrameView2;
        }
        Context context2 = ala.e().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        AIBestTakeMaskView aIBestTakeMaskView = new AIBestTakeMaskView(context2, null, 6, 0);
        f0(aIBestTakeMaskView, ala.e().findViewById(R$id.compare_button));
        aIBestTakeMaskView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.G = aIBestTakeMaskView;
        N0(true);
        vpa vpa = this.j;
        han.l(vpa, "AIBestTakeVM/AIBestTakeFaceFrames", this.w);
        han.l(vpa, "AIBestTakeVM/AIBestTakeFaceContentLoaded", this.x);
        han.l(vpa, "AIBestTakeVM/AIBestTakeFaceContentReplaced", this.y);
        han.l(vpa, "PreviewVM/PreviewClipRect", this.Z);
        han.l(vpa, "PreviewVM/SingleTapState", this.j0);
        han.l(vpa, "PreviewVM/onDoubleTap", this.k0);
        han.l(vpa, "PreviewVM/PreviewGesture", this.b0);
        han.l(vpa, "PreviewVM/OnMoveState", this.d0);
        han.l(vpa, "OperatingVM/CompareTarget", this.e0);
        han.l(vpa, "PreviewVM/OnDownState", this.g0);
        han.l(vpa, "PreviewVM/OnUpState", this.i0);
        han.l(vpa, "OperatingVM/ModifyState", this.X);
        han.l(vpa, "PreviewVM/PreviewAnimationState", this.c0);
        this.q = han.k(vpa, "AIBestTakeVM/Launch");
        this.s = han.k(vpa, "AIBestTakeVM/AIBestTakeFocusChanged");
        this.r = han.h(vpa, "AIBestTakeVM/AIBestTakeState", this.Y);
        this.t = han.k(vpa, "AIBestTakeVM/AIBestTakeContinueReplacing");
        if (!bq4.e("is_ai_best_take_used", false, 4)) {
            w wVar = new w(this);
            Context context3 = this.h;
            if (context3 != null) {
                new AIBestTakeIntroductionDialogBuilder(context3, wVar).show();
                return;
            }
            return;
        }
        gmd<Unit> gmd = this.q;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        vpa vpa = this.j;
        vpa.h("AIBestTakeVM/AIBestTakeFaceFrames", this.w);
        vpa.h("AIBestTakeVM/AIBestTakeFaceContentLoaded", this.x);
        vpa.h("AIBestTakeVM/AIBestTakeFaceContentReplaced", this.y);
        vpa.h("PreviewVM/PreviewClipRect", this.Z);
        vpa.h("PreviewVM/SingleTapState", this.j0);
        vpa.h("PreviewVM/onDoubleTap", this.k0);
        vpa.h("PreviewVM/PreviewGesture", this.b0);
        vpa.h("PreviewVM/OnMoveState", this.d0);
        vpa.h("OperatingVM/CompareTarget", this.e0);
        vpa.h("PreviewVM/OnDownState", this.g0);
        vpa.h("PreviewVM/OnUpState", this.i0);
        vpa.h("OperatingVM/ModifyState", this.X);
        vpa.h("PreviewVM/PreviewAnimationState", this.c0);
        han.s(vpa, "AIBestTakeVM/Launch", this.q);
        han.s(vpa, "AIBestTakeVM/AIBestTakeFocusChanged", this.s);
        han.q(vpa, "AIBestTakeVM/AIBestTakeState", this.r, this.Y);
        han.s(vpa, "AIBestTakeVM/AIBestTakeContinueReplacing", this.t);
        y0();
        v0 v0Var = this.F;
        if (v0Var != null) {
            AIBestTakeCOEView aIBestTakeCOEView = v0Var.b;
            if (aIBestTakeCOEView != null) {
                aIBestTakeCOEView.setVisibility(8);
                aIBestTakeCOEView.releaseEngine();
                aIBestTakeCOEView.onDestroy();
            }
            v0Var.i();
        }
        AIBestTakeFaceFrameView aIBestTakeFaceFrameView = this.V;
        if (aIBestTakeFaceFrameView != null) {
            aIBestTakeFaceFrameView.a();
            u0(aIBestTakeFaceFrameView);
            this.V = null;
        }
        this.O = true;
        N0(false);
        AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = this.H;
        if (aIBestTakeCapsuleStateView != null) {
            aIBestTakeCapsuleStateView.setActionNextClickListener(null);
            u0(aIBestTakeCapsuleStateView);
        }
        View view = this.G;
        if (view != null) {
            u0(view);
        }
        ImageButton imageButton = this.E;
        if (imageButton != null) {
            imageButton.setOnClickListener(null);
        }
        View view2 = this.D;
        if (view2 != null) {
            u0(view2);
        }
        z0();
        View view3 = this.U;
        if (view3 != null) {
            u0(view3);
            this.U = null;
        }
        ((fla) this.T.getValue()).destroy();
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void onWindowFocusChanged(boolean z2) {
        gmd<Unit> gmd = this.s;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }

    public final void y0() {
        Job job = this.h0;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.h0 = null;
    }

    public final void z0() {
        y0();
        BestTakeChoosePopView bestTakeChoosePopView = this.U;
        if (bestTakeChoosePopView == null) {
            return;
        }
        if (!bestTakeChoosePopView.v) {
            kg8.c("AIBestTakeSection", 3, d.INSTANCE);
            return;
        }
        bestTakeChoosePopView.setChoosePopViewShow(false);
        gn7 selectedFaceContent = bestTakeChoosePopView.getSelectedFaceContent();
        if (!Intrinsics.areEqual(this.z, selectedFaceContent)) {
            kg8.c("AIBestTakeSection", 3, new e(this, selectedFaceContent));
            G0();
        }
        J0(null);
        kg8.c("AIBestTakeSection", 3, new f(this));
        BestTakeChoosePopView bestTakeChoosePopView2 = this.U;
        if (bestTakeChoosePopView2 != null) {
            g gVar = new g(bestTakeChoosePopView);
            Intrinsics.checkNotNullParameter(gVar, "endCallback");
            bestTakeChoosePopView2.g();
            bestTakeChoosePopView2.A = new COUISpringAnimation(bestTakeChoosePopView2.f, COUIDynamicAnimation.ALPHA);
            COUISpringForce finalPosition = new COUISpringForce().setBounce(0.0f).setResponse(0.2f).setFinalPosition(0.0f);
            m12 m12 = new m12(gVar);
            bestTakeChoosePopView2.E = m12;
            COUISpringAnimation cOUISpringAnimation = bestTakeChoosePopView2.A;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.addEndListener(m12);
            }
            COUISpringAnimation cOUISpringAnimation2 = bestTakeChoosePopView2.A;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.setSpring(finalPosition);
            }
            COUISpringAnimation cOUISpringAnimation3 = bestTakeChoosePopView2.A;
            if (cOUISpringAnimation3 != null) {
                cOUISpringAnimation3.start();
            }
        }
        BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter = bestTakeChoosePopView.c;
        if (expressionItemAdapter != null) {
            e4 e4Var = (e4) expressionItemAdapter.b.getValue();
            e4Var.getClass();
            kg8.c("AIBestTakeProgressBarManager", 3, f4.INSTANCE);
            e4Var.d = 0.0f;
            e4Var.a();
            ((Handler) e4Var.c.getValue()).removeCallbacksAndMessages(null);
            e4Var.g = null;
        }
    }
}
