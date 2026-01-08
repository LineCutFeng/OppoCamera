package com.oplus.gallery.photoeditor.editingvvm.eliminate;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.bf8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cok;
import com.oplus.aiunit.vision.cue;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.due;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.fa;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gub;
import com.oplus.aiunit.vision.h27;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.k9a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.rim;
import com.oplus.aiunit.vision.s27;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.t3o;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.u27;
import com.oplus.aiunit.vision.v17;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vkb;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w37;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.z07;
import com.oplus.aiunit.vision.zmi;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zte;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.business_lib.template.editor.widget.VerticalWrapperLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionBuilder;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateStateView;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.widget.ThickSizeView;
import com.oplus.gallery.photoeditor.widget.layout.AIWatermarkView;
import com.support.appcompat.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EliminateSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/v17;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEliminateSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateSection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1508:1\n1855#2,2:1509\n1855#2,2:1511\n1855#2,2:1513\n766#2:1520\n857#2,2:1521\n1549#2:1523\n1620#2,3:1524\n1#3:1515\n29#4:1516\n29#4:1518\n81#5:1517\n81#5:1519\n*S KotlinDebug\n*F\n+ 1 EliminateSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateSection\n*L\n326#1:1509,2\n338#1:1511,2\n578#1:1513,2\n1022#1:1520\n1022#1:1521,2\n1022#1:1523\n1022#1:1524,3\n760#1:1516\n948#1:1518\n760#1:1517\n948#1:1519\n*E\n"})
/* loaded from: classes10.dex */
public final class EliminateSection extends BaseEditingSection implements v17 {
    public static final doj g0 = new doj(EliminateSection.class);
    public int A;
    public int B;
    public COUISeekBar C;
    public EliminateStateView D;
    public u17.a E;
    public u17.a F;
    public PointF G;
    public COUIToolTips H;
    public View O;
    public EliminateInteractiveView P;
    public AnimatorSet Q;
    public ImageButton R;
    public AIWatermarkView S;
    public AlertDialog T;
    public gub<cue> U;
    public long V;
    public gmd<Unit> W;
    public gmd<Unit> X;
    public gmd<Unit> Y;
    public gmd<Unit> Z;
    public gmd<Unit> a0;
    public gmd<Unit> b0;
    public gmd<Unit> c0;
    public final List<Pair<String, Function1<?, Unit>>> f0;
    public boolean s;
    public ThickSizeView t;
    public EditorLinearListView u;
    public EliminateMenuAdapter v;
    public View w;
    public u17.a x;
    public AIEliminateEffectView y;
    public boolean z;
    public final boolean q = bq4.d("feature_is_support_ai_eliminate", false, false);
    public final boolean r = bq4.d("is_support_passers_eliminate", false, false);
    public final n d0 = new n(this);
    public final o e0 = new o(this);

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public final class a extends BaseEditingSection.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super();
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean b(float f, float f2, float f3, float f4) {
            int i = R$string.picture3d_editor_text_eliminate_interactive_suggestion_move;
            doj doj = EliminateSection.g0;
            EliminateSection eliminateSection = EliminateSection.this;
            EliminateInteractiveView eliminateInteractiveView = eliminateSection.P;
            if (eliminateInteractiveView != null) {
                eliminateInteractiveView.b(i);
            }
            if (eliminateSection.B0() != EliminateType.PASSERBY) {
                return false;
            }
            eliminateSection.M0();
            eliminateSection.c.e().postDelayed(new aql(eliminateSection, 6), 100);
            return false;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean e(float f, float f2) {
            EliminateSection eliminateSection = EliminateSection.this;
            if (eliminateSection.z) {
                eliminateSection.z = false;
                gmd<Unit> gmd = eliminateSection.a0;
                if (gmd != null) {
                    gmd.a(CompareTarget.RecoverEffect);
                }
                return true;
            }
            super.e(f, f2);
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean f(float f, float f2, float f3, float f4) {
            doj doj = EliminateSection.g0;
            EliminateSection eliminateSection = EliminateSection.this;
            if (eliminateSection.B0() == EliminateType.PASSERBY) {
                eliminateSection.C0(true);
            }
            this.f14685a = f4;
            return false;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean onDoubleTap() {
            doj doj = EliminateSection.g0;
            han.e(EliminateSection.this.j, "Preview/AnimationCommand", c.f.f14989a);
            return true;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection.a, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            EliminateSection eliminateSection = EliminateSection.this;
            eliminateSection.z = true;
            gmd<Unit> gmd = eliminateSection.a0;
            if (gmd != null) {
                gmd.a(CompareTarget.PreEffect);
            }
            return true;
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14802a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EliminateType.values().length];
            try {
                iArr[EliminateType.AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EliminateType.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EliminateType.PASSERBY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14802a = iArr;
            int[] iArr2 = new int[PasserbyState.values().length];
            try {
                iArr2[PasserbyState.DETECT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PasserbyState.DETECT_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PasserbyState.ERROR_LOW_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PasserbyState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PasserbyState.NOT_SUPPORT_IMAGE_SIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PasserbyState.ERROR_HIGH_TEMPERATURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PasserbyState.ERROR_UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PasserbyState.CONTENT_SENSITIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PasserbyState.DETECT_CANCEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PasserbyState.SHOW_LAYER.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PasserbyState.HIDE_LAYER.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PasserbyState.SHOW_TIPS.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PasserbyState.HIDE_TIPS.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            b = iArr2;
            int[] iArr3 = new int[EliminateState.values().length];
            try {
                iArr3[EliminateState.MAGIC_ELIMINATE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[EliminateState.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[EliminateState.ERROR_PROCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[EliminateState.FINAL_RESULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[EliminateState.LAYER_RECOGNIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[EliminateState.PRE_COMPLETE_RESULT.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[EliminateState.LAYER_RECOGNIZE_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[EliminateState.COMPLETING_PROGRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[EliminateState.RESULT_SAVED.ordinal()] = 9;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[EliminateState.ELIMINATE_BAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[EliminateState.WAIT_DETECT_INFO.ordinal()] = 11;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[EliminateState.PATH_INVALID.ordinal()] = 12;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[EliminateState.TIMEOUT.ordinal()] = 13;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[EliminateState.LOCAL_TIMEOUT.ordinal()] = 14;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[EliminateState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 15;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[EliminateState.ERROR_SERVICE_BUSY.ordinal()] = 16;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[EliminateState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 17;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[EliminateState.CONTENT_DOUBTFUL.ordinal()] = 18;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[EliminateState.ERROR_LOW_POWER.ordinal()] = 19;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[EliminateState.ERROR_HIGH_TEMPERATURE.ordinal()] = 20;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[EliminateState.ERROR_LOW_MEMORY.ordinal()] = 21;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[EliminateState.ERROR_POWER_SAVE_MODEL.ordinal()] = 22;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr3[EliminateState.ERROR_OVERLOAD.ordinal()] = 23;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr3[EliminateState.ERROR_REACH_DAY_LIMIT.ordinal()] = 24;
            } catch (NoSuchFieldError unused40) {
            }
            c = iArr3;
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            invoke(dVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            AIEliminateEffectView aIEliminateEffectView;
            Intrinsics.checkNotNullParameter(dVar, "it");
            if (!Intrinsics.areEqual(dVar, d.b.f14999a) && !Intrinsics.areEqual(dVar, d.c.f15000a) && Intrinsics.areEqual(dVar, d.a.f14998a) && (aIEliminateEffectView = this.this$0.y) != null) {
                kg8.i("AIEliminateEffectView", new com.oplus.gallery.photoeditor.editingvvm.eliminate.view.c(aIEliminateEffectView), 2);
                if (aIEliminateEffectView.r != AIEliminateEffectView.TouchingState.ROTATESCALING && aIEliminateEffectView.w) {
                    aIEliminateEffectView.w = false;
                    aIEliminateEffectView.M();
                    if (aIEliminateEffectView.v == EliminateType.PASSERBY) {
                        kg8.i("AIEliminateEffectView", fa.INSTANCE, 2);
                        aIEliminateEffectView.q();
                    }
                }
            }
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<w37, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(w37 w37) {
            invoke(w37);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r1v16. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View] */
        /* JADX WARN: Type inference failed for: r7v3, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r7v8 */
        /* JADX WARN: Type inference failed for: r0v31, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r0v32 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r0v61 */
        /* JADX WARNING: Unknown variable types count: 5 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.w37 r14) {
            /*
            // Method dump skipped, instructions count: 702
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.d.invoke(com.oplus.aiunit.vision.w37):void");
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<EliminateType, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EliminateType eliminateType) {
            invoke(eliminateType);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v16, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r0v17 */
        /* JADX WARN: Type inference failed for: r0v20, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r0v21 */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v23 */
        /* JADX WARN: Type inference failed for: r0v24 */
        /* JADX WARNING: Unknown variable types count: 3 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType r8) {
            /*
                r7 = this;
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection r7 = r7.this$0
                com.oplus.aiunit.vision.doj r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.g0
                r7.getClass()
                com.oplus.aiunit.vision.p27 r0 = new com.oplus.aiunit.vision.p27
                r0.<init>(r8)
                java.lang.String r1 = "EliminateSection"
                r2 = 3
                com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                int[] r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.b.f14802a
                int r1 = r8.ordinal()
                r0 = r0[r1]
                r1 = 1
                r3 = 0
                r4 = 8
                java.lang.String r5 = "pathPainter"
                r6 = 0
                if (r0 == r1) goto L_0x0074
                r1 = 2
                if (r0 == r1) goto L_0x004e
                if (r0 == r2) goto L_0x002f
                goto L_0x0099
            L_0x002f:
                com.coui.appcompat.seekbar.COUISeekBar r0 = r7.C
                if (r0 != 0) goto L_0x0034
                goto L_0x0037
            L_0x0034:
                r0.setVisibility(r4)
            L_0x0037:
                android.view.View r0 = r7.w
                if (r0 != 0) goto L_0x003f
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                r0 = r6
            L_0x003f:
                com.oplus.aiunit.vision.u17$a r1 = r7.F
                if (r1 != 0) goto L_0x0049
                java.lang.String r1 = "passerbyStrokeSize"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                goto L_0x004a
            L_0x0049:
                r6 = r1
            L_0x004a:
                r0.setStrokeSize(r6)
                goto L_0x0099
            L_0x004e:
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateStateView r0 = r7.D
                if (r0 == 0) goto L_0x0055
                r0.e()
            L_0x0055:
                com.coui.appcompat.seekbar.COUISeekBar r0 = r7.C
                if (r0 != 0) goto L_0x005a
                goto L_0x005d
            L_0x005a:
                r0.setVisibility(r3)
            L_0x005d:
                android.view.View r0 = r7.w
                if (r0 != 0) goto L_0x0065
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                r0 = r6
            L_0x0065:
                com.oplus.aiunit.vision.u17$a r1 = r7.x
                if (r1 != 0) goto L_0x006f
                java.lang.String r1 = "currStrokeSize"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                goto L_0x0070
            L_0x006f:
                r6 = r1
            L_0x0070:
                r0.setStrokeSize(r6)
                goto L_0x0099
            L_0x0074:
                com.coui.appcompat.seekbar.COUISeekBar r0 = r7.C
                if (r0 != 0) goto L_0x0079
                goto L_0x007c
            L_0x0079:
                r0.setVisibility(r4)
            L_0x007c:
                android.view.View r0 = r7.w
                if (r0 != 0) goto L_0x0084
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                r0 = r6
            L_0x0084:
                com.oplus.aiunit.vision.u17$a r1 = r7.E
                if (r1 != 0) goto L_0x008e
                java.lang.String r1 = "aiEliminateStrokeSize"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                goto L_0x008f
            L_0x008e:
                r6 = r1
            L_0x008f:
                r0.setStrokeSize(r6)
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateStateView r0 = r7.D
                if (r0 == 0) goto L_0x0099
                r0.d()
            L_0x0099:
                com.oplus.aiunit.vision.gub<com.oplus.aiunit.vision.cue> r0 = r7.U
                if (r0 == 0) goto L_0x00a0
                r0.a()
            L_0x00a0:
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r0 = r7.y
                if (r0 == 0) goto L_0x00a7
                r0.setType(r8)
            L_0x00a7:
                com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType.PASSERBY
                if (r8 == r0) goto L_0x00b2
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateStateView r8 = r7.D
                if (r8 == 0) goto L_0x00b2
                r7.C0(r3)
            L_0x00b2:
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView r7 = r7.P
                if (r7 == 0) goto L_0x00b9
                r7.a()
            L_0x00b9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.e.invoke(com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType):void");
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ EliminateStateView $eliminateStateView;
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EliminateSection eliminateSection, EliminateStateView eliminateStateView) {
            super(0);
            this.this$0 = eliminateSection;
            this.$eliminateStateView = eliminateStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            EliminateSection eliminateSection = this.this$0;
            doj doj = EliminateSection.g0;
            if (eliminateSection.B0() != EliminateType.PASSERBY) {
                this.$eliminateStateView.d();
            }
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            Intrinsics.checkNotNullParameter(ioa, "it");
            Pair<Integer, Integer> a2 = z07.a(ioa.getWidth(), ioa.getHeight());
            AIEliminateEffectView aIEliminateEffectView = this.this$0.y;
            if (aIEliminateEffectView != null) {
                aIEliminateEffectView.p(a2.getFirst().intValue(), a2.getSecond().intValue());
            }
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<List<? extends sl6>, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends sl6> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends sl6> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            EliminateSection eliminateSection = this.this$0;
            EliminateMenuAdapter eliminateMenuAdapter = eliminateSection.v;
            if (eliminateMenuAdapter != null) {
                eliminateMenuAdapter.O(list);
            }
            e9a m0 = eliminateSection.m0();
            if (m0 != null && m0.e() == R$id.strategy_specific_passerby_eliminate) {
                EliminateMenuAdapter eliminateMenuAdapter2 = eliminateSection.v;
                if (eliminateMenuAdapter2 != null) {
                    eliminateMenuAdapter2.L(2);
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(eliminateSection.c.X(), tfj.i(Dispatchers.INSTANCE), null, new s27(eliminateSection, null), 2, null);
                return;
            }
            EliminateMenuAdapter eliminateMenuAdapter3 = eliminateSection.v;
            if (eliminateMenuAdapter3 != null) {
                eliminateMenuAdapter3.L(0);
            }
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            AIWatermarkView aIWatermarkView = this.this$0.S;
            if (aIWatermarkView != null) {
                aIWatermarkView.setVisibility(z ? 0 : 4);
            }
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ u17 $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(u17 u17) {
            super(0);
            this.$path = u17;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPathEnd: " + this.$path;
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<cue, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cue cue) {
            invoke(cue);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r0v9, types: [android.view.View] */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARNING: Unknown variable types count: 2 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.cue r5) {
            /*
                r4 = this;
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection r4 = r4.this$0
                com.oplus.aiunit.vision.doj r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.g0
                r4.getClass()
                com.oplus.aiunit.vision.q27 r0 = new com.oplus.aiunit.vision.q27
                r0.<init>(r5)
                java.lang.String r1 = "EliminateSection"
                r2 = 3
                com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                com.oplus.aiunit.vision.gub<com.oplus.aiunit.vision.cue> r0 = r4.U
                if (r0 != 0) goto L_0x0029
                com.oplus.aiunit.vision.gub r0 = new com.oplus.aiunit.vision.gub
                com.oplus.aiunit.vision.m27 r1 = new com.oplus.aiunit.vision.m27
                r1.<init>(r4)
                r2 = 500(0x1f4, double:2.47E-321)
                r0.<init>(r2, r1)
                r4.U = r0
            L_0x0029:
                com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState r0 = r5.f2997a
                int[] r1 = com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.b.b
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 0
                java.util.List<java.lang.Integer> r2 = r5.c
                switch(r0) {
                    case 1: goto L_0x0080;
                    case 2: goto L_0x0078;
                    case 3: goto L_0x0078;
                    case 4: goto L_0x0078;
                    case 5: goto L_0x0078;
                    case 6: goto L_0x0078;
                    case 7: goto L_0x0078;
                    case 8: goto L_0x0078;
                    case 9: goto L_0x0078;
                    case 10: goto L_0x0065;
                    case 11: goto L_0x0052;
                    case 12: goto L_0x0040;
                    case 13: goto L_0x003b;
                    default: goto L_0x0039;
                }
            L_0x0039:
                goto L_0x00a7
            L_0x003b:
                r4.C0(r1)
                goto L_0x00a7
            L_0x0040:
                com.oplus.aiunit.vision.due r5 = r5.d
                if (r5 == 0) goto L_0x00a7
                android.graphics.PointF r0 = new android.graphics.PointF
                android.graphics.PointF r5 = r5.f3422a
                float r1 = r5.x
                float r5 = r5.y
                r0.<init>(r1, r5)
                r4.G = r0
                goto L_0x00a7
            L_0x0052:
                if (r2 == 0) goto L_0x0061
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r5 = r4.y
                if (r5 == 0) goto L_0x0061
                com.oplus.aiunit.vision.qca r5 = r5.getDetectEffect()
                if (r5 == 0) goto L_0x0061
                r5.d(r2)
            L_0x0061:
                r4.O0()
                goto L_0x00a7
            L_0x0065:
                if (r2 == 0) goto L_0x0074
                com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r5 = r4.y
                if (r5 == 0) goto L_0x0074
                com.oplus.aiunit.vision.qca r5 = r5.getDetectEffect()
                if (r5 == 0) goto L_0x0074
                r5.a(r2, r1)
            L_0x0074:
                r4.O0()
                goto L_0x00a7
            L_0x0078:
                com.oplus.aiunit.vision.gub<com.oplus.aiunit.vision.cue> r4 = r4.U
                if (r4 == 0) goto L_0x00a7
                r4.b(r5)
                goto L_0x00a7
            L_0x0080:
                android.view.View r0 = r4.w
                r2 = 0
                java.lang.String r3 = "pathPainter"
                if (r0 != 0) goto L_0x008b
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r0 = r2
            L_0x008b:
                r0.setTouchable(r1)
                android.view.View r0 = r4.w
                if (r0 != 0) goto L_0x0096
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                goto L_0x0097
            L_0x0096:
                r2 = r0
            L_0x0097:
                r2.k()
                com.oplus.aiunit.vision.gub<com.oplus.aiunit.vision.cue> r0 = r4.U
                if (r0 == 0) goto L_0x00a1
                r0.d(r5)
            L_0x00a1:
                long r0 = java.lang.System.currentTimeMillis()
                r4.V = r0
            L_0x00a7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.k.invoke(com.oplus.aiunit.vision.cue):void");
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<due, Unit> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(EliminateSection eliminateSection) {
            super(1);
            this.this$0 = eliminateSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(due due) {
            invoke(due);
            return Unit.INSTANCE;
        }

        public final void invoke(due due) {
            Intrinsics.checkNotNullParameter(due, "it");
            EliminateSection eliminateSection = this.this$0;
            PointF pointF = due.f3422a;
            eliminateSection.G = new PointF(pointF.x, pointF.y);
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ EliminateSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(EliminateSection eliminateSection) {
            super(0);
            this.this$0 = eliminateSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showPasserbyTipsIfNeed], passerbyTips = " + this.this$0.H;
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class n implements COUISeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EliminateSection f14803a;

        public n(EliminateSection eliminateSection) {
            this.f14803a = eliminateSection;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [com.oplus.aiunit.vision.m9a] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onProgressChanged(com.coui.appcompat.seekbar.COUISeekBar r4, int r5, boolean r6) {
            /*
                r3 = this;
                java.lang.String r6 = "couiSeekBar"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r6)
                com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection r3 = r3.f14803a
                int r4 = r3.B
                float r6 = (float) r4
                int r0 = r3.A
                int r0 = r0 - r4
                int r0 = r0 * r5
                float r4 = (float) r0
                com.coui.appcompat.seekbar.COUISeekBar r0 = r3.C
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r0 = r0.getMax()
                float r0 = (float) r0
                float r4 = r4 / r0
                float r4 = r4 + r6
                com.oplus.aiunit.vision.u17$a r6 = r3.x
                java.lang.String r0 = "currStrokeSize"
                r1 = 0
                if (r6 != 0) goto L_0x0026
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r6 = r1
            L_0x0026:
                int r2 = (int) r4
                r6.b = r2
                com.oplus.aiunit.vision.u17$a r6 = r3.x
                if (r6 != 0) goto L_0x0031
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r6 = r1
            L_0x0031:
                r6.f10611a = r5
                android.view.View r5 = r3.w
                if (r5 != 0) goto L_0x003d
                java.lang.String r5 = "pathPainter"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                r5 = r1
            L_0x003d:
                com.oplus.aiunit.vision.u17$a r6 = r3.x
                if (r6 != 0) goto L_0x0045
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                goto L_0x0046
            L_0x0045:
                r1 = r6
            L_0x0046:
                r5.setStrokeSize(r1)
                com.oplus.gallery.photoeditor.widget.ThickSizeView r3 = r3.t
                if (r3 == 0) goto L_0x0053
                r5 = 1073741824(0x40000000, float:2.0)
                float r4 = r4 / r5
                r3.setSize(r4)
            L_0x0053:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.n.onProgressChanged(com.coui.appcompat.seekbar.COUISeekBar, int, boolean):void");
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "bubbleSeekBar");
            EliminateSection eliminateSection = this.f14803a;
            ThickSizeView thickSizeView = eliminateSection.t;
            if (thickSizeView != null) {
                COUISeekBar cOUISeekBar2 = eliminateSection.C;
                Intrinsics.checkNotNull(cOUISeekBar2);
                int progress = cOUISeekBar2.getProgress();
                int i = eliminateSection.B;
                float f = (float) i;
                COUISeekBar cOUISeekBar3 = eliminateSection.C;
                Intrinsics.checkNotNull(cOUISeekBar3);
                thickSizeView.setSize(((((float) ((eliminateSection.A - i) * progress)) / ((float) cOUISeekBar3.getMax())) + f) / 2.0f);
            }
            ThickSizeView thickSizeView2 = eliminateSection.t;
            if (thickSizeView2 != null) {
                thickSizeView2.getMainHandler().sendEmptyMessage(2);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "bubbleSeekBar");
            ThickSizeView thickSizeView = this.f14803a.t;
            if (thickSizeView != null) {
                thickSizeView.w();
            }
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class o implements BaseRecyclerAdapter.a<sl6> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EliminateSection f14804a;

        public o(EliminateSection eliminateSection) {
            this.f14804a = eliminateSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            gmd<Unit> gmd = this.f14804a.W;
            if (gmd != null) {
                gmd.a(Integer.valueOf(view.getId()));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* compiled from: EliminateSection.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasPasserby;
        final /* synthetic */ boolean $isDetectResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z, boolean z2) {
            super(0);
            this.$hasPasserby = z;
            this.$isDetectResult = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePasserbyStateView] hasPasserby:" + this.$hasPasserby + ", isDetectResult：" + this.$isDetectResult;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EliminateSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        h hVar = new h(this);
        this.f0 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("PreviewVM/PreviewAnimationState", new c(this)), TuplesKt.to("EliminateVM/EliminateMenu", hVar), TuplesKt.to("EliminateVM/EliminateType", new e(this)), TuplesKt.to("OperatingVM/ModifyState", new i(this)), TuplesKt.to("EliminateVM/EliminateStatus", new d(this)), TuplesKt.to("EliminateVM/PasserbyStatus", new k(this)), TuplesKt.to("EliminateVM/PasserbyTips", new l(this)), TuplesKt.to("Pipeline/MainTexture", new g(this))});
    }

    public static final void x0(EliminateSection eliminateSection, PasserbyState passerbyState) {
        eliminateSection.getClass();
        switch (b.b[passerbyState.ordinal()]) {
            case 3:
                kim.c(R$string.picture3d_editor_text_eliminate_unsupport_because_low_memory);
                return;
            case 4:
                kim.c(R$string.picture3d_editor_text_eliminate_passerby_recognize_network_error);
                return;
            case 5:
                kim.c(R$string.picture3d_editor_text_eliminate_passerby_recognize_image_ratio_error);
                return;
            case 6:
                kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_height_temperate);
                return;
            case 7:
                kim.c(R$string.picture3d_editor_text_eliminate_passerby_recognize_unknown_error);
                return;
            case 8:
                eliminateSection.J0();
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.view.View] */
    /* JADX WARNING: Unknown variable types count: 3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void y0(com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection r6, com.oplus.aiunit.vision.cue r7, boolean r8) {
        /*
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r0 = r6.y
            if (r0 == 0) goto L_0x00b0
            com.oplus.aiunit.vision.qca r0 = r0.getDetectEffect()
            if (r0 != 0) goto L_0x000c
            goto L_0x00b0
        L_0x000c:
            com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState r1 = r7.f2997a
            int[] r2 = com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.b.b
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 0
            java.lang.String r3 = "EliminateSection"
            java.lang.String r4 = "pathPainter"
            switch(r1) {
                case 2: goto L_0x0037;
                case 3: goto L_0x0020;
                case 4: goto L_0x0020;
                case 5: goto L_0x0020;
                case 6: goto L_0x0020;
                case 7: goto L_0x0020;
                case 8: goto L_0x0020;
                case 9: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x00b0
        L_0x0020:
            com.oplus.aiunit.vision.t27 r8 = new com.oplus.aiunit.vision.t27
            r8.<init>(r7)
            r7 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r7, r8)
            android.view.View r6 = r6.w
            if (r6 != 0) goto L_0x0031
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L_0x0032
        L_0x0031:
            r2 = r6
        L_0x0032:
            r2.k()
            goto L_0x00b0
        L_0x0037:
            com.oplus.aiunit.vision.zte r7 = r7.b
            if (r7 != 0) goto L_0x0043
            java.lang.String r6 = "updatePasserbyDetectEffect layers is null!"
            com.oplus.aiunit.vision.kg8.o(r3, r6, r2)
            goto L_0x00b0
        L_0x0043:
            java.util.List<com.oplus.aiunit.vision.vkb> r1 = r7.c
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r5 = 1
            r3 = r3 ^ r5
            if (r3 == 0) goto L_0x00a4
            boolean r3 = r7.f13133a
            if (r3 == 0) goto L_0x008e
            android.graphics.Bitmap r7 = r7.b
            if (r7 == 0) goto L_0x005f
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r2 = r6.y
            if (r2 == 0) goto L_0x005f
            r2.setAllLayerMaskBitmap(r7)
        L_0x005f:
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r6 = r6.y
            if (r6 == 0) goto L_0x0066
            r6.setLayerInfo(r1)
        L_0x0066:
            if (r8 == 0) goto L_0x007c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.oplus.aiunit.vision.g27 r7 = new com.oplus.aiunit.vision.g27
            r7.<init>(r5, r6)
            r1.forEach(r7)
            r0.d(r6)
            r0.b()
            goto L_0x00b0
        L_0x007c:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.oplus.aiunit.vision.g27 r7 = new com.oplus.aiunit.vision.g27
            r8 = 0
            r7.<init>(r8, r6)
            r1.forEach(r7)
            r0.a(r6, r5)
            goto L_0x00b0
        L_0x008e:
            if (r8 == 0) goto L_0x009c
            android.view.View r7 = r6.w
            if (r7 != 0) goto L_0x0098
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L_0x0099
        L_0x0098:
            r2 = r7
        L_0x0099:
            r2.k()
        L_0x009c:
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView r6 = r6.y
            if (r6 == 0) goto L_0x00b0
            r6.setLayerInfo(r1)
            goto L_0x00b0
        L_0x00a4:
            android.view.View r6 = r6.w
            if (r6 != 0) goto L_0x00ac
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L_0x00ad
        L_0x00ac:
            r2 = r6
        L_0x00ad:
            r2.k()
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.y0(com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection, com.oplus.aiunit.vision.cue, boolean):void");
    }

    public static final void z0(EliminateSection eliminateSection, cue cue) {
        eliminateSection.getClass();
        switch (b.b[cue.f2997a.ordinal()]) {
            case 2:
                eliminateSection.M0();
                eliminateSection.G0();
                eliminateSection.N0(true);
                eliminateSection.O0();
                kg8.c("EliminateSection", 3, new u27(System.currentTimeMillis() - eliminateSection.V));
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                eliminateSection.N0(true);
                return;
            case 9:
                EliminateStateView eliminateStateView = eliminateSection.D;
                if (eliminateStateView != null) {
                    eliminateStateView.d();
                }
                eliminateSection.N0(true);
                return;
            default:
                return;
        }
    }

    public final void A0() {
        int i2;
        ala<EditingFragment, EditingVM> ala = this.c;
        Context context = ala.Y().getContext();
        if (context != null && this.D == null) {
            boolean t = kw6.t(ala.Y().k());
            Context requireContext = ala.Y().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            boolean k2 = ogj.k(requireContext);
            if (t || k2) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                i2 = context2.getResources().getDimensionPixelSize(R$dimen.picture3d_progress_capsule_width);
            } else {
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                int i3 = context3.getResources().getDisplayMetrics().widthPixels;
                Context context4 = zt4.f13129a;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context4 = null;
                }
                i2 = Math.min(i3, context4.getResources().getDisplayMetrics().heightPixels);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, -2);
            layoutParams.addRule(14);
            EliminateStateView eliminateStateView = new EliminateStateView(context, null);
            this.D = eliminateStateView;
            eliminateStateView.setVisibility(4);
            eliminateStateView.setLayoutParams(layoutParams);
            f0(eliminateStateView, null);
            eliminateStateView.setActionNextClickListener(new h27(0, eliminateStateView, this));
            eliminateStateView.setOnProgressFinishListener(new f(this, eliminateStateView));
        }
    }

    public final EliminateType B0() {
        EliminateType eliminateType = (EliminateType) han.b(this.j, "EliminateVM/EliminateType");
        if (eliminateType == null) {
            return EliminateType.AI;
        }
        return eliminateType;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_eliminate_pen_toolbar_landscape;
        }
        return R$layout.picture3d_editor_eliminate_pen_toolbar;
    }

    public final void C0(boolean z) {
        kg8.e("EliminateSection", "[hidePasserbyTips]", null);
        COUIToolTips cOUIToolTips = this.H;
        if (cOUIToolTips == null) {
            return;
        }
        if (z) {
            cOUIToolTips.dismissImmediately();
        } else {
            cOUIToolTips.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, android.graphics.PointF] */
    public final void D0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context = this.c.Y().getContext();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                try {
                    yla.V2();
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            this.G = th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.oplus.aiunit.vision.m9a] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E0(com.oplus.aiunit.vision.w37 r8) {
        /*
            r7 = this;
            com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState r8 = r8.f11539a
            com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState.ELIMINATE_BAN
            if (r8 == r0) goto L_0x0007
            return
        L_0x0007:
            java.lang.String r8 = "eliminate_banned_count"
            r0 = 0
            long r0 = com.oplus.aiunit.vision.bq4.g(r8, r0)
            com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r8 = r7.c
            com.oplus.gallery.photoeditor.EditingFragment r8 = r8.Y()
            android.content.Context r8 = r8.getContext()
            r2 = 1
            if (r8 != 0) goto L_0x001d
            goto L_0x0082
        L_0x001d:
            androidx.appcompat.app.AlertDialog r3 = r7.T
            if (r3 != 0) goto L_0x0074
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r3 = new com.coui.appcompat.dialog.COUIAlertDialogBuilder
            int r4 = com.support.appcompat.R$style.Theme_COUI_Dark_Yellow
            int r5 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning
            r3.<init>(r8, r4, r5)
            int r4 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_banned_use_dialog_title
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r3 = r3.mo84setTitle(r4)
            r4 = 6
            java.lang.String r5 = "is_region_cn"
            r6 = 0
            boolean r4 = com.oplus.aiunit.vision.bq4.e(r5, r6, r4)
            java.lang.String r5 = "getString(...)"
            if (r4 == 0) goto L_0x0056
            java.lang.String r0 = com.oplus.aiunit.vision.uam.a(r0)
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            int r1 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_banned_use_dialog_content
            java.lang.String r8 = r8.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "format(...)"
            java.lang.String r8 = com.oplus.aiunit.vision.gg8.b(r0, r2, r8, r1)
            goto L_0x005f
        L_0x0056:
            int r0 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea
            java.lang.String r8 = r8.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r5)
        L_0x005f:
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r8 = r3.setMessage(r8)
            int r0 = com.oplus.gallery.basebiz.R$string.common_ok
            com.oplus.aiunit.vision.i27 r1 = new com.oplus.aiunit.vision.i27
            r1.<init>()
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r8 = r8.setPositiveButton(r0, r1)
            androidx.appcompat.app.AlertDialog r8 = r8.create()
            r7.T = r8
        L_0x0074:
            androidx.appcompat.app.AlertDialog r8 = r7.T
            if (r8 == 0) goto L_0x007b
            com.oplus.aiunit.vision.lh2.f(r8)
        L_0x007b:
            androidx.appcompat.app.AlertDialog r8 = r7.T
            if (r8 == 0) goto L_0x0082
            r8.show()
        L_0x0082:
            r7.N0(r2)
            r7.H0(r2)
            r7.O0()
            com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType r8 = r7.B0()
            com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType.PASSERBY
            if (r8 == r0) goto L_0x00a0
            android.view.View r8 = r7.w
            if (r8 != 0) goto L_0x009d
            java.lang.String r8 = "pathPainter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r8 = 0
        L_0x009d:
            r8.k()
        L_0x00a0:
            com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType r8 = r7.B0()
            com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType r0 = com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType.MANUAL
            if (r8 != r0) goto L_0x00ab
            r7.P0(r2)
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.E0(com.oplus.aiunit.vision.w37):void");
    }

    @Override // com.oplus.aiunit.vision.v17
    public final void F() {
        H0(false);
        EliminateStateView eliminateStateView = this.D;
        if (eliminateStateView != null) {
            eliminateStateView.d();
        }
        P0(false);
    }

    public final void F0() {
        Context context = this.c.Y().getContext();
        if (context != null) {
            new EliminateIntroductionBuilder(context, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning).show();
        }
    }

    public final void G0() {
        boolean z;
        PointF pointF = this.G;
        if (pointF != null && B0() == EliminateType.PASSERBY) {
            COUIToolTips cOUIToolTips = this.H;
            if (cOUIToolTips == null || !cOUIToolTips.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.e("EliminateSection", "[showPasserbyTipsIfNeed] unnecessary show tips because tips is showing", null);
                return;
            }
            ala<EditingFragment, EditingVM> ala = this.c;
            Context context = ala.Y().getContext();
            if (context != null) {
                View view = this.O;
                if (view == null) {
                    view = new View(context);
                    f0(view, null);
                    view.setVisibility(4);
                    this.O = view;
                }
                kg8.c("EliminateSection", 3, new m(this));
                RectF a2 = i0().e.a();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = 1;
                marginLayoutParams.height = 1;
                int height = (int) ((a2.height() * pointF.y) + a2.top);
                int width = (int) ((a2.width() * pointF.x) + a2.left);
                if (height < 0 || width < 0 || height > ala.e().getHeight() || width > ala.e().getWidth()) {
                    kg8.e("EliminateSection", "[showPasserbyTipsIfNeed] passerby is hided, don't show tips", null);
                    return;
                }
                marginLayoutParams.topMargin = height;
                marginLayoutParams.leftMargin = width;
                view.setLayoutParams(marginLayoutParams);
                if (this.H == null) {
                    COUIToolTips cOUIToolTips2 = new COUIToolTips(context);
                    cOUIToolTips2.setContent(context.getString(R$string.picture3d_editor_text_eliminate_passerby_tips));
                    cOUIToolTips2.setOnCloseIconClickListener(new cok(this));
                    this.H = cOUIToolTips2;
                }
                s0(new rim(this, 3));
            }
        }
    }

    public final void H0(boolean z) {
        Float f2;
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            EditorLinearListView editorLinearListView = this.u;
            if (editorLinearListView != null) {
                f2 = Float.valueOf(editorLinearListView.getAlpha());
            } else {
                f2 = null;
            }
            if (Intrinsics.areEqual(f2, 1.0f)) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        COUIEaseInterpolator cOUIEaseInterpolator = new COUIEaseInterpolator();
        for (View view : CollectionsKt.listOf((Object[]) new View[]{this.u, this.R, this.S})) {
            arrayList.add(nd6.a(view, z, 200, cOUIEaseInterpolator, 0));
        }
        this.Q = nd6.f(arrayList, null);
    }

    @Override // com.oplus.aiunit.vision.v17
    public final void I() {
        H0(true);
        P0(true);
        O0();
    }

    public final void I0(int i2, List list) {
        k9a eliminateEffect;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((vkb) it.next()).f11305a));
            }
            AIEliminateEffectView aIEliminateEffectView = this.y;
            if (aIEliminateEffectView != null && (eliminateEffect = aIEliminateEffectView.getEliminateEffect()) != null) {
                eliminateEffect.c(i2, arrayList);
            }
        }
    }

    public final void J0() {
        GalleryApplication galleryApplication;
        Context context = this.c.Y().getContext();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(h7a.class);
            }
            h7a h7a = (h7a) autoCloseable;
            boolean z = false;
            if (h7a != null) {
                z = Intrinsics.areEqual(h7a.l6("is_region_cn", false), Boolean.TRUE);
            }
            if (z) {
                kim.c(R$string.picture3d_editor_text_eliminate_refuse_to_eliminate);
            } else {
                kim.c(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
            }
        }
    }

    public final void K0(w37 w37) {
        int i2 = b.c[w37.f11539a.ordinal()];
        if (i2 != 3) {
            switch (i2) {
                case 13:
                    kim.c(vb.b(R$string.picture3d_editor_text_error_because_network_is_bad));
                    return;
                case 14:
                    kim.c(R$string.picture3d_editor_text_eliminate_retry_because_eliminate_fail);
                    return;
                case 15:
                    kim.c(vb.b(R$string.picture3d_editor_text_eliminate_toast_eliminate_fail_network));
                    return;
                case 16:
                    kim.c(R$string.picture3d_aiidphoto_dialog_service_busy_title);
                    return;
                case 17:
                    J0();
                    return;
                case 18:
                    if (bq4.e("is_region_cn", false, 6)) {
                        kim.e(R$string.picture3d_editor_text_eliminate_doubtful);
                        return;
                    } else {
                        kim.e(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                        return;
                    }
                case 19:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_low_battery);
                    return;
                case 20:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_height_temperate);
                    return;
                case 21:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_low_memory);
                    return;
                case 22:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_power_save_model);
                    return;
                case 23:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_overload);
                    return;
                case 24:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_reach_limit_for_the_day);
                    return;
                default:
                    return;
            }
        } else {
            kim.c(R$string.picture3d_editor_text_eliminate_retry_because_eliminate_fail);
        }
    }

    public final void L0() {
        EliminateInteractiveView eliminateInteractiveView = this.P;
        if (eliminateInteractiveView == null) {
            kg8.e("EliminateSection", "[updateEliminateInteractiveViewPosition] mInteractiveView is null", null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = eliminateInteractiveView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (kw6.t(this.c.Y().k())) {
            layoutParams2.addRule(0, R$id.toolbar_container);
        } else {
            layoutParams2.removeRule(0);
        }
        eliminateInteractiveView.setLayoutParams(layoutParams2);
    }

    public final void M0() {
        Resources resources;
        int i2;
        A0();
        ala<EditingFragment, EditingVM> ala = this.c;
        Context context = ala.Y().getContext();
        if (context != null) {
            resources = context.getResources();
        } else {
            resources = null;
        }
        if (resources != null) {
            boolean t = kw6.t(ala.Y().k());
            EliminateStateView eliminateStateView = this.D;
            Intrinsics.checkNotNull(eliminateStateView);
            ViewGroup.LayoutParams layoutParams = eliminateStateView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (t) {
                Rect rect = new Rect();
                ((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).getGlobalVisibleRect(rect);
                int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_state_layout_margin_bottom);
                EliminateStateView eliminateStateView2 = this.D;
                Intrinsics.checkNotNull(eliminateStateView2);
                i2 = rect.top - (eliminateStateView2.getLayoutHeight() + dimensionPixelSize);
                layoutParams2.removeRule(14);
                layoutParams2.leftMargin = ((int) i0().i.centerX()) - (layoutParams2.width / 2);
                layoutParams2.addRule(9);
            } else {
                Rect rect2 = new Rect();
                EditorLinearListView editorLinearListView = this.u;
                if (editorLinearListView != null) {
                    editorLinearListView.getGlobalVisibleRect(rect2);
                }
                int i3 = rect2.top;
                EliminateStateView eliminateStateView3 = this.D;
                Intrinsics.checkNotNull(eliminateStateView3);
                i2 = (i3 - eliminateStateView3.getLayoutHeight()) - resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_state_layout_margin_list_view);
                layoutParams2.leftMargin = 0;
                layoutParams2.addRule(14);
                layoutParams2.removeRule(9);
            }
            layoutParams2.topMargin = i2;
            EliminateStateView eliminateStateView4 = this.D;
            if (eliminateStateView4 != null) {
                eliminateStateView4.setLayoutParams(layoutParams2);
            }
            EliminateStateView eliminateStateView5 = this.D;
            if (eliminateStateView5 != null) {
                eliminateStateView5.bringToFront();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.m9a] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N0(boolean r2) {
        /*
            r1 = this;
            android.view.View r0 = r1.w
            if (r0 != 0) goto L_0x000a
            java.lang.String r0 = "pathPainter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L_0x000a:
            r0.setTouchable(r2)
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r0 = r1.u
            if (r0 == 0) goto L_0x0014
            r0.setEnabled(r2)
        L_0x0014:
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView r0 = r1.P
            if (r0 != 0) goto L_0x0019
            goto L_0x001c
        L_0x0019:
            r0.setTipsButtonEnable(r2)
        L_0x001c:
            com.coui.appcompat.seekbar.COUISeekBar r0 = r1.C
            if (r0 != 0) goto L_0x0021
            goto L_0x0024
        L_0x0021:
            r0.setEnabled(r2)
        L_0x0024:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.oplus.aiunit.vision.vpa r1 = r1.j
            java.lang.String r0 = "EliminateVM/OperationState"
            com.oplus.aiunit.vision.han.e(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.N0(boolean):void");
    }

    public final void O0() {
        zte zte;
        EliminateStateView eliminateStateView = this.D;
        if (eliminateStateView == null) {
            kg8.K("EliminateSection", "[updatePasserbyStateView] can't update because eliminateStateView is null", null);
        } else if (B0() != EliminateType.PASSERBY) {
            kg8.e("EliminateSection", "[updatePasserbyStateView] current eliminateType isn't passerby", null);
        } else {
            cue cue = (cue) han.b(this.j, "EliminateVM/PasserbyStatus");
            if (cue == null || (zte = cue.b) == null) {
                kg8.K("EliminateSection", "[updatePasserbyStateView] passerbyLayers is null", null);
                return;
            }
            boolean z = zte.f13133a;
            boolean z2 = cue.e;
            kg8.c("EliminateSection", 3, new p(z, z2));
            if (z) {
                eliminateStateView.g();
                eliminateStateView.p();
            } else if (!z2 || z) {
                eliminateStateView.d();
            } else {
                eliminateStateView.g();
                eliminateStateView.r();
            }
        }
    }

    public final void P0(boolean z) {
        EliminateStateView eliminateStateView;
        Float f2;
        if (z) {
            COUISeekBar cOUISeekBar = this.C;
            if (cOUISeekBar != null) {
                f2 = Float.valueOf(cOUISeekBar.getAlpha());
            } else {
                f2 = null;
            }
            if (Intrinsics.areEqual(f2, 1.0f)) {
                return;
            }
        }
        if (B0() == EliminateType.MANUAL) {
            if (z && (eliminateStateView = this.D) != null) {
                eliminateStateView.e();
            }
            nd6.e(this.C, z, 200, null);
        }
    }

    public final void Q0(boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        boolean z2;
        AIWatermarkView aIWatermarkView = this.S;
        if (aIWatermarkView != null) {
            ViewGroup.LayoutParams layoutParams2 = aIWatermarkView.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                kg8.l("EliminateSection", 3, "[updateWatermarkViewRule] error, can't find layoutParams", null);
                return;
            }
            ala<EditingFragment, EditingVM> ala = this.c;
            if (ala.Y().k().g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                z2 = true;
            } else {
                z2 = false;
            }
            BaseActivity baseActivity = this.f;
            if (z || z2) {
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height_landscape);
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height);
                layoutParams.bottomMargin = -((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).getPaddingTop();
            }
            aIWatermarkView.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.v17
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Y(com.oplus.aiunit.vision.u17 r4) {
        /*
            r3 = this;
            com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection$j r0 = new com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection$j
            r0.<init>(r4)
            r1 = 3
            java.lang.String r2 = "EliminateSection"
            com.oplus.aiunit.vision.kg8.c(r2, r1, r0)
            r0 = 0
            if (r4 != 0) goto L_0x0014
            java.lang.String r3 = "onPathEnd path is null"
            com.oplus.aiunit.vision.kg8.K(r2, r3, r0)
            return
        L_0x0014:
            android.view.View r1 = r3.w
            if (r1 != 0) goto L_0x001e
            java.lang.String r1 = "pathPainter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L_0x001f
        L_0x001e:
            r0 = r1
        L_0x001f:
            r1 = 0
            r0.setTouchable(r1)
            com.oplus.aiunit.vision.gmd<kotlin.Unit> r3 = r3.X
            if (r3 == 0) goto L_0x0031
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.Object r3 = r3.a(r4)
            kotlin.Unit r3 = (kotlin.Unit) r3
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.Y(com.oplus.aiunit.vision.u17):void");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        ViewGroup viewGroup;
        VerticalWrapperLayout verticalWrapperLayout;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        EliminateStateView eliminateStateView = this.D;
        boolean z = false;
        if (eliminateStateView != null && eliminateStateView.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            s0(new s3o(this, 8));
        }
        s0(new t3o(this, 4));
        boolean t = kw6.t(pd6.f8441a);
        if (t != this.s) {
            this.s = t;
            if (this.q) {
                Q0(t);
            }
        }
        int i3 = kw6.i(pd6.f8441a);
        ViewGroup viewGroup2 = this.e;
        if (!(viewGroup2 == null || (verticalWrapperLayout = (VerticalWrapperLayout) viewGroup2.findViewById(R$id.seekBar_layout)) == null)) {
            verticalWrapperLayout.setOrientation(i3);
        }
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            viewGroup = (ViewGroup) viewGroup3.findViewById(R$id.toolbar_layout);
        } else {
            viewGroup = null;
        }
        a96.a(viewGroup, this.u, pd6.f8441a);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        if (this.q) {
            return R$dimen.picture3d_ai_eliminate_container_bar_height;
        }
        return R$dimen.picture3d_bottom_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        if (this.q) {
            return R$dimen.picture3d_editor_ai_eliminate_toolbar_width_landscape;
        }
        return R$dimen.picture3d_editor_eliminate_pen_toolbar_width_landscape;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v17. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection, com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, java.lang.Object, com.oplus.aiunit.vision.v17] */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.oplus.aiunit.vision.m9a] */
    /* JADX WARN: Type inference failed for: r1v52, types: [com.oplus.aiunit.vision.m9a] */
    /* JADX WARN: Type inference failed for: r1v54, types: [com.oplus.aiunit.vision.m9a] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARNING: Unknown variable types count: 3 */
    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate() {
        /*
        // Method dump skipped, instructions count: 771
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection.onCreate():void");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        vpa vpa;
        super.onDestroy();
        zmi.a(this.c.Y().getActivity(), 0.0f);
        Iterator<T> it = this.f0.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            vpa = this.j;
            if (!hasNext) {
                break;
            }
            Pair pair = (Pair) it.next();
            vpa.h((String) pair.component1(), (Function1) pair.component2());
        }
        han.s(vpa, "EliminateVM/MenuClick", this.W);
        han.s(vpa, "EliminateVM/RequestEliminate", this.X);
        han.s(vpa, "EliminateVM/CancelEliminate", this.Y);
        han.s(vpa, "EliminateVM/EliminateAllPasserby", this.Z);
        han.s(vpa, "OperatingVM/CompareTarget", this.a0);
        han.s(vpa, "EliminateVM/CompleteStart", this.b0);
        han.s(vpa, "EliminateVM/CompleteEnd", this.c0);
        AIEliminateEffectView aIEliminateEffectView = this.y;
        if (aIEliminateEffectView != null) {
            aIEliminateEffectView.e();
            aIEliminateEffectView.k();
            aIEliminateEffectView.u = null;
            aIEliminateEffectView.setEliminateListener(null);
            aIEliminateEffectView.t = null;
            aIEliminateEffectView.setDetectListener(null);
            aIEliminateEffectView.setEliminatePathListener(null);
            aIEliminateEffectView.i = null;
        }
        s0(new bf8(this, 6));
        EliminateStateView eliminateStateView = this.D;
        if (eliminateStateView != null) {
            u0(eliminateStateView);
        }
        EliminateInteractiveView eliminateInteractiveView = this.P;
        if (eliminateInteractiveView != null) {
            u0(eliminateInteractiveView);
        }
        AIWatermarkView aIWatermarkView = this.S;
        if (aIWatermarkView != null) {
            u0(aIWatermarkView);
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.removeView(aIWatermarkView);
            }
            this.S = null;
        }
        C0(true);
        View view = this.O;
        if (view != null) {
            u0(view);
        }
        gub<cue> gub = this.U;
        if (gub != null) {
            gub.a();
        }
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void onWindowFocusChanged(boolean z) {
        han.e(this.j, "EliminateVM/WindowFocusChanged", Boolean.valueOf(z));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.seekBar_layout), Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.eliminate_horizontal_list)});
    }
}
