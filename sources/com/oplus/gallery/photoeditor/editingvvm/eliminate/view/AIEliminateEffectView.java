package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.bm9;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.f53;
import com.oplus.aiunit.vision.fa;
import com.oplus.aiunit.vision.iy0;
import com.oplus.aiunit.vision.j3a;
import com.oplus.aiunit.vision.jsb;
import com.oplus.aiunit.vision.jy8;
import com.oplus.aiunit.vision.k9a;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l9e;
import com.oplus.aiunit.vision.m9a;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.n42;
import com.oplus.aiunit.vision.qca;
import com.oplus.aiunit.vision.r07;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.ukb;
import com.oplus.aiunit.vision.v17;
import com.oplus.aiunit.vision.vkb;
import com.oplus.aiunit.vision.y5i;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateEffectView.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004NOPQB\u001d\b\u0007\u0012\u0006\u0010I\u001a\u00020H\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bL\u0010MJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u0014\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0006\u0010\u0016\u001a\u00020\u0015J\u0012\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u001aH\u0016R\u001b\u0010!\u001a\u00020\u001c8FX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8FX\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010G\u001a\u0004\u0018\u00010D8BX\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006R"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView;", "Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEffectView;", "Lcom/oplus/aiunit/vision/l9e;", "Lcom/oplus/aiunit/vision/m9a;", "Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/EliminateType;", "type", "", "setType", "Lcom/oplus/aiunit/vision/mth;", "previewAnimationProperties", "setAnimationProperties", "Landroid/graphics/Bitmap;", "mask", "setAllLayerMaskBitmap", "", "Lcom/oplus/aiunit/vision/vkb;", "layers", "setLayerInfo", "Lcom/oplus/aiunit/vision/u17$a;", "strokeSize", "setStrokeSize", "Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$EliminateAnimationState;", "getAnimationState", "Lcom/oplus/aiunit/vision/v17;", "listener", "setEliminatePathListener", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2$a;", "setSimpleGestureListener", "Lcom/oplus/aiunit/vision/qca;", "e", "Lkotlin/Lazy;", "getDetectEffect", "()Lcom/oplus/aiunit/vision/qca;", "detectEffect", "Lcom/oplus/aiunit/vision/k9a;", "f", "getEliminateEffect", "()Lcom/oplus/aiunit/vision/k9a;", "eliminateEffect", "", "n", "getTouchSlop", "()I", "touchSlop", "", "q", "Z", "getTouchable", "()Z", "setTouchable", "(Z)V", "touchable", "Lcom/oplus/aiunit/vision/ukb;", "t", "Lcom/oplus/aiunit/vision/ukb;", "getLayerDetectEffectListener", "()Lcom/oplus/aiunit/vision/ukb;", "setLayerDetectEffectListener", "(Lcom/oplus/aiunit/vision/ukb;)V", "layerDetectEffectListener", "Lcom/oplus/aiunit/vision/r07;", "u", "Lcom/oplus/aiunit/vision/r07;", "getEliminateEffectListener", "()Lcom/oplus/aiunit/vision/r07;", "setEliminateEffectListener", "(Lcom/oplus/aiunit/vision/r07;)V", "eliminateEffectListener", "Landroid/graphics/RectF;", "getDrawOutbound", "()Landroid/graphics/RectF;", "drawOutbound", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "EliminateAnimationState", com.baidu.mapauto.auth.net.a.b, "b", "TouchingState", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIEliminateEffectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,587:1\n1549#2:588\n1620#2,3:589\n1#3:592\n*S KotlinDebug\n*F\n+ 1 AIEliminateEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView\n*L\n166#1:588\n166#1:589,3\n*E\n"})
/* loaded from: classes10.dex */
public final class AIEliminateEffectView extends AIEffectView implements l9e, m9a {
    public static final /* synthetic */ int y = 0;
    public final Lazy e;
    public final Lazy f;
    public u17 g;
    public final jy8 h;
    public GestureRecognizerView2.a i;
    public v17 j;
    public mth k;
    public u17.a l;
    public final PointF m;
    public final Lazy n;
    public boolean o;
    public final int p;
    public boolean q;
    public TouchingState r;
    public EliminateAnimationState s;
    public ukb t;
    public r07 u;
    public EliminateType v;
    public boolean w;
    public boolean x;

