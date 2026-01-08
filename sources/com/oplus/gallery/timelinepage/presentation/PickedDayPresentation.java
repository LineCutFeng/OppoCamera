package com.oplus.gallery.timelinepage.presentation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.aiunit.vision.awk;
import com.oplus.aiunit.vision.b5h;
import com.oplus.aiunit.vision.cw1;
import com.oplus.aiunit.vision.d95;
import com.oplus.aiunit.vision.e95;
import com.oplus.aiunit.vision.f4h;
import com.oplus.aiunit.vision.f5h;
import com.oplus.aiunit.vision.f95;
import com.oplus.aiunit.vision.fnn;
import com.oplus.aiunit.vision.g5h;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.h5h;
import com.oplus.aiunit.vision.i5h;
import com.oplus.aiunit.vision.is1;
import com.oplus.aiunit.vision.j5h;
import com.oplus.aiunit.vision.jnn;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.k5h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l5h;
import com.oplus.aiunit.vision.m5h;
import com.oplus.aiunit.vision.n6h;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ow1;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.q5h;
import com.oplus.aiunit.vision.qna;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.z4h;
import com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings;
import com.oplus.gallery.business_lib.timeline.diff.e;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PickedDayPresentation.kt */
@SuppressLint({"UseCompatLoadingForDrawables"})
@SourceDebugExtension({"SMAP\nPickedDayPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedDayPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,476:1\n1#2:477\n215#3,2:478\n1855#4,2:480\n288#4,2:482\n1855#4,2:484\n*S KotlinDebug\n*F\n+ 1 PickedDayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedDayPresentation\n*L\n193#1:478,2\n207#1:480,2\n263#1:482,2\n267#1:484,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PickedDayPresentation extends cw1<b5h, q5h> {
    public static final /* synthetic */ int X = 0;
    public final String R;
    public z4h V;
    public final Lazy S = LazyKt.lazy(new m5h(this));
    public final Lazy T = LazyKt.lazy(new l5h(this));
    public final Lazy U = LazyKt.lazy(new g5h(this));
    public final boolean W = true;

    /* compiled from: PickedDayPresentation.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/timelinepage/presentation/PickedDayPresentation$TitleDisplayMode;", "", "(Ljava/lang/String;I)V", "HOVER_MODE", "NORMAL_MODE", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class TitleDisplayMode extends Enum<TitleDisplayMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TitleDisplayMode[] $VALUES;
        public static final TitleDisplayMode HOVER_MODE = new TitleDisplayMode("HOVER_MODE", 0);
        public static final TitleDisplayMode NORMAL_MODE = new TitleDisplayMode("NORMAL_MODE", 1);

        private static final /* synthetic */ TitleDisplayMode[] $values() {
            return new TitleDisplayMode[]{HOVER_MODE, NORMAL_MODE};
        }

        static {
            TitleDisplayMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TitleDisplayMode(String str, int i) {
        }

        public static EnumEntries<TitleDisplayMode> getEntries() {
            return $ENTRIES;
        }

        public static TitleDisplayMode valueOf(String str) {
            return (TitleDisplayMode) Enum.valueOf(TitleDisplayMode.class, str);
        }

        public static TitleDisplayMode[] values() {
            return (TitleDisplayMode[]) $VALUES.clone();
        }
    }

    /* compiled from: PickedDayPresentation.kt */
    @SourceDebugExtension({"SMAP\nPickedDayPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedDayPresentation$PickedDayAccessibilityTouchHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,476:1\n1#2:477\n1855#3:478\n1855#3,2:479\n1856#3:481\n*S KotlinDebug\n*F\n+ 1 PickedDayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedDayPresentation$PickedDayAccessibilityTouchHelper\n*L\n444#1:478\n459#1:479,2\n444#1:481\n*E\n"})
    /* loaded from: classes10.dex */
    public final class a extends cw1<b5h, q5h>.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super();
        }

        /* JADX WARN: Type inference failed for: r0v9, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
        /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
        /* JADX WARN: Type inference failed for: r0v32, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
        /* JADX WARNING: Unknown variable types count: 3 */
        @Override // com.oplus.aiunit.vision.cw1.a, com.oplus.aiunit.vision.gnh
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(com.oplus.aiunit.vision.fnn r12) {
            /*
            // Method dump skipped, instructions count: 278
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.presentation.PickedDayPresentation.a.a(com.oplus.aiunit.vision.fnn):void");
        }

        @Override // com.oplus.aiunit.vision.cw1.a, com.oplus.aiunit.vision.gnh
        public final int c(int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(str, "elementType");
            if (Intrinsics.areEqual(str, "elementSubTitle")) {
                return jnn.a(i, str);
            }
            return super.c(i, i2, str);
        }

        @Override // com.oplus.aiunit.vision.cw1.a, com.oplus.aiunit.vision.gnh
        public final ArrayList d() {
            boolean z;
            fnn b;
            fnn b2;
            PickedDayPresentation pickedDayPresentation = PickedDayPresentation.this;
            pickedDayPresentation.getClass();
            IntRange intRange = ((b5h) pickedDayPresentation.i()).n;
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                fnn b3 = b(nextInt, -1, "elementTitle");
                if (b3 != null) {
                    arrayList.add(b3);
                }
                fnn b4 = b(nextInt, -1, "elementSubTitle");
                if (b4 != null) {
                    arrayList.add(b4);
                }
                Iterator<Integer> it2 = ((b5h) pickedDayPresentation.i()).C(nextInt).iterator();
                while (true) {
                    z = false;
                    if (!it2.hasNext()) {
                        break;
                    }
                    int nextInt2 = ((IntIterator) it2).nextInt();
                    IntRange intRange2 = ((b5h) pickedDayPresentation.i()).p;
                    int first = intRange2.getFirst();
                    if (nextInt2 <= intRange2.getLast() && first <= nextInt2) {
                        z = true;
                    }
                    if (z && (b2 = b(nextInt, nextInt2, "elementSlotItem")) != null) {
                        arrayList.add(b2);
                    }
                }
                gam g = pickedDayPresentation.n().g(nextInt);
                if (g != null) {
                    z = g.a();
                }
                if (z && (b = b(nextInt, -1, "elementRemainButton")) != null) {
                    arrayList.add(b);
                }
            }
            return arrayList;
        }
    }

    /* compiled from: PickedDayPresentation.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.presentation.PickedDayPresentation$onInit$1$1", f = "PickedDayPresentation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ z4h $this_apply;
        int label;
        final /* synthetic */ PickedDayPresentation this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(z4h z4h, PickedDayPresentation pickedDayPresentation, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$this_apply = z4h;
            this.this$0 = pickedDayPresentation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$this_apply, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                z4h z4h = this.$this_apply;
                PickedDayPresentation pickedDayPresentation = this.this$0;
                Context context = pickedDayPresentation.o().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean f = owe.f();
                UserProfileSettings.b bVar = null;
                String str = pickedDayPresentation.R;
                if (f) {
                    kg8.e(str, "getPermanent, permission unavailable.", null);
                } else {
                    UserProfileSettings.b b = UserProfileSettings.b(context);
                    if (b == null || TextUtils.isEmpty(b.f13590a)) {
                        kg8.o(str, "getPermanent, There is no permanent place.", null);
                    }
                    bVar = b;
                }
                z4h.D = bVar;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PickedDayPresentation(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.R = "TIMELINE.PickedDayPresentation#" + glb.f4628a;
        new Rect();
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void A() {
        super.A();
        this.u = new a();
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        z4h z4h = new z4h(context, this.i);
        this.d.add(z4h);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.D, Dispatchers.getIO(), null, new b(z4h, this, null), 2, null);
        this.V = z4h;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void C() {
        super.C();
        boolean b2 = rmn.b(l());
        int J = ((b5h) i()).J(((Number) BaseLayouter.s(i(), ((b5h) i()).H / 2, this.g.centerY(), null, false, false, 60).getSecond()).intValue());
        f5h f5h = (f5h) ((b5h) i()).i(J);
        if (f5h != null) {
            Rect rect = this.e;
            ((b5h) i()).O(true, J, rect);
            f5h.j = d0(rect.top, f5h);
            float c0 = c0(rect.top, f5h);
            e95 g0 = g0();
            g0.b.clear();
            g0.c.clear();
            if (b2) {
                g0().b(c0, J, f5h.j);
                g0().a(1.0f, J, 0);
            } else {
                g0().b(1.0f, J, 0);
                g0().a(c0, J, f5h.j);
            }
            e95 g02 = g0();
            Animator[] animatorArr = {g02.e, g02.d};
            AnimatorSet animatorSet = g02.f;
            animatorSet.playSequentially(animatorArr);
            animatorSet.start();
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        if (i == -1 || i2 == -1) {
            return new awk(i(), jt1.i());
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH"}).contains(jt1.i.f4628a)) {
            return new n6h(this, jt1, true);
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"}).contains(jt1.i.f4628a)) {
            return new f4h(this, jt1, 0, true);
        }
        return new awk(i(), jt1.i());
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void J(boolean z) {
        kg8.K(this.R, "setRevertLayoutDirection. PickedDayPresentation don't support revertLayoutDirection, skip.", null);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void N(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        super.N(glb);
        ((b5h) i()).T = null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.cw1
    public final void W() {
        e eVar = new e(o(), false, i(), new h5h(this));
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.E = eVar;
        com.oplus.gallery.business_lib.timeline.diff.b bVar = new com.oplus.gallery.business_lib.timeline.diff.b(o(), false, i(), new i5h(this));
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.F = bVar;
        U().j = new j5h(this);
        U().k = new k5h(this);
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer' to match base method */
    @Override // com.oplus.aiunit.vision.cw1
    public final q5h Y() {
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        q5h q5h = new q5h(context);
        this.d.add(q5h);
        return q5h;
    }

    public final float c0(int i, f5h f5h) {
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((float) RangesKt.coerceAtMost((f5h.d.centerY() + (i - o().getScrollY())) - this.g.bottom, ogj.a(50))) * 0.01f, 0.0f), 1.0f);
    }

    public final int d0(int i, f5h f5h) {
        return RangesKt.coerceAtLeast((this.g.bottom + ExtraMap.getInt$default(f5h.b.m, "floatingTitleOffset", 0, 2, null)) - (f5h.d.centerY() + (i - o().getScrollY())), 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006e, code lost:
        if (r5.b.containsKey(java.lang.Integer.valueOf(r4)) != false) goto L_0x0070;
     */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0103 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0078 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0(android.graphics.Canvas r15) {
        /*
        // Method dump skipped, instructions count: 423
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.presentation.PickedDayPresentation.e0(android.graphics.Canvas):void");
    }

    public final void f0(Canvas canvas) {
        Pair<gam, ? extends is1> pair;
        Iterator it = T().d.iterator();
        while (it.hasNext()) {
            f95 f95 = (f95) it.next();
            if (!T().z(f95) && (pair = f95.k) != null) {
                gam component1 = pair.component1();
                is1 is1 = (is1) pair.component2();
                if (is1 instanceof f5h) {
                    Rect rect = is1.c;
                    rect.set(f95.f13625a);
                    rect.offset(0, -((b5h) i()).A);
                    z4h z4h = this.V;
                    z4h z4h2 = null;
                    if (z4h == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("decorationDrawer");
                        z4h = null;
                    }
                    f5h f5h = (f5h) is1;
                    z4h.n(component1, f5h);
                    z4h z4h3 = this.V;
                    if (z4h3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("decorationDrawer");
                    } else {
                        z4h2 = z4h3;
                    }
                    float f = f95.b;
                    z4h2.getClass();
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(component1, "timeNode");
                    Intrinsics.checkNotNullParameter(f5h, "nodeDecoration");
                    canvas.save();
                    Rect rect2 = f5h.c;
                    canvas.translate((float) rect2.left, (float) rect2.top);
                    z4h2.q(canvas, component1, f5h, f);
                    canvas.restore();
                }
            }
        }
    }

    public final e95 g0() {
        return (e95) this.U.getValue();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean j() {
        return this.W;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final boolean k() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final String m() {
        return this.R;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final BaseLayouter t() {
        return new b5h(this.i, this.D);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        TitleDisplayMode titleDisplayMode;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Z(canvas);
        if (rmn.b(l())) {
            titleDisplayMode = TitleDisplayMode.NORMAL_MODE;
        } else {
            titleDisplayMode = TitleDisplayMode.HOVER_MODE;
        }
        if (titleDisplayMode == TitleDisplayMode.HOVER_MODE) {
            f0(canvas);
            e0(canvas);
            return;
        }
        e0(canvas);
        f0(canvas);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        f5h f5h;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = this.n;
        Intrinsics.checkNotNull(qna, "null cannot be cast to non-null type com.oplus.gallery.business_lib.timeline.animation.BaseSwitchAnimation<*, *>");
        ow1 ow1 = (ow1) qna;
        S(canvas, null);
        for (Map.Entry<Integer, d95> entry : ow1.e.entrySet()) {
            int intValue = entry.getKey().intValue();
            d95 value = entry.getValue();
            gam g = n().g(intValue);
            if (g != null) {
                is1 is1 = value.k;
                if (is1 instanceof f5h) {
                    f5h = (f5h) is1;
                } else {
                    f5h = null;
                }
                RectF rectF = value.e;
                if (f5h != null) {
                    f5h.j = d0((int) rectF.top, f5h);
                    f5h.k = c0((int) rectF.top, f5h);
                    if (ow1.d) {
                        f = 0.0f;
                    } else {
                        f = value.b;
                    }
                    f5h.l = f;
                }
                z4h z4h = this.V;
                if (z4h == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("decorationDrawer");
                    z4h = null;
                }
                z4h.g(canvas, g, value);
                z4h z4h2 = this.V;
                if (z4h2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("decorationDrawer");
                    z4h2 = null;
                }
                z4h2.getClass();
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(g, "timeNode");
                Intrinsics.checkNotNullParameter(value, "animator");
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                is1 is12 = value.k;
                Intrinsics.checkNotNull(is12, "null cannot be cast to non-null type T of com.oplus.gallery.business_lib.timeline.animation.DecorationAnimator.requireNodeDecoration");
                z4h2.q(canvas, g, (f5h) is12, value.b);
                canvas.restore();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void z() {
        super.z();
        F();
    }
}
