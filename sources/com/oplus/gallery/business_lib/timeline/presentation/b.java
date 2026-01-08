package com.oplus.gallery.business_lib.timeline.presentation;

import android.content.Context;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.arh;
import com.oplus.aiunit.vision.bhh;
import com.oplus.aiunit.vision.cph;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.dph;
import com.oplus.aiunit.vision.drh;
import com.oplus.aiunit.vision.eao;
import com.oplus.aiunit.vision.erh;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lr7;
import com.oplus.aiunit.vision.mph;
import com.oplus.aiunit.vision.okl;
import com.oplus.aiunit.vision.ozk;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qna;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.rna;
import com.oplus.aiunit.vision.v6i;
import com.oplus.aiunit.vision.vae;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xqh;
import com.oplus.aiunit.vision.yqh;
import com.oplus.aiunit.vision.zqh;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.presentation.ProgressManager;
import com.oplus.gallery.business_lib.timeline.presentation.a;
import com.oplus.gallery.business_lib.timeline.view.d;
import com.oplus.gallery.foundation.ui.R$integer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: PresentationSwitchProcessor.kt */
@SourceDebugExtension({"SMAP\nPresentationSwitchProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationSwitchProcessor.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationSwitchProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1855#2,2:516\n1855#2,2:518\n*S KotlinDebug\n*F\n+ 1 PresentationSwitchProcessor.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationSwitchProcessor\n*L\n430#1:516,2\n437#1:518,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final View f13653a;
    public final cph b;
    public final int c;
    public erh i;
    public final ProgressManager j;
    public Function1<? super eao, Unit> k;
    public final eao d = new eao();
    public final ArrayList<okl> e = new ArrayList<>();
    public bhh f = new bhh(0, 0);
    public final LinkedHashMap g = new LinkedHashMap();
    public rna h = new com.oplus.aiunit.vision.d();
    public final d l = new d(this);

    /* compiled from: PresentationSwitchProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class a implements vae {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f13654a;

        public a(b bVar) {
            this.f13654a = bVar;
        }

        @Override // com.oplus.aiunit.vision.vae
        public final void a() {
            b bVar = this.f13654a;
            bVar.b.c(arh.INSTANCE);
            cph cph = bVar.b;
            cph.a(cph.e.i.f4628a, cph.d.i.f4628a);
            Iterator<okl> it = bVar.e.iterator();
            while (it.hasNext()) {
                it.next().a(cph.e.i.f4628a, cph.d.i.f4628a);
            }
            boolean z = OplusJankWrapper.f13292a;
            Context context = bVar.f13653a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            OplusJankWrapper.b(2, context);
        }

        @Override // com.oplus.aiunit.vision.vae
        public final void onUpdate() {
            b bVar = this.f13654a;
            cph cph = bVar.b;
            ProgressManager progressManager = bVar.j;
            float c = progressManager.c(progressManager.c);
            cph.getClass();
            cph.c(new mph(c));
            cph.f2942a.invalidate();
        }
    }

    /* compiled from: PresentationSwitchProcessor.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.presentation.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0678b extends Lambda implements Function1<jt1<?>, Unit> {
        final /* synthetic */ Ref.BooleanRef $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0678b(Ref.BooleanRef booleanRef) {
            super(1);
            this.$result = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            Ref.BooleanRef booleanRef = this.$result;
            booleanRef.element = booleanRef.element || jt1.n != null;
        }
    }

    /* compiled from: PresentationSwitchProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class c implements ProgressManager.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f13655a;

        public c(b bVar) {
            this.f13655a = bVar;
        }

        @Override // com.oplus.gallery.business_lib.timeline.presentation.ProgressManager.a
        public final void a(String str, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(str, RequestParamConstant.PARAM_KEY_FLAG);
            kg8.e("PresentationSwitchProcessor", "onFlagOverChanged. " + str + "->" + z, null);
            b bVar = this.f13655a;
            Integer num = (Integer) bVar.g.get(str);
            if (num != null) {
                i = num.intValue();
            } else {
                i = -1;
            }
            bhh bhh = bVar.f;
            boolean z2 = true;
            if (bVar.d.d.size() <= 1) {
                z2 = false;
            }
            if (!z2) {
                kg8.e("PresentationSwitchProcessor", "switchOverAnim, zoomConfig not support switch presentation", null);
                return;
            }
            bVar.b();
            arh arh = arh.INSTANCE;
            cph cph = bVar.b;
            cph.c(arh);
            jt1<?> jt1 = cph.d;
            jt1.getClass();
            Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
            qna D = jt1.D(jt1, -100, -100);
            jt1.n = D;
            if (z) {
                D.d(i, i, bhh);
            } else {
                D.b(i, i, bhh);
            }
            cph.c(new mph(0.0f));
            cph.f2942a.invalidate();
        }

        @Override // com.oplus.gallery.business_lib.timeline.presentation.ProgressManager.a
        public final void b(String str, String str2) {
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(str, RequestParamConstant.PARAM_KEY_FLAG);
            Intrinsics.checkNotNullParameter(str2, "oldFlag");
            Pair<Integer, Integer> pair = null;
            kg8.e("PresentationSwitchProcessor", "onFlagChanged. " + str2 + "->" + str, null);
            b bVar = this.f13655a;
            Integer num = (Integer) bVar.g.get(str2);
            if (num != null) {
                i = num.intValue();
            } else {
                i = -1;
            }
            bhh bhh = bVar.f;
            rna rna = bVar.h;
            cph cph = bVar.b;
            cph.getClass();
            Intrinsics.checkNotNullParameter(str, "targetType");
            kg8.e("TIMELINE.PresentationManager", "switchPresentation. targetType:" + str + " currentType:" + cph.d.i.f4628a, null);
            jt1<?> f = cph.f(str);
            if (f == null || Intrinsics.areEqual(f, cph.d)) {
                z = false;
            } else {
                cph.e = cph.d;
                cph.d = f;
                cph.c(new dph(cph));
                Function2<? super String, ? super String, Unit> function2 = cph.f;
                if (function2 != null) {
                    function2.invoke(cph.e.i.f4628a, cph.d.i.f4628a);
                }
                z = true;
            }
            kg8.c("PresentationSwitchProcessor", 3, new drh(i, str, z, bhh, bVar));
            if (z) {
                LinkedHashMap linkedHashMap = bVar.g;
                Integer num2 = (Integer) linkedHashMap.get(cph.e.i.f4628a);
                Integer num3 = (Integer) linkedHashMap.get(cph.d.i.f4628a);
                if (!(num2 == null || num3 == null)) {
                    pair = new Pair<>(num2, num3);
                }
                if (pair == null) {
                    pair = rna.a(i, cph.e, cph.d);
                    linkedHashMap.put(cph.e.i.f4628a, pair.getFirst());
                    linkedHashMap.put(cph.d.i.f4628a, pair.getSecond());
                    rna.b(cph.e, pair.getFirst().intValue(), cph.d, pair.getSecond().intValue());
                }
                int intValue = pair.getFirst().intValue();
                int intValue2 = pair.getSecond().intValue();
                kg8.i("PresentationSwitchProcessor", new xqh(intValue, intValue2, bVar), 2);
                bVar.b();
                cph.c(arh.INSTANCE);
                qi8.b("prepareSwitch#" + cph.d.i, new yqh(bVar, intValue, intValue2, bhh));
                qi8.b("prepareSwitch#" + cph.e.i, new zqh(bVar, intValue, intValue2, bhh));
                cph.c(new mph(0.0f));
                cph.f2942a.invalidate();
            }
        }
    }

    /* compiled from: PresentationSwitchProcessor.kt */
    @SourceDebugExtension({"SMAP\nPresentationSwitchProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationSwitchProcessor.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationSwitchProcessor$zoomListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1#2:516\n777#3:517\n788#3:518\n1864#3,2:519\n789#3,2:521\n1866#3:523\n791#3:524\n*S KotlinDebug\n*F\n+ 1 PresentationSwitchProcessor.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationSwitchProcessor$zoomListener$1\n*L\n248#1:517\n248#1:518\n248#1:519,2\n248#1:521,2\n248#1:523\n248#1:524\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d implements d.a {

        /* renamed from: a  reason: collision with root package name */
        public float f13656a;
        public final /* synthetic */ b b;

        /* compiled from: PresentationSwitchProcessor.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onZoomBegin can not isPresentationReachable";
            }
        }

        /* compiled from: PresentationSwitchProcessor.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.presentation.b$d$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0679b extends Lambda implements Function0<String> {
            public static final C0679b INSTANCE = new C0679b();

            public C0679b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onZoomBegin getPresentationList isEmpty";
            }
        }

        /* compiled from: PresentationSwitchProcessor.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("onZoomBegin, presentation type:"), this.this$0.b.d.i.f4628a, " need intercept zoom event");
            }
        }

        /* compiled from: PresentationSwitchProcessor.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.presentation.b$d$d  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0680d extends Lambda implements Function0<String> {
            final /* synthetic */ float $distance;
            final /* synthetic */ boolean $isZoomIn;
            final /* synthetic */ float $velocity;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0680d(float f, float f2, boolean z) {
                super(0);
                this.$distance = f;
                this.$velocity = f2;
                this.$isZoomIn = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onZoomEnd distance:" + this.$distance + " velocity:" + this.$velocity + " isZoomIn:" + this.$isZoomIn;
            }
        }

        public d(b bVar) {
            this.b = bVar;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.d.a
        public final void a(float f) {
            boolean z;
            boolean z2;
            int i;
            b bVar = this.b;
            boolean z3 = bVar.d.f3607a;
            ProgressManager progressManager = bVar.j;
            boolean z4 = true;
            if (z3) {
                float f2 = (float) 10000;
                int first = ((CollectionsKt.getIndices(progressManager.g).getFirst() - 1) * 10000) - progressManager.c;
                ArrayList arrayList = progressManager.g;
                int coerceIn = RangesKt.coerceIn((int) ((f / d()) * f2), first, ((CollectionsKt.getIndices(arrayList).getLast() + 1) * 10000) - progressManager.c);
                if (progressManager.f != ProgressManager.ZoomState.NORMAL) {
                    coerceIn = (int) ((((float) 1) - progressManager.b.g.getInterpolation(progressManager.c(progressManager.c + coerceIn))) * ((float) coerceIn));
                }
                int coerceIn2 = RangesKt.coerceIn((int) ((((float) (progressManager.c + coerceIn)) / 10000.0f) * f2), (CollectionsKt.getIndices(arrayList).getFirst() - 1) * 10000, (CollectionsKt.getIndices(arrayList).getLast() + 1) * 10000) - progressManager.c;
                progressManager.g();
                progressManager.j(progressManager.c + coerceIn2);
                progressManager.f13651a.onUpdate();
                return;
            }
            float f3 = this.f13656a + f;
            this.f13656a = f3;
            if (Math.abs(f3) > ((float) bVar.c)) {
                if (this.f13656a > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                long j = bVar.i.b;
                Interpolator interpolator = bVar.d.b;
                progressManager.getClass();
                kg8.b("ProgressManager", 3, "animateToNearBy. forward=" + z + ", duration=" + j);
                ArrayList arrayList2 = progressManager.g;
                int indexOf = arrayList2.indexOf(progressManager.e);
                if (indexOf < 0 || indexOf >= arrayList2.size()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    StringBuilder a2 = ddo.a("animateToNearBy. current flag is invalid. skip. forward=", z, ", ");
                    a2.append(progressManager.d());
                    kg8.l("ProgressManager", 3, a2.toString(), null);
                } else {
                    if (z) {
                        i = indexOf + 1;
                    } else {
                        i = indexOf - 1;
                    }
                    if (i < 0 || i >= arrayList2.size()) {
                        z4 = false;
                    }
                    if (!z4) {
                        kg8.G(3, "ProgressManager", "animateToNearBy. target flag is invalid. skip. forward=" + z + ' ' + progressManager.d());
                    } else {
                        progressManager.c = progressManager.e(progressManager.e);
                        progressManager.a((String) arrayList2.get(i), j, interpolator);
                    }
                }
                this.f13656a = 0.0f;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v18 */
        @Override // com.oplus.gallery.business_lib.timeline.view.d.a
        public final void b(float f, float f2, boolean z) {
            String str;
            boolean z2;
            String str2;
            String str3;
            boolean z3;
            kg8.i("PresentationSwitchProcessor", new C0680d(f, f2, z), 2);
            b bVar = this.b;
            if (bVar.d.f3607a) {
                float d = (f2 * bVar.i.f3817a) / d();
                if (!z) {
                    d = -d;
                }
                ProgressManager progressManager = bVar.j;
                progressManager.getClass();
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = (int) (((float) 10000) * d);
                float signum = Math.signum(d);
                int abs = Math.abs(intRef.element);
                a aVar = progressManager.b;
                intRef.element = (int) (signum * ((float) RangesKt.coerceIn(abs, aVar.f13652a, aVar.b)));
                progressManager.f().fling(progressManager.c, intRef.element, Integer.MIN_VALUE, Integer.MAX_VALUE);
                int i = progressManager.f().b.c;
                ArrayList arrayList = progressManager.g;
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    str = null;
                } else {
                    Object next = it.next();
                    if (!it.hasNext()) {
                        str = next;
                    } else {
                        int abs2 = Math.abs(progressManager.e((String) next) - i);
                        do {
                            Object next2 = it.next();
                            int abs3 = Math.abs(progressManager.e((String) next2) - i);
                            if (abs2 > abs3) {
                                next = next2;
                                abs2 = abs3;
                            }
                        } while (it.hasNext());
                        str = next;
                    }
                }
                String str4 = str;
                if (str4 == null) {
                    str4 = "INVALID_FLAG";
                }
                boolean z4 = false;
                if (((float) intRef.element) > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ProgressManager.ZoomState zoomState = progressManager.f;
                ProgressManager.ZoomState zoomState2 = ProgressManager.ZoomState.NORMAL;
                if (zoomState == zoomState2) {
                    if (progressManager.e(progressManager.e) > progressManager.c) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3 == z2 && Intrinsics.areEqual(str4, progressManager.d)) {
                        str3 = progressManager.e;
                        str2 = str3;
                        int e = progressManager.e(str2);
                        int i2 = e - progressManager.c;
                        a aVar2 = progressManager.b;
                        float abs4 = ((((float) Math.abs(i2)) / 10000.0f) / ((float) RangesKt.coerceAtLeast(arrayList.size() - 1, 1))) * (aVar2.e - aVar2.d);
                        float f3 = ((float) ((int) progressManager.b.d)) + abs4;
                        progressManager.f().setInterpolator(progressManager.b.f);
                        progressManager.j(MathKt.getSign(i2) + progressManager.c);
                        progressManager.f().startScroll(progressManager.c, 0, i2 - MathKt.getSign(i2), 0, (int) f3);
                        kg8.c("ProgressManager", 3, new v6i(d, intRef, progressManager, i, str4, str2, e, i2, abs4, f3));
                        progressManager.f13651a.onUpdate();
                    }
                }
                if (progressManager.f == zoomState2) {
                    if (progressManager.e(progressManager.e) > progressManager.c) {
                        z4 = true;
                    }
                    if (z4 != z2 && Intrinsics.areEqual(str4, progressManager.e)) {
                        str3 = progressManager.d;
                        str2 = str3;
                        int e = progressManager.e(str2);
                        int i2 = e - progressManager.c;
                        a aVar2 = progressManager.b;
                        float abs4 = ((((float) Math.abs(i2)) / 10000.0f) / ((float) RangesKt.coerceAtLeast(arrayList.size() - 1, 1))) * (aVar2.e - aVar2.d);
                        float f3 = ((float) ((int) progressManager.b.d)) + abs4;
                        progressManager.f().setInterpolator(progressManager.b.f);
                        progressManager.j(MathKt.getSign(i2) + progressManager.c);
                        progressManager.f().startScroll(progressManager.c, 0, i2 - MathKt.getSign(i2), 0, (int) f3);
                        kg8.c("ProgressManager", 3, new v6i(d, intRef, progressManager, i, str4, str2, e, i2, abs4, f3));
                        progressManager.f13651a.onUpdate();
                    }
                }
                str2 = str4;
                int e = progressManager.e(str2);
                int i2 = e - progressManager.c;
                a aVar2 = progressManager.b;
                float abs4 = ((((float) Math.abs(i2)) / 10000.0f) / ((float) RangesKt.coerceAtLeast(arrayList.size() - 1, 1))) * (aVar2.e - aVar2.d);
                float f3 = ((float) ((int) progressManager.b.d)) + abs4;
                progressManager.f().setInterpolator(progressManager.b.f);
                progressManager.j(MathKt.getSign(i2) + progressManager.c);
                progressManager.f().startScroll(progressManager.c, 0, i2 - MathKt.getSign(i2), 0, (int) f3);
                kg8.c("ProgressManager", 3, new v6i(d, intRef, progressManager, i, str4, str2, e, i2, abs4, f3));
                progressManager.f13651a.onUpdate();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v10, types: [java.util.List] */
        @Override // com.oplus.gallery.business_lib.timeline.view.d.a
        public final boolean c(int i, int i2, boolean z) {
            boolean z2;
            boolean z3;
            IntRange intRange;
            boolean z4;
            int i3;
            Integer num;
            b bVar = this.b;
            Function1<? super eao, Unit> function1 = bVar.k;
            eao eao = bVar.d;
            if (function1 != null) {
                function1.invoke(eao);
            }
            ArrayList arrayList = eao.d;
            cph cph = bVar.b;
            if (!cph.e(arrayList)) {
                kg8.i("PresentationSwitchProcessor", a.INSTANCE, 2);
                return false;
            } else if (eao.d.isEmpty()) {
                kg8.i("PresentationSwitchProcessor", C0679b.INSTANCE, 2);
                return false;
            } else {
                if (eao.d.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    kg8.e("PresentationSwitchProcessor", "switchOverAnim, zoomConfig not support switch presentation", null);
                    return false;
                } else if (cph.d.j()) {
                    kg8.c("PresentationSwitchProcessor", 3, new c(bVar));
                    return false;
                } else {
                    bVar.f = new bhh(i, i2);
                    rna rna = eao.c;
                    if (rna != null) {
                        bVar.h = rna;
                    }
                    bVar.d();
                    boolean c2 = bVar.c();
                    LinkedHashMap linkedHashMap = bVar.g;
                    if (!c2 || ((num = (Integer) linkedHashMap.get(cph.d.i.f4628a)) != null && num.intValue() == -1)) {
                        linkedHashMap.clear();
                        BaseLayouter i4 = cph.d.i();
                        bhh bhh = bVar.f;
                        int intValue = ((Number) BaseLayouter.s(i4, bhh.f2372a, bhh.b, null, true, true, 20).getSecond()).intValue();
                        if (intValue == -1) {
                            intValue = i4.e();
                        }
                        if (intValue == -1) {
                            IntRange intRange2 = cph.d.i().p;
                            if (intRange2.isEmpty()) {
                                intValue = -1;
                            } else {
                                if (cph.d.k()) {
                                    i3 = intRange2.getLast();
                                } else {
                                    i3 = intRange2.getFirst();
                                }
                                intValue = i3;
                            }
                        }
                        if (intValue == -1) {
                            kg8.H("PresentationSwitchProcessor", 3, new c(bhh));
                        }
                        if (intValue != -1) {
                            linkedHashMap.put(cph.d.i.f4628a, Integer.valueOf(intValue));
                        }
                    }
                    boolean z5 = eao.f3607a;
                    ArrayList arrayList2 = eao.d;
                    ArrayList arrayList3 = arrayList2;
                    if (!z5) {
                        int indexOf = arrayList2.indexOf(cph.d.i.f4628a);
                        if (indexOf < 0 || indexOf >= arrayList2.size()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z3) {
                            arrayList3 = CollectionsKt.emptyList();
                        } else {
                            if (z) {
                                int coerceAtMost = RangesKt.coerceAtMost(indexOf + 1, arrayList2.size() - 1);
                                intRange = new IntRange(RangesKt.coerceAtLeast(coerceAtMost - 1, 0), coerceAtMost);
                            } else {
                                int coerceAtLeast = RangesKt.coerceAtLeast(indexOf - 1, 0);
                                intRange = new IntRange(coerceAtLeast, RangesKt.coerceAtMost(coerceAtLeast + 1, arrayList2.size() - 1));
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int i5 = 0;
                            for (Object obj : arrayList2) {
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                int first = intRange.getFirst();
                                if (i5 > intRange.getLast() || first > i5) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    arrayList4.add(obj);
                                }
                                i5 = i6;
                            }
                            arrayList3 = arrayList4;
                        }
                    }
                    bVar.j.i(cph.d.i.f4628a, arrayList3);
                    kg8.e("PresentationSwitchProcessor", "onZoomBegin. type:" + cph.d.i.f4628a + " zoomPivot=" + bVar.f + ", targetIndex=" + linkedHashMap, null);
                    this.f13656a = 0.0f;
                    return true;
                }
            }
        }

        public final float d() {
            b bVar = this.b;
            int i = bVar.b.e.i().H;
            int i2 = bVar.b.d.i().H;
            if (i2 <= 0) {
                i2 = i;
            }
            float f = ((float) i) / ((float) i2);
            if (f > 1.0f) {
                f = 1.0f / f;
            }
            return RangesKt.coerceAtLeast(Math.abs(f - 1.0f), 0.2f) * ((float) RangesKt.coerceAtLeast(bVar.b.d.i().h, 1));
        }
    }

    public b(View view, cph cph) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cph, "presentationManager");
        this.f13653a = view;
        this.b = cph;
        this.c = view.getResources().getDimensionPixelSize(R$dimen.base_timeline_pinch_distance_step);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new erh(context.getResources().getFloat(com.oplus.gallery.business_lib.R$dimen.fling_velocity_factor), (long) context.getResources().getInteger(R$integer.duration_switch_no_follow));
        a aVar = new a(this);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        a.C0677a aVar2 = a.h;
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ProgressManager progressManager = new ProgressManager(context2, aVar, a.b.a(context3));
        progressManager.i = new c(this);
        this.j = progressManager;
    }

    public final void a() {
        ProgressManager progressManager = this.j;
        ozk f = progressManager.f();
        if (!(!f.a())) {
            f = null;
        }
        if (f != null) {
            f.abortAnimation();
            vae vae = progressManager.f13651a;
            vae.onUpdate();
            vae.a();
            progressManager.f = ProgressManager.ZoomState.NORMAL;
        }
    }

    public final void b() {
        cph cph = this.b;
        cph.b(cph.e.i.f4628a, cph.d.i.f4628a);
        for (okl okl : this.e) {
            okl.b(cph.e.i.f4628a, cph.d.i.f4628a);
        }
    }

    public final boolean c() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.b.c(new C0678b(booleanRef));
        return booleanRef.element;
    }

    public final void d() {
        boolean z = rfm.i;
        ProgressManager progressManager = this.j;
        View view = this.f13653a;
        if (z) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            this.i = new erh(r8j.c(context, "pref_timeline_animation_debug", "FLING_VELOCITY_FACTOR", context.getResources().getFloat(com.oplus.gallery.business_lib.R$dimen.fling_velocity_factor)), (long) context.getResources().getInteger(R$integer.duration_switch_no_follow));
            a.C0677a aVar = a.h;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intrinsics.checkNotNullParameter(context2, "context");
            a aVar2 = new a((int) r8j.c(context2, "pref_timeline_animation_debug", "FLING_VELOCITY_MIN", (float) context2.getResources().getInteger(com.oplus.gallery.business_lib.R$integer.fling_velocity_min)), (int) r8j.c(context2, "pref_timeline_animation_debug", "FLING_VELOCITY_MAX", (float) context2.getResources().getInteger(com.oplus.gallery.business_lib.R$integer.fling_velocity_max)), r8j.c(context2, "pref_timeline_animation_debug", "FLING_FRICTION", context2.getResources().getFloat(com.oplus.gallery.business_lib.R$dimen.fling_friction)), r8j.c(context2, "pref_timeline_animation_debug", "FLING_DURATION_MIN", context2.getResources().getFloat(com.oplus.gallery.business_lib.R$dimen.fling_duration_min)), r8j.c(context2, "pref_timeline_animation_debug", "FLING_DURATION_MAX", context2.getResources().getFloat(com.oplus.gallery.business_lib.R$dimen.fling_duration_max)), new lr7(), new lr7());
            progressManager.getClass();
            Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
            progressManager.b = aVar2;
            return;
        }
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Intrinsics.checkNotNullParameter(context3, "context");
        this.i = new erh(context3.getResources().getFloat(com.oplus.gallery.business_lib.R$dimen.fling_velocity_factor), (long) context3.getResources().getInteger(R$integer.duration_switch_no_follow));
        a.C0677a aVar3 = a.h;
        Context context4 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        a a2 = a.b.a(context4);
        progressManager.getClass();
        Intrinsics.checkNotNullParameter(a2, "<set-?>");
        progressManager.b = a2;
    }
}
