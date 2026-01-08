package com.oplus.gallery.standard_lib.baselist.view;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.e2a;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mma;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.xq1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: BaseListAdapter.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\u00020\u0005:\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/standard_lib/baselist/view/MultiTypeListAdapter;", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListViewHolder;", "Lcom/oplus/aiunit/vision/mma;", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseListAdapter.kt\ncom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,275:1\n1855#2,2:276\n*S KotlinDebug\n*F\n+ 1 BaseListAdapter.kt\ncom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter\n*L\n173#1:276,2\n*E\n"})
/* loaded from: classes10.dex */
public class BaseListAdapter<TViewData extends uln> extends MultiTypeListAdapter<TViewData, BaseListViewHolder<TViewData>> implements mma {
    public static final /* synthetic */ int A = 0;
    public Function1<? super Boolean, Unit> s;
    public int t = ((Number) rmn.f9540a.getValue()).intValue();
    public boolean u;
    public boolean v;
    public boolean w;
    public a x;
    public boolean y;
    public boolean z;

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void c(int i, int i2, int i3, boolean z);

        void f();

        boolean j(int i, boolean z);
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSelectionModeChanged.skip. isEditMode=false,isAnimating=true";
        }
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ BaseListAdapter<TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseListAdapter<TViewData> baseListAdapter) {
            super(0);
            this.this$0 = baseListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSelectionModeChanged. invalid visibleRange:" + this.this$0.h;
        }
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $end;
        final /* synthetic */ boolean $isAutoScrolling;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, boolean z) {
            super(0);
            this.$start = i;
            this.$end = i2;
            this.$isAutoScrolling = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectRangeChanged, start:" + this.$start + ", end:$" + this.$end + ", isAutoScrolling:" + this.$isAutoScrolling;
        }
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ BaseListAdapter<TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, BaseListAdapter<TViewData> baseListAdapter) {
            super(0);
            this.$position = i;
            this.this$0 = baseListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectStart, position:" + this.$position + ", headerCount:" + this.this$0.F() + ", isTargetSelected:" + this.this$0.u;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseListAdapter(jlb jlb, e2a e2a) {
        super(jlb, e2a);
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        Intrinsics.checkNotNullParameter(e2a, "configProvider");
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public String K() {
        return "BaseListAdapter";
    }

    public final void U(Function2<? super Integer, ? super Integer, Unit> function2, Function2<? super Integer, ? super BaseListViewHolder<TViewData>, Unit> function22) {
        RecyclerView.ViewHolder viewHolder;
        Intrinsics.checkNotNullParameter(function22, "onVisibleViewHolderGot");
        vei vei = this.h;
        int i = vei.f11210a;
        int i2 = vei.b + this.f15519a.c;
        qi8.d("forEachVisibleViewHolders[" + new IntRange(i, i2) + ']');
        Iterator<Integer> it = new IntRange(i, i2).iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            RecyclerView recyclerView = this.e;
            BaseListViewHolder baseListViewHolder = null;
            if (recyclerView != null) {
                viewHolder = recyclerView.findViewHolderForAdapterPosition(nextInt);
            } else {
                viewHolder = null;
            }
            if (viewHolder instanceof BaseListViewHolder) {
                baseListViewHolder = (BaseListViewHolder) viewHolder;
            }
            if (baseListViewHolder == null) {
                i3++;
            } else {
                function22.invoke(Integer.valueOf(nextInt), baseListViewHolder);
            }
        }
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i3), Integer.valueOf((i2 - i) + 1));
        }
        qi8.g();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (r0.isAnimating() == true) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void V() {
        /*
            r5 = this;
            int r0 = r5.t
            boolean r0 = com.oplus.aiunit.vision.rmn.b(r0)
            r1 = 7
            if (r0 == 0) goto L_0x0021
            androidx.recyclerview.widget.RecyclerView r0 = r5.e
            if (r0 != 0) goto L_0x000e
            goto L_0x0071
        L_0x000e:
            boolean r2 = r0.isComputingLayout()
            if (r2 != 0) goto L_0x0018
            r5.notifyDataSetChanged()
            goto L_0x0071
        L_0x0018:
            com.oplus.aiunit.vision.kf8 r2 = new com.oplus.aiunit.vision.kf8
            r2.<init>(r5, r1)
            r0.post(r2)
            goto L_0x0071
        L_0x0021:
            com.oplus.aiunit.vision.vei r0 = r5.h
            boolean r0 = r0.c()
            r2 = 0
            r3 = 3
            if (r0 != 0) goto L_0x004d
            androidx.recyclerview.widget.RecyclerView r0 = r5.e
            if (r0 == 0) goto L_0x0037
            boolean r0 = r0.isAnimating()
            r1 = 1
            if (r0 != r1) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r1 = 0
        L_0x0038:
            if (r1 == 0) goto L_0x0044
            java.lang.String r5 = r5.K()
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter$b r0 = com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.b.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r5, r3, r0)
            return
        L_0x0044:
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter$c r0 = new com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter$c
            r0.<init>(r5)
            r5.U(r2, r0)
            goto L_0x0071
        L_0x004d:
            androidx.recyclerview.widget.RecyclerView r0 = r5.e
            if (r0 != 0) goto L_0x0052
            goto L_0x0064
        L_0x0052:
            boolean r4 = r0.isComputingLayout()
            if (r4 != 0) goto L_0x005c
            r5.notifyDataSetChanged()
            goto L_0x0064
        L_0x005c:
            com.oplus.aiunit.vision.kf8 r4 = new com.oplus.aiunit.vision.kf8
            r4.<init>(r5, r1)
            r0.post(r4)
        L_0x0064:
            java.lang.String r0 = r5.K()
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter$d r1 = new com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter$d
            r1.<init>(r5)
            r5 = 4
            com.oplus.aiunit.vision.kg8.s(r0, r3, r2, r1, r5)
        L_0x0071:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.V():void");
    }

    /* renamed from: W */
    public void Q(BaseListViewHolder<TViewData> baseListViewHolder, int i, TViewData tviewdata) {
        Intrinsics.checkNotNullParameter(baseListViewHolder, "baseListViewHolder");
        bob<TViewData> bob = baseListViewHolder.c;
        bob.n(this.t);
        super.Q(baseListViewHolder, i, tviewdata);
        bob.l();
    }

    public final void X(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.w != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            RecyclerView recyclerView = this.e;
            if (recyclerView != null && (!recyclerView.isComputingLayout())) {
                z3 = true;
            }
            if (z3) {
                notifyDataSetChanged();
            }
        }
        this.w = z;
    }

    @Override // com.oplus.aiunit.vision.mma
    public final void c(int i, int i2, int i3, boolean z) {
        this.v = z;
        int F = i - F();
        int min = Integer.min(i2 - F(), L() - 1);
        int min2 = Integer.min(i3 - F(), L() - 1);
        kg8.c(K(), 3, new e(i, i2, z));
        a aVar = this.x;
        if (aVar != null) {
            aVar.c(F, min, min2, this.u);
        }
    }

    @Override // com.oplus.aiunit.vision.mma
    public final void f() {
        this.v = false;
        a aVar = this.x;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // com.oplus.aiunit.vision.mma
    public final boolean j(int i, boolean z) {
        boolean z2;
        int F = i - F();
        a aVar = this.x;
        if (aVar != null) {
            z2 = aVar.j(F, z);
        } else {
            z2 = false;
        }
        this.u = z2;
        kg8.c(K(), 3, new f(i, this));
        return true;
    }

    @Override // com.oplus.aiunit.vision.mma
    public void m(int i) {
        if (this.t != i) {
            this.t = i;
            V();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void y() {
        qi8.b("refreshViewHolders", new xq1(this));
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<Integer, BaseListViewHolder<TViewData>, Unit> {
        final /* synthetic */ BaseListAdapter<TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseListAdapter<TViewData> baseListAdapter) {
            super(2);
            this.this$0 = baseListAdapter;
        }

        public final void invoke(int i, BaseListViewHolder<TViewData> baseListViewHolder) {
            Intrinsics.checkNotNullParameter(baseListViewHolder, "baseListViewHolder");
            Object tag = baseListViewHolder.f15517a.getTag();
            this.this$0.Q(baseListViewHolder, i, tag instanceof uln ? (uln) tag : null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Object obj) {
            invoke(num.intValue(), (BaseListViewHolder) obj);
            return Unit.INSTANCE;
        }
    }
}
