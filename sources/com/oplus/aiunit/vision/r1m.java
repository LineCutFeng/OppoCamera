package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pools;
import androidx.core.view.ViewGroupKt;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.cu4;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.hzg;
import com.oplus.aiunit.vision.r1m;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: ThumbLineContract.kt */
@SourceDebugExtension({"SMAP\nThumbLineContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1663:1\n1#2:1664\n1247#3,2:1665\n54#4:1667\n95#4,14:1668\n32#4:1682\n95#4,14:1683\n43#4:1697\n95#4,14:1698\n54#4:1712\n95#4,14:1713\n43#4:1729\n95#4,14:1730\n54#4:1744\n95#4,14:1745\n32#4:1759\n95#4,14:1760\n215#5,2:1727\n1855#6,2:1774\n1855#6,2:1776\n*S KotlinDebug\n*F\n+ 1 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract\n*L\n719#1:1665,2\n1043#1:1667\n1043#1:1668,14\n1046#1:1682\n1046#1:1683,14\n1116#1:1697\n1116#1:1698,14\n1121#1:1712\n1121#1:1713,14\n1293#1:1729\n1293#1:1730,14\n1298#1:1744\n1298#1:1745,14\n1304#1:1759\n1304#1:1760,14\n1203#1:1727,2\n1388#1:1774,2\n1389#1:1776,2\n*E\n"})
/* loaded from: classes9.dex */
public final class r1m extends cu4<hzg.a> {
    public static final COUISpringInterpolator u;
    public static final COUISpringInterpolator v;
    public static final LinearInterpolator w = new LinearInterpolator();
    public final j4m c;
    public final com.oplus.gallery.photo_page.ui.section.thumblinesection.b d;
    public final h4m e;
    public boolean n;
    public k1m r;
    public boolean s;
    public final t1m f = new t1m(this);
    public final f3m g = new f3m(this);
    public final c h = new c();
    public final e3m i = new e3m(this);
    public final b j = new b();
    public final s3o k = new s3o(this, 6);
    public final LinkedHashSet l = new LinkedHashSet();
    public final LinkedHashSet m = new LinkedHashSet();
    public boolean o = true;
    public int p = -1;
    public final j1m q = new j1m(this);
    public final Lazy t = LazyKt.lazy(new s1m(this));

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static final ValueAnimator a() {
            COUISpringInterpolator cOUISpringInterpolator = r1m.u;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
            return ofFloat;
        }

