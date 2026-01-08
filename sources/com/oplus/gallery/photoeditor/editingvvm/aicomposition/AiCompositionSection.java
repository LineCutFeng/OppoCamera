package com.oplus.gallery.photoeditor.editingvvm.aicomposition;

import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.cz;
import com.oplus.aiunit.vision.d41;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dz4;
import com.oplus.aiunit.vision.e89;
import com.oplus.aiunit.vision.enj;
import com.oplus.aiunit.vision.epc;
import com.oplus.aiunit.vision.ez;
import com.oplus.aiunit.vision.ez4;
import com.oplus.aiunit.vision.f05;
import com.oplus.aiunit.vision.f74;
import com.oplus.aiunit.vision.fz;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gz;
import com.oplus.aiunit.vision.h9m;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.ix;
import com.oplus.aiunit.vision.iz;
import com.oplus.aiunit.vision.jyl;
import com.oplus.aiunit.vision.jz;
import com.oplus.aiunit.vision.k08;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kkk;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.kz;
import com.oplus.aiunit.vision.kz4;
import com.oplus.aiunit.vision.lz;
import com.oplus.aiunit.vision.lz2;
import com.oplus.aiunit.vision.ma5;
import com.oplus.aiunit.vision.mx;
import com.oplus.aiunit.vision.mz;
import com.oplus.aiunit.vision.na7;
import com.oplus.aiunit.vision.nz;
import com.oplus.aiunit.vision.o5i;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oj2;
import com.oplus.aiunit.vision.p5i;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.q31;
import com.oplus.aiunit.vision.q5i;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.r5i;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.s5i;
import com.oplus.aiunit.vision.t5i;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.v4j;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.ww;
import com.oplus.aiunit.vision.xw;
import com.oplus.aiunit.vision.xzb;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.yw;
import com.oplus.aiunit.vision.yz4;
import com.oplus.aiunit.vision.zmi;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zw;
import com.oplus.aiunit.vision.zy2;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionErrorType;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.CropListAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.RuleDescriptionView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.RuleNameView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionLineView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.CommonRuleLottieView;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.layout.AIWatermarkView;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.vfxsdk.common.e;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: AiCompositionSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"NewApi"})
@SourceDebugExtension({"SMAP\nAiCompositionSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,756:1\n1#2:757\n1#2:771\n766#3:758\n857#3,2:759\n1603#3,9:761\n1855#3:770\n1856#3:772\n1612#3:773\n*S KotlinDebug\n*F\n+ 1 AiCompositionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionSection\n*L\n692#1:771\n690#1:758\n690#1:759,2\n692#1:761,9\n692#1:770\n692#1:772\n692#1:773\n*E\n"})
/* loaded from: classes10.dex */
public final class AiCompositionSection extends BaseEditingSection {
    public static final doj Q = new doj(AiCompositionSection.class);
    public boolean A;
    public final Lazy B;
    public final com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b C;
    public final FilterSelector D;
    public final dz4 E;
    public na7 F;
    public final d G;
    public final c H;
    public final b O;
    public final f P;
    public gmd<Unit> q;
    public gmd<Unit> r;
    public gmd<Unit> s;
    public boolean t;
    public final RectF u;
    public AiCompositionMaskView v;
    public AIWatermarkView w;
    public final EditorCompareButton x;
    public final Lazy y;
    public boolean z;

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public final class a extends BaseEditingSection.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super();
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean b(float f, float f2, float f3, float f4) {
            return false;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean d(float f, float f2, float f3, float f4, kdj kdj) {
            Intrinsics.checkNotNullParameter(kdj, "detector");
            super.d(f, f2, f3, f4, kdj);
            return true;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean e(float f, float f2) {
            kz4 kz4;
            Pose pose;
            RectF rectF;
            super.e(f, f2);
            AiCompositionSection aiCompositionSection = AiCompositionSection.this;
            CropListAdapter cropListAdapter = aiCompositionSection.E.c;
            kz4 kz42 = null;
            if (cropListAdapter != null) {
                kz4 = cropListAdapter.z();
            } else {
                kz4 = null;
            }
            if (!(kz4 == null || (rectF = kz4.i) == null)) {
                rectF.set(aiCompositionSection.i0().g.a());
            }
            Pose pose2 = new Pose();
            pose2.set(aiCompositionSection.i0().b.a());
            dz4 dz4 = aiCompositionSection.E;
            CropListAdapter cropListAdapter2 = dz4.c;
            if (cropListAdapter2 != null) {
                kz42 = cropListAdapter2.z();
            }
            if (!(kz42 == null || (pose = kz42.j) == null)) {
                pose.set(pose2);
            }
            aiCompositionSection.A0().setVisibility(0);
            AIWatermarkView aIWatermarkView = aiCompositionSection.w;
            if (aIWatermarkView != null) {
                aIWatermarkView.setVisibility(0);
            }
            aiCompositionSection.x.setVisibility(0);
            aiCompositionSection.D.k();
            dz4.g(false);
            dz4.c(true);
            CropListAdapter cropListAdapter3 = dz4.c;
            if (cropListAdapter3 != null) {
                cropListAdapter3.notifyItemChanged(cropListAdapter3.c);
            }
            aiCompositionSection.C0(new c.l(new mx()));
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean f(float f, float f2, float f3, float f4) {
            AiCompositionSection aiCompositionSection = AiCompositionSection.this;
            aiCompositionSection.D.h();
            dz4 dz4 = aiCompositionSection.E;
            EditorLinearListView editorLinearListView = dz4.b;
            if (editorLinearListView != null) {
                editorLinearListView.animate().cancel();
                editorLinearListView.setVisibility(4);
            }
            dz4.f3481a.K().h("PreviewVM/PreviewClipRect", dz4.n);
            AIWatermarkView aIWatermarkView = aiCompositionSection.w;
            if (aIWatermarkView != null) {
                aIWatermarkView.setVisibility(4);
            }
            aiCompositionSection.x.setVisibility(4);
            aiCompositionSection.A0().setVisibility(4);
            dz4.e(false);
            aiCompositionSection.C0(new c.l(new ma5()));
            this.f14685a = f4;
            return false;
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<cz, Unit> {
        final /* synthetic */ AiCompositionSection this$0;

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ cz $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cz czVar) {
                super(0);
                this.$result = czVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "algoDoneObserver. isSuccess=" + s58.G(this.$result) + ". CropList:" + CollectionsKt___CollectionsKt.joinToString$default(this.$result.h, ", ", null, null, 0, null, null, 62, null);
            }
        }

        /* compiled from: AiCompositionSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$algoDoneObserver$1$2", f = "AiCompositionSection.kt", i = {}, l = {Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0909b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ cz $result;
            int label;
            final /* synthetic */ AiCompositionSection this$0;

            /* compiled from: AiCompositionSection.kt */
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$b$b$a */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ long $parseCropViewDataListStart;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(long j) {
                    super(0);
                    this.$parseCropViewDataListStart = j;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("algoDone,parseCropViewDataList finished. CostTime=");
                    long j = this.$parseCropViewDataListStart;
                    kg8 kg8 = kg8.f6299a;
                    return wr3.a(j, sb);
                }
            }

            /* compiled from: AiCompositionSection.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$algoDoneObserver$1$2$2", f = "AiCompositionSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$b$b$b  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0910b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ List<kz4> $cropViewDataListList;
                final /* synthetic */ cz $result;
                int label;
                final /* synthetic */ AiCompositionSection this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0910b(AiCompositionSection aiCompositionSection, List<kz4> list, cz czVar, Continuation<? super C0910b> continuation) {
                    super(2, continuation);
                    this.this$0 = aiCompositionSection;
                    this.$cropViewDataListList = list;
                    this.$result = czVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0910b(this.this$0, this.$cropViewDataListList, this.$result, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ViewGroup viewGroup;
                    int i;
                    int i2;
                    GalleryApplication galleryApplication;
                    AutoCloseable autoCloseable;
                    RectF rectF;
                    AiCompositionRule aiCompositionRule;
                    String str;
                    Unit unit;
                    COERenderer renderer;
                    View view;
                    String str2;
                    Integer num;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        AiCompositionSection aiCompositionSection = this.this$0;
                        List<kz4> list = this.$cropViewDataListList;
                        doj doj = AiCompositionSection.Q;
                        View view2 = aiCompositionSection.d;
                        if (view2 instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view2;
                        } else {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            dz4 dz4 = aiCompositionSection.E;
                            dz4.getClass();
                            Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
                            Intrinsics.checkNotNullParameter(list, "viewDataList");
                            kg8.c("CropSelector", 3, new ez4(list));
                            CropListAdapter cropListAdapter = new CropListAdapter(list);
                            ala<EditingFragment, EditingVM> ala = dz4.f3481a;
                            boolean d = dz4.d(ala.Y().k());
                            if (cropListAdapter.b != d) {
                                cropListAdapter.notifyDataSetChanged();
                            }
                            cropListAdapter.b = d;
                            cropListAdapter.d = dz4;
                            dz4.c = cropListAdapter;
                            dz4.j(viewGroup, ala.Y().k());
                            kz4 kz4 = (kz4) CollectionsKt.firstOrNull((List<? extends Object>) list);
                            if (kz4 == null || (num = kz4.f6554a) == null) {
                                str2 = null;
                            } else {
                                str2 = jyl.f(ala.e().getContext(), num.intValue());
                            }
                            if (str2 == null) {
                                str2 = "";
                            }
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            epc.e = str2;
                            dz4.k = new gz(aiCompositionSection, list);
                        }
                        AiCompositionSection aiCompositionSection2 = this.this$0;
                        AiCompositionMaskView aiCompositionMaskView = aiCompositionSection2.v;
                        if (!(aiCompositionMaskView == null || (view = aiCompositionSection2.d) == null)) {
                            aiCompositionSection2.D.q = new ez(aiCompositionSection2);
                            han.j(aiCompositionSection2.j, "AiCompositionVM/CompositionRecommendFilterList", new iz(aiCompositionSection2, view, aiCompositionMaskView));
                        }
                        this.this$0.y0();
                        this.this$0.z0();
                        AiCompositionSection aiCompositionSection3 = this.this$0;
                        cz czVar = this.$result;
                        aiCompositionSection3.getClass();
                        kg8.c("AiCompositionSection", 3, lz.INSTANCE);
                        a aVar = new a(aiCompositionSection3, czVar, System.currentTimeMillis());
                        com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b bVar = aiCompositionSection3.C;
                        bVar.getClass();
                        Intrinsics.checkNotNullParameter(czVar, "result");
                        RectF rectF2 = aiCompositionSection3.u;
                        Intrinsics.checkNotNullParameter(rectF2, "finalDisplayArea");
                        Intrinsics.checkNotNullParameter(aVar, "onAnimationFinished");
                        kg8.c("ProcessingUIController", 3, new o5i(czVar));
                        if (s58.G(czVar)) {
                            Bitmap bitmap = czVar.d;
                            List<zw> list2 = czVar.h;
                            zw zwVar = (zw) CollectionsKt.getOrNull(list2, 0);
                            if (zwVar != null) {
                                rectF = zwVar.b;
                            } else {
                                rectF = null;
                            }
                            zw zwVar2 = (zw) CollectionsKt.getOrNull(list2, 0);
                            if (zwVar2 != null) {
                                aiCompositionRule = zwVar2.c;
                            } else {
                                aiCompositionRule = null;
                            }
                            Map map = (Map) bVar.h.getValue();
                            zw zwVar3 = (zw) CollectionsKt.getOrNull(list2, 0);
                            if (zwVar3 != null) {
                                str = zwVar3.f13160a;
                            } else {
                                str = null;
                            }
                            Integer num2 = (Integer) map.get(str);
                            if (bitmap == null || rectF == null) {
                                kg8.s("ProcessingUIController", 3, null, new p5i(bitmap, rectF), 4);
                                aVar.invoke();
                            } else {
                                if (aiCompositionRule != null) {
                                    int i3 = b.a.b[aiCompositionRule.ordinal()];
                                    if (i3 == 1 || i3 == 2 || i3 == 3) {
                                        CommonRuleLottieView commonRuleLottieView = bVar.d;
                                        if (commonRuleLottieView != null) {
                                            commonRuleLottieView.e();
                                        }
                                    } else {
                                        CommonRuleLottieView commonRuleLottieView2 = bVar.d;
                                        if (commonRuleLottieView2 != null) {
                                            commonRuleLottieView2.d();
                                        }
                                        AiCompositionLineView aiCompositionLineView = bVar.c;
                                        if (aiCompositionLineView != null) {
                                            aiCompositionLineView.setVisibility(0);
                                        }
                                        AiCompositionLineView aiCompositionLineView2 = bVar.c;
                                        if (aiCompositionLineView2 != null) {
                                            aiCompositionLineView2.setRuleType(aiCompositionRule);
                                            AiCompositionLineView.f(aiCompositionLineView2);
                                        }
                                    }
                                }
                                if (num2 != null) {
                                    int intValue = num2.intValue();
                                    AiCompositionRatioView aiCompositionRatioView = bVar.g;
                                    if (aiCompositionRatioView != null) {
                                        aiCompositionRatioView.setVisibility(0);
                                    }
                                    AiCompositionRatioView aiCompositionRatioView2 = bVar.g;
                                    if (aiCompositionRatioView2 != null) {
                                        aiCompositionRatioView2.setRatioText(intValue);
                                        aiCompositionRatioView2.c();
                                    }
                                }
                                com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a aVar2 = bVar.e;
                                if (aVar2 != null) {
                                    aVar2.r = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.c(bVar);
                                }
                                if (aVar2 != null) {
                                    com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.d dVar = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.d(bVar, aVar);
                                    Intrinsics.checkNotNullParameter(bitmap, "bmp");
                                    Intrinsics.checkNotNullParameter(rectF, "cropRatio");
                                    Intrinsics.checkNotNullParameter(rectF2, "finalArea");
                                    Intrinsics.checkNotNullParameter(dVar, "onAnimationFinished");
                                    kg8.c("CoeViewAnimationManager", 3, new f74(rectF, rectF2));
                                    COEView cOEView = aVar2.f14721a;
                                    if (cOEView != null) {
                                        cOEView.setFPS(60);
                                    }
                                    RectF rectF3 = aVar2.j;
                                    RectF rectF4 = aVar2.h;
                                    rectF3.set(rectF4);
                                    aVar2.e = czVar.f;
                                    aVar2.f = czVar.g;
                                    float f = czVar.e;
                                    aVar2.g = f;
                                    Matrix matrix = aVar2.o;
                                    matrix.reset();
                                    TiltTransform tiltTransform = new TiltTransform(-aVar2.e, -aVar2.f, (float) aVar2.c, (float) aVar2.d, true);
                                    matrix.rotate(-f, 0.0f, 0.0f);
                                    matrix.preConcat(tiltTransform.getTransform());
                                    int i4 = aVar2.c;
                                    int i5 = aVar2.d;
                                    AABBBox aABBBox = new AABBBox(new RectF(((float) (-i4)) / 2.0f, ((float) (-i5)) / 2.0f, ((float) i4) / 2.0f, ((float) i5) / 2.0f));
                                    aABBBox.mapByMatrix(matrix);
                                    RectF outBound = aABBBox.getOutBound();
                                    Intrinsics.checkNotNullExpressionValue(outBound, "getOutBound(...)");
                                    aVar2.j = ix.a(xzb.b(xzb.g(outBound, rectF4.width() / ((float) aVar2.c)), rectF4), rectF);
                                    aVar2.i.set(rectF2);
                                    aVar2.j(bitmap, "iChannel35");
                                    aVar2.f("crop-01", rectF4);
                                    aVar2.g("crop-01", rectF4);
                                    COEView cOEView2 = aVar2.f14721a;
                                    if (!(cOEView2 == null || (renderer = cOEView2.getRenderer(0)) == null)) {
                                        e.a.a(renderer, "crop-01", false, null, 6);
                                    }
                                    aVar2.k = "crop-01";
                                    aVar2.n = dVar;
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                if (unit == null) {
                                    aVar.invoke();
                                }
                            }
                        } else {
                            AiCompositionMaskView aiCompositionMaskView2 = bVar.b;
                            if (aiCompositionMaskView2 != null) {
                                aiCompositionMaskView2.setHollowEnable(true);
                            }
                            com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a aVar3 = bVar.e;
                            if (aVar3 != null) {
                                aVar3.h();
                            }
                            bVar.e = null;
                            CommonRuleLottieView commonRuleLottieView3 = bVar.d;
                            if (commonRuleLottieView3 != null) {
                                commonRuleLottieView3.d();
                            }
                            aVar.invoke();
                            int i6 = b.a.f14724a[s58.x(czVar).ordinal()];
                            ala<EditingFragment, EditingVM> ala2 = bVar.f14723a;
                            if (i6 == 1) {
                                kim.g(vb.b(R$string.picture3d_editor_text_network_error));
                                han.e(ala2.K(), "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
                            } else if (i6 == 2 || i6 == 3) {
                                if (s58.x(czVar) == AiCompositionErrorType.ERROR_COMPOSITION_FAIL) {
                                    i = R$string.picture3d_editor_text_ai_composition_composition_fail;
                                } else {
                                    i = R$string.picture3d_editor_text_function_is_too_many_people_using;
                                }
                                han.e(ala2.K(), "NotificationVM/NotificationAction", new v4j(i, com.oplus.gallery.basebiz.R$string.common_quit, new s5i(bVar)));
                            } else if (i6 == 4 || i6 == 5) {
                                if (s58.x(czVar) == AiCompositionErrorType.ERROR_SENSITIVE_CONTENT) {
                                    Context context = ala2.Y().getContext();
                                    if (context != null) {
                                        Context applicationContext = context.getApplicationContext();
                                        if (applicationContext instanceof GalleryApplication) {
                                            galleryApplication = (GalleryApplication) applicationContext;
                                        } else {
                                            galleryApplication = null;
                                        }
                                        if (galleryApplication != null) {
                                            autoCloseable = galleryApplication.a(yla.class);
                                        } else {
                                            autoCloseable = null;
                                        }
                                        yla yla = (yla) autoCloseable;
                                        if (yla != null) {
                                            try {
                                                yla.s7(SensitiveFuncBanItem.AI_COMPOSITION);
                                                Unit unit2 = Unit.INSTANCE;
                                                th = null;
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                    if (bq4.e("is_region_cn", false, 6)) {
                                        i2 = R$string.picture3d_editor_text_ai_composition_refuse_error;
                                    } else {
                                        i2 = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
                                    }
                                } else {
                                    i2 = R$string.picture3d_editor_text_function_use_frequently_tips;
                                }
                                han.e(ala2.K(), "NotificationVM/NotificationAction", new e89(i2, new t5i(bVar)));
                            } else {
                                kg8.c("ProcessingUIController", 3, new q5i(czVar));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0910b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0909b(AiCompositionSection aiCompositionSection, cz czVar, Continuation<? super C0909b> continuation) {
                super(2, continuation);
                this.this$0 = aiCompositionSection;
                this.$result = czVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0909b(this.this$0, this.$result, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List list;
                Bitmap bitmap;
                AiCompositionSection aiCompositionSection;
                int i;
                kz4 kz4;
                ArrayList arrayList;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    AiCompositionSection aiCompositionSection2 = this.this$0;
                    cz czVar = this.$result;
                    doj doj = AiCompositionSection.Q;
                    aiCompositionSection2.getClass();
                    Bitmap bitmap2 = czVar.d;
                    kz4 kz42 = null;
                    int i3 = 3;
                    if (bitmap2 == null) {
                        kg8.s("AiCompositionSection", 3, null, kz.INSTANCE, 4);
                        list = CollectionsKt.emptyList();
                    } else {
                        String[] stringArray = aiCompositionSection2.c.Y().getResources().getStringArray(R$array.picture3d_editor_array_ai_composition_thumbnail_type_str);
                        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : czVar.h) {
                            if (ArraysKt.contains(stringArray, ((zw) obj2).f13160a)) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            zw zwVar = (zw) it.next();
                            RectF a2 = ix.a(new RectF(0.0f, 0.0f, (float) bitmap2.getWidth(), (float) bitmap2.getHeight()), zwVar.b);
                            if (a2.isEmpty()) {
                                kg8.c("AiCompositionSection", i3, new jz(a2));
                                aiCompositionSection = aiCompositionSection2;
                                bitmap = bitmap2;
                                arrayList = arrayList3;
                                i = i3;
                                kz4 = kz42;
                            } else {
                                aiCompositionSection = aiCompositionSection2;
                                arrayList = arrayList3;
                                bitmap = bitmap2;
                                i = 3;
                                h9m h9m = new h9m(bitmap2, zwVar.b, czVar.f, czVar.g, czVar.e);
                                float f = czVar.f;
                                float f2 = czVar.g;
                                float f3 = czVar.e;
                                RectF rectF = zwVar.b;
                                kz4 = new kz4((Integer) ((Map) aiCompositionSection2.B.getValue()).get(zwVar.f13160a), h9m, f, f2, f3, rectF, rectF.width() / rectF.height(), zwVar.c);
                            }
                            if (kz4 != null) {
                                arrayList.add(kz4);
                            }
                            arrayList3 = arrayList;
                            i3 = i;
                            aiCompositionSection2 = aiCompositionSection;
                            bitmap2 = bitmap;
                            kz42 = null;
                        }
                        list = arrayList3;
                    }
                    kg8.c("AiCompositionSection", i3, new a(currentTimeMillis));
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C0910b bVar = new C0910b(this.this$0, list, this.$result, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0909b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AiCompositionSection aiCompositionSection) {
            super(1);
            this.this$0 = aiCompositionSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cz czVar) {
            invoke(czVar);
            return Unit.INSTANCE;
        }

        public final void invoke(cz czVar) {
            Intrinsics.checkNotNullParameter(czVar, "result");
            kg8.c("AiCompositionSection", 3, new a(czVar));
            AiCompositionSection aiCompositionSection = this.this$0;
            aiCompositionSection.z = true;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aiCompositionSection), tfj.b(Dispatchers.INSTANCE), null, new C0909b(this.this$0, czVar, null), 2, null);
        }
    }

    /* compiled from: AiCompositionSection.kt */
    @SourceDebugExtension({"SMAP\nAiCompositionSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionSection$algoProgressObserver$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,756:1\n1855#2,2:757\n*S KotlinDebug\n*F\n+ 1 AiCompositionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionSection$algoProgressObserver$1\n*L\n181#1:757,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<List<? extends AiCompositionProgressStage>, Unit> {
        final /* synthetic */ AiCompositionSection this$0;

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ List<AiCompositionProgressStage> $it;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends AiCompositionProgressStage> list) {
                super(0);
                this.$it = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "algoProgressObserver. stages=" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AiCompositionSection aiCompositionSection) {
            super(1);
            this.this$0 = aiCompositionSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AiCompositionProgressStage> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends AiCompositionProgressStage> list) {
            int i;
            Intrinsics.checkNotNullParameter(list, "it");
            kg8.c("AiCompositionSection", 3, new a(list));
            AiCompositionSection aiCompositionSection = this.this$0;
            for (AiCompositionProgressStage aiCompositionProgressStage : list) {
                com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b bVar = aiCompositionSection.C;
                bVar.getClass();
                Intrinsics.checkNotNullParameter(aiCompositionProgressStage, "newStage");
                lz2 lz2 = bVar.i;
                lz2.getClass();
                Intrinsics.checkNotNullParameter(aiCompositionProgressStage, "newStage");
                if (lz2.d == null) {
                    ala<EditingFragment, EditingVM> ala = lz2.f6977a;
                    Context context = ala.Y().getContext();
                    if (context == null) {
                        kg8.l("AiComposition.CapsuleStageView", 3, "ensureCapsuleStageView, can't create effect's view because context from fragment is null", null);
                    } else {
                        boolean t = kw6.t(ala.Y().k());
                        Context requireContext = ala.Y().requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        boolean k = ogj.k(requireContext);
                        if (t || k) {
                            Context context2 = zt4.f13129a;
                            if (context2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context2 = null;
                            }
                            i = context2.getResources().getDimensionPixelSize(R$dimen.picture3d_progress_capsule_width);
                        } else {
                            Context context3 = zt4.f13129a;
                            if (context3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context3 = null;
                            }
                            int i2 = context3.getResources().getDisplayMetrics().widthPixels;
                            Context context4 = zt4.f13129a;
                            if (context4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context4 = null;
                            }
                            i = Math.min(i2, context4.getResources().getDisplayMetrics().heightPixels);
                        }
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, -2);
                        layoutParams.addRule(2, R$id.title_bar_container);
                        layoutParams.addRule(5, R$id.default_preview_area);
                        AiCompositionCapsuleView aiCompositionCapsuleView = new AiCompositionCapsuleView(context, null);
                        lz2.b.b(aiCompositionCapsuleView);
                        aiCompositionCapsuleView.setLayoutParams(layoutParams);
                        aiCompositionCapsuleView.setActionNextClickListener(new enj(lz2, 3));
                        lz2.d = aiCompositionCapsuleView;
                        AppUiResponder.b k2 = ala.Y().k();
                        Intrinsics.checkNotNullParameter(k2, "config");
                        AiCompositionCapsuleView aiCompositionCapsuleView2 = lz2.d;
                        if (aiCompositionCapsuleView2 != null) {
                            aiCompositionCapsuleView2.post(new f05(1, lz2, k2, aiCompositionCapsuleView2));
                        }
                    }
                }
                AiCompositionCapsuleView aiCompositionCapsuleView3 = lz2.d;
                if (aiCompositionCapsuleView3 != null) {
                    Intrinsics.checkNotNullParameter(aiCompositionProgressStage, "newStage");
                    if (aiCompositionCapsuleView3.w == aiCompositionProgressStage || aiCompositionProgressStage == AiCompositionProgressStage.IDLE || aiCompositionProgressStage == AiCompositionProgressStage.DONE) {
                        aiCompositionCapsuleView3.w = aiCompositionProgressStage;
                        aiCompositionCapsuleView3.o(aiCompositionProgressStage);
                    } else {
                        aiCompositionCapsuleView3.w = aiCompositionProgressStage;
                        long currentTimeMillis = System.currentTimeMillis();
                        long j = currentTimeMillis - aiCompositionCapsuleView3.v;
                        kg8.c("AiCompositionStageView", 3, new ww(aiCompositionProgressStage, currentTimeMillis));
                        if (j >= 2000) {
                            aiCompositionCapsuleView3.v = currentTimeMillis;
                            aiCompositionCapsuleView3.o(aiCompositionProgressStage);
                        } else {
                            long j2 = 2000 - j;
                            kg8.c("AiCompositionStageView", 3, new xw(aiCompositionProgressStage, currentTimeMillis, aiCompositionCapsuleView3, j2));
                            aiCompositionCapsuleView3.v = Math.max(currentTimeMillis, aiCompositionCapsuleView3.v) + j2;
                            yw ywVar = new yw(aiCompositionCapsuleView3, aiCompositionProgressStage);
                            aiCompositionCapsuleView3.x.add(new q31(ywVar, 4));
                            aiCompositionCapsuleView3.postDelayed(new zy2(ywVar, 3), j2);
                        }
                    }
                }
                if (aiCompositionProgressStage == AiCompositionProgressStage.DONE) {
                    AiCompositionCapsuleView aiCompositionCapsuleView4 = lz2.d;
                    if (aiCompositionCapsuleView4 != null) {
                        aiCompositionCapsuleView4.removeCallbacks(null);
                        for (Runnable runnable : aiCompositionCapsuleView4.x) {
                            aiCompositionCapsuleView4.removeCallbacks(runnable);
                        }
                        aiCompositionCapsuleView4.setVisibility(8);
                        aiCompositionCapsuleView4.post(new yz4(2, lz2, aiCompositionCapsuleView4));
                    }
                    lz2.d = null;
                }
            }
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ AiCompositionSection this$0;

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ AiCompositionSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiCompositionSection aiCompositionSection) {
                super(0);
                this.this$0 = aiCompositionSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AiCompositionMaskView aiCompositionMaskView = this.this$0.v;
                if (aiCompositionMaskView != null) {
                    aiCompositionMaskView.setHollowEnable(false);
                }
            }
        }

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Bitmap $bmp;
            final /* synthetic */ AiCompositionSection this$0;

            /* compiled from: AiCompositionSection.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ AiCompositionSection this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(AiCompositionSection aiCompositionSection) {
                    super(0);
                    this.this$0 = aiCompositionSection;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    AiCompositionMaskView aiCompositionMaskView = this.this$0.v;
                    if (aiCompositionMaskView != null) {
                        aiCompositionMaskView.setHollowEnable(false);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AiCompositionSection aiCompositionSection, Bitmap bitmap) {
                super(0);
                this.this$0 = aiCompositionSection;
                this.$bmp = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AiCompositionSection aiCompositionSection = this.this$0;
                doj doj = AiCompositionSection.Q;
                View view = aiCompositionSection.d;
                if (view != null) {
                    aiCompositionSection.C.a(view, this.$bmp, new a(aiCompositionSection));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AiCompositionSection aiCompositionSection) {
            super(1);
            this.this$0 = aiCompositionSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bmp");
            kg8.b("AiCompositionSection", 3, "algoStartObserver.");
            AiCompositionSection aiCompositionSection = this.this$0;
            na7 na7 = aiCompositionSection.F;
            if (na7 == null) {
                View view = aiCompositionSection.d;
                if (view != null) {
                    aiCompositionSection.C.a(view, bitmap, new a(aiCompositionSection));
                    return;
                }
                return;
            }
            b bVar = new b(aiCompositionSection, bitmap);
            Intrinsics.checkNotNullParameter(bVar, TrackHelper.KEY_ACTION_NAME);
            if (na7.c) {
                bVar.invoke();
            } else {
                na7.b.add(bVar);
            }
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ AABBBox $aabbBox;
        final /* synthetic */ Ref.ObjectRef<RectF> $clipRect;
        final /* synthetic */ kz4 $data;
        final /* synthetic */ AiCompositionSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AiCompositionSection aiCompositionSection, kz4 kz4, AABBBox aABBBox, Ref.ObjectRef<RectF> objectRef) {
            super(0);
            this.this$0 = aiCompositionSection;
            this.$data = kz4;
            this.$aabbBox = aABBBox;
            this.$clipRect = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "animateToCropRegion. finalPreviewArea=" + this.this$0.u + ", cropRatio=" + this.$data.f + " fullRect=" + this.$aabbBox.getOutBound() + ", clipRect=" + this.$clipRect.element;
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<CompareTarget, Unit> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ AiCompositionSection this$0;

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ CompareTarget $it;
            final /* synthetic */ AiCompositionSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompareTarget compareTarget, AiCompositionSection aiCompositionSection) {
                super(0);
                this.$it = compareTarget;
                this.this$0 = aiCompositionSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "compareTargetObserver " + this.$it + ", isAnimDone?=" + this.this$0.A;
            }
        }

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<f.a, Boolean> {
            final /* synthetic */ AiCompositionSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AiCompositionSection aiCompositionSection) {
                super(1);
                this.this$0 = aiCompositionSection;
            }

            public final Boolean invoke(f.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "it");
                this.this$0.C.b();
                return Boolean.TRUE;
            }
        }

        /* compiled from: AiCompositionSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class c {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14708a;

            static {
                int[] iArr = new int[CompareTarget.values().length];
                try {
                    iArr[CompareTarget.PreEffect.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CompareTarget.RecoverEffect.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14708a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AiCompositionSection aiCompositionSection, ala<EditingFragment, EditingVM> ala) {
            super(1);
            this.this$0 = aiCompositionSection;
            this.$sectionBus = ala;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1(AiCompositionSection aiCompositionSection) {
            Intrinsics.checkNotNullParameter(aiCompositionSection, "this$0");
            aiCompositionSection.D.k();
            dz4 dz4 = aiCompositionSection.E;
            AiCompositionLineView aiCompositionLineView = dz4.i;
            if (aiCompositionLineView != null) {
                aiCompositionLineView.setVisibility(0);
            }
            dz4.f();
            AiCompositionRatioView aiCompositionRatioView = dz4.l;
            if (aiCompositionRatioView != null) {
                aiCompositionRatioView.setVisibility(0);
            }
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
            kg8.x("AiCompositionSection", 3, new a(compareTarget, this.this$0));
            if (this.this$0.A) {
                int i = c.f14708a[compareTarget.ordinal()];
                if (i == 1) {
                    com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b bVar = this.this$0.C;
                    if (bVar.f) {
                        bVar.f14723a.K().h("PreviewVM/PreviewClipRect", bVar.j);
                        bVar.f = false;
                    }
                    AiCompositionSection aiCompositionSection = this.this$0;
                    han.m(aiCompositionSection.j, "PreviewVM/PreviewRenderState", false, new b(aiCompositionSection));
                    vpa vpa = this.this$0.j;
                    han.e(vpa, "Preview/AnimationCommand", c.f.f14989a);
                    han.e(vpa, "Preview/AnimationCommand", c.e.f14988a);
                    this.this$0.D.h();
                    this.this$0.E.c(false);
                    FrameLayout frameLayout = this.this$0.E.d;
                    if (frameLayout != null) {
                        frameLayout.animate().cancel();
                        frameLayout.setVisibility(4);
                    }
                    CommonRuleLottieView commonRuleLottieView = this.this$0.E.j;
                    if (commonRuleLottieView != null) {
                        commonRuleLottieView.d();
                    }
                    AiCompositionRatioView aiCompositionRatioView = this.this$0.E.l;
                    if (aiCompositionRatioView != null) {
                        aiCompositionRatioView.setVisibility(8);
                    }
                } else if (i == 2) {
                    this.this$0.z0();
                    this.this$0.C.b();
                    this.$sectionBus.e().post(new kkk(this.this$0, 2));
                }
            }
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Map<String, Integer>> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, Integer> invoke() {
            return ix.c(this.$sectionBus);
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.$sectionBus.e().findViewById(R$id.title_bar_container);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiCompositionSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        RectF rectF;
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        hm5 hm5 = (hm5) han.b(this.j, "PreviewVM/DisplayRectWrapper");
        this.u = (hm5 == null || (rectF = hm5.f5135a) == null) ? new RectF() : rectF;
        View findViewById = ala.e().findViewById(R$id.compare_button);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.x = (EditorCompareButton) findViewById;
        this.y = LazyKt.lazy(new h(ala));
        this.B = LazyKt.lazy(new g(ala));
        this.C = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b(ala, new fz(this));
        this.D = new FilterSelector(ala);
        this.E = new dz4(ala);
        this.G = new d(this);
        this.H = new c(this);
        this.O = new b(this);
        this.P = new f(this, ala);
    }

    public final RelativeLayout A0() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    public final boolean B0(AppUiResponder.b bVar) {
        Context requireContext = this.c.Y().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        boolean k = ogj.k(requireContext);
        boolean t = kw6.t(bVar);
        if (k || !t) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (B0(bVar)) {
            return R$layout.photoeditorpage_ai_composition_landscape;
        }
        return R$layout.photoeditorpage_ai_composition;
    }

    public final void C0(com.oplus.gallery.photoeditor.editingvvm.preview.c cVar) {
        han.e(this.j, "Preview/AnimationCommand", cVar);
    }

    public final void D0() {
        RelativeLayout.LayoutParams layoutParams;
        AIWatermarkView aIWatermarkView = this.w;
        if (aIWatermarkView != null) {
            ViewGroup.LayoutParams layoutParams2 = aIWatermarkView.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                kg8.l("AiCompositionSection", 3, "[updateWatermarkViewRule] error, can't find layoutParams", null);
                return;
            }
            ala<EditingFragment, EditingVM> ala = this.c;
            AppUiResponder.b k = ala.Y().k();
            Context requireContext = ala.Y().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            boolean k2 = ogj.k(requireContext);
            boolean t = kw6.t(k);
            layoutParams.height = this.f.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_ai_watermark_height_landscape);
            if (k2 || t) {
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.bottomMargin = -A0().getPaddingTop();
            }
            aIWatermarkView.setLayoutParams(layoutParams);
        }
    }

    public final void E0(boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        EditorCompareButton editorCompareButton = this.x;
        ViewGroup.LayoutParams layoutParams2 = editorCompareButton.getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.removeRule(8);
            layoutParams.removeRule(3);
            layoutParams.addRule(2, R$id.title_bar_container);
            ala<EditingFragment, EditingVM> ala = this.c;
            if (z) {
                layoutParams.width = ala.e().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_compare_button_max_width_landscape);
                layoutParams.rightMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_compare_button_end_margin);
            } else {
                layoutParams.bottomMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_compare_button_bottom_margin);
            }
            editorCompareButton.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        boolean z;
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        boolean B0 = B0(pd6.f8441a);
        boolean z2 = true;
        if (this.t != B0) {
            z = true;
        } else {
            z = false;
        }
        this.t = B0;
        AppUiResponder.b bVar = pd6.f8441a;
        if (!bVar.f14055a.b() && !bVar.b.b() && !bVar.g.b()) {
            z2 = false;
        }
        StringBuilder a2 = ddo.a("onUiConfigChanged. layoutOrientationChanged=", z, ", widthChanged=");
        a2.append(pd6.f8441a.f14055a.b());
        a2.append(", heightChanged=");
        a2.append(pd6.f8441a.b.b());
        a2.append(", screenModeChanged=");
        a2.append(pd6.f8441a.g.b());
        kg8.b("AiCompositionSection", 3, a2.toString());
        RelativeLayout relativeLayout2 = null;
        if (z) {
            AppUiResponder.b bVar2 = pd6.f8441a;
            View view = this.d;
            if (view != null) {
                u0(view);
            }
            View b2 = this.k.b(i);
            if (b2 == null) {
                b2 = n0().inflate(i, this.e, false);
            }
            if (b2 instanceof RelativeLayout) {
                relativeLayout = (RelativeLayout) b2;
            } else {
                relativeLayout = null;
            }
            this.d = relativeLayout;
            if (relativeLayout != null) {
                f0(relativeLayout, null);
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ((RelativeLayout.LayoutParams) layoutParams).addRule(2, R$id.title_bar_container);
                if (B0(bVar2)) {
                    ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    ((RelativeLayout.LayoutParams) layoutParams2).addRule(0, R$id.right_safe_area);
                } else {
                    ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    ((RelativeLayout.LayoutParams) layoutParams3).removeRule(0);
                }
            }
        }
        View view2 = this.d;
        if (view2 instanceof RelativeLayout) {
            relativeLayout2 = (RelativeLayout) view2;
        }
        if (relativeLayout2 != null) {
            AppUiResponder.b bVar3 = pd6.f8441a;
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b bVar4 = this.C;
            bVar4.getClass();
            Intrinsics.checkNotNullParameter(relativeLayout2, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(bVar3, "config");
            if (z2) {
                relativeLayout2.post(new Runnable(bVar3, relativeLayout2) { // from class: com.oplus.aiunit.vision.k5i
                    public final /* synthetic */ AppUiResponder.b b;
                    public final /* synthetic */ ViewGroup c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        RectF rectF;
                        boolean z3;
                        b bVar5 = b.this;
                        Intrinsics.checkNotNullParameter(bVar5, "this$0");
                        AppUiResponder.b bVar6 = this.b;
                        Intrinsics.checkNotNullParameter(bVar6, "$config");
                        ViewGroup viewGroup = this.c;
                        Intrinsics.checkNotNullParameter(viewGroup, "$container");
                        lz2 lz2 = bVar5.i;
                        lz2.getClass();
                        Intrinsics.checkNotNullParameter(bVar6, "config");
                        AiCompositionCapsuleView aiCompositionCapsuleView = lz2.d;
                        boolean z4 = true;
                        if (aiCompositionCapsuleView != null) {
                            aiCompositionCapsuleView.post(new f05(1, lz2, bVar6, aiCompositionCapsuleView));
                        }
                        bVar5.c = (AiCompositionLineView) viewGroup.findViewById(R$id.line_view);
                        bVar5.g = (AiCompositionRatioView) viewGroup.findViewById(R$id.ratio_view);
                        if (!bq4.e("is_product_light", false, 6)) {
                            bVar5.d = (CommonRuleLottieView) viewGroup.findViewById(R$id.composition_common_rule_lottie_view);
                        }
                        a aVar = bVar5.e;
                        if (aVar != null) {
                            aVar.d(viewGroup);
                        }
                        a aVar2 = bVar5.e;
                        if (aVar2 != null) {
                            hm5 hm5 = (hm5) han.b(bVar5.f14723a.K(), "PreviewVM/DisplayRectWrapper");
                            if (hm5 == null || (rectF = hm5.f5135a) == null) {
                                rectF = new RectF();
                            }
                            Intrinsics.checkNotNullParameter(rectF, "previewArea");
                            if (rectF.width() == 0.0f) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                if (rectF.height() != 0.0f) {
                                    z4 = false;
                                }
                                if (!z4 && !Intrinsics.areEqual(rectF, aVar2.i)) {
                                    aVar2.h.set(xzb.b(new RectF(0.0f, 0.0f, (float) aVar2.c, (float) aVar2.d), rectF));
                                    COEView cOEView = aVar2.f14721a;
                                    if (cOEView == null) {
                                        return;
                                    }
                                    if (!ViewCompat.isLaidOut(cOEView) || cOEView.isLayoutRequested()) {
                                        cOEView.addOnLayoutChangeListener(new c74(aVar2));
                                        return;
                                    }
                                    String str = aVar2.k;
                                    switch (str.hashCode()) {
                                        case 100571:
                                            if (!str.equals("end")) {
                                                return;
                                            }
                                            break;
                                        case 336650556:
                                            if (str.equals("loading")) {
                                                COEView cOEView2 = aVar2.f14721a;
                                                if (cOEView2 != null) {
                                                    cOEView2.setVisibility(0);
                                                }
                                                a.b(aVar2);
                                                a.c(aVar2);
                                                return;
                                            }
                                            return;
                                        case 1038166622:
                                            if (!str.equals("crop-01")) {
                                                return;
                                            }
                                            break;
                                        case 1038166623:
                                            if (!str.equals("crop-02")) {
                                                return;
                                            }
                                            break;
                                        case 1544803905:
                                            if (str.equals("default")) {
                                                COEView cOEView3 = aVar2.f14721a;
                                                if (cOEView3 != null) {
                                                    cOEView3.setVisibility(0);
                                                }
                                                a.b(aVar2);
                                                COEView cOEView4 = aVar2.f14721a;
                                                if (cOEView4 != null) {
                                                    cOEView4.start();
                                                }
                                                a.c(aVar2);
                                                return;
                                            }
                                            return;
                                        default:
                                            return;
                                    }
                                    Function0<Unit> function0 = aVar2.n;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    aVar2.n = null;
                                    aVar2.h();
                                }
                            }
                        }
                    }
                });
            }
            AppUiResponder.b bVar5 = pd6.f8441a;
            dz4 dz4 = this.E;
            dz4.getClass();
            Intrinsics.checkNotNullParameter(relativeLayout2, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(bVar5, "appUiConfig");
            if (z2) {
                relativeLayout2.post(new oj2(2, dz4, relativeLayout2, bVar5));
            }
            AppUiResponder.b bVar6 = pd6.f8441a;
            FilterSelector filterSelector = this.D;
            filterSelector.getClass();
            Intrinsics.checkNotNullParameter(relativeLayout2, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(bVar6, "appUiConfig");
            if (z2) {
                relativeLayout2.post(new k08(0, filterSelector, relativeLayout2, bVar6));
            }
        }
        if (z2) {
            s0(new d41(this, 7));
        }
        E0(B0);
        D0();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.photo_editor_ui_framework;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        boolean z;
        com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a aVar;
        super.onCreate();
        kg8.b("AiCompositionSection", 3, "onCreate.");
        ala<EditingFragment, EditingVM> ala = this.c;
        zmi.a(ala.Y().getActivity(), 60.0f);
        this.t = B0(ala.Y().k());
        Context context = ala.e().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RelativeLayout.LayoutParams layoutParams = null;
        AiCompositionMaskView aiCompositionMaskView = new AiCompositionMaskView(context, null, 6, 0);
        f0(aiCompositionMaskView, ala.e().findViewById(R$id.compare_button));
        aiCompositionMaskView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        aiCompositionMaskView.setForceDarkAllowed(false);
        this.v = aiCompositionMaskView;
        boolean B0 = B0(ala.Y().k());
        RelativeLayout relativeLayout = (RelativeLayout) ala.e().findViewById(R$id.ai_composition_layout);
        if (relativeLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
            layoutParams3.addRule(2, R$id.title_bar_container);
            if (B0) {
                layoutParams3.addRule(0, R$id.right_safe_area);
            }
            AiCompositionMaskView aiCompositionMaskView2 = this.v;
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b bVar = this.C;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(relativeLayout, TtmlNode.RUBY_CONTAINER);
            kg8.c("ProcessingUIController", 3, r5i.INSTANCE);
            bVar.b = aiCompositionMaskView2;
            if (aiCompositionMaskView2 != null) {
                aiCompositionMaskView2.setOnLongPressListener(new com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.e(bVar));
            }
            bVar.c = (AiCompositionLineView) relativeLayout.findViewById(R$id.line_view);
            bVar.g = (AiCompositionRatioView) relativeLayout.findViewById(R$id.ratio_view);
            if (!bq4.e("is_product_light", false, 6)) {
                bVar.d = (CommonRuleLottieView) relativeLayout.findViewById(R$id.composition_common_rule_lottie_view);
            }
            if (bi8.f2380a) {
                z = ((Boolean) ci8.u1.getValue()).booleanValue();
            } else {
                z = true;
            }
            if (z) {
                aVar = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a();
            } else {
                aVar = null;
            }
            bVar.e = aVar;
            bVar.b();
        } else {
            relativeLayout = null;
        }
        this.d = relativeLayout;
        Context context2 = ala.Y().getContext();
        if (context2 != null) {
            AIWatermarkView aIWatermarkView = new AIWatermarkView(context2, null);
            f0(aIWatermarkView, null);
            ViewGroup.LayoutParams layoutParams4 = aIWatermarkView.getLayoutParams();
            if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams4;
            }
            if (layoutParams != null) {
                layoutParams.addRule(2, R$id.title_bar_container);
                int i = R$id.default_preview_area;
                layoutParams.addRule(18, i);
                layoutParams.addRule(19, i);
            }
            aIWatermarkView.setVisibility(8);
            this.w = aIWatermarkView;
            D0();
        }
        ControlledRelativeLayout controlledRelativeLayout = (ControlledRelativeLayout) ala.e().findViewById(R$id.toolbar_container);
        if (controlledRelativeLayout != null) {
            controlledRelativeLayout.setVisibility(8);
        }
        E0(B0);
        vpa vpa = this.j;
        this.q = han.k(vpa, "AiCompositionVM/ActionTopics");
        this.r = han.k(vpa, "AiCompositionVM/CompositionOpt");
        this.s = han.k(vpa, "AiCompositionVM/FilterOpt");
        han.l(vpa, "AiCompositionVM/AlgoStart", this.G);
        han.l(vpa, "AiCompositionVM/AlgoProgress", this.H);
        han.l(vpa, "AiCompositionVM/AlgoDone", this.O);
        han.l(vpa, "OperatingVM/CompareTarget", this.P);
        if (!(m0() instanceof nz.a)) {
            na7 na7 = new na7(ala);
            this.F = na7;
            na7.f7509a.e().postDelayed(na7.e, 300);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        ViewPropertyAnimator animate;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        Handler handler;
        ViewPropertyAnimator animate2;
        super.onDestroy();
        kg8.b("AiCompositionSection", 3, "onDestroy.");
        ala<EditingFragment, EditingVM> ala = this.c;
        zmi.a(ala.Y().getActivity(), 0.0f);
        gmd<Unit> gmd = this.q;
        vpa vpa = this.j;
        han.s(vpa, "AiCompositionVM/ActionTopics", gmd);
        han.s(vpa, "AiCompositionVM/CompositionOpt", this.r);
        han.s(vpa, "AiCompositionVM/FilterOpt", this.s);
        vpa.h("AiCompositionVM/AlgoStart", this.G);
        vpa.h("AiCompositionVM/AlgoProgress", this.H);
        vpa.h("AiCompositionVM/AlgoDone", this.O);
        vpa.h("OperatingVM/CompareTarget", this.P);
        na7 na7 = this.F;
        if (na7 != null) {
            ala<EditingFragment, EditingVM> ala2 = na7.f7509a;
            ala2.e().removeCallbacks(na7.e);
            ala2.K().h("PreviewVM/PreviewAnimationState", na7.d);
        }
        ControlledRelativeLayout controlledRelativeLayout = (ControlledRelativeLayout) ala.e().findViewById(R$id.toolbar_container);
        if (controlledRelativeLayout != null) {
            controlledRelativeLayout.setVisibility(0);
        }
        com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b bVar = this.C;
        AiCompositionMaskView aiCompositionMaskView = bVar.b;
        if (aiCompositionMaskView != null) {
            aiCompositionMaskView.setHollowEnable(true);
        }
        com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a aVar = bVar.e;
        if (aVar != null) {
            aVar.h();
        }
        CommonRuleLottieView commonRuleLottieView = bVar.d;
        if (commonRuleLottieView != null) {
            commonRuleLottieView.d();
        }
        lz2 lz2 = bVar.i;
        AiCompositionCapsuleView aiCompositionCapsuleView = lz2.d;
        if (aiCompositionCapsuleView != null) {
            aiCompositionCapsuleView.removeCallbacks(null);
            for (Runnable runnable : aiCompositionCapsuleView.x) {
                aiCompositionCapsuleView.removeCallbacks(runnable);
            }
            aiCompositionCapsuleView.setVisibility(8);
            aiCompositionCapsuleView.post(new yz4(2, lz2, aiCompositionCapsuleView));
        }
        lz2.d = null;
        AiCompositionRatioView aiCompositionRatioView = bVar.g;
        if (aiCompositionRatioView != null) {
            aiCompositionRatioView.c.cancel();
        }
        bVar.b = null;
        if (bVar.f) {
            bVar.f14723a.K().h("PreviewVM/PreviewClipRect", bVar.j);
            bVar.f = false;
        }
        FilterSelector filterSelector = this.D;
        EditorLinearListView editorLinearListView = filterSelector.i;
        if (editorLinearListView != null) {
            editorLinearListView.setOnAdsorptionChangeListener(null);
            editorLinearListView.setOnCenterViewChangedListener(null);
            editorLinearListView.removeOnScrollListener(filterSelector.s);
        }
        filterSelector.o.cancel();
        ViewGroup viewGroup = filterSelector.c;
        if (!(viewGroup == null || (animate2 = viewGroup.animate()) == null)) {
            animate2.cancel();
        }
        ViewGroup viewGroup2 = filterSelector.d;
        if (!(viewGroup2 == null || (handler = viewGroup2.getHandler()) == null)) {
            handler.removeCallbacksAndMessages(filterSelector.p);
        }
        filterSelector.q = null;
        filterSelector.i = null;
        filterSelector.f14715a.K().h("PreviewVM/PreviewClipRect", filterSelector.r);
        dz4 dz4 = this.E;
        dz4.h.cancel();
        RuleNameView ruleNameView = dz4.e;
        if (!(ruleNameView == null || (animatorSet2 = ruleNameView.b) == null)) {
            animatorSet2.cancel();
        }
        RuleDescriptionView ruleDescriptionView = dz4.f;
        if (!(ruleDescriptionView == null || (animatorSet = ruleDescriptionView.b) == null)) {
            animatorSet.cancel();
        }
        FrameLayout frameLayout = dz4.d;
        if (!(frameLayout == null || (animate = frameLayout.animate()) == null)) {
            animate.cancel();
        }
        AiCompositionRatioView aiCompositionRatioView2 = dz4.l;
        if (aiCompositionRatioView2 != null) {
            aiCompositionRatioView2.c.cancel();
        }
        dz4.b = null;
        dz4.d = null;
        dz4.e = null;
        dz4.f = null;
        dz4.i = null;
        dz4.l = null;
        dz4.g = null;
        dz4.k = null;
        ala<EditingFragment, EditingVM> ala3 = dz4.f3481a;
        ala3.K().h("PreviewVM/PreviewClipRect", dz4.n);
        View findViewById = ala3.e().findViewById(R$id.left_safe_area);
        if (findViewById != null) {
            findViewById.removeOnLayoutChangeListener(dz4.m);
        }
        AiCompositionMaskView aiCompositionMaskView2 = this.v;
        if (aiCompositionMaskView2 != null) {
            u0(aiCompositionMaskView2);
        }
        View view = this.d;
        if (view != null) {
            u0(view);
        }
        AIWatermarkView aIWatermarkView = this.w;
        if (aIWatermarkView != null) {
            u0(aIWatermarkView);
            this.w = null;
        }
        C0(new c.l(new ma5()));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        kg8.b("AiCompositionSection", 3, "onPause.");
        gmd<Unit> gmd = this.q;
        if (gmd != null) {
            gmd.a(Boolean.FALSE);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        kg8.b("AiCompositionSection", 3, "onResume.");
        gmd<Unit> gmd = this.q;
        if (gmd != null) {
            gmd.a(Boolean.TRUE);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStart() {
        super.onStart();
        kg8.b("AiCompositionSection", 3, "onStart.");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        kg8.b("AiCompositionSection", 3, "onStop.");
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void onWindowFocusChanged(boolean z) {
        han.e(this.j, "AiCompositionVM/FocusChanged", Boolean.valueOf(z));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.graphics.RectF, T] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.graphics.RectF, T] */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x009b, code lost:
        if (r4 == true) goto L_0x009f;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @android.annotation.SuppressLint({"SuspiciousIndentation"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x0(com.oplus.aiunit.vision.kz4 r10) {
        /*
            r9 = this;
            com.oplus.gallery.foundation.opengl.transform.AABBBox r0 = new com.oplus.gallery.foundation.opengl.transform.AABBBox
            com.oplus.aiunit.vision.mth r1 = r9.i0()
            android.graphics.RectF r1 = r1.h
            r0.<init>(r1)
            com.oplus.aiunit.vision.mth r1 = r9.i0()
            com.oplus.aiunit.vision.j3a<com.oplus.gallery.foundation.opengl.transform.Matrix> r1 = r1.c
            java.lang.Object r1 = r1.a()
            com.oplus.gallery.foundation.opengl.transform.Matrix r1 = (com.oplus.gallery.foundation.opengl.transform.Matrix) r1
            r0.mapByMatrix(r1)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            android.graphics.RectF r2 = r0.getOutBound()
            java.lang.String r3 = "getOutBound(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.graphics.RectF r3 = r10.f
            android.graphics.RectF r2 = com.oplus.aiunit.vision.ix.a(r2, r3)
            r1.element = r2
            android.graphics.RectF r2 = r10.i
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x005a
            r1.element = r2
            com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy r2 = new com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy
            r2.<init>()
            android.graphics.RectF r3 = r9.u
            float r4 = r3.centerX()
            float r3 = r3.centerY()
            com.oplus.gallery.foundation.opengl.transform.Pose r5 = r10.j
            com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy r2 = r5.affine(r2, r4, r3)
            com.oplus.gallery.photoeditor.editingvvm.preview.c$k r3 = new com.oplus.gallery.photoeditor.editingvvm.preview.c$k
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r3.<init>(r2)
            r9.C0(r3)
        L_0x005a:
            com.oplus.gallery.photoeditor.editingvvm.preview.c$l r2 = new com.oplus.gallery.photoeditor.editingvvm.preview.c$l
            com.oplus.aiunit.vision.mx r3 = new com.oplus.aiunit.vision.mx
            r3.<init>()
            r2.<init>(r3)
            r9.C0(r2)
            com.oplus.gallery.photoeditor.editingvvm.preview.c$j r2 = new com.oplus.gallery.photoeditor.editingvvm.preview.c$j
            T r3 = r1.element
            android.graphics.RectF r3 = (android.graphics.RectF) r3
            r2.<init>(r3)
            r9.C0(r2)
            com.oplus.gallery.photoeditor.editingvvm.preview.c$n r2 = com.oplus.gallery.photoeditor.editingvvm.preview.c.n.f14997a
            r9.C0(r2)
            T r2 = r1.element
            android.graphics.RectF r2 = (android.graphics.RectF) r2
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector r3 = r9.D
            r3.getClass()
            java.lang.String r4 = "finalClipRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L_0x00d9
            android.view.ViewGroup r4 = r3.c
            r5 = 0
            if (r4 == 0) goto L_0x009e
            int r4 = r4.getVisibility()
            r6 = 1
            if (r4 != 0) goto L_0x009a
            r4 = r6
            goto L_0x009b
        L_0x009a:
            r4 = r5
        L_0x009b:
            if (r4 != r6) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r6 = r5
        L_0x009f:
            if (r6 != 0) goto L_0x00a2
            goto L_0x00d9
        L_0x00a2:
            android.view.ViewGroup r4 = r3.c
            if (r4 == 0) goto L_0x00ab
            int r4 = r4.getHeight()
            goto L_0x00ac
        L_0x00ab:
            r4 = r5
        L_0x00ac:
            float r6 = r2.width()
            float r2 = r2.height()
            float r6 = r6 / r2
            android.animation.ValueAnimator r2 = r3.o
            java.lang.Object r7 = r2.getAnimatedValue()
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r8)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            boolean r3 = r3.i(r6)
            if (r3 == 0) goto L_0x00cd
            int r5 = -r4
        L_0x00cd:
            if (r7 == r5) goto L_0x00d9
            int[] r3 = new int[]{r7, r5}
            r2.setIntValues(r3)
            r2.start()
        L_0x00d9:
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$e r2 = new com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection$e
            r2.<init>(r9, r10, r0, r1)
            java.lang.String r9 = "AiCompositionSection"
            r10 = 3
            com.oplus.aiunit.vision.kg8.c(r9, r10, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection.x0(com.oplus.aiunit.vision.kz4):void");
    }

    public final void y0() {
        RectF rectF;
        int i;
        int i2;
        int i3;
        int i4;
        Resources resources;
        int i5;
        int i6;
        Resources resources2;
        Resources resources3;
        int i7;
        int i8;
        Resources resources4;
        Resources resources5;
        Resources resources6;
        if (this.z) {
            ala<EditingFragment, EditingVM> ala = this.c;
            AppUiResponder.b k = ala.Y().k();
            hm5 hm5 = (hm5) han.b(this.j, "PreviewVM/DisplayRectWrapper");
            if (hm5 == null || (rectF = hm5.f5135a) == null) {
                rectF = new RectF();
            }
            Context requireContext = ala.Y().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            boolean k2 = ogj.k(requireContext);
            boolean t = kw6.t(k);
            Context context = this.h;
            int i9 = 0;
            if (k2) {
                if (context == null || (resources6 = context.getResources()) == null) {
                    i7 = 0;
                } else {
                    i7 = resources6.getDimensionPixelOffset(R$dimen.photo_editor_ai_composition_preview_margin_large_horizon_offset);
                }
                if (context == null || (resources5 = context.getResources()) == null) {
                    i8 = 0;
                } else {
                    i8 = resources5.getDimensionPixelOffset(R$dimen.photo_editor_ai_composition_preview_margin_large_top_offset);
                }
                if (!(context == null || (resources4 = context.getResources()) == null)) {
                    i9 = resources4.getDimensionPixelOffset(R$dimen.photo_editor_ai_composition_preview_margin_large_bottom_offset);
                }
                i3 = i7;
                i2 = i8;
                i = i9;
            } else if (k2 || t) {
                if (context == null || (resources = context.getResources()) == null) {
                    i4 = 0;
                } else {
                    i4 = resources.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_preview_landscape_margin_bottom_offset);
                }
                i = i4;
                i3 = 0;
                i2 = 0;
            } else {
                if (context == null || (resources3 = context.getResources()) == null) {
                    i5 = 0;
                } else {
                    i5 = resources3.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_preview_margin_top_offset);
                }
                if (context == null || (resources2 = context.getResources()) == null) {
                    i6 = 0;
                } else {
                    i6 = resources2.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_preview_margin_bottom_offset);
                }
                i2 = i5;
                i = i6;
                i3 = 0;
            }
            float f2 = (float) i3;
            RectF rectF2 = this.u;
            rectF2.set(rectF.left - f2, rectF.top - ((float) i2), rectF.right + f2, rectF.bottom + ((float) i));
            kg8.c("AiCompositionSection", 3, new mz(rectF, this, i3, i2, i));
            C0(new c.m(rectF2));
        }
    }

    public final void z0() {
        kz4 kz4;
        CropListAdapter cropListAdapter = this.E.c;
        if (cropListAdapter != null) {
            kz4 = cropListAdapter.z();
        } else {
            kz4 = null;
        }
        if (kz4 != null) {
            C0(c.f.f14989a);
            C0(new c.g(kz4.e, i0().d.b().getScaleX()));
            C0(new c.i(kz4.c, kz4.d, i0().d.b().getScaleX()));
            x0(kz4);
        }
    }
}
