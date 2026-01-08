package com.oplus.gallery.business_lib.drag;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.hv5;
import com.oplus.aiunit.vision.iv5;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.jv5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kv5;
import com.oplus.aiunit.vision.lk;
import com.oplus.aiunit.vision.lv5;
import com.oplus.aiunit.vision.mv5;
import com.oplus.aiunit.vision.nv5;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.t9e;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.w8a;
import com.oplus.aiunit.vision.x8a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DraggableListAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/drag/DraggableListAdapter;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter;", "Lcom/oplus/aiunit/vision/w8a;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDraggableListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DraggableListAdapter.kt\ncom/oplus/gallery/business_lib/drag/DraggableListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
/* loaded from: classes8.dex */
public class DraggableListAdapter<TViewData extends uln> extends BaseListAdapter<TViewData> implements w8a {
    public final x8a<TViewData> B;
    public t9e C;
    public uln F;
    public int G;
    public boolean O;
    public int P;
    public int Q;
    public boolean D = true;
    public boolean E = true;
    public final LinkedHashMap H = new LinkedHashMap();

    /* compiled from: DraggableListAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $pos;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$pos = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isItemDraggable. skip extraFixHead, pos=" + this.$pos;
        }
    }

    /* compiled from: DraggableListAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $pos;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$pos = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isItemDraggable. skip header or footer, pos=" + this.$pos;
        }
    }

    /* compiled from: DraggableListAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $pos;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$pos = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isItemSortable. skip extraFixHead, pos=" + this.$pos;
        }
    }

    /* compiled from: DraggableListAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $pos;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$pos = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isItemSortable. skip header or footer, pos=" + this.$pos;
        }
    }

    /* compiled from: DraggableListAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setTotalCount return enterCanDragMode=true";
        }
    }

    /* compiled from: DraggableListAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ DraggableListAdapter<TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(DraggableListAdapter<TViewData> draggableListAdapter) {
            super(0);
            this.this$0 = draggableListAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setTotalCount totalCount=" + this.this$0.Q;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableListAdapter(jlb jlb, lk lkVar, x8a x8a) {
        super(jlb, lkVar);
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        Intrinsics.checkNotNullParameter(lkVar, "configProvider");
        this.B = x8a;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter, com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public String K() {
        return "DraggableListAdapter";
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public final int L() {
        return this.Q;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public final int O(int i) {
        Integer num;
        LinkedHashMap linkedHashMap = this.H;
        if (linkedHashMap.containsKey(Integer.valueOf(i)) && (num = (Integer) linkedHashMap.get(Integer.valueOf(i))) != null) {
            i = num.intValue();
        }
        return super.O(i);
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public final void T(int i) {
        this.P = i;
        if (i != this.Q) {
            if (this.O) {
                kg8.c(K(), 3, e.INSTANCE);
                return;
            }
            this.Q = i;
            kg8.c(K(), 3, new f(this));
        }
    }

    public final void Y(int i, int i2) {
        LinkedHashMap linkedHashMap = this.H;
        if (i == i2) {
            linkedHashMap.remove(Integer.valueOf(i2));
        } else {
            linkedHashMap.put(Integer.valueOf(i2), Integer.valueOf(i));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: com.oplus.aiunit.vision.x8a<TViewData extends com.oplus.aiunit.vision.uln> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.w8a
    public final boolean h(int i) {
        if (!this.D) {
            return false;
        }
        if (i < this.G) {
            kg8.c(K(), 3, new a(i));
            return false;
        } else if (M(i)) {
            kg8.c(K(), 3, new b(i));
            return false;
        } else {
            x8a<TViewData> x8a = this.B;
            if (x8a != 0) {
                return x8a.a(i, MultiTypeListAdapter.J(this, i));
            }
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.w8a
    public final void k(int i, int i2, View view) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager2;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(view, "dragView");
        kg8.c(K(), 3, new jv5(i, i2));
        if (i != i2) {
            LinkedHashMap linkedHashMap = this.H;
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i));
            if (num != null) {
                i3 = num.intValue();
            } else {
                i3 = i;
            }
            if (i < i2) {
                int i6 = i;
                while (i6 < i2) {
                    int i7 = i6 + 1;
                    Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(i7));
                    if (num2 != null) {
                        i5 = num2.intValue();
                    } else {
                        i5 = i7;
                    }
                    Y(i5, i6);
                    i6 = i7;
                }
            } else {
                int i8 = i2 + 1;
                if (i8 <= i) {
                    int i9 = i;
                    while (true) {
                        int i10 = i9 - 1;
                        Integer num3 = (Integer) linkedHashMap.get(Integer.valueOf(i10));
                        if (num3 != null) {
                            i4 = num3.intValue();
                        } else {
                            i4 = i10;
                        }
                        Y(i4, i9);
                        if (i9 == i8) {
                            break;
                        }
                        i9 = i10;
                    }
                }
            }
            Y(i3, i2);
            kg8.c(K(), 3, new hv5(this));
        }
        notifyItemMoved(i, i2);
        if (!(i != 0 || (recyclerView2 = this.e) == null || (layoutManager2 = recyclerView2.getLayoutManager()) == null)) {
            if (!(layoutManager2 instanceof LinearLayoutManager)) {
                kg8.c(K(), 3, kv5.INSTANCE);
                return;
            }
            int a2 = qmi.a(layoutManager2);
            View findViewByPosition = layoutManager2.findViewByPosition(a2);
            if (findViewByPosition != null) {
                int decoratedTop = layoutManager2.getDecoratedTop(findViewByPosition) - layoutManager2.getTopDecorationHeight(findViewByPosition);
                kg8.c(K(), 3, new lv5(decoratedTop));
                ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(a2, decoratedTop);
            }
        }
        if (i > i2 && (recyclerView = this.e) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (!(layoutManager instanceof LinearLayoutManager)) {
                kg8.c(K(), 3, new mv5(i, i2));
                return;
            }
            int a3 = qmi.a(layoutManager);
            if (a3 == i2) {
                if (a3 < 0) {
                    kg8.c(K(), 3, new nv5(a3));
                    return;
                }
                View findViewByPosition2 = layoutManager.findViewByPosition(a3);
                if (findViewByPosition2 != null) {
                    int decoratedTop2 = layoutManager.getDecoratedTop(findViewByPosition2) - layoutManager.getTopDecorationHeight(findViewByPosition2);
                    kg8.c(K(), 3, new ov5(i, i2, a3));
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(a3, decoratedTop2);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: com.oplus.aiunit.vision.x8a<TViewData extends com.oplus.aiunit.vision.uln> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.w8a
    public final boolean q(int i) {
        if (i < this.G) {
            kg8.c(K(), 3, new c(i));
            return false;
        } else if (M(i)) {
            kg8.c(K(), 3, new d(i));
            return false;
        } else {
            x8a<TViewData> x8a = this.B;
            if (x8a != 0) {
                return x8a.b(i, MultiTypeListAdapter.J(this, i));
            }
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.w8a
    public final void u(int i, int i2, View view, uln uln) {
        String str;
        AlbumViewData albumViewData;
        int i3;
        String str2;
        Intrinsics.checkNotNullParameter(view, "dragView");
        int i4 = 0;
        this.O = false;
        Function1<? super Boolean, Unit> function1 = this.s;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        T(this.P);
        if (i2 == -1 || i == i2) {
            kg8.c(K(), 3, new iv5(i, i2));
            return;
        }
        uln uln2 = this.F;
        AlbumViewData albumViewData2 = null;
        if (uln2 != null) {
            str = uln2.getId();
        } else {
            str = null;
        }
        uln uln3 = this.F;
        if (uln3 instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) uln3;
        } else {
            albumViewData = null;
        }
        if (albumViewData != null) {
            i3 = albumViewData.getAlbumId();
        } else {
            i3 = 0;
        }
        ju5 ju5 = new ju5(i, str, i3);
        if (uln != null) {
            str2 = uln.getId();
        } else {
            str2 = null;
        }
        if (uln instanceof AlbumViewData) {
            albumViewData2 = (AlbumViewData) uln;
        }
        if (albumViewData2 != null) {
            i4 = albumViewData2.getAlbumId();
        }
        ju5 ju52 = new ju5(i2, str2, i4);
        t9e t9e = this.C;
        if (t9e != null) {
            t9e.O(ju5, ju52);
        }
        if (this.E) {
            this.H.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.w8a
    public final void w(View view, uln uln) {
        Intrinsics.checkNotNullParameter(view, "dragView");
        this.O = true;
        this.F = uln;
        Function1<? super Boolean, Unit> function1 = this.s;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        t9e t9e = this.C;
        if (t9e != null) {
            t9e.c0();
        }
    }
}