    /* compiled from: AIEliminateEffectView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$EliminateAnimationState;", "", "(Ljava/lang/String;I)V", "NULL", "CONTOUR", "MOSAIC", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class EliminateAnimationState extends Enum<EliminateAnimationState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EliminateAnimationState[] $VALUES;
        public static final EliminateAnimationState NULL = new EliminateAnimationState("NULL", 0);
        public static final EliminateAnimationState CONTOUR = new EliminateAnimationState("CONTOUR", 1);
        public static final EliminateAnimationState MOSAIC = new EliminateAnimationState("MOSAIC", 2);

        private static final /* synthetic */ EliminateAnimationState[] $values() {
            return new EliminateAnimationState[]{NULL, CONTOUR, MOSAIC};
        }

        static {
            EliminateAnimationState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EliminateAnimationState(String str, int i) {
        }

        public static EnumEntries<EliminateAnimationState> getEntries() {
            return $ENTRIES;
        }

        public static EliminateAnimationState valueOf(String str) {
            return (EliminateAnimationState) Enum.valueOf(EliminateAnimationState.class, str);
        }

        public static EliminateAnimationState[] values() {
            return (EliminateAnimationState[]) $VALUES.clone();
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$TouchingState;", "", "(Ljava/lang/String;I)V", "UNDEFINE", "CLICKING", "SLIDING", "ROTATESCALING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class TouchingState extends Enum<TouchingState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TouchingState[] $VALUES;
        public static final TouchingState UNDEFINE = new TouchingState("UNDEFINE", 0);
        public static final TouchingState CLICKING = new TouchingState("CLICKING", 1);
        public static final TouchingState SLIDING = new TouchingState("SLIDING", 2);
        public static final TouchingState ROTATESCALING = new TouchingState("ROTATESCALING", 3);

        private static final /* synthetic */ TouchingState[] $values() {
            return new TouchingState[]{UNDEFINE, CLICKING, SLIDING, ROTATESCALING};
        }

        static {
            TouchingState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TouchingState(String str, int i) {
        }

        public static EnumEntries<TouchingState> getEntries() {
            return $ENTRIES;
        }

        public static TouchingState valueOf(String str) {
            return (TouchingState) Enum.valueOf(TouchingState.class, str);
        }

        public static TouchingState[] values() {
            return (TouchingState[]) $VALUES.clone();
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    @SourceDebugExtension({"SMAP\nAIEliminateEffectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$EliminateEffect\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,587:1\n1549#2:588\n1620#2,3:589\n*S KotlinDebug\n*F\n+ 1 AIEliminateEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$EliminateEffect\n*L\n524#1:588\n524#1:589,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements k9a {

        /* renamed from: a  reason: collision with root package name */
        public final AIEliminateEffectView f14805a;
        public final String b = "AIEliminateEffectView.LayerEliminateEffect";

        /* compiled from: AIEliminateEffectView.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0924a extends Lambda implements Function0<String> {
            final /* synthetic */ List<Integer> $layerIds;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0924a(List<Integer> list) {
                super(0);
                this.$layerIds = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "cancelEliminateAnimation layerIds:" + this.$layerIds;
            }
        }

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "startCompleteAnimation";
            }
        }

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ List<vkb> $layers;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(List<vkb> list) {
                super(0);
                this.$layers = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return dic.a(this.$layers, new StringBuilder("startPreCompleteAnimation count:"));
            }
        }

        public a(AIEliminateEffectView aIEliminateEffectView) {
            Intrinsics.checkNotNullParameter(aIEliminateEffectView, "effectView");
            this.f14805a = aIEliminateEffectView;
        }

        @Override // com.oplus.aiunit.vision.k9a
        public final void a(List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "layerIds");
            kg8.i(this.b, new C0924a(list), 2);
            if (!list.isEmpty()) {
                this.f14805a.a(list);
            }
        }

        @Override // com.oplus.aiunit.vision.k9a
        public final void b() {
            kg8.i(this.b, b.INSTANCE, 2);
            this.f14805a.s();
        }

        @Override // com.oplus.aiunit.vision.k9a
        public final void c(int i, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "layerIds");
            kg8.i(this.b, new a(arrayList), 2);
            if (!arrayList.isEmpty()) {
                int i2 = AIEliminateEffectView.y;
                AIEliminateEffectView aIEliminateEffectView = this.f14805a;
                aIEliminateEffectView.M();
                aIEliminateEffectView.u(arrayList, (float) i);
            }
        }

