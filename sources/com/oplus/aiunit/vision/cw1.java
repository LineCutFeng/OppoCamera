package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.format.DateUtils;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.diff.e;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: BaseSlotPresentation.kt */
@SourceDebugExtension({"SMAP\nBaseSlotPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BaseSlotPresentation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,568:1\n1855#2,2:569\n1855#2,2:573\n215#3,2:571\n1#4:575\n*S KotlinDebug\n*F\n+ 1 BaseSlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BaseSlotPresentation\n*L\n203#1:569,2\n258#1:573,2\n240#1:571,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class cw1<LAYOUT extends BaseLayouter, DRAWER extends BaseSlotDrawer> extends jt1<LAYOUT> {
    public final CoroutineScope D;
    public e E;
    public com.oplus.gallery.business_lib.timeline.diff.b F;
    public DRAWER G;
    public mi5 H = new mi5();
    public boolean O = true;
    public boolean P = true;
    public int Q;

    /* compiled from: BaseSlotPresentation.kt */
    @SourceDebugExtension({"SMAP\nBaseSlotPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BaseSlotPresentation$SlotAccessibilityTouchHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,568:1\n1855#2:569\n1855#2,2:570\n1856#2:572\n*S KotlinDebug\n*F\n+ 1 BaseSlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BaseSlotPresentation$SlotAccessibilityTouchHelper\n*L\n527#1:569\n545#1:570,2\n527#1:572\n*E\n"})
    /* loaded from: classes8.dex */
    public class a extends gnh {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.gnh
        public void a(fnn fnn) {
            ConcurrentExtraMap concurrentExtraMap;
            String str;
            ConcurrentExtraMap concurrentExtraMap2;
            String string$default;
            int i;
            Rect rect;
            String str2;
            String str3;
            int i2;
            int i3;
            String str4;
            ConcurrentExtraMap concurrentExtraMap3;
            String string$default2;
            ocm ocm;
            ConcurrentExtraMap concurrentExtraMap4;
            String string$default3;
            kq1 h;
            Intrinsics.checkNotNullParameter(fnn, MapController.ITEM_LAYER_TAG);
            String str5 = fnn.d;
            int hashCode = str5.hashCode();
            e72 e72 = null;
            cw1<LAYOUT, DRAWER> cw1 = cw1.this;
            int i4 = fnn.c;
            Rect rect2 = fnn.f;
            int i5 = fnn.b;
            switch (hashCode) {
                case -1232114463:
                    String str6 = "";
                    if (str5.equals("elementNodeCheckBox")) {
                        gam g = cw1.n().g(i5);
                        if (!(g == null || (concurrentExtraMap2 = g.n) == null || (string$default = ConcurrentExtraMap.getString$default(concurrentExtraMap2, "timeTitle", null, 2, null)) == null)) {
                            str6 = string$default;
                        }
                        gam g2 = cw1.n().g(i5);
                        if (!(g2 == null || (concurrentExtraMap = g2.n) == null)) {
                            if (ConcurrentExtraMap.getBoolean$default(concurrentExtraMap, "nodeSelection", false, 2, null)) {
                                str = cw1.o().getContext().getString(R$string.base_item_selected_all_talkback, str6);
                                Intrinsics.checkNotNull(str);
                            } else {
                                str = cw1.o().getContext().getString(R$string.base_item_unselect_all_talkback, str6);
                                Intrinsics.checkNotNull(str);
                            }
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            fnn.e = str;
                        }
                        is1 i6 = cw1.i().i(i5);
                        if (i6 != null) {
                            rect2.set(i6.h);
                            BaseLayouter i7 = cw1.i();
                            Rect rect3 = cw1.e;
                            i7.O(false, i5, rect3);
                            rect2.offset(0, rect3.top);
                            break;
                        }
                    }
                    break;
                case -984321715:
                    if (str5.equals("elementSlotItem")) {
                        StringBuilder sb = new StringBuilder();
                        vam p = cw1.p(i4);
                        if (p == null) {
                            str2 = cw1.o().getContext().getString(R$string.base_item_position, Integer.valueOf(i4 + 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
                            i = i4;
                            rect = rect2;
                        } else {
                            ExtraMap extraMap = p.f;
                            if (ExtraMap.getBoolean$default(extraMap, "isSelected", false, 2, null)) {
                                str3 = cw1.o().getContext().getString(R$string.base_item_selected);
                            } else {
                                str3 = "";
                            }
                            Intrinsics.checkNotNull(str3);
                            if (cw1.k()) {
                                i2 = cw1.i().b() - p.getPosition();
                            } else {
                                i2 = p.getPosition() + 1;
                            }
                            String string = cw1.o().getContext().getString(R$string.base_item_position, Integer.valueOf(i2));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Context context = cw1.o().getContext();
                            if (1 == p.c) {
                                i3 = R$string.base_media_type_image;
                            } else {
                                i3 = R$string.model_title_mediatype_video;
                            }
                            String string2 = context.getString(i3);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            i = i4;
                            rect = rect2;
                            String B = uam.B(ExtraMap.getLong$default(p.f, "videoDurationInSec", 0, 2, null), cw1.o().getContext());
                            Intrinsics.checkNotNullExpressionValue(B, "makeVideoDurationToHMS(...)");
                            if (3 == p.c) {
                                str4 = cw1.o().getContext().getString(R$string.base_video_duration, B);
                            } else {
                                str4 = "";
                            }
                            Intrinsics.checkNotNull(str4);
                            Context context2 = cw1.o().getContext();
                            long j = 0;
                            if (extraMap != null) {
                                j = extraMap.getLong("dateTakenInMs", 0);
                            }
                            String formatDateTime = DateUtils.formatDateTime(context2, j, 21);
                            sb.append(str3);
                            sb.append(",");
                            sb.append(string);
                            sb.append(",");
                            ydo.a(sb, string2, ",", str4, ",");
                            str2 = uyj.a(sb, formatDateTime, "toString(...)");
                        }
                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                        fnn.e = str2;
                        BaseLayouter i8 = cw1.i();
                        Lazy<ExecutorCoroutineDispatcher> lazy = BaseLayouter.Q;
                        i8.N(false, i, rect);
                        break;
                    }
                    break;
                case -583659332:
                    if (str5.equals("elementTitle")) {
                        gam g3 = cw1.n().g(i5);
                        if (!(g3 == null || (concurrentExtraMap3 = g3.n) == null || (string$default2 = ConcurrentExtraMap.getString$default(concurrentExtraMap3, "timeTitle", null, 2, null)) == null)) {
                            Intrinsics.checkNotNullParameter(string$default2, "<set-?>");
                            fnn.e = string$default2;
                        }
                        is1 i9 = cw1.i().i(i5);
                        if (i9 != null) {
                            rect2.set(i9.d);
                            BaseLayouter i10 = cw1.i();
                            Rect rect4 = cw1.e;
                            i10.O(false, i5, rect4);
                            rect2.offset(0, rect4.top);
                            break;
                        }
                    }
                    break;
                case 2003592913:
                    if (str5.equals("elementLocation")) {
                        gam g4 = cw1.n().g(i5);
                        if (!(g4 == null || (concurrentExtraMap4 = g4.n) == null || (string$default3 = ConcurrentExtraMap.getString$default(concurrentExtraMap4, "locationTitle", null, 2, null)) == null)) {
                            Intrinsics.checkNotNullParameter(string$default3, "<set-?>");
                            fnn.e = string$default3;
                        }
                        BaseLayouter i11 = cw1.i();
                        if (i11 instanceof e72) {
                            e72 = (e72) i11;
                        }
                        if (!(e72 == null || (ocm = (ocm) e72.i(i5)) == null)) {
                            rect2.set(ocm.i);
                            Rect rect5 = cw1.e;
                            e72.O(false, i5, rect5);
                            rect2.offset(0, rect5.top);
                            break;
                        }
                    }
                    break;
                case 2085178951:
                    if (str5.equals("elementSlotItemExpand") && (h = cw1.i().h(i4)) != null) {
                        String string3 = cw1.o().getContext().getString(R$string.base_talkback_expand_to_preview);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        Intrinsics.checkNotNullParameter(string3, "<set-?>");
                        fnn.e = string3;
                        rect2.set(h.b);
                        break;
                    }
                    break;
            }
            e(fnn, !Intrinsics.areEqual(str5, "elementTitle"));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
            if (r3.equals("elementTitle") == false) goto L_0x0052;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0041, code lost:
            if (r3.equals("elementRemainButton") != false) goto L_0x004d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x004a, code lost:
            if (r3.equals("elementNodeCheckBox") == false) goto L_0x0052;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
            return com.oplus.aiunit.vision.jnn.a(r1, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0021, code lost:
            if (r3.equals("elementLocation") == false) goto L_0x0052;
         */
        @Override // com.oplus.aiunit.vision.gnh
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int c(int r1, int r2, java.lang.String r3) {
            /*
                r0 = this;
                java.lang.String r0 = "elementType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                int r0 = r3.hashCode()
                switch(r0) {
                    case -1232114463: goto L_0x0044;
                    case -1207620134: goto L_0x003b;
                    case -984321715: goto L_0x002d;
                    case -583659332: goto L_0x0024;
                    case 2003592913: goto L_0x001b;
                    case 2085178951: goto L_0x000d;
                    default: goto L_0x000c;
                }
            L_0x000c:
                goto L_0x0052
            L_0x000d:
                java.lang.String r0 = "elementSlotItemExpand"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L_0x0016
                goto L_0x0052
            L_0x0016:
                int r0 = com.oplus.aiunit.vision.jnn.a(r2, r3)
                goto L_0x0054
            L_0x001b:
                java.lang.String r0 = "elementLocation"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L_0x004d
                goto L_0x0052
            L_0x0024:
                java.lang.String r0 = "elementTitle"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L_0x004d
                goto L_0x0052
            L_0x002d:
                java.lang.String r0 = "elementSlotItem"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L_0x0036
                goto L_0x0052
            L_0x0036:
                int r0 = com.oplus.aiunit.vision.jnn.a(r2, r3)
                goto L_0x0054
            L_0x003b:
                java.lang.String r0 = "elementRemainButton"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L_0x0052
                goto L_0x004d
            L_0x0044:
                java.lang.String r0 = "elementNodeCheckBox"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L_0x004d
                goto L_0x0052
            L_0x004d:
                int r0 = com.oplus.aiunit.vision.jnn.a(r1, r3)
                goto L_0x0054
            L_0x0052:
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
            L_0x0054:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cw1.a.c(int, int, java.lang.String):int");
        }

        @Override // com.oplus.aiunit.vision.gnh
        public ArrayList d() {
            Iterable iterable;
            Iterable iterable2;
            boolean z;
            cw1<LAYOUT, DRAWER> cw1 = cw1.this;
            if (cw1.k()) {
                iterable = RangesKt___RangesKt.reversed(cw1.i().n);
            } else {
                iterable = cw1.i().n;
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
                fnn b3 = b(nextInt, -1, "elementNodeCheckBox");
                if (b3 != null) {
                    arrayList.add(b3);
                }
                if (cw1.k()) {
                    iterable2 = RangesKt___RangesKt.reversed(cw1.i().C(nextInt));
                } else {
                    iterable2 = cw1.i().C(nextInt);
                }
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    int nextInt2 = ((IntIterator) it2).nextInt();
                    IntRange intRange = cw1.i().p;
                    int first = intRange.getFirst();
                    if (nextInt2 > intRange.getLast() || first > nextInt2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        fnn b4 = b(nextInt, nextInt2, "elementSlotItem");
                        if (b4 != null) {
                            arrayList.add(b4);
                        }
                        fnn b5 = b(nextInt, nextInt2, "elementSlotItemExpand");
                        if (b5 != null) {
                            arrayList.add(b5);
                        }
                    }
                }
            }
            return arrayList;
        }

        public final void e(fnn fnn, boolean z) {
            Intrinsics.checkNotNullParameter(fnn, "<this>");
            if (!Intrinsics.areEqual(fnn.d, "elementSlotItemExpand")) {
                fnn.f.offset(0, -cw1.this.i().A);
            }
            if (z) {
                List<Integer> list = fnn.g;
                list.clear();
                list.add(16);
            }
        }
    }

    /* compiled from: BaseSlotPresentation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ boolean $newLayout;
        final /* synthetic */ cw1<LAYOUT, DRAWER> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(IntRange intRange, boolean z, cw1<LAYOUT, DRAWER> cw1) {
            super(0);
            this.$itemRange = intRange;
            this.$newLayout = z;
            this.this$0 = cw1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onVisibleRangeChanged. itemRange:" + this.$itemRange + ", layout:" + this.$newLayout + ", foreground:" + this.this$0.h;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cw1(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.D = lifecycleCoroutineScope;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void A() {
        DRAWER Y = Y();
        Intrinsics.checkNotNullParameter(Y, "<set-?>");
        this.G = Y;
        W();
        this.u = new a();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void B(TimelineView.k kVar) {
        String m = m();
        kg8.e(m, "onPlaceHolderChanged. " + kVar, null);
        V().l = kVar;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void C() {
        if (rmn.a(l())) {
            if (rmn.b(l())) {
                U().m.a(true);
            } else {
                U().m.a(false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void E(boolean z) {
        super.E(z);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((m7l) it.next()).e(z);
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void J(boolean z) {
        if (this.P != z) {
            this.P = z;
            i().V(z);
            U().b = z;
            T().b = z;
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void M() {
        IntRange intRange = i().p;
        IntRange intRange2 = i().n;
        e U = U();
        IntRange C = U.C(i().p, U.r, U.s);
        IntRange C2 = T().C(C);
        U().A(intRange, C);
        T().A(intRange2, C2);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void O(List<gam> list, mi5 mi5) {
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        super.O(list, mi5);
        if (mi5 == null) {
            mi5 = new mi5();
        }
        this.H = mi5;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void P(int i) {
        int R = R(i);
        if (i == this.f6034a && R == this.i.b) {
            kg8.e(m(), "updateWidthAsync. width no changed,skip", null);
            return;
        }
        String m = m();
        StringBuilder sb = new StringBuilder("updateWidthAsync.columnChanged:");
        sb.append(this.i.b);
        sb.append("->");
        sb.append(R);
        sb.append(' ');
        kg8.e(m, yge.a(sb, this.f6034a, "->", i), null);
        this.i.b = R;
        this.f6034a = i;
        i().D(i, o().getHeight(), false);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void Q(int i) {
        boolean z;
        if (i == this.f6034a) {
            kg8.e(m(), "updateWidthWithAnimation. width no changed,skip", null);
            return;
        }
        if (!this.h) {
            int R = R(i);
            String m = m();
            StringBuilder sb = new StringBuilder("updateWidthOnBackground.columnChanged:");
            sb.append(this.i.b);
            sb.append("->");
            sb.append(R);
            sb.append(' ');
            kg8.e(m, yge.a(sb, this.f6034a, "->", i), null);
            this.i.b = R;
            this.f6034a = i;
            if (i().g == null) {
                i().g = i().k();
            }
            i().D(i, o().getHeight(), false);
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (r()) {
                b0(i, this.Q);
                U().y();
                T().y();
                return;
            }
            U().l = true;
            T().l = true;
            int intValue = i().k().getFirst().intValue();
            this.Q = intValue;
            b0(i, intValue);
            int i2 = (int) (((double) i().d.d) * 0.5d);
            IntRange C = U().C(i().p, i2, i2);
            IntRange C2 = T().C(C);
            U().B(i().p, C, 0);
            T().B(i().n, C2, 0);
            ElementAdapter.s(U());
            ElementAdapter.s(T());
            U().l = false;
            T().l = false;
        }
    }

    public int R(int i) {
        return this.i.b;
    }

    public final void S(Canvas canvas, kq1 kq1) {
        ow1 ow1;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = this.n;
        if (qna instanceof ow1) {
            ow1 = (ow1) qna;
        } else {
            ow1 = null;
        }
        if (ow1 != null) {
            for (Map.Entry<Integer, wii> entry : ow1.f.entrySet()) {
                int intValue = entry.getKey().intValue();
                wii value = entry.getValue();
                if (!a0(intValue) && !X(value)) {
                    BaseSlotDrawer.g(V(), canvas, p(intValue), value.e, value.j, null, new BaseSlotDrawer.b(value.b, 6), kq1, 16);
                }
            }
        }
    }

    public final com.oplus.gallery.business_lib.timeline.diff.b T() {
        com.oplus.gallery.business_lib.timeline.diff.b bVar = this.F;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("decorationAdapter");
        return null;
    }

    public final e U() {
        e eVar = this.E;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemAdapter");
        return null;
    }

    public final DRAWER V() {
        DRAWER drawer = this.G;
        if (drawer != null) {
            return drawer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("slotDrawer");
        return null;
    }

    public void W() {
        e eVar = new e(o(), k(), i(), new dw1(this));
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.E = eVar;
        com.oplus.gallery.business_lib.timeline.diff.b bVar = new com.oplus.gallery.business_lib.timeline.diff.b(o(), k(), i(), new ew1(this));
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.F = bVar;
        U().j = new fw1(this);
        U().k = new gw1(this);
    }

    public final boolean X(wii wii) {
        Intrinsics.checkNotNullParameter(wii, "<this>");
        if (wii.b >= 0.05f) {
            RectF rectF = wii.e;
            if (rectF.bottom >= 0.0f && rectF.top <= ((float) o().getHeight())) {
                return false;
            }
        }
        return true;
    }

    public abstract DRAWER Y();

    public final void Z(Canvas canvas) {
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        V().m = true;
        float f2 = (float) i().A;
        int height = o().getHeight();
        Iterator it = U().d.iterator();
        while (it.hasNext()) {
            mbb mbb = (mbb) it.next();
            if (!a0(mbb.h.f8096a) && !U().z(mbb)) {
                RectF rectF = this.f;
                rectF.set(mbb.f13625a);
                rectF.offset(0.0f, -f2);
                if (rectF.bottom >= 0.0f && rectF.top <= ((float) height)) {
                    float f3 = mbb.b;
                    boolean z = mbb.c;
                    if (z) {
                        f = mbb.d;
                    } else {
                        f = f3;
                    }
                    float f4 = (float) 2;
                    V().f(canvas, mbb.k, rectF, this.i.h, new BaseSlotDrawer.c(mbb.e, mbb.f, rectF.width() / f4, rectF.height() / f4), new BaseSlotDrawer.b(f3, f, z), i().h(mbb.h.f8096a));
                    if (this.O) {
                        bgi.a("TimelineTabFragment");
                        this.O = false;
                    }
                }
            }
        }
        if (f2 <= ((float) i().T())) {
            pi8.e = System.currentTimeMillis();
        }
    }

    public boolean a0(int i) {
        return false;
    }

    public final void b0(int i, int i2) {
        this.f6034a = i;
        Rect rect = new Rect();
        int i3 = i().A;
        i().N(true, i2, rect);
        int i4 = rect.top;
        int R = R(i);
        glb glb = this.i;
        int i5 = glb.b;
        glb.b = R;
        BaseLayouter.H(i(), i, o().getHeight(), false, i2, 8);
        i().N(false, i2, rect);
        int i6 = rect.top - i4;
        int i7 = i6 - i3;
        BaseLayouter.U(i(), i6);
        U().t(i7);
        T().t(i7);
        String m = m();
        StringBuilder sb = new StringBuilder("updateWidthAndLayout. isAnimating=");
        sb.append(r());
        sb.append(" anchorIndex=");
        sb.append(i2);
        sb.append("  scrollPos=");
        sb.append(i3);
        sb.append("->");
        sb.append(i().A);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(i6);
        sb.append(" scrollLimit=");
        sb.append(i().S());
        sb.append(" offset=");
        sb.append(i7);
        sb.append(" column=");
        kg8.e(m, yge.a(sb, i5, "->", R), null);
    }

    @Override // com.oplus.aiunit.vision.jt1, com.oplus.aiunit.vision.mae
    public final void c(String str, IntRange intRange, IntRange intRange2, IntRange intRange3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        super.c(str, intRange, intRange2, intRange3, z);
        if (K() && this.h) {
            e U = U();
            IntRange C = U.C(intRange3, U.r, U.s);
            IntRange C2 = T().C(C);
            if (z) {
                int i = i().B;
                U().B(intRange3, C, i);
                T().B(intRange, C2, i);
            } else {
                U().A(intRange3, C);
                T().A(intRange, C2);
            }
        }
        kg8.c(m(), 3, new b(intRange3, z, this));
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void e() {
        U().l();
        T().l();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public boolean k() {
        return this.P;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean r() {
        if (U().n() || T().n()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void s() {
        super.s();
        U().k();
        T().k();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void u(mi5 mi5) {
        boolean z;
        if (this.h) {
            Unit unit = null;
            if (mi5 != null) {
                if (mi5.b()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!(!z)) {
                    mi5 = null;
                }
                if (mi5 != null) {
                    this.H.f7193a = mi5.f7193a;
                    U().r(mi5);
                    T().r(this.H);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                e U = U();
                U.A(U.h, U.i);
                U.x();
                com.oplus.gallery.business_lib.timeline.diff.b T = T();
                T.A(T.h, T.i);
                T.x();
            }
            o().invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void v() {
        super.v();
        U().l();
        T().l();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void z() {
        super.z();
        M();
        o().invalidate();
    }
}
