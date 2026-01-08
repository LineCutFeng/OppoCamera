package com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.oplus.aiunit.vision.ag0;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.gei;
import com.oplus.aiunit.vision.ig0;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ng0;
import com.oplus.aiunit.vision.q1l;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.t9e;
import com.oplus.aiunit.vision.xf0;
import com.oplus.aiunit.vision.zf0;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AlbumGroupSortViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumGroupSortFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/t9e;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumGroupSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n1549#2:219\n1620#2,3:220\n*S KotlinDebug\n*F\n+ 1 AlbumGroupSortFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortFragment\n*L\n113#1:219\n113#1:220,3\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumGroupSortFragment extends BaseFragment implements t9e {
    public static final /* synthetic */ int P = 0;
    public DraggableListAdapter<kg0> C;
    public PanelDialog.g D;
    public AlbumRecycleView E;
    public final gei F;
    public ItemTouchHelper G;
    public final Lazy H;
    public final ArrayList<kg0> O;

    /* compiled from: AlbumGroupSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ju5 $from;
        final /* synthetic */ ju5 $to;
        final /* synthetic */ AlbumGroupSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ju5 ju5, ju5 ju52, AlbumGroupSortFragment albumGroupSortFragment) {
            super(0);
            this.$from = ju5;
            this.$to = ju52;
            this.this$0 = albumGroupSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onDragEnd : from[");
            sb.append(this.$from.b);
            sb.append(' ');
            sb.append(this.$from.f6050a);
            sb.append("] to[");
            sb.append(this.$to.b);
            sb.append(' ');
            sb.append(this.$to.f6050a);
            sb.append("] groupIds[");
            ArrayList<kg0> arrayList = this.this$0.O;
            StringBuilder sb2 = new StringBuilder();
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<kg0> it = arrayList.iterator();
                while (it.hasNext()) {
                    sb2.append("-");
                    sb2.append(it.next().f6292a.f2347a);
                    arrayList2.add(sb2);
                }
            }
            sb.append((Object) sb2);
            sb.append(']');
            return sb.toString();
        }
    }

    /* compiled from: AlbumGroupSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13328a;

        public b(ag0 ag0) {
            Intrinsics.checkNotNullParameter(ag0, "function");
            this.f13328a = ag0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13328a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13328a;
        }

        public final int hashCode() {
            return this.f13328a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13328a.invoke(obj);
        }
    }

    /* compiled from: AlbumGroupSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<AlbumGroupSortViewModel> {
        final /* synthetic */ AlbumGroupSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AlbumGroupSortFragment albumGroupSortFragment) {
            super(0);
            this.this$0 = albumGroupSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AlbumGroupSortViewModel invoke() {
            return (AlbumGroupSortViewModel) new ViewModelProvider(this.this$0).get(AlbumGroupSortViewModel.class);
        }
    }

    public AlbumGroupSortFragment() {
        gei gei = new gei();
        TypedValue typedValue = new TypedValue();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getResources().getValue(R$dimen.album_gourp_sort_view_item_scale, typedValue, true);
        gei.j = typedValue.getFloat();
        this.F = gei;
        this.H = LazyKt.lazy(new c(this));
        this.O = new ArrayList<>();
    }

    public final AlbumGroupSortViewModel G2() {
        return (AlbumGroupSortViewModel) this.H.getValue();
    }

    @Override // com.oplus.aiunit.vision.t9e
    public final void O(ju5 ju5, ju5 ju52) {
        boolean z;
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        ArrayList<kg0> arrayList = this.O;
        int i = ju5.f6050a;
        int i2 = ju52.f6050a;
        boolean z2 = true;
        if (i < 0 || i >= arrayList.size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (i2 < 0 || i2 >= arrayList.size()) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(i2, arrayList.remove(i));
                kg8.c("AlbumGroupSortFragment", 3, new a(ju5, ju52, this));
            }
        }
        kg8.c("AlbumGroupSortFragment", 3, new zf0(i, i2, arrayList));
        kg8.c("AlbumGroupSortFragment", 3, new a(ju5, ju52, this));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        qi8.b("AlbumGroupSortFragment.initView", new xf0(view, this));
        G2().f13336a.observe(this, new b(new ag0(this)));
        AlbumGroupSortViewModel G2 = G2();
        kg0 kg0 = new kg0(0, "Local/AlbumGroupSort", new bg0(null, 0, 15));
        G2.getClass();
        Intrinsics.checkNotNullParameter(kg0, "viewData");
        G2.f = new ig0(q1l.f8779a, kg0.getModelType());
        Job unused = BuildersKt__Builders_commonKt.launch$default(G2, G2.getReloadTask(Dispatchers.INSTANCE), null, new ng0(G2, "setDataModel", null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_group_sort;
    }

    @Override // com.oplus.aiunit.vision.t9e
    public final void c0() {
        DraggableListAdapter<kg0> draggableListAdapter;
        List<? extends kg0> list;
        List filterNotNull;
        ArrayList<kg0> arrayList = this.O;
        if (arrayList.size() == 0 && (draggableListAdapter = this.C) != null && (list = draggableListAdapter.d) != null && (filterNotNull = CollectionsKt.filterNotNull(list)) != null) {
            arrayList.addAll(filterNotNull);
        }
    }
}
