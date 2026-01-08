package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListAdapter.kt */
/* loaded from: classes10.dex */
public final class xq1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BaseListAdapter<uln> this$0;

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ RecyclerView $it;
        final /* synthetic */ BaseListAdapter<uln> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseListAdapter<uln> baseListAdapter, RecyclerView recyclerView) {
            super(0);
            this.this$0 = baseListAdapter;
            this.$it = recyclerView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshViewHolders.skip.VR=" + this.this$0.h + ",animating=" + this.$it.isAnimating() + ",skip=" + this.this$0.z;
        }
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ BaseListAdapter<uln> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseListAdapter<uln> baseListAdapter) {
            super(2);
            this.this$0 = baseListAdapter;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2) {
            if (i == i2) {
                RecyclerView recyclerView = this.this$0.e;
                boolean z = false;
                if (recyclerView != null && (!recyclerView.isComputingLayout())) {
                    z = true;
                }
                if (z) {
                    this.this$0.notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: BaseListAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<Integer, BaseListViewHolder<uln>, Unit> {
        final /* synthetic */ BaseListAdapter<uln> this$0;

        /* compiled from: BaseListAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ BaseListAdapter<uln> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseListAdapter<uln> baseListAdapter) {
                super(0);
                this.this$0 = baseListAdapter;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("refreshViewHolders. isNotEmpty=");
                sb.append(!this.this$0.d.isEmpty());
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseListAdapter<uln> baseListAdapter) {
            super(2);
            this.this$0 = baseListAdapter;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, BaseListViewHolder<uln> baseListViewHolder) {
            invoke(num.intValue(), baseListViewHolder);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, BaseListViewHolder<uln> baseListViewHolder) {
            Intrinsics.checkNotNullParameter(baseListViewHolder, "viewHolder");
            if (!this.this$0.M(i)) {
                int O = this.this$0.O(i);
                String str = null;
                if (O < 0) {
                    kg8.s(this.this$0.K(), 3, null, new a(this.this$0), 4);
                    return;
                }
                uln uln = (uln) this.this$0.d.get(O);
                Object tag = baseListViewHolder.f15517a.getTag();
                uln uln2 = tag instanceof uln ? (uln) tag : null;
                if (uln2 != null) {
                    str = uln2.getModelType();
                }
                if (Intrinsics.areEqual(str, "/Local/TitleAlbum")) {
                    this.this$0.Q(baseListViewHolder, i, uln);
                    return;
                }
                boolean z = true;
                boolean z2 = uln != null && uln.isContentEquals(uln2);
                bob<uln> bob = baseListViewHolder.c;
                bob.l();
                boolean z3 = bob.h() != this.this$0.t;
                if (!z2 || z3) {
                    if (Intrinsics.areEqual(uln, uln2)) {
                        if (!(uln != null && uln.needUpdateUI(uln2))) {
                            if (uln == null || uln.isThumbnailSame(uln2)) {
                                z = false;
                            }
                            if (!z && !z3) {
                                return;
                            }
                        }
                    }
                    this.this$0.Q(baseListViewHolder, i, uln);
                    return;
                }
                View view = baseListViewHolder.f15517a;
                view.setTag(uln);
                BaseListAdapter<uln> baseListAdapter = this.this$0;
                baseListAdapter.getClass();
                Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
                if (baseListAdapter.m) {
                    view.setOnClickListener(new odd(i, baseListViewHolder, baseListAdapter, uln));
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xq1(BaseListAdapter<uln> baseListAdapter) {
        super(0);
        this.this$0 = baseListAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        BaseListAdapter<uln> baseListAdapter = this.this$0;
        RecyclerView recyclerView = baseListAdapter.e;
        if (recyclerView == null || (!baseListAdapter.h.c() && !recyclerView.isAnimating() && !baseListAdapter.z)) {
            BaseListAdapter<uln> baseListAdapter2 = this.this$0;
            baseListAdapter2.U(new b(baseListAdapter2), new c(this.this$0));
            return;
        }
        kg8.c(baseListAdapter.K(), 3, new a(baseListAdapter, recyclerView));
        baseListAdapter.y = true;
    }
}
