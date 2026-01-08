package com.oplus.gallery.timelinepage.presentation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.a72;
import com.oplus.aiunit.vision.a9o;
import com.oplus.aiunit.vision.aza;
import com.oplus.aiunit.vision.b72;
import com.oplus.aiunit.vision.b9o;
import com.oplus.aiunit.vision.c72;
import com.oplus.aiunit.vision.c9o;
import com.oplus.aiunit.vision.d72;
import com.oplus.aiunit.vision.d95;
import com.oplus.aiunit.vision.d9o;
import com.oplus.aiunit.vision.e72;
import com.oplus.aiunit.vision.e9o;
import com.oplus.aiunit.vision.f95;
import com.oplus.aiunit.vision.fnn;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.gnh;
import com.oplus.aiunit.vision.i62;
import com.oplus.aiunit.vision.i72;
import com.oplus.aiunit.vision.is1;
import com.oplus.aiunit.vision.jnn;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mi5;
import com.oplus.aiunit.vision.ocm;
import com.oplus.aiunit.vision.ow1;
import com.oplus.aiunit.vision.pne;
import com.oplus.aiunit.vision.qna;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.wii;
import com.oplus.aiunit.vision.x62;
import com.oplus.aiunit.vision.y8o;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.z62;
import com.oplus.aiunit.vision.z8o;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.draw.TimelineImmersiveDrawer;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: YearMonthPresentation.kt */
@SourceDebugExtension({"SMAP\nYearMonthPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YearMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/YearMonthPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,681:1\n1#2:682\n1855#3,2:683\n1855#3,2:685\n215#4,2:687\n215#4,2:689\n*S KotlinDebug\n*F\n+ 1 YearMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/YearMonthPresentation\n*L\n202#1:683,2\n276#1:685,2\n296#1:687,2\n364#1:689,2\n*E\n"})
/* loaded from: classes10.dex */
public final class a extends jt1<aza> {
    public final CoroutineScope D;
    public com.oplus.gallery.business_lib.timeline.diff.a F;
    public com.oplus.gallery.business_lib.timeline.diff.b G;
    public TimelineImmersiveDrawer H;
    public a72 O;
    public qna P;
    public int Q;
    public final String E = "TIMELINE.BlockPresentation#" + this.i.f4628a;
    public final PickedDayPresentation.TitleDisplayMode R = PickedDayPresentation.TitleDisplayMode.HOVER_MODE;
    public boolean S = true;
    public final Lazy T = LazyKt.lazy(new e9o(this));
    public final Lazy U = LazyKt.lazy(new y8o(this));