        @Override // com.oplus.aiunit.vision.k9a
        public final void d(List<vkb> list) {
            Intrinsics.checkNotNullParameter(list, "layers");
            kg8.i(this.b, new c(list), 2);
            if (!list.isEmpty()) {
                List<vkb> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (vkb vkb : list2) {
                    arrayList.add(new n42(vkb.b, vkb.f11305a));
                }
                this.f14805a.E(arrayList);
            }
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class b implements qca {

        /* renamed from: a  reason: collision with root package name */
        public final AIEliminateEffectView f14806a;
        public final String b = "AIEliminateEffectView.LayerDetectEffect";

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $hasAnimation;
            final /* synthetic */ List<Integer> $layerIds;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list, boolean z) {
                super(0);
                this.$layerIds = list;
                this.$hasAnimation = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "showLayerOutline layerIds:" + this.$layerIds + ", hasAnimation:" + this.$hasAnimation;
            }
        }

        /* compiled from: AIEliminateEffectView.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0925b extends Lambda implements Function0<String> {
            public static final C0925b INSTANCE = new C0925b();

            public C0925b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "startLayerDetectedAnimation";
            }
        }

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "startLayerDetectingAnimation";
            }
        }

        public b(AIEliminateEffectView aIEliminateEffectView) {
            Intrinsics.checkNotNullParameter(aIEliminateEffectView, "effectView");
            this.f14806a = aIEliminateEffectView;
        }

        @Override // com.oplus.aiunit.vision.qca
        public final void a(List<Integer> list, boolean z) {
            Intrinsics.checkNotNullParameter(list, "layerIds");
            kg8.i(this.b, new a(list, z), 2);
            this.f14806a.r(list, z);
        }

        @Override // com.oplus.aiunit.vision.qca
        public final void b() {
            kg8.i(this.b, C0925b.INSTANCE, 2);
            this.f14806a.B();
        }

        @Override // com.oplus.aiunit.vision.qca
        public final void c() {
            kg8.i("AIEliminateEffectView", c.INSTANCE, 2);
            int i = AIEliminateEffectView.y;
            AIEliminateEffectView aIEliminateEffectView = this.f14806a;
            aIEliminateEffectView.M();
            aIEliminateEffectView.C();
        }

        @Override // com.oplus.aiunit.vision.qca
        public final void d(List list) {
            Intrinsics.checkNotNullParameter(list, "layerIds");
            kg8.i(this.b, new b(list, false), 2);
            this.f14806a.h(list);
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14807a;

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
            f14807a = iArr;
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clearContent";
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<b> {
        final /* synthetic */ AIEliminateEffectView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AIEliminateEffectView aIEliminateEffectView) {
            super(0);
            this.this$0 = aIEliminateEffectView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            return new b(this.this$0);
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<a> {
        final /* synthetic */ AIEliminateEffectView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AIEliminateEffectView aIEliminateEffectView) {
            super(0);
            this.this$0 = aIEliminateEffectView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class g implements VFXTextureView.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AIEliminateEffectView f14808a;

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onCompleteAnimationEnd";
            }
        }

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onPreCompleteLayerShow";
            }
        }

        public g(AIEliminateEffectView aIEliminateEffectView) {
            this.f14808a = aIEliminateEffectView;
        }

        @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.c
        public final void a() {
            kg8.i("AIEliminateEffectView", a.INSTANCE, 2);
            AIEliminateEffectView aIEliminateEffectView = this.f14808a;
            r07 eliminateEffectListener = aIEliminateEffectView.getEliminateEffectListener();
            if (eliminateEffectListener != null) {
                eliminateEffectListener.a();
            }
            aIEliminateEffectView.s = EliminateAnimationState.NULL;
        }

        @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.c
        public final void b(int i) {
            bm9.a("onBitmapInfoError code = ", i, "AIEliminateEffectView", null);
            r07 eliminateEffectListener = this.f14808a.getEliminateEffectListener();
            if (eliminateEffectListener != null) {
                eliminateEffectListener.b(i);
            }
        }

        @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.c
        public final void c() {
            kg8.i("AIEliminateEffectView", b.INSTANCE, 2);
            AIEliminateEffectView aIEliminateEffectView = this.f14808a;
            aIEliminateEffectView.postDelayed(new f53(aIEliminateEffectView, 5), 100);
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class h implements VFXTextureView.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AIEliminateEffectView f14809a;

        /* compiled from: AIEliminateEffectView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLayerDetectedAnimationEnd";
            }
        }

        public h(AIEliminateEffectView aIEliminateEffectView) {
            this.f14809a = aIEliminateEffectView;
        }

        @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.b
        public final void a() {
            kg8.i("AIEliminateEffectView", a.INSTANCE, 2);
            ukb layerDetectEffectListener = this.f14809a.getLayerDetectEffectListener();
            if (layerDetectEffectListener != null) {
                layerDetectEffectListener.a();
            }
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $e;
        final /* synthetic */ AIEliminateEffectView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(MotionEvent motionEvent, AIEliminateEffectView aIEliminateEffectView) {
            super(0);
            this.$e = motionEvent;
            this.this$0 = aIEliminateEffectView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onDown] Touch position ");
            sb.append(this.$e.getY());
            sb.append(" in status bar region [0, ");
            return cic.a(sb, this.this$0.p, "), skip...");
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScaleRotateBegin hideAllLayersOutline";
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " setAllLayerMaskBitmap";
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    @SourceDebugExtension({"SMAP\nAIEliminateEffectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$setLayerInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,587:1\n1549#2:588\n1620#2,3:589\n*S KotlinDebug\n*F\n+ 1 AIEliminateEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEliminateEffectView$setLayerInfo$1\n*L\n162#1:588\n162#1:589,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ List<vkb> $layers;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(List<vkb> list) {
            super(0);
            this.$layers = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setLayerInfo ids:");
            List<vkb> list = this.$layers;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (vkb vkb : list) {
                arrayList.add(Integer.valueOf(vkb.f11305a));
            }
            sb.append(arrayList);
            return sb.toString();
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(ViewConfiguration.get(this.$context).getScaledTouchSlop());
        }
    }

    /* compiled from: AIEliminateEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(RectF rectF) {
            super(0);
            this.$it = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateImageRect rect:" + this.$it;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIEliminateEffectView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final RectF getDrawOutbound() {
        j3a<RectF> j3a;
        mth mth = this.k;
        if (mth == null || (j3a = mth.e) == null) {
            return null;
        }
        return j3a.b();
    }

    private final int getTouchSlop() {
        return ((Number) this.n.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEffectView
    public final boolean J() {
        if (PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.LOW || PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.LOWER) {
            return true;
        }
        return false;
    }

    public final void K(MotionEvent motionEvent) {
        boolean z;
        RectF drawOutbound = getDrawOutbound();
        if (drawOutbound != null) {
            if (!(this.v == EliminateType.PASSERBY || this.g == null)) {
                H(motionEvent);
            }
            u17 u17 = this.g;
            if (u17 != null) {
                PointF pointF = new PointF();
                float width = drawOutbound.width();
                float height = drawOutbound.height();
                boolean z2 = true;
                if (width == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (height != 0.0f) {
                        z2 = false;
                    }
                    if (!z2) {
                        float f2 = 1.0f / height;
                        float f3 = drawOutbound.left;
                        float f4 = drawOutbound.top;
                        pointF.x = (motionEvent.getX() - f3) * (1.0f / width);
                        pointF.y = (motionEvent.getY() - f4) * f2;
                        u17.a(pointF);
                    }
                }
                pointF.set(0.0f, 0.0f);
                u17.a(pointF);
            }
        }
    }

    public final void L(EliminateType eliminateType, int i2, int i3) {
        Intrinsics.checkNotNullParameter(eliminateType, "type");
        G();
        setType(eliminateType);
        p(i2, i3);
        M();
        setEliminateListener(new g(this));
        setDetectListener(new h(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M() {
        /*
            r6 = this;
            com.oplus.aiunit.vision.mth r0 = r6.k
            java.lang.String r1 = "AIEliminateEffectView"
            r2 = 0
            if (r0 == 0) goto L_0x006b
            com.oplus.aiunit.vision.j3a<android.graphics.RectF> r0 = r0.e
            if (r0 == 0) goto L_0x006b
            java.lang.Object r0 = r0.a()
            android.graphics.RectF r0 = (android.graphics.RectF) r0
            if (r0 == 0) goto L_0x006b
            float r3 = r0.left
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0039
            float r3 = r0.top
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0039
            float r3 = r0.width()
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0039
            float r3 = r0.height()
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0039
            r3 = 1
            goto L_0x003a
        L_0x0039:
            r3 = 0
        L_0x003a:
            if (r3 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r0 = r2
        L_0x003e:
            if (r0 == 0) goto L_0x006b
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView$n r3 = new com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView$n
            r3.<init>(r0)
            r4 = 2
            com.oplus.aiunit.vision.kg8.i(r1, r3, r4)
            float r3 = r0.left
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r4 = r0.top
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            float r5 = r0.width()
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            float r0 = r0.height()
            int r0 = kotlin.math.MathKt.roundToInt(r0)
            r6.m(r3, r4, r5, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x006c
        L_0x006b:
            r0 = r2
        L_0x006c:
            if (r0 != 0) goto L_0x0090
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "updateImageRect invalid:"
            r0.<init>(r3)
            com.oplus.aiunit.vision.mth r6 = r6.k
            if (r6 == 0) goto L_0x0085
            com.oplus.aiunit.vision.j3a<android.graphics.RectF> r6 = r6.e
            if (r6 == 0) goto L_0x0085
            java.lang.Object r6 = r6.a()
            android.graphics.RectF r6 = (android.graphics.RectF) r6
            goto L_0x0086
        L_0x0085:
            r6 = r2
        L_0x0086:
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            com.oplus.aiunit.vision.kg8.K(r1, r6, r2)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView.M():void");
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (f4 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (f7 == 1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return false;
            }
        }
        this.x = true;
        GestureRecognizerView2.a aVar = this.i;
        if (aVar == null || !aVar.d(f2, f3, f4, f7, kdj)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean g() {
        return false;
    }

    public final EliminateAnimationState getAnimationState() {
        return this.s;
    }

    public final qca getDetectEffect() {
        return (qca) this.e.getValue();
    }

    public final k9a getEliminateEffect() {
        return (k9a) this.f.getValue();
    }

    public final r07 getEliminateEffectListener() {
        return this.u;
    }

    public final ukb getLayerDetectEffectListener() {
        return this.t;
    }

    public boolean getTouchable() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        v17 v17;
        kg8.e("AIEliminateEffectView", "onScaleRotateBegin", null);
        if (this.r == TouchingState.SLIDING && (v17 = this.j) != null) {
            v17.I();
        }
        this.r = TouchingState.ROTATESCALING;
        this.g = null;
        if (this.v == EliminateType.PASSERBY) {
            kg8.i("AIEliminateEffectView", j.INSTANCE, 2);
            M();
            f();
        } else {
            k();
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        GestureRecognizerView2.a aVar = this.i;
        if (aVar == null || !aVar.f(f2, f3, f4, f7)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        boolean z;
        kg8.e("AIEliminateEffectView", "onScaleRotateEnd", null);
        GestureRecognizerView2.a aVar = this.i;
        if (aVar == null || !aVar.b(f2, f3, f4, f7)) {
            z = false;
        } else {
            z = true;
        }
        if (this.x) {
            this.x = false;
            this.w = true;
        } else {
            this.w = false;
            M();
            if (this.v == EliminateType.PASSERBY) {
                kg8.i("AIEliminateEffectView", fa.INSTANCE, 2);
                q();
            }
        }
        return z;
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView, com.oplus.aiunit.vision.m9a
    public final void k() {
        super.k();
        kg8.i("AIEliminateEffectView", d.INSTANCE, 2);
        this.s = EliminateAnimationState.NULL;
    }

    @Override // com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        GestureRecognizerView2.a aVar = this.i;
        if (aVar != null) {
            bool = Boolean.valueOf(aVar.e(motionEvent.getX(), motionEvent.getY()));
        } else {
            bool = null;
        }
        TouchingState touchingState = this.r;
        TouchingState touchingState2 = TouchingState.SLIDING;
        if (touchingState == touchingState2 || touchingState == TouchingState.CLICKING) {
            if (touchingState == touchingState2) {
                K(motionEvent);
            }
            boolean z = true;
            if (motionEvent.getAction() != 1) {
                z = false;
            }
            if (z) {
                v17 v17 = this.j;
                if (v17 != null) {
                    v17.Y(this.g);
                }
            } else {
                v17 v172 = this.j;
                if (v172 != null) {
                    v172.I();
                }
                k();
            }
        }
        this.r = TouchingState.UNDEFINE;
        this.g = null;
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean o() {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        GestureRecognizerView2.a aVar = this.i;
        if (aVar != null) {
            return aVar.onDoubleTap();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        u17.a aVar = this.l;
        if (aVar == null) {
            kg8.o("AIEliminateEffectView", "[onDown] can't draw path because strokeSize is null", null);
            return false;
        }
        RectF drawOutbound = getDrawOutbound();
        if (drawOutbound == null) {
            kg8.o("AIEliminateEffectView", "[onDown] can't draw path because drawOutbound is null", null);
            return false;
        } else if (motionEvent.getY() < ((float) this.p)) {
            kg8.i("AIEliminateEffectView", new i(motionEvent, this), 2);
            return true;
        } else {
            this.r = TouchingState.CLICKING;
            this.g = new u17(aVar, drawOutbound);
            K(motionEvent);
            PointF pointF = this.m;
            pointF.x = motionEvent.getX();
            pointF.y = motionEvent.getY();
            GestureRecognizerView2.a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.a(motionEvent.getX(), motionEvent.getY());
            }
            return true;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        GestureRecognizerView2.a aVar = this.i;
        if (aVar != null) {
            aVar.onLongPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        boolean z;
        iy0 iy0;
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        float x = motionEvent2.getX();
        PointF pointF = this.m;
        float abs = Math.abs(x - pointF.x);
        float abs2 = Math.abs(motionEvent2.getY() - pointF.y);
        boolean z2 = false;
        if (abs > ((float) getTouchSlop()) || abs2 > ((float) getTouchSlop())) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.r == TouchingState.CLICKING) {
            mth mth = this.k;
            if (!(mth == null || (iy0 = mth.f) == null || iy0.a())) {
                z2 = true;
            }
            if (z2) {
                this.r = TouchingState.SLIDING;
                v17 v17 = this.j;
                if (v17 != null) {
                    v17.F();
                }
            }
        }
        TouchingState touchingState = this.r;
        if (touchingState == TouchingState.ROTATESCALING) {
            GestureRecognizerView2.a aVar = this.i;
            if (aVar != null) {
                aVar.c(f2, f3);
            }
        } else if (touchingState == TouchingState.SLIDING) {
            K(motionEvent2);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return false;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        post(new y5i(this, 4));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 0) {
            this.o = getTouchable();
        }
        if (!getTouchable() || !this.o) {
            return true;
        }
        return this.h.a(motionEvent);
    }

    public final void setAllLayerMaskBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        kg8.i("AIEliminateEffectView", k.INSTANCE, 2);
        setAllLayerMask(bitmap);
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setAnimationProperties(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "previewAnimationProperties");
        this.k = mth;
    }

    public final void setEliminateEffectListener(r07 r07) {
        this.u = r07;
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setEliminatePathListener(v17 v17) {
        this.j = v17;
    }

    public final void setLayerDetectEffectListener(ukb ukb) {
        this.t = ukb;
    }

    public final void setLayerInfo(List<vkb> list) {
        Intrinsics.checkNotNullParameter(list, "layers");
        kg8.i("AIEliminateEffectView", new l(list), 2);
        if (!list.isEmpty()) {
            List<vkb> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (vkb vkb : list2) {
                Bitmap bitmap = vkb.c;
                if (!(bitmap == null || bitmap.getConfig() == Bitmap.Config.ALPHA_8)) {
                    kg8.K("AIEliminateEffectView", "setLayerInfo mask config error:" + bitmap.getConfig() + ", layer:" + vkb, null);
                }
                jsb jsb = new jsb(vkb.f11305a);
                jsb.b = vkb.c;
                jsb.f6023a = vkb.b;
                jsb.c = vkb.d;
                jsb.d = vkb.e;
                arrayList.add(jsb);
            }
            setLnsInfo(arrayList);
            this.s = EliminateAnimationState.CONTOUR;
        }
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setSimpleGestureListener(GestureRecognizerView2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.i = aVar;
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setStrokeSize(u17.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "strokeSize");
        this.l = aVar;
        setStrokeSize((float) aVar.b);
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setTouchable(boolean z) {
        this.q = z;
    }

    public final void setType(EliminateType eliminateType) {
        Intrinsics.checkNotNullParameter(eliminateType, "type");
        kg8.e("AIEliminateEffectView", "setType " + eliminateType, null);
        int i2 = c.f14807a[eliminateType.ordinal()];
        if (i2 == 1) {
            setEliminateType(0);
        } else if (i2 == 2) {
            setEliminateType(1);
        } else if (i2 == 3) {
            setEliminateType(2);
        }
        this.v = eliminateType;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIEliminateEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt.lazy(new e(this));
        this.f = LazyKt.lazy(new f(this));
        this.h = new jy8(context, this);
        this.m = new PointF();
        this.n = LazyKt.lazy(new m(context));
        this.p = getResources().getDimensionPixelOffset(R$dimen.picture3d_eliminate_drop_down_safety_distance);
        this.q = true;
        this.r = TouchingState.UNDEFINE;
        this.s = EliminateAnimationState.NULL;
        this.v = EliminateType.AI;
    }

    @Override // com.oplus.aiunit.vision.m9a
    public final void c() {
    }
}
