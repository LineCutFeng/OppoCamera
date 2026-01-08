package com.oplus.gallery.standard_lib.baselist.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.cbb;
import com.oplus.aiunit.vision.e2a;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.qbb;
import com.oplus.aiunit.vision.qdd;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.z18;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MultiTypeListAdapter.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/MultiTypeListAdapter;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseViewHolder;", "TVH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class MultiTypeListAdapter<TViewData extends uln, TVH extends BaseViewHolder<TViewData>> extends RecyclerView.Adapter<TVH> {
    public static final boolean r = bi8.g();

    /* renamed from: a */
    public final jlb f15519a;
    public final e2a b;
    public Function2<? super Integer, ? super Integer, Unit> c;
    public RecyclerView e;
    public int f;
    public int g;
    public RecyclerView.LayoutManager k;
    public cbb<TViewData> n;
    public qbb<TViewData> o;
    public z18 p;
    public List<? extends TViewData> d = new ArrayList();
    public final vei h = new vei(-1, -1);
    public final Lazy i = LazyKt.lazy(new d(this));
    public final Lazy j = LazyKt.lazy(new a(this));
    public final MultiTypeListAdapter$onScrollListener$1 l = new MultiTypeListAdapter$onScrollListener$1(this);
    public boolean m = true;
    public boolean q = true;

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<a.C1011a<uln, gy1<uln, ?>>> {
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter) {
            super(0);
            this.this$0 = multiTypeListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a.C1011a<uln, gy1<uln, ?>> invoke() {
            return new a.C1011a<>(this.this$0.f15519a);
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter) {
            super(0);
            this.this$0 = multiTypeListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNormalViewData. isNotEmpty=");
            sb.append(!this.this$0.d.isEmpty());
            return sb.toString();
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $this_apply;
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter, int i) {
            super(0);
            this.this$0 = multiTypeListAdapter;
            this.$this_apply = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getItemCount changed:" + this.this$0.g + "->" + this.$this_apply + " totalCount:" + this.this$0.L() + " headerCount:" + this.this$0.F() + " footerCount:" + this.this$0.E();
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<a.b<uln, gy1<uln, ?>>> {
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter) {
            super(0);
            this.this$0 = multiTypeListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a.b<uln, gy1<uln, ?>> invoke() {
            return new a.b<>(this.this$0.f15519a);
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $first;
        final /* synthetic */ Ref.IntRef $last;
        final /* synthetic */ Ref.IntRef $normalItemFirst;
        final /* synthetic */ Ref.IntRef $normalItemLast;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4) {
            super(0);
            this.$first = intRef;
            this.$last = intRef2;
            this.$normalItemFirst = intRef3;
            this.$normalItemLast = intRef4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "judgeVisibleRange first=" + this.$first.element + " last=" + this.$last.element + " normalItemFirst" + this.$normalItemFirst.element + " normalItemLast=" + this.$normalItemLast.element;
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter) {
            super(0);
            this.this$0 = multiTypeListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAttachedToRecyclerView getItemCount:" + this.this$0.getItemCount();
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ uln $itemInfo;
        final /* synthetic */ int $positionMapping;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, TViewData tviewdata) {
            super(0);
            this.$positionMapping = i;
            this.$itemInfo = tviewdata;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder positionMapping=" + this.$positionMapping + " itemInfo=" + this.$itemInfo;
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $adapterPosition;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2) {
            super(0);
            this.$position = i;
            this.$adapterPosition = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder position1=" + this.$position + " adapterPosition=" + this.$adapterPosition;
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $adapterPosition;
        final /* synthetic */ int $mappedPosition;
        final /* synthetic */ int $position;
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, int i2, MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter, int i3) {
            super(0);
            this.$position = i;
            this.$adapterPosition = i2;
            this.this$0 = multiTypeListAdapter;
            this.$mappedPosition = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder position1=" + this.$position + " adapterPosition=" + this.$adapterPosition + " headerCount=" + this.this$0.F() + " totalCount=" + this.this$0.L() + " mappedPosition<0==" + this.$mappedPosition;
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder position2=" + this.$position;
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter) {
            super(0);
            this.this$0 = multiTypeListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder normalDatas.isNullOrEmpty=" + this.this$0.d.isEmpty();
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $adapterPosition;
        final /* synthetic */ int $mappedPosition;
        final /* synthetic */ int $position;
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i, int i2, MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter, int i3) {
            super(0);
            this.$adapterPosition = i;
            this.$position = i2;
            this.this$0 = multiTypeListAdapter;
            this.$mappedPosition = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder. holder.adapterPos=" + this.$adapterPosition + " pos=" + this.$position + " visible=" + this.this$0.h + " itemCount=" + this.this$0.getItemCount() + " mappedPos=" + this.$mappedPosition;
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter) {
            super(0);
            this.this$0 = multiTypeListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDetachedFromRecyclerView getItemCount:" + this.this$0.getItemCount();
        }
    }

    /* compiled from: MultiTypeListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needJudge;
        final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter, boolean z) {
            super(0);
            this.this$0 = multiTypeListAdapter;
            this.$needJudge = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setTotalCount, totalCount=" + this.this$0.L() + ", needJudge=" + this.$needJudge;
        }
    }

    public MultiTypeListAdapter(jlb jlb, e2a e2a) {
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        Intrinsics.checkNotNullParameter(e2a, "configProvider");
        this.f15519a = jlb;
        this.b = e2a;
    }

    public static gy1 B(a aVar, int i2, ViewGroup viewGroup) {
        Object obj = aVar.b.get(i2);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.view.BaseViewDataBinding<TViewData of com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter, TVH of com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter>");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return ((gy1) obj).c(context);
    }

    public static uln J(MultiTypeListAdapter multiTypeListAdapter, int i2) {
        if (!multiTypeListAdapter.M(i2)) {
            return multiTypeListAdapter.C(i2, true);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void S(MultiTypeListAdapter multiTypeListAdapter, List list, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            list = multiTypeListAdapter.d;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        multiTypeListAdapter.R(list, z);
    }

    public final void A(bob bob) {
        Intrinsics.checkNotNullParameter(bob, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        a.b<uln, gy1<uln, ?>> G = G();
        G.getClass();
        Intrinsics.checkNotNullParameter(bob, "viewDataBinding");
        G.a(G.b.size(), bob, null);
    }

    public final TViewData C(int i2, boolean z) {
        int i3;
        if (z) {
            i3 = O(i2);
        } else if (this.d.isEmpty()) {
            i3 = -1;
        } else {
            i3 = (i2 - F()) % this.d.size();
        }
        if (i3 >= 0) {
            return (TViewData) ((uln) this.d.get(i3));
        }
        kg8.c(K(), 3, new b(this));
        return null;
    }

    public final a.C1011a<uln, gy1<uln, ?>> D() {
        return (a.C1011a) this.j.getValue();
    }

    public final int E() {
        return D().b.size();
    }

    public final int F() {
        return G().b.size();
    }

    public final a.b<uln, gy1<uln, ?>> G() {
        return (a.b) this.i.getValue();
    }

    public final View H(int i2) {
        RecyclerView.LayoutManager layoutManager;
        if (i2 == -1 || (layoutManager = this.k) == null) {
            return null;
        }
        return layoutManager.findViewByPosition(F() + i2);
    }

    public final Rect I(int i2) {
        View H;
        Rect rect = new Rect();
        if (!(i2 == -1 || this.k == null || (H = H(i2)) == null)) {
            H.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    public String K() {
        return "MultiTypeListAdapter";
    }

    public int L() {
        return this.f;
    }

    public final boolean M(int i2) {
        boolean z;
        boolean z2;
        if (i2 < F()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if (i2 >= getItemCount() - E()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final void N() {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        if ((getItemCount() - F()) - E() <= 0) {
            z = true;
        } else {
            z = false;
        }
        vei vei = this.h;
        if (z) {
            vei.f11210a = -1;
            vei.b = -1;
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        RecyclerView.LayoutManager layoutManager = this.k;
        if (layoutManager != null) {
            intRef.element = qmi.a(layoutManager);
            int b2 = qmi.b(layoutManager);
            intRef2.element = b2;
            int i4 = intRef.element;
            if (i4 >= 0 && b2 >= 0) {
                if (vei.f11210a == i4 && vei.b == b2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    if (intRef.element <= F()) {
                        i2 = 0;
                    } else {
                        i2 = intRef.element - F();
                    }
                    intRef3.element = i2;
                    Ref.IntRef intRef4 = new Ref.IntRef();
                    if (intRef2.element < getItemCount() - E()) {
                        i3 = intRef2.element - F();
                    } else {
                        i3 = ((getItemCount() - E()) - F()) - 1;
                    }
                    intRef4.element = i3;
                    int i5 = intRef.element;
                    int i6 = intRef2.element;
                    vei.f11210a = i5;
                    vei.b = i6;
                    intRef3.element = ((Number) tgc.f(Integer.valueOf(intRef3.element), 0, Integer.valueOf(intRef3.element))).intValue();
                    intRef4.element = ((Number) tgc.f(Integer.valueOf(intRef4.element), 0, Integer.valueOf(intRef4.element))).intValue();
                    if (r) {
                        kg8.c(K(), 3, new e(intRef, intRef2, intRef3, intRef4));
                    }
                    Function2<? super Integer, ? super Integer, Unit> function2 = this.c;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(intRef3.element), Integer.valueOf(intRef4.element));
                    }
                }
            }
        }
    }

    public int O(int i2) {
        if (this.d.isEmpty()) {
            return -1;
        }
        return (i2 - F()) % this.d.size();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter<TViewData extends com.oplus.aiunit.vision.uln, TVH extends com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder<TViewData>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P */
    public final void onBindViewHolder(TVH tvh, int i2) {
        boolean z;
        int i3;
        Intrinsics.checkNotNullParameter(tvh, "holder");
        if (getItemCount() > 0) {
            int adapterPosition = tvh.getAdapterPosition();
            boolean z2 = true;
            if (adapterPosition >= getItemCount() - E()) {
                z = true;
            } else {
                z = false;
            }
            uln uln = null;
            boolean z3 = r;
            if (z) {
                if (z3) {
                    kg8.c(K(), 3, new h(i2, adapterPosition));
                }
                i3 = ((adapterPosition - L()) - F()) % D().f15522a.size();
                if (i3 < 0) {
                    kg8.s(K(), 5, null, new i(i2, adapterPosition, this, i3), 4);
                    return;
                }
                Object obj = D().f15522a.get(i3);
                if (obj instanceof uln) {
                    uln = (uln) obj;
                }
                Q(tvh, i2, uln);
            } else {
                if (adapterPosition >= F()) {
                    z2 = false;
                }
                if (z2) {
                    if (z3) {
                        kg8.c(K(), 3, new j(i2));
                    }
                    i3 = adapterPosition % G().f15522a.size();
                    Object obj2 = G().f15522a.get(i3);
                    if (obj2 instanceof uln) {
                        uln = (uln) obj2;
                    }
                    Q(tvh, i2, uln);
                } else {
                    i3 = O(adapterPosition);
                    if (i3 < 0) {
                        kg8.c(K(), 3, new k(this));
                        return;
                    }
                    if (i2 == 0 && this.q) {
                        z18 z18 = this.p;
                        if (z18 != null) {
                            View view = tvh.itemView;
                            Intrinsics.checkNotNullExpressionValue(view, "itemView");
                            z18.a(view);
                        }
                        this.q = false;
                    }
                    uln = (uln) this.d.get(i3);
                    if (z3) {
                        kg8.c(K(), 3, new l(adapterPosition, i2, this, i3));
                    }
                    Q(tvh, i2, uln);
                }
            }
            if (z3) {
                kg8.c(K(), 3, new g(i3, uln));
            }
        }
    }

    public void Q(TVH tvh, int i2, TViewData tviewdata) {
        Intrinsics.checkNotNullParameter(tvh, "baseListViewHolder");
        gy1<TViewData, ?> D = tvh.D();
        if (!(D instanceof gy1)) {
            D = null;
        }
        if (D != null) {
            Intrinsics.checkNotNullParameter(tvh, "itemViewHolder");
            D.e(tvh, i2, tviewdata);
        }
        Intrinsics.checkNotNullParameter(tvh, "itemViewHolder");
        boolean z = this.m;
        View view = tvh.f15517a;
        if (z) {
            view.setOnClickListener(new odd(i2, tvh, this, tviewdata));
        }
        Intrinsics.checkNotNullParameter(tvh, "itemViewHolder");
        view.setOnLongClickListener(new View.OnLongClickListener(i2, tvh, this, tviewdata) { // from class: com.oplus.aiunit.vision.pdd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MultiTypeListAdapter f8444a;
            public final /* synthetic */ int b;
            public final /* synthetic */ BaseViewHolder c;
            public final /* synthetic */ uln d;

            {
                this.f8444a = r3;
                this.b = r1;
                this.c = r2;
                this.d = r4;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                boolean z2 = MultiTypeListAdapter.r;
                MultiTypeListAdapter multiTypeListAdapter = this.f8444a;
                Intrinsics.checkNotNullParameter(multiTypeListAdapter, "this$0");
                BaseViewHolder baseViewHolder = this.c;
                Intrinsics.checkNotNullParameter(baseViewHolder, "$itemViewHolder");
                qbb<TViewData> qbb = multiTypeListAdapter.o;
                if (qbb != 0) {
                    return qbb.b(baseViewHolder.f15517a, this.b, this.d);
                }
                return false;
            }
        });
    }

    @UiThread
    public final void R(List<? extends TViewData> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "data");
        this.d = list;
        if (z) {
            y();
        }
    }

    public void T(int i2) {
        boolean z;
        int i3 = this.f;
        if (i2 != i3) {
            if (i3 == 0 || i2 == 0) {
                z = false;
            } else {
                z = true;
            }
            this.f = i2;
            kg8.c(K(), 3, new n(this, z));
            if (z) {
                N();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int E = E() + F() + L();
        if (this.g != E) {
            kg8.c(K(), 5, new c(this, E));
            this.g = E;
        }
        return E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i2) {
        boolean z;
        boolean z2 = false;
        if (i2 < F()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -10000 - i2;
        }
        if (i2 >= getItemCount() - E()) {
            z2 = true;
        }
        if (z2) {
            return (getItemCount() + (-20000 - i2)) - E();
        }
        return this.b.c(C(i2, true));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        kg8.c(K(), 5, new f(this));
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
        recyclerView.addOnScrollListener(this.l);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            layoutManager = null;
        } else if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this, layoutManager) { // from class: com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter$onAttachedToRecyclerView$2$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ MultiTypeListAdapter<TViewData, TVH> f15520a;
                public final /* synthetic */ RecyclerView.LayoutManager b;

                {
                    this.f15520a = r1;
                    this.b = r2;
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    MultiTypeListAdapter<TViewData, TVH> multiTypeListAdapter = this.f15520a;
                    boolean M = multiTypeListAdapter.M(i2);
                    RecyclerView.LayoutManager layoutManager2 = this.b;
                    if (M) {
                        return ((GridLayoutManager) layoutManager2).getSpanCount();
                    }
                    return multiTypeListAdapter.b.b(i2, multiTypeListAdapter.C(i2, true), ((GridLayoutManager) layoutManager2).getSpanCount());
                }
            });
        }
        this.k = layoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i2 <= -20000) {
            gy1 B = B(D(), -20000 - i2, viewGroup);
            B.getClass();
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            BaseViewHolder f2 = B.f(viewGroup, i2);
            B.b = f2.itemView;
            return f2;
        } else if (i2 <= -10000) {
            gy1 B2 = B(G(), -10000 - i2, viewGroup);
            B2.getClass();
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            BaseViewHolder f3 = B2.f(viewGroup, i2);
            B2.b = f3.itemView;
            return f3;
        } else {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gy1 a2 = this.b.a(i2, context);
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            gy1 c2 = a2.c(context2);
            c2.getClass();
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            BaseViewHolder f4 = c2.f(viewGroup, i2);
            c2.b = f4.itemView;
            return f4;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        kg8.c(K(), 5, new m(this));
        G().c();
        D().c();
        recyclerView.removeOnScrollListener(this.l);
        this.k = null;
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder baseViewHolder = (BaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(baseViewHolder, "holder");
        super.onViewRecycled(baseViewHolder);
        gy1<TViewData, ?> D = baseViewHolder.D();
        if (!(D instanceof gy1)) {
            D = null;
        }
        if (D != null) {
            Intrinsics.checkNotNullParameter(baseViewHolder, "itemViewHolder");
            D.g(baseViewHolder);
        }
    }

    public final void z(bob bob) {
        Intrinsics.checkNotNullParameter(bob, "rooter");
        a.C1011a<uln, gy1<uln, ?>> D = D();
        D.getClass();
        Intrinsics.checkNotNullParameter(bob, "viewDataBinding");
        D.a(D.b.size(), bob, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter<TViewData extends com.oplus.aiunit.vision.uln, TVH extends com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder<TViewData>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2, List list) {
        BaseViewHolder baseViewHolder = (BaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(baseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder(baseViewHolder, i2);
        } else {
            kg8.c(K(), 5, new qdd(i2, list, baseViewHolder));
        }
    }
}