    /* compiled from: YearMonthPresentation.kt */
    @SourceDebugExtension({"SMAP\nYearMonthPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YearMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/YearMonthPresentation$BlockAccessibilityTouchHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,681:1\n1855#2,2:682\n*S KotlinDebug\n*F\n+ 1 YearMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/YearMonthPresentation$BlockAccessibilityTouchHelper\n*L\n662#1:682,2\n*E\n"})
    /* renamed from: com.oplus.gallery.timelinepage.presentation.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public final class C1024a extends gnh {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public C1024a() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:50:0x00f6 A[Catch: all -> 0x00f1, TRY_LEAVE, TryCatch #0 {all -> 0x00f1, blocks: (B:43:0x00e9, B:50:0x00f6), top: B:60:0x00e9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0107  */
        @Override // com.oplus.aiunit.vision.gnh
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(com.oplus.aiunit.vision.fnn r12) {
            /*
            // Method dump skipped, instructions count: 307
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.presentation.a.C1024a.a(com.oplus.aiunit.vision.fnn):void");
        }

        @Override // com.oplus.aiunit.vision.gnh
        public final int c(int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(str, "elementType");
            int hashCode = str.hashCode();
            if (hashCode == -984321715 ? str.equals("elementSlotItem") : hashCode == -583659332 ? str.equals("elementTitle") : hashCode == 2003592913 && str.equals("elementLocation")) {
                return jnn.a(i, str);
            }
            return Integer.MIN_VALUE;
        }

        @Override // com.oplus.aiunit.vision.gnh
        public final ArrayList d() {
            Iterable iterable;
            a aVar = a.this;
            if (aVar.S) {
                iterable = RangesKt___RangesKt.reversed(aVar.i().n);
            } else {
                iterable = aVar.i().n;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                fnn b = b(nextInt, -1, "elementTitle");
                if (b != null) {
                    arrayList.add(b);
                }
                fnn b2 = b(nextInt, -1, "elementLocation");
                if (b2 != null) {
                    arrayList.add(b2);
                }
                fnn b3 = b(nextInt, -1, "elementSlotItem");
                if (b3 != null) {
                    arrayList.add(b3);
                }
            }
            return arrayList;
        }
    }

    /* compiled from: YearMonthPresentation.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15598a;

        static {
            int[] iArr = new int[TimeNodeType.values().length];
            try {
                iArr[TimeNodeType.MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeNodeType.YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15598a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb);
        Intrinsics.checkNotNullParameter(glb, "config");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.D = lifecycleCoroutineScope;
    }

    public static boolean V(gam gam, glb glb) {
        int i = b.f15598a[glb.e.ordinal()];
        IntRange intRange = gam.e;
        if (i != 1) {
            if (i == 2 && w65.k(intRange) > 93) {
                return true;
            }
        } else if (w65.k(intRange) > 30) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void A() {
        this.F = new com.oplus.gallery.business_lib.timeline.diff.a(o(), this.S, i(), new z8o(this));
        this.G = new com.oplus.gallery.business_lib.timeline.diff.b(o(), this.S, i(), new a9o(this));
        com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
        if (aVar != null) {
            aVar.k = new b9o(this);
        }
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.H = new TimelineImmersiveDrawer(context, this.i);
        this.O = new a72(this.i);
        this.u = new C1024a();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        boolean z;
        i72 i72;
        qna i722;
        d72 d72;
        i72 i723;
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        BaseLayouter i3 = jt1.i();
        d72 d722 = null;
        if (i == -1 && i2 == -1 && (i3 instanceof e72)) {
            qna qna = this.P;
            if (qna instanceof i72) {
                i723 = (i72) qna;
            } else {
                i723 = null;
            }
            if (i723 != null) {
                if (Intrinsics.areEqual(i723.b, i3)) {
                    d722 = i723;
                }
                if (d722 != null) {
                    return d722;
                }
            }
            i72 i724 = new i72(i(), (e72) i3, o());
            this.P = this.n;
            return i724;
        } else if (i == -100 || i2 == -100) {
            return new pne(i(), jt1.i(), o());
        } else {
            if (i3 instanceof aza) {
                qna qna2 = this.P;
                if (qna2 instanceof d72) {
                    d72 = (d72) qna2;
                } else {
                    d72 = null;
                }
                if (d72 != null) {
                    if (Intrinsics.areEqual(d72.b, i3)) {
                        d722 = d72;
                    }
                    if (d722 != null) {
                        return d722;
                    }
                }
                i722 = new d72(i(), (aza) i3, o());
                this.P = this.n;
            } else if (i3 instanceof e72) {
                qna qna3 = this.P;
                if (qna3 instanceof i72) {
                    i72 = (i72) qna3;
                } else {
                    i72 = null;
                }
                if (i72 != null) {
                    if (Intrinsics.areEqual(i72.b, i3)) {
                        d722 = i72;
                    }
                    if (d722 != null) {
                        return d722;
                    }
                }
                i722 = new i72(i(), (e72) i3, o());
                this.P = this.n;
            } else {
                if (i == -1 || i2 == -1) {
                    z = false;
                } else {
                    z = true;
                }
                return new b72(i(), i3, z);
            }
            return i722;
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void E(boolean z) {
        super.E(z);
        TimelineImmersiveDrawer timelineImmersiveDrawer = this.H;
        if (timelineImmersiveDrawer != null) {
            timelineImmersiveDrawer.e(z);
        }
        a72 a72 = this.O;
        if (a72 != null && a72.d != z) {
            a72.d = z;
            a72.b = 0.0f;
            a72.c = 0.0f;
            a72.g = 0;
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void J(boolean z) {
        if (this.S != z) {
            this.S = z;
            i().V(z);
            com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
            if (aVar != null) {
                aVar.b = z;
            }
            com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
            if (bVar != null) {
                bVar.b = z;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void M() {
        IntRange intRange;
        IntRange intRange2 = i().o;
        IntRange intRange3 = i().n;
        com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
        if (aVar == null || (intRange = aVar.C(intRange2)) == null) {
            intRange = IntRange.Companion.getEMPTY();
        }
        com.oplus.gallery.business_lib.timeline.diff.a aVar2 = this.F;
        if (aVar2 != null) {
            aVar2.A(intRange2, intRange);
        }
        com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
        if (bVar != null) {
            bVar.A(intRange3, intRange3);
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void N(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        super.N(glb);
        this.O = new a72(glb);
        TimelineImmersiveDrawer timelineImmersiveDrawer = this.H;
        if (timelineImmersiveDrawer != null) {
            Intrinsics.checkNotNullParameter(glb, "config");
            timelineImmersiveDrawer.k = glb;
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void O(List<gam> list, mi5 mi5) {
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        i().H0(0);
        super.O(list, mi5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00db, code lost:
        if (r1 == null) goto L_0x00dd;
     */
    @Override // com.oplus.aiunit.vision.jt1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q(int r8) {
        /*
        // Method dump skipped, instructions count: 294
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.presentation.a.Q(int):void");
    }

    public final void R(z62 z62, int i, int i2, int i3) {
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8 = 0;
        if ((i == 0 && !this.S) || (i == i3 - 1 && this.S)) {
            if (this.S) {
                i4 = n().j(i).getLast();
            } else {
                i4 = n().j(i).getFirst();
            }
            aza i9 = i();
            if (i9.A0(i4) == 0 || !i9.F0() || i9.W <= i9.d.b * 4) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (this.S) {
                    glb glb = this.i;
                    if (i2 < glb.b * glb.c) {
                        int i10 = this.i.b;
                        int i11 = ((i4 - i().X) % i10) + 1;
                        z62.b((((((i2 + i10) - 1) / i10) * i10) - i2) + i11);
                        z62.a(i2 - i11);
                        return;
                    }
                }
                int i12 = this.i.b;
                aza i13 = i();
                if (i13.X < 0) {
                    int i14 = i13.d.b;
                    int i15 = i13.X;
                    int i16 = i13.d.b;
                    i8 = ((i15 % i16) + i14) % i16;
                }
                z62.b(i12 - i8);
                z62.a(i2 - z62.n);
                return;
            }
            if (this.S) {
                glb glb2 = this.i;
                int i17 = glb2.b;
                if (i2 < glb2.c * i17) {
                    i8 = ((((i2 + i17) - 1) / i17) * i17) - i2;
                }
            }
            z62.b(i8);
            z62.a(i2);
        } else if ((i != i5 || this.S) && (i != 0 || !this.S)) {
            if (this.S) {
                glb glb3 = this.i;
                int i18 = glb3.b;
                if (i2 < glb3.c * i18) {
                    i8 = ((((i2 + i18) - 1) / i18) * i18) - i2;
                }
            }
            z62.b(i8);
            z62.a(i2);
        } else {
            if (this.S) {
                i6 = n().j(i).getFirst();
            } else {
                i6 = n().j(i).getLast();
            }
            if (i().G0(i6)) {
                aza i19 = i();
                if (i19.X < 0) {
                    int i20 = i19.d.b;
                    int i21 = i19.X;
                    int i22 = i19.d.b;
                    i7 = ((i21 % i22) + i20) % i22;
                } else {
                    i7 = 0;
                }
                z62.a(i2 - ((i7 + i2) % this.i.b));
            } else {
                z62.a(i2);
            }
            if (this.S) {
                glb glb4 = this.i;
                int i23 = glb4.b;
                if (i2 < glb4.c * i23) {
                    i8 = ((((i2 + i23) - 1) / i23) * i23) - i2;
                }
            }
            z62.b(i8);
        }
    }

    public final float S(ocm ocm, ocm ocm2) {
        int i;
        float f;
        float f2;
        aza i2 = i();
        int i3 = ocm.f5616a;
        Lazy<ExecutorCoroutineDispatcher> lazy = BaseLayouter.Q;
        boolean z = false;
        Rect rect = this.e;
        i2.O(false, i3, rect);
        if (rect.isEmpty()) {
            return 1.0f;
        }
        int i4 = rect.top;
        int i5 = ocm.d.bottom + i4 + ocm.k;
        int T = ((i().T() + i4) - i().A) - o().getScrollY();
        int coerceAtLeast = RangesKt.coerceAtLeast(i().d.j, 1);
        if (!i().f && T <= 0) {
            if (T >= 0) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f - (((float) Math.abs(T)) / ((float) coerceAtLeast));
            }
            return ((Number) tgc.f(Float.valueOf(f2), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        } else if (ocm2 == null) {
            return 1.0f;
        } else {
            i().O(false, ocm2.f5616a, rect);
            if (rect.isEmpty()) {
                return 1.0f;
            }
            int i6 = rect.top;
            int i7 = ocm2.d.top + i6 + ocm2.k;
            int abs = Math.abs(i6 - i4);
            int i8 = i().d.j;
            Lazy lazy2 = this.T;
            int intValue = ((Number) lazy2.getValue()).intValue() + i8;
            if (this.S) {
                i = (i7 - i5) - ((Number) lazy2.getValue()).intValue();
            } else {
                i = ((i5 - i7) - (i().d.j * 2)) - ((Number) lazy2.getValue()).intValue();
            }
            int intValue2 = ((Number) this.U.getValue()).intValue();
            if (abs == 0) {
                abs = intValue2;
            } else {
                if (1 <= abs && abs < intValue) {
                    z = true;
                }
                if (z) {
                    T = (intValue - abs) + i;
                } else {
                    abs = intValue2;
                    T = i;
                }
            }
            if (T >= 0) {
                f = 1.0f;
            } else {
                f = 1.0f - (((float) Math.abs(T)) / ((float) abs));
            }
            return ((Number) tgc.f(Float.valueOf(f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        }
    }

    public final int T(int i) {
        int scrollY = i - o().getScrollY();
        if (this.S) {
            return RangesKt.coerceAtLeast((-i().T()) - scrollY, 0);
        }
        glb glb = this.i;
        return RangesKt.coerceAtMost((((i().i - i().k) - glb.j) + glb.k) - scrollY, 0);
    }

    public final boolean U(int i, int i2) {
        gam w;
        gam w2 = i().w(i);
        if (w2 == null || (w = i().w(i2)) == null || !V(w2, this.i) || !V(w, this.i)) {
            return false;
        }
        Rect rect = this.e;
        i().O(true, i, rect);
        int i3 = rect.bottom;
        i().O(true, i2, rect);
        if (i3 >= rect.top) {
            return true;
        }
        return false;
    }

    public final void W(int i, int i2) {
        this.f6034a = i;
        Rect rect = new Rect();
        int i3 = i().A;
        i().N(true, i2, rect);
        int i4 = rect.top;
        BaseLayouter.H(i(), i, o().getHeight(), false, i2, 8);
        i().N(false, i2, rect);
        int i5 = rect.top - i4;
        int i6 = i5 - i3;
        BaseLayouter.U(i(), i5);
        com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
        if (aVar != null) {
            aVar.t(i6);
        }
        com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
        if (bVar != null) {
            bVar.t(i6);
        }
        kg8.e(this.E, "updateWidthAndLayout. isAnimating=" + r() + " anchorIndex=" + i2 + "  scrollPos=" + i3 + "->" + i().A + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + i5 + " scrollLimit=" + i().S() + " offset=" + i6, null);
    }

    @Override // com.oplus.aiunit.vision.jt1, com.oplus.aiunit.vision.mae
    public final void c(String str, IntRange intRange, IntRange intRange2, IntRange intRange3, boolean z) {
        IntRange intRange4;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        super.c(str, intRange, intRange2, intRange3, z);
        if (this.h) {
            com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
            if (aVar == null || (intRange4 = aVar.C(intRange2)) == null) {
                intRange4 = IntRange.Companion.getEMPTY();
            }
            if (z) {
                int i = i().B;
                com.oplus.gallery.business_lib.timeline.diff.a aVar2 = this.F;
                if (aVar2 != null) {
                    aVar2.B(intRange2, intRange4, i);
                }
                com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
                if (bVar != null) {
                    bVar.B(intRange, intRange, i);
                }
            } else {
                com.oplus.gallery.business_lib.timeline.diff.a aVar3 = this.F;
                if (aVar3 != null) {
                    aVar3.A(intRange2, intRange4);
                }
                com.oplus.gallery.business_lib.timeline.diff.b bVar2 = this.G;
                if (bVar2 != null) {
                    bVar2.A(intRange, intRange);
                }
            }
        }
        kg8.e(this.E, "onVisibleRangeChanged. blockRange:" + intRange2 + ", newLayout:" + z + ", foreground:" + this.h, null);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean k() {
        return this.S;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final String m() {
        return this.E;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean r() {
        boolean z;
        boolean z2;
        com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
        if (aVar != null) {
            z = aVar.n();
        } else {
            z = false;
        }
        if (!z) {
            com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
            if (bVar != null) {
                z2 = bVar.n();
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void s() {
        super.s();
        com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
        if (aVar != null) {
            aVar.k();
        }
        com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
        if (bVar != null) {
            bVar.k();
        }
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.layout.BaseLayouter' to match base method */
    @Override // com.oplus.aiunit.vision.jt1
    public final aza t() {
        return new c9o(this.i, new d9o(this), this.D);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        Pair<gam, ? extends is1> pair;
        f95 f95;
        is1 is1;
        int i;
        int i2;
        boolean z;
        boolean z2;
        Pair<gam, ? extends is1> pair2;
        is1 is12;
        ocm ocm;
        ArrayList arrayList;
        String str;
        x62 x62;
        int i3;
        String str2 = "canvas";
        Intrinsics.checkNotNullParameter(canvas, str2);
        com.oplus.gallery.business_lib.timeline.diff.a aVar = this.F;
        int i4 = 0;
        if (aVar != null) {
            int Z = i().Z();
            Iterator it = aVar.d.iterator();
            while (it.hasNext()) {
                c72 c72 = (c72) it.next();
                if (!aVar.z(c72) && (x62 = c72.k) != null) {
                    this.e.set(c72.f13625a);
                    this.e.offset(i4, -i().A);
                    Rect rect = this.e;
                    if (rect.bottom >= 0 && rect.top <= o().getHeight()) {
                        R(x62.a(), x62.b, x62.c, Z);
                        a72 a72 = this.O;
                        if (a72 != null) {
                            Rect rect2 = this.e;
                            float f = (float) i().H;
                            int i5 = i().X;
                            Intrinsics.checkNotNullParameter(canvas, str2);
                            Intrinsics.checkNotNullParameter(x62, "blockData");
                            Intrinsics.checkNotNullParameter(rect2, "rect");
                            canvas.save();
                            canvas.translate((float) rect2.left, (float) rect2.top);
                            z62 a2 = x62.a();
                            a2.i.set(rect2);
                            a2.f = 255;
                            float[] fArr = a2.k;
                            glb glb = a72.f1810a;
                            int i6 = glb.f;
                            int i7 = glb.c - 1;
                            int[] iArr = new int[i7];
                            while (true) {
                                str = str2;
                                if (i4 >= i7) {
                                    break;
                                }
                                iArr[i4] = glb.g;
                                i4++;
                                str2 = str;
                            }
                            a72.b(f, f, i6, iArr, i5, fArr, false);
                            Bitmap bitmap = a2.j;
                            if (bitmap != null) {
                                i3 = bitmap.getWidth();
                            } else {
                                i3 = 0;
                            }
                            a72.a(i3, a2.l);
                            a2.draw(canvas);
                            canvas.restore();
                            str2 = str;
                            i4 = 0;
                        }
                    }
                }
                str = str2;
                str2 = str;
                i4 = 0;
            }
        }
        com.oplus.gallery.business_lib.timeline.diff.b bVar = this.G;
        if (bVar != null) {
            Iterator it2 = bVar.d.iterator();
            while (it2.hasNext()) {
                f95 f952 = (f95) it2.next();
                if (!bVar.z(f952) && (pair = f952.k) != null) {
                    gam first = pair.getFirst();
                    ocm ocm2 = (ocm) i().i(first.b);
                    if (ocm2 != null) {
                        Rect rect3 = ocm2.c;
                        rect3.set(f952.f13625a);
                        rect3.offset(0, -i().A);
                        if (this.R == PickedDayPresentation.TitleDisplayMode.HOVER_MODE) {
                            ocm2.k = T(rect3.top);
                            int i8 = ocm2.f5616a;
                            com.oplus.gallery.business_lib.timeline.diff.b bVar2 = this.G;
                            ocm ocm3 = null;
                            if (bVar2 == null || (arrayList = bVar2.d) == null) {
                                f95 = null;
                            } else {
                                Iterator it3 = arrayList.iterator();
                                f95 = null;
                                while (it3.hasNext()) {
                                    f95 f953 = (f95) it3.next();
                                    int i9 = f953.h.f8096a;
                                    if (i9 < i8 && (f95 == null || i9 > f95.h.f8096a)) {
                                        f95 = f953;
                                    }
                                }
                            }
                            if (f95 != null) {
                                Pair<gam, ? extends is1> pair3 = f95.k;
                                if (pair3 != null) {
                                    is12 = (is1) pair3.getSecond();
                                } else {
                                    is12 = null;
                                }
                                if (is12 instanceof ocm) {
                                    ocm = (ocm) is12;
                                } else {
                                    ocm = null;
                                }
                                if (ocm != null) {
                                    Rect rect4 = f95.f13625a;
                                    Rect rect5 = this.e;
                                    rect5.set(rect4);
                                    rect5.offset(0, -i().A);
                                    ocm.k = T(rect5.top);
                                }
                            }
                            if (f95 == null || (pair2 = f95.k) == null) {
                                is1 = null;
                            } else {
                                is1 = (is1) pair2.getSecond();
                            }
                            if (is1 instanceof ocm) {
                                ocm3 = (ocm) is1;
                            }
                            ocm2.l = S(ocm2, ocm3);
                            int i10 = ocm2.f5616a;
                            if (this.S) {
                                i2 = i10 + 1;
                                i = i10 - 1;
                            } else {
                                i2 = i10 - 1;
                                i = i10 + 1;
                            }
                            if (U(i10, i) || U(i2, i10)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z || !V(first, this.i)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            ocm2.m = z2;
                        } else {
                            ocm2.k = 0;
                        }
                        if (r()) {
                            ocm2.f = true;
                        }
                        TimelineImmersiveDrawer timelineImmersiveDrawer = this.H;
                        if (timelineImmersiveDrawer != null) {
                            timelineImmersiveDrawer.f(canvas, first, ocm2, f952.b);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void x(Canvas canvas) {
        ocm ocm;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = this.n;
        Intrinsics.checkNotNull(qna, "null cannot be cast to non-null type com.oplus.gallery.business_lib.timeline.animation.BaseSwitchAnimation<*, *>");
        canvas.save();
        for (Map.Entry<Integer, d95> entry : ((ow1) qna).e.entrySet()) {
            int intValue = entry.getKey().intValue();
            d95 value = entry.getValue();
            gam g = n().g(intValue);
            if (g != null) {
                is1 is1 = value.k;
                ocm ocm2 = null;
                if (is1 instanceof ocm) {
                    ocm = (ocm) is1;
                } else {
                    ocm = null;
                }
                if (ocm != null) {
                    ocm.l = 1.0f;
                    if (this.R == PickedDayPresentation.TitleDisplayMode.HOVER_MODE) {
                        ocm.k = T((int) value.e.top);
                        is1 i = i().i(ocm.f5616a - 1);
                        if (i instanceof ocm) {
                            ocm2 = (ocm) i;
                        }
                        value.c(Math.min(S(ocm, ocm2), value.b));
                    } else {
                        ocm.k = 0;
                    }
                }
                TimelineImmersiveDrawer timelineImmersiveDrawer = this.H;
                if (timelineImmersiveDrawer != null) {
                    timelineImmersiveDrawer.g(canvas, g, value);
                }
            }
        }
        canvas.restore();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        boolean z;
        x62 x62;
        int i;
        a aVar = this;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = aVar.n;
        Intrinsics.checkNotNull(qna, "null cannot be cast to non-null type com.oplus.gallery.business_lib.timeline.animation.BaseSwitchAnimation<*, *>");
        canvas.save();
        int Z = i().Z();
        for (Map.Entry<Integer, wii> entry : ((ow1) qna).f.entrySet()) {
            int intValue = entry.getKey().intValue();
            wii value = entry.getValue();
            boolean z2 = true;
            if (value.b < 0.05f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ybm n = n();
                i62 i62 = null;
                if (intValue < 0) {
                    n.getClass();
                    x62 = null;
                } else {
                    x62[] x62Arr = n.c;
                    x62 = x62Arr[intValue % x62Arr.length];
                }
                if (x62 != null) {
                    if (intValue != x62.a().d) {
                        z2 = false;
                    }
                    if (!z2) {
                        continue;
                    } else {
                        if (value instanceof i62) {
                            i62 = (i62) value;
                        }
                        if (i62 != null) {
                            aVar.R(x62.a(), intValue, x62.c, Z);
                            a72 a72 = aVar.O;
                            if (a72 != null) {
                                int i2 = i().X;
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(x62, "blockData");
                                Intrinsics.checkNotNullParameter(i62, "animator");
                                canvas.save();
                                RectF rectF = i62.e;
                                canvas.translate(rectF.left, rectF.top);
                                z62 a2 = x62.a();
                                RectF rectF2 = a2.i;
                                RectF rectF3 = i62.e;
                                rectF2.set(rectF3);
                                a2.f = (int) (i62.b * ((float) 255));
                                float width = rectF3.width();
                                int e = i62.e();
                                glb glb = a72.f1810a;
                                int i3 = glb.b;
                                float f = (width - ((float) (e * (i3 - 1)))) / ((float) i3);
                                int last = (-ArraysKt.first(i62.f())) - ArraysKt.last(i62.f());
                                for (int i4 : i62.f()) {
                                    last += i4;
                                }
                                int i5 = a2.c;
                                int i6 = glb.b;
                                a72.b(f, (rectF3.height() - ((float) last)) / ((float) (((i5 + i6) - 1) / i6)), i62.e(), i62.f(), i2, a2.k, true);
                                a72.b = 0.0f;
                                Bitmap bitmap = a2.j;
                                if (bitmap != null) {
                                    i = bitmap.getWidth();
                                } else {
                                    i = 0;
                                }
                                a72.a(i, a2.l);
                                if (x62.l < glb.b * 4) {
                                    a2.m = a2.c;
                                }
                                a2.draw(canvas);
                                a2.m = 0;
                                canvas.restore();
                            }
                        } else {
                            return;
                        }
                    }
                }
                aVar = this;
            } else {
                return;
            }
        }
        canvas.restore();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void z() {
        super.z();
        M();
        o().invalidate();
    }
}