        public static final COUISpringAnimation b() {
            COUISpringInterpolator cOUISpringInterpolator = r1m.u;
            COUISpringAnimation startValue = new COUISpringAnimation(new FloatValueHolder()).setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.4f).setFinalPosition(1.0f)).setStartValue(0.0f);
            Intrinsics.checkNotNull(startValue);
            return startValue;
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public final class b implements ThumbLineAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9243a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.b
        public final void e(int i) {
            PhotoThumbLineAnimator photoThumbLineAnimator;
            boolean z;
            r1m r1m = r1m.this;
            r1m.e.b();
            if (!this.f9243a) {
                if (r1m.y()) {
                    kg8.i("ThumbLineContract", new i3m(i), 2);
                    return;
                }
                RecyclerView.ItemAnimator itemAnimator = r1m.c.f5749a.getItemAnimator();
                if (itemAnimator instanceof PhotoThumbLineAnimator) {
                    photoThumbLineAnimator = (PhotoThumbLineAnimator) itemAnimator;
                } else {
                    photoThumbLineAnimator = null;
                }
                boolean z2 = true;
                if (photoThumbLineAnimator == null || !photoThumbLineAnimator.isRunning()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    r1m.n();
                    int t = r1m.t();
                    PhotoItemViewData w = r1m.w(i);
                    kg8.i("ThumbLineContract", new j3m(i, t, w), 2);
                    if (t != -1) {
                        if (t == i) {
                            if (w == null || !w.n()) {
                                z2 = false;
                            }
                            if (z2) {
                                r1m.k(i, null);
                                return;
                            }
                        }
                        r1m.l(i);
                    }
                }
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.b
        public final void f(int i, MotionEvent motionEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            if (motionEvent.getAction() == 0) {
                r1m r1m = r1m.this;
                if (!r1m.z() || r1m.k(i, PhotoCoordinateLayoutInfoManager.PresentationType.Preview)) {
                    z = true;
                } else {
                    z = false;
                }
                this.f9243a = z;
            }
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public final class c extends RecyclerView.OnScrollListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            r1m r1m = r1m.this;
            r1m.getClass();
            kg8.i("ThumbLineContract", new h3m(i), 2);
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && r1m.n) {
                r1m.H(false);
            }
            if (r1m.z() && r1m.D()) {
                r1m.j(r1m);
            } else if (!r1m.z() || !r1m.C()) {
                if (r1m.z() && r1m.B()) {
                    j4m j4m = r1m.c;
                    if (j4m.c.e() == -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        int t = r1m.t();
                        if (t == -1) {
                            r1m.I(r1m, 0, null, false, false, 15);
                            return;
                        }
                        ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
                        int c = thumbLineLayoutManager.c(t);
                        if (c == 0) {
                            r1m.I(r1m, 0, null, false, false, 15);
                            return;
                        }
                        r1m.m();
                        float sign = (thumbLineLayoutManager.a(t).f14518a / ((float) 2)) * ((float) MathKt.getSign(c));
                        COUISpringInterpolator cOUISpringInterpolator = r1m.u;
                        COUISpringAnimation b = a.b();
                        b.setMinimumVisibleChange(0.002f);
                        b.addUpdateListener(new o1m(c, sign, r1m, t));
                        r1m.m.add(b);
                        b.start();
                        return;
                    }
                }
                if (i == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r1m.I(r1m, 0, null, false, z2, 7);
            } else {
                r1m.j(r1m);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onScrolled(androidx.recyclerview.widget.RecyclerView r7, int r8, int r9) {
            /*
                r6 = this;
                java.lang.String r8 = "recyclerView"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
                com.oplus.aiunit.vision.r1m r0 = com.oplus.aiunit.vision.r1m.this
                boolean r6 = r0.z()
                if (r6 == 0) goto L_0x000f
                goto L_0x0042
            L_0x000f:
                boolean r6 = r0.B()
                r7 = 1
                com.oplus.aiunit.vision.j4m r8 = r0.c
                if (r6 == 0) goto L_0x0030
                int r6 = r0.t()
                com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r9 = r0.u()
                com.oplus.gallery.photo_page.ui.section.thumblinesection.b r1 = r0.d
                boolean r6 = r1.b(r6, r9)
                if (r6 == 0) goto L_0x0030
                com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager r6 = r8.c
                boolean r6 = r6.d
                if (r6 != 0) goto L_0x0030
                r6 = r7
                goto L_0x0031
            L_0x0030:
                r6 = 0
            L_0x0031:
                if (r6 == 0) goto L_0x0036
                r0.H(r7)
            L_0x0036:
                com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager r6 = r8.c
                int r1 = r6.c
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 14
                com.oplus.aiunit.vision.r1m.I(r0, r1, r2, r3, r4, r5)
            L_0x0042:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r1m.c.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class d extends cu4.a {
        public static final Pools.SimplePool<d> g = new Pools.SimplePool<>(3);
        public PhotoCoordinateLayoutInfoManager.PresentationType e;

        /* renamed from: a  reason: collision with root package name */
        public int f9245a = 0;
        public View b = null;
        public int c = 0;
        public boolean d = false;
        public PhotoItemViewData f = null;

        /* compiled from: ThumbLineContract.kt */
        @SourceDebugExtension({"SMAP\nThumbLineContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract$ThumbLineContractState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1663:1\n1#2:1664\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a {
            public static d a(d dVar) {
                d dVar2 = null;
                if (dVar != null) {
                    Pools.SimplePool<d> simplePool = d.g;
                    d a2 = a(null);
                    a2.f9245a = dVar.f9245a;
                    a2.c = dVar.c;
                    a2.d = dVar.d;
                    a2.e = dVar.e;
                    a2.f = dVar.f;
                    return a2;
                }
                d acquire = d.g.acquire();
                if (acquire != null) {
                    acquire.f9245a = 0;
                    acquire.c = 0;
                    acquire.d = false;
                    acquire.e = PhotoCoordinateLayoutInfoManager.PresentationType.Preview;
                    acquire.f = null;
                    dVar2 = acquire;
                }
                if (dVar2 == null) {
                    return new d();
                }
                return dVar2;
            }
        }

        static {
            new a();
        }

        public d() {
            PhotoCoordinateLayoutInfoManager.PresentationType presentationType = PhotoCoordinateLayoutInfoManager.PresentationType.Preview;
            this.e = presentationType;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f9245a == dVar.f9245a && Intrinsics.areEqual(this.b, dVar.b) && this.c == dVar.c && this.d == dVar.d && this.e == dVar.e && Intrinsics.areEqual(this.f, dVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Integer.hashCode(this.f9245a) * 31;
            View view = this.b;
            int i2 = 0;
            if (view == null) {
                i = 0;
            } else {
                i = view.hashCode();
            }
            int hashCode2 = (this.e.hashCode() + rd5.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31)) * 31;
            PhotoItemViewData photoItemViewData = this.f;
            if (photoItemViewData != null) {
                i2 = photoItemViewData.hashCode();
            }
            return hashCode2 + i2;
        }

        public final String toString() {
            return "ThumbLineContractState(currPos=" + this.f9245a + ", currView=" + this.b + ", scrollState=" + this.c + ", isInterruptingScroll=" + this.d + ", presentationType=" + this.e + ", currentViewData=" + this.f + ')';
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[animItemPresentingDetailIfNeeded] unnecessary animate because item isn't local video";
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ PhotoItemViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, PhotoItemViewData photoItemViewData) {
            super(0);
            this.$position = i;
            this.$viewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[animItemPresentingDetailIfNeeded] position=" + this.$position + ", viewData=" + this.$viewData;
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[animScrollToItem]:scrollToItemAnimator canceled ,skip requestUpdateSelection.";
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $dstPosition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$dstPosition = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[animScrollToItem] dst viewData not found, dstPosition=" + this.$dstPosition;
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $srcPosition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i) {
            super(0);
            this.$srcPosition = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[animScrollToItem] src viewData not found, srcPosition=" + this.$srcPosition;
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $pos;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$pos = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[layoutByPosition] data not loaded , mark pending position " + this.$pos;
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function3<Map<Integer, ? extends ThumbLineLayoutManager.g>, Integer, Integer, ThumbLineLayoutManager.a> {
        final /* synthetic */ ThumbLineLayoutManager.g $itemLayoutInfo;
        final /* synthetic */ int $pos;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i, ThumbLineLayoutManager.g gVar) {
            super(3);
            this.$pos = i;
            this.$itemLayoutInfo = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ ThumbLineLayoutManager.a invoke(Map<Integer, ? extends ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
            return invoke((Map<Integer, ThumbLineLayoutManager.g>) map, num, num2);
        }

        public final ThumbLineLayoutManager.a invoke(Map<Integer, ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
            Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
            return ThumbLineLayoutManager.a.C0856a.a(MapsKt.mapOf(TuplesKt.to(Integer.valueOf(this.$pos), this.$itemLayoutInfo)), this.$pos, 0);
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ r1m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(r1m r1m) {
            super(0);
            this.this$0 = r1m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            hzg.a aVar;
            StringBuilder sb = new StringBuilder("[onCoordinate] invalid trigger : ");
            r1m r1m = this.this$0;
            COUISpringInterpolator cOUISpringInterpolator = r1m.u;
            lu4<CS> lu4 = r1m.b;
            sb.append((lu4 == 0 || (aVar = (hzg.a) lu4.d) == null) ? null : aVar.f5289a);
            return sb.toString();
        }
    }

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $shouldLock;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z) {
            super(0);
            this.$shouldLock = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateLockSelectionStatus] shouldLock=" + this.$shouldLock;
        }
    }

    static {
        new a();
        COUISpringInterpolator cOUISpringInterpolator = new COUISpringInterpolator(0.8d, 0.0d);
        u = cOUISpringInterpolator;
        v = cOUISpringInterpolator;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r1m(j4m j4m, PhotoThumbLineSection.d dVar, PhotoThumbLineSection.a aVar) {
        super("contract_id_thumb_line");
        Intrinsics.checkNotNullParameter("contract_id_thumb_line", "id");
        Intrinsics.checkNotNullParameter(j4m, "thumbLineUI");
        Intrinsics.checkNotNullParameter(dVar, "thumbLineContractCollaborator");
        Intrinsics.checkNotNullParameter(aVar, "motionCallback");
        this.c = j4m;
        this.d = dVar;
        this.e = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e3, code lost:
        if (r8.h(r13) == true) goto L_0x00e7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void I(com.oplus.aiunit.vision.r1m r16, int r17, com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType r18, boolean r19, boolean r20, int r21) {
        /*
        // Method dump skipped, instructions count: 272
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r1m.I(com.oplus.aiunit.vision.r1m, int, com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType, boolean, boolean, int):void");
    }

    public static void j(r1m r1m) {
        long j2;
        j4m j4m = r1m.c;
        int i2 = j4m.c.c;
        if (i2 == -1) {
            kg8.P("ThumbLineContract", null, new x1m(i2), 2);
            I(r1m, 0, null, false, false, 15);
            return;
        }
        PhotoItemViewData w2 = r1m.w(i2);
        if (w2 == null) {
            kg8.P("ThumbLineContract", null, new c2m(i2), 2);
            I(r1m, 0, null, false, false, 15);
            return;
        }
        r1m.m();
        I(r1m, i2, PhotoCoordinateLayoutInfoManager.PresentationType.Preview, false, true, 4);
        if (w2.n()) {
            j2 = 500;
        } else {
            j2 = 400;
        }
        long max = Math.max(j2, 400L);
        int c2 = j4m.c.c(i2);
        ThumbLineLayoutManager.g a2 = j4m.c.a(i2);
        ThumbLineLayoutManager.g q = q(r1m, 1.0f, w2, PhotoCoordinateLayoutInfoManager.Placement.Center);
        ValueAnimator a3 = a.a();
        COUISpringInterpolator cOUISpringInterpolator = u;
        a3.setInterpolator(cOUISpringInterpolator);
        a3.setDuration(j2);
        ValueAnimator a4 = a.a();
        a4.setInterpolator(cOUISpringInterpolator);
        a4.setDuration(400L);
        b2m b2m = new b2m(c2, a4, r1m, a2, q, a3, i2);
        ValueAnimator a5 = a.a();
        a5.setInterpolator(w);
        a5.setDuration(max);
        a5.addUpdateListener(new oe7(b2m, 1));
        a5.addListener(new a2m(a4, a3));
        a5.addListener(new y1m(a4, a3, b2m));
        a5.addListener(new z1m(r1m, i2));
        r1m.l.add(a5);
        a5.start();
    }

    public static /* synthetic */ ThumbLineLayoutManager.g q(r1m r1m, float f2, PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.Placement placement) {
        return r1m.p(f2, photoItemViewData, placement, PhotoCoordinateLayoutInfoManager.PresentationType.Preview);
    }

    public static PhotoCoordinateLayoutInfoManager.ContentType s(PhotoItemViewData photoItemViewData) {
        if (photoItemViewData.k()) {
            return PhotoCoordinateLayoutInfoManager.ContentType.Image;
        }
        if (photoItemViewData.n()) {
            return PhotoCoordinateLayoutInfoManager.ContentType.Video;
        }
        return PhotoCoordinateLayoutInfoManager.ContentType.Unknown;
    }

    public static ThumbLineLayoutManager.g v(ThumbLineLayoutManager.g gVar, ThumbLineLayoutManager.g gVar2, float f2) {
        float f3 = gVar.f14518a;
        float a2 = kw5.a(gVar2.f14518a, f3, f2, f3);
        float f4 = gVar.b;
        float a3 = kw5.a(gVar2.b, f4, f2, f4);
        float f5 = gVar.c;
        float a4 = kw5.a(gVar2.c, f5, f2, f5);
        float f6 = gVar.d;
        float a5 = kw5.a(gVar2.d, f6, f2, f6);
        float f7 = gVar.e;
        float a6 = kw5.a(gVar2.e, f7, f2, f7);
        Pools.SimplePool<ThumbLineLayoutManager.g> simplePool = ThumbLineLayoutManager.g.f;
        ThumbLineLayoutManager.g a7 = ThumbLineLayoutManager.g.a.a(null);
        a7.f14518a = a2;
        a7.b = a3;
        a7.c = a4;
        a7.d = a5;
        a7.e = a6;
        return a7;
    }

    public final boolean A() {
        eng.a x = x();
        if (x == null || x.d == 0) {
            return false;
        }
        return true;
    }

    public final boolean B() {
        boolean z;
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType;
        if (t() == -1) {
            return false;
        }
        d c2 = c();
        if (c2 == null || (presentationType = c2.e) == null || !presentationType.isDetail()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final boolean C() {
        boolean z;
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType;
        if (t() == -1) {
            return false;
        }
        d c2 = c();
        if (c2 == null || (presentationType = c2.e) == null || !presentationType.isPreview()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        boolean z;
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType;
        if (t() == -1) {
            return false;
        }
        d c2 = c();
        if (c2 == null || (presentationType = c2.e) == null || !presentationType.isThumbnail()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final boolean E(int i2) {
        PhotoItemViewData w2 = w(i2);
        if (w2 == null) {
            this.p = i2;
            kg8.z("ThumbLineContract", null, new l(i2));
            return true;
        }
        this.p = -1;
        this.c.c.l(this.o, new m(i2, q(this, 1.0f, w2, PhotoCoordinateLayoutInfoManager.Placement.Center)));
        I(this, i2, PhotoCoordinateLayoutInfoManager.PresentationType.Preview, false, false, 12);
        return false;
    }

    public final void F(int i2) {
        boolean z;
        j4m j4m = this.c;
        boolean isInLayout = j4m.f5749a.isInLayout();
        ThumbLineRecyclerView thumbLineRecyclerView = j4m.f5749a;
        if (isInLayout || thumbLineRecyclerView.hasPendingAdapterUpdates()) {
            thumbLineRecyclerView.removeCallbacks(this.r);
            k1m k1m = new k1m(i2, 0, this);
            this.r = k1m;
            thumbLineRecyclerView.post(k1m);
            return;
        }
        ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
        int i3 = thumbLineLayoutManager.c;
        if (i3 == -1) {
            Object value = this.t.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.s = ((AccessibilityManager) value).isEnabled();
            thumbLineLayoutManager.j(i2, "setSelection", false);
            E(i2);
        } else if (i3 != i2) {
            int findFirstVisibleItemPosition = thumbLineLayoutManager.findFirstVisibleItemPosition();
            if (i2 > thumbLineLayoutManager.findLastVisibleItemPosition() || findFirstVisibleItemPosition > i2) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                thumbLineLayoutManager.j(i2, "setSelection", false);
                E(i2);
                return;
            }
            l(i2);
        }
    }

    public final boolean G() {
        Object value = this.t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean z = false;
        if (!((AccessibilityManager) value).isEnabled()) {
            return false;
        }
        boolean z2 = this.s;
        Iterator<View> it = ViewGroupKt.getChildren(this.c.f5749a).iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().isAccessibilityFocused()) {
                    z = true;
                    break;
                }
            } else {
                break;
            }
        }
        return z2 | z;
    }

    public final void H(boolean z) {
        ThumbLineLayoutManager.AlignMode alignMode;
        kg8.i("ThumbLineContract", new o(z), 2);
        this.n = false;
        ThumbLineLayoutManager thumbLineLayoutManager = this.c.c;
        thumbLineLayoutManager.d = z;
        if (z || B()) {
            alignMode = ThumbLineLayoutManager.AlignMode.ItemSizeRange;
        } else {
            alignMode = ThumbLineLayoutManager.AlignMode.ItemCenter;
        }
        Intrinsics.checkNotNullParameter(alignMode, "<set-?>");
        thumbLineLayoutManager.f = alignMode;
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final List<String> b() {
        return CollectionsKt.listOf((Object[]) new String[]{"contract_id_photo_pager", "contract_id_photo_preview"});
    }

    @Override // com.oplus.aiunit.vision.cu4
    @SuppressLint({"ClickableViewAccessibility"})
    public final void d() {
        j4m j4m = this.c;
        j4m.f5749a.addOnScrollListener(this.h);
        ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
        thumbLineLayoutManager.getClass();
        f3m f3m = this.g;
        Intrinsics.checkNotNullParameter(f3m, "listener");
        ArrayList arrayList = thumbLineLayoutManager.p;
        if (!arrayList.contains(f3m)) {
            arrayList.add(f3m);
        }
        thumbLineLayoutManager.g = this.f;
        thumbLineLayoutManager.h = this.i;
        ThumbLineAdapter thumbLineAdapter = j4m.b;
        thumbLineAdapter.getClass();
        b bVar = this.j;
        Intrinsics.checkNotNullParameter(bVar, "listener");
        thumbLineAdapter.d.add(bVar);
        this.d.e().observeForever(this.q);
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void e(hzg.b bVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_EVENT);
        if (bVar instanceof hzg.b.c) {
            F(((hzg.b.c) bVar).f5292a);
        } else if (bVar instanceof hzg.b.C0242b) {
            F(((hzg.b.C0242b) bVar).f5291a);
        } else {
            boolean z2 = bVar instanceof hzg.b.h;
            j4m j4m = this.c;
            if (z2) {
                hzg.b.h hVar = (hzg.b.h) bVar;
                if (!Intrinsics.areEqual(hVar.f5297a, this.f2990a)) {
                    ThumbLineRecyclerView thumbLineRecyclerView = j4m.f5749a;
                    if (hVar.b == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    thumbLineRecyclerView.setUserInputEnabled(z);
                }
            } else if (bVar instanceof hzg.b.g) {
                j4m.f5749a.stopScroll();
            } else if (bVar instanceof hzg.b.i) {
                ThumbLineLayoutManager.g a2 = PhotoCoordinateLayoutInfoManager.a(j4m.d, PhotoCoordinateLayoutInfoManager.ContentType.Image, null, null, false, 14);
                ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
                thumbLineLayoutManager.getClass();
                Intrinsics.checkNotNullParameter(a2, "<set-?>");
                thumbLineLayoutManager.f14516a = a2;
                PhotoItemViewData w2 = w(thumbLineLayoutManager.c);
                if (w2 != null) {
                    thumbLineLayoutManager.l(true, new v2m(this, PhotoCoordinateLayoutInfoManager.a(j4m.d, s(w2), w2, u(), false, 8)));
                }
            } else {
                kg8.P("ThumbLineContract", null, new w2m(this), 2);
            }
        }
        this.o = true;
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void f() {
        String str;
        boolean z;
        boolean z2;
        hzg.a aVar;
        lu4<CS> lu4 = this.b;
        if (lu4 == 0 || (aVar = (hzg.a) lu4.d) == null) {
            str = null;
        } else {
            str = aVar.f5289a;
        }
        boolean z3 = true;
        if (Intrinsics.areEqual(str, this.f2990a)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str, "contract_id_photo_preview");
        }
        if (z) {
            return;
        }
        if (Intrinsics.areEqual(str, "contract_id_photo_pager")) {
            eng.a x = x();
            if (x == null) {
                kg8.P("ThumbLineContract", null, t2m.INSTANCE, 2);
            } else if (!A()) {
                kg8.i("ThumbLineContract", o2m.INSTANCE, 2);
            } else if (!z()) {
                kg8.i("ThumbLineContract", p2m.INSTANCE, 2);
            } else {
                m();
                n();
                if (x.b == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                j4m j4m = this.c;
                if (z2) {
                    kg8.i("ThumbLineContract", q2m.INSTANCE, 2);
                    ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
                    int e2 = thumbLineLayoutManager.e();
                    kg8.c("ThumbLineLayoutManager", 3, new u3m(e2, thumbLineLayoutManager));
                    thumbLineLayoutManager.j(e2, "requestUpdateSelection", false);
                    E(j4m.c.c);
                    return;
                }
                kg8.i("ThumbLineContract", r2m.INSTANCE, 2);
                ThumbLineLayoutManager.a r = r(x);
                if (r != null) {
                    j4m.c.l(this.o, new u2m(r));
                }
                int i2 = x.c;
                if (j4m.c.c == i2) {
                    z3 = false;
                }
                if (z3) {
                    kg8.i("ThumbLineContract", s2m.INSTANCE, 2);
                    j4m.f5749a.post(new Runnable(i2) { // from class: com.oplus.aiunit.vision.l1m
                        public final /* synthetic */ int b;

                        {
                            this.b = r2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            r1m r1m = r1m.this;
                            Intrinsics.checkNotNullParameter(r1m, "this$0");
                            r1m.c.c.j(this.b, "setSelection", false);
                        }
                    });
                }
            }
        } else {
            kg8.P("ThumbLineContract", null, new n(this), 2);
        }
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void g() {
        j4m j4m = this.c;
        j4m.f5749a.removeOnScrollListener(this.h);
        ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
        thumbLineLayoutManager.getClass();
        f3m f3m = this.g;
        Intrinsics.checkNotNullParameter(f3m, "listener");
        thumbLineLayoutManager.p.remove(f3m);
        thumbLineLayoutManager.g = null;
        thumbLineLayoutManager.h = null;
        ThumbLineAdapter thumbLineAdapter = j4m.b;
        thumbLineAdapter.getClass();
        b bVar = this.j;
        Intrinsics.checkNotNullParameter(bVar, "listener");
        thumbLineAdapter.d.remove(bVar);
        this.d.e().removeObserver(this.q);
    }

    public final boolean k(int i2, PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
        PhotoThumbLineAnimator photoThumbLineAnimator;
        boolean z;
        boolean z2;
        boolean z3;
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType2;
        if (y()) {
            return false;
        }
        j4m j4m = this.c;
        RecyclerView.ItemAnimator itemAnimator = j4m.f5749a.getItemAnimator();
        if (itemAnimator instanceof PhotoThumbLineAnimator) {
            photoThumbLineAnimator = (PhotoThumbLineAnimator) itemAnimator;
        } else {
            photoThumbLineAnimator = null;
        }
        if (photoThumbLineAnimator == null || !photoThumbLineAnimator.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return false;
        }
        n();
        if (i2 != t()) {
            return false;
        }
        if ((presentationType != null && presentationType != u()) || A()) {
            return false;
        }
        PhotoItemViewData w2 = w(i2);
        if (w2 == null || !w2.n()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            return false;
        }
        Intrinsics.checkNotNullParameter(w2, "<this>");
        if (!w2.l.getBoolean("key_shared_video_downloaded", true) || w2.m()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            kg8.i("ThumbLineContract", e.INSTANCE, 2);
            return false;
        }
        kg8.i("ThumbLineContract", new f(i2, w2), 2);
        kg8.i("ThumbLineContract", new e2m(i2, w2), 2);
        m();
        ThumbLineLayoutManager.g a2 = j4m.c.a(i2);
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType3 = PhotoCoordinateLayoutInfoManager.PresentationType.Detail;
        double d2 = this.d.d(i2, presentationType3);
        float f2 = a2.f14518a;
        double d3 = ((double) (f2 / ((float) 2))) - (((double) f2) * d2);
        if (B()) {
            presentationType3 = PhotoCoordinateLayoutInfoManager.PresentationType.Preview;
        }
        ThumbLineLayoutManager.g p = p(1.0f, w2, PhotoCoordinateLayoutInfoManager.Placement.Center, presentationType3);
        if (presentationType3.isDetail()) {
            presentationType2 = presentationType3;
        } else {
            presentationType2 = u();
        }
        I(this, 0, presentationType2, true, true, 1);
        COUISpringAnimation b2 = a.b();
        b2.setMinimumVisibleChange(0.002f);
        b2.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(a2, p, presentationType3, d3) { // from class: com.oplus.aiunit.vision.m1m
            public final /* synthetic */ ThumbLineLayoutManager.g b;
            public final /* synthetic */ ThumbLineLayoutManager.g c;
            public final /* synthetic */ PhotoCoordinateLayoutInfoManager.PresentationType d;
            public final /* synthetic */ double e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f3, float f4) {
                double d4;
                r1m r1m = r1m.this;
                Intrinsics.checkNotNullParameter(r1m, "this$0");
                ThumbLineLayoutManager.g gVar = this.b;
                Intrinsics.checkNotNullParameter(gVar, "$oldItemLayoutInfo");
                ThumbLineLayoutManager.g gVar2 = this.c;
                Intrinsics.checkNotNullParameter(gVar2, "$newItemLayoutInfo");
                PhotoCoordinateLayoutInfoManager.PresentationType presentationType4 = this.d;
                Intrinsics.checkNotNullParameter(presentationType4, "$newPresentationType");
                r1m.n();
                int t = r1m.t();
                if (r1m.t() == -1) {
                    kg8.P("ThumbLineContract", null, f2m.INSTANCE, 2);
                    return;
                }
                ThumbLineLayoutManager.g v2 = r1m.v(gVar, gVar2, f3);
                double d5 = r1m.d.d(t, PhotoCoordinateLayoutInfoManager.PresentationType.Detail);
                boolean isDetail = presentationType4.isDetail();
                double d6 = this.e;
                if (isDetail) {
                    float f5 = v2.f14518a;
                    d4 = (((double) (f5 / ((float) 2))) - (((double) f5) * d5)) - (d6 * ((double) (((float) 1) - f3)));
                } else {
                    d4 = d6 * ((double) (((float) 1) - f3));
                }
                r1m.c.c.l(r1m.o, new g2m(t, v2, d4));
            }
        });
        b2.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(w2, presentationType3) { // from class: com.oplus.aiunit.vision.n1m
            public final /* synthetic */ PhotoItemViewData b;
            public final /* synthetic */ PhotoCoordinateLayoutInfoManager.PresentationType c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z4, float f3, float f4) {
                PhotoItemViewData photoItemViewData;
                r1m r1m = r1m.this;
                Intrinsics.checkNotNullParameter(r1m, "this$0");
                PhotoItemViewData photoItemViewData2 = this.b;
                Intrinsics.checkNotNullParameter(photoItemViewData2, "$viewData");
                PhotoCoordinateLayoutInfoManager.PresentationType presentationType4 = this.c;
                Intrinsics.checkNotNullParameter(presentationType4, "$newPresentationType");
                r1m.n();
                r1m.d c2 = r1m.c();
                if (c2 != null) {
                    photoItemViewData = c2.f;
                } else {
                    photoItemViewData = null;
                }
                if (!photoItemViewData2.h(photoItemViewData)) {
                    presentationType4 = r1m.u();
                }
                r1m.I(r1m, 0, presentationType4, false, false, 9);
            }
        });
        this.m.add(b2);
        b2.start();
        return true;
    }

    public final void l(int i2) {
        float f2;
        long j2;
        int i3;
        long j3;
        long j4;
        int t = t();
        if (i2 != t) {
            PhotoItemViewData w2 = w(t);
            if (w2 == null) {
                kg8.P("ThumbLineContract", null, new k(t), 2);
                return;
            }
            PhotoItemViewData w3 = w(i2);
            if (w3 == null) {
                kg8.P("ThumbLineContract", null, new h(i2), 2);
                return;
            }
            m();
            boolean n2 = w3.n();
            j4m j4m = this.c;
            ThumbLineLayoutManager.g a2 = j4m.c.a(i2);
            PhotoCoordinateLayoutInfoManager.Placement placement = PhotoCoordinateLayoutInfoManager.Placement.Center;
            ThumbLineLayoutManager.g p = p(1.0f, w3, placement, PhotoCoordinateLayoutInfoManager.PresentationType.Preview);
            boolean n3 = w2.n();
            ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
            ThumbLineLayoutManager.g a3 = thumbLineLayoutManager.a(t);
            ThumbLineLayoutManager.g p2 = p(1.0f, w2, placement, PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail);
            int c2 = thumbLineLayoutManager.c(t);
            int abs = Math.abs(i2 - t);
            float f3 = p2.d;
            float f4 = p2.e;
            float f5 = p2.f14518a;
            float f6 = f3 + f4 + f5;
            if (t < i2) {
                f2 = -(((f6 * ((float) abs)) - ((f5 / 2.0f) + f3)) + (p.f14518a / 2.0f) + p.d);
            } else {
                f2 = ((f6 * ((float) abs)) - ((f5 / 2.0f) + f4)) + (p.f14518a / 2.0f) + p.e;
            }
            float f7 = f2 - ((float) c2);
            long j5 = 400;
            long j6 = 600;
            if (!n2) {
                j2 = 400;
            } else {
                j2 = 600;
            }
            float f8 = a3.f14518a;
            if (n3) {
                if (!B()) {
                    j5 = 300;
                } else {
                    j5 = RangesKt.coerceIn((long) (((f8 / PhotoCoordinateLayoutInfoManager.a(j4m.d, PhotoCoordinateLayoutInfoManager.ContentType.Video, null, PhotoCoordinateLayoutInfoManager.PresentationType.Detail, true, 2).f14518a) * ((float) 500)) + ((float) 400)), 400L, 900L);
                }
            }
            if (B()) {
                j4 = j5;
                i3 = t;
                j3 = j2;
            } else {
                if (n3 && n2) {
                    j6 = 900;
                } else if (n3) {
                    j6 = 700;
                } else if (n2) {
                    j6 = 800;
                }
                j4 = j6;
                j3 = j2;
                i3 = t;
            }
            long max = Math.max(j5, Math.max(j3, j4));
            long coerceAtLeast = RangesKt.coerceAtLeast(max - j3, 0L);
            ValueAnimator a4 = a.a();
            COUISpringInterpolator cOUISpringInterpolator = v;
            a4.setInterpolator(cOUISpringInterpolator);
            a4.setDuration(j5);
            ValueAnimator a5 = a.a();
            a5.setInterpolator(cOUISpringInterpolator);
            a5.setDuration(j3);
            a5.setStartDelay(coerceAtLeast);
            ValueAnimator a6 = a.a();
            a6.setInterpolator(cOUISpringInterpolator);
            a6.setDuration(j4);
            j2m j2m = new j2m(c2, f7, a6, this, a3, p2, a4, a2, p, a5, i3, i2);
            ValueAnimator a7 = a.a();
            a7.setInterpolator(w);
            a7.setDuration(max);
            a7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(j2m) { // from class: com.oplus.aiunit.vision.p1m

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function0 f8315a;

                {
                    this.f8315a = r1;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Function0 function0 = this.f8315a;
                    Intrinsics.checkNotNullParameter(function0, "$updateAnimatedLayoutInfo");
                    Intrinsics.checkNotNullParameter(valueAnimator, "it");
                    function0.invoke();
                }
            });
            a7.addListener(new i2m(a6, a4, a5));
            a7.addListener(new h2m(a6, a4, a5, j2m));
            h(new hzg.b.e(i3, i2));
            I(this, 0, null, true, true, 3);
            thumbLineLayoutManager.j(i2, "setSelection", false);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            a7.addListener(new i(booleanRef));
            a7.addListener(new j(this, i3, i2, booleanRef));
            this.l.add(a7);
            a7.start();
        }
    }

    public final void m() {
        LinkedHashSet<ValueAnimator> linkedHashSet = this.l;
        for (ValueAnimator valueAnimator : linkedHashSet) {
            valueAnimator.cancel();
        }
        LinkedHashSet<COUISpringAnimation> linkedHashSet2 = this.m;
        for (COUISpringAnimation cOUISpringAnimation : linkedHashSet2) {
            cOUISpringAnimation.cancel();
        }
        linkedHashSet.clear();
        linkedHashSet2.clear();
    }

    public final void n() {
        j4m j4m = this.c;
        if (j4m.f5749a.hasPendingAdapterUpdates()) {
            j4m.f5749a.scrollBy(0, 0);
        }
    }

    public final ThumbLineLayoutManager.a o(int i2, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, int i3, PhotoItemViewData photoItemViewData) {
        kg8.i("ThumbLineContract", new n2m(i2, presentationType, i3, photoItemViewData), 2);
        ThumbLineLayoutManager.g p = p(1.0f, photoItemViewData, PhotoCoordinateLayoutInfoManager.Placement.Center, presentationType);
        Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
        return ThumbLineLayoutManager.a.C0856a.a(MapsKt.mapOf(TuplesKt.to(Integer.valueOf(i2), p)), i2, i3);
    }

    public final ThumbLineLayoutManager.g p(float f2, PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.Placement placement, PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
        int i2;
        int i3;
        if (photoItemViewData.e() == 90 || photoItemViewData.e() == 270) {
            i2 = photoItemViewData.c();
        } else {
            i2 = photoItemViewData.g();
        }
        if (photoItemViewData.e() == 90 || photoItemViewData.e() == 270) {
            i3 = photoItemViewData.g();
        } else {
            i3 = photoItemViewData.c();
        }
        PhotoCoordinateLayoutInfoManager.a aVar = new PhotoCoordinateLayoutInfoManager.a(photoItemViewData, presentationType, f2, s(photoItemViewData), i2, i3, placement);
        PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager = this.c.d;
        photoCoordinateLayoutInfoManager.getClass();
        Intrinsics.checkNotNullParameter(aVar, "state");
        com.oplus.gallery.photo_page.ui.section.thumblinesection.c b2 = photoCoordinateLayoutInfoManager.b(aVar.d);
        Pools.SimplePool<ThumbLineLayoutManager.g> simplePool = ThumbLineLayoutManager.g.f;
        ThumbLineLayoutManager.g a2 = ThumbLineLayoutManager.g.a.a(null);
        a2.f14518a = b2.a(aVar);
        a2.b = b2.b(aVar);
        a2.c = b2.c(aVar);
        b2.h(aVar);
        a2.d = b2.e(aVar);
        a2.e = b2.g(aVar);
        return a2;
    }

    public final ThumbLineLayoutManager.a r(eng.a aVar) {
        boolean z;
        int i2;
        PhotoItemViewData w2;
        if (aVar.b == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z || (w2 = w((i2 = aVar.f3774a))) == null) {
            return null;
        }
        float f2 = (float) 1;
        float f3 = f2 - aVar.b;
        ThumbLineLayoutManager.g q = q(this, f3, w2, PhotoCoordinateLayoutInfoManager.Placement.End);
        int i3 = aVar.f3774a + 1;
        PhotoItemViewData w3 = w(i3);
        if (w3 == null) {
            return null;
        }
        ThumbLineLayoutManager.g q2 = q(this, aVar.b, w3, PhotoCoordinateLayoutInfoManager.Placement.Start);
        PhotoCoordinateLayoutInfoManager.Placement placement = PhotoCoordinateLayoutInfoManager.Placement.Center;
        float f4 = (q(this, 1.0f, w3, placement).f14518a / 2.0f) + (q(this, 0.0f, w2, placement).f14518a / ((float) 2));
        PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager = this.c.d;
        PhotoCoordinateLayoutInfoManager.ContentType s = s(w3);
        photoCoordinateLayoutInfoManager.getClass();
        Intrinsics.checkNotNullParameter(s, "type");
        float f5 = f2 - f3;
        Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
        return ThumbLineLayoutManager.a.C0856a.a(MapsKt.mapOf(TuplesKt.to(Integer.valueOf(i2), q), TuplesKt.to(Integer.valueOf(i3), q2)), i2, -((int) (f5 * (photoCoordinateLayoutInfoManager.b(s).f() + f4))));
    }

    public final int t() {
        d c2 = c();
        if (c2 != null) {
            return c2.f9245a;
        }
        return -1;
    }

    public final PhotoCoordinateLayoutInfoManager.PresentationType u() {
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType;
        d c2 = c();
        if (c2 == null || (presentationType = c2.e) == null) {
            return PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail;
        }
        return presentationType;
    }

    public final PhotoItemViewData w(int i2) {
        return this.d.c(i2);
    }

    public final eng.a x() {
        lu4<CS> lu4 = this.b;
        if (lu4 != 0) {
            return (eng.a) lu4.a("contract_id_photo_pager");
        }
        return null;
    }

    public final boolean y() {
        d c2 = c();
        if (c2 != null) {
            return c2.d;
        }
        return false;
    }

    public final boolean z() {
        if (this.c.f5749a.getScrollState() == 0) {
            return true;
        }
        return false;
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n1044#4,2:140\n97#5:142\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class i implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.BooleanRef f9246a;

        public i(Ref.BooleanRef booleanRef) {
            this.f9246a = booleanRef;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f9246a.element = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 ThumbLineContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/ThumbLineContract\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 6 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n1047#3,2:139\n1050#3,9:142\n1#4:141\n98#5:151\n97#6:152\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class j implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ r1m f9247a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ Ref.BooleanRef d;

        public j(r1m r1m, int i, int i2, Ref.BooleanRef booleanRef) {
            this.f9247a = r1m;
            this.b = i;
            this.c = i2;
            this.d = booleanRef;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            r1m.I(this.f9247a, 0, PhotoCoordinateLayoutInfoManager.PresentationType.Preview, false, false, 9);
            r1m r1m = this.f9247a;
            d c = r1m.c();
            if (c != null) {
                r1m.h(new hzg.b.f(c.f9245a));
            }
            int i = this.b;
            int i2 = this.c;
            r1m.h(new hzg.b.d(i, i2));
            boolean z = this.d.element;
            j4m j4m = r1m.c;
            if (!z) {
                ThumbLineLayoutManager thumbLineLayoutManager = j4m.c;
                thumbLineLayoutManager.getClass();
                kg8.c("ThumbLineLayoutManager", 3, new u3m(i2, thumbLineLayoutManager));
                thumbLineLayoutManager.j(i2, "requestUpdateSelection", false);
            } else {
                kg8.i("ThumbLineContract", g.INSTANCE, 2);
            }
            r1m.E(j4m.c.c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
