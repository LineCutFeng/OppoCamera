package com.oplus.gallery.collagepage.ui.details.bounds;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.z74;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageDetailsMenuBoundsAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", com.baidu.mapauto.auth.net.a.b, "b", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CollageDetailsMenuBoundsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final CollageColorListAdapter f13838a;
    public com.oplus.gallery.collagepage.viewmodel.details.bounds.b b;
    public final RecyclerView.LayoutManager c;
    public final RecyclerView.ItemDecoration d;
    public final Function2<Integer, CollageDetailsMenuBoundsViewModel.BoundsEditType, Unit> e;

    /* compiled from: CollageDetailsMenuBoundsAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final COUITextView f13839a = (COUITextView) this.itemView.findViewById(R$id.bounds_edit_desc);
        public final COUITextView b = (COUITextView) this.itemView.findViewById(R$id.progress_value);
        public final COUISeekBar c = (COUISeekBar) this.itemView.findViewById(R$id.seek_bar);

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
        }
    }

    /* compiled from: CollageDetailsMenuBoundsAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView f13840a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RecyclerView recyclerView) {
            super(recyclerView);
            Intrinsics.checkNotNullParameter(recyclerView, "recycleView");
            this.f13840a = recyclerView;
        }
    }

    /* compiled from: CollageDetailsMenuBoundsAdapter.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13841a;

        static {
            int[] iArr = new int[CollageDetailsMenuBoundsViewModel.BoundsEditType.values().length];
            try {
                iArr[CollageDetailsMenuBoundsViewModel.BoundsEditType.MARGIN_CTRL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CollageDetailsMenuBoundsViewModel.BoundsEditType.PADDING_CTRL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CollageDetailsMenuBoundsViewModel.BoundsEditType.CORNER_CTRL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13841a = iArr;
        }
    }

    /* compiled from: CollageDetailsMenuBoundsAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ CollageDetailsMenuBoundsViewModel.b $boundsEditItem;
        final /* synthetic */ CollageDetailsMenuBoundsAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter, CollageDetailsMenuBoundsViewModel.b bVar) {
            super(1);
            this.this$0 = collageDetailsMenuBoundsAdapter;
            this.$boundsEditItem = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.e.invoke(Integer.valueOf(i), this.$boundsEditItem.f13877a);
        }
    }

    public CollageDetailsMenuBoundsAdapter(CollageColorListAdapter collageColorListAdapter, com.oplus.gallery.collagepage.viewmodel.details.bounds.b bVar, LinearLayoutManager linearLayoutManager, RecyclerView.ItemDecoration itemDecoration, z74 z74) {
        Intrinsics.checkNotNullParameter(collageColorListAdapter, "colorListAdapter");
        Intrinsics.checkNotNullParameter(z74, "onProgressChanged");
        this.f13838a = collageColorListAdapter;
        this.b = bVar;
        this.c = linearLayoutManager;
        this.d = itemDecoration;
        this.e = z74;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<CollageDetailsMenuBoundsViewModel.b> list;
        com.oplus.gallery.collagepage.viewmodel.details.bounds.b bVar = this.b;
        if (bVar == null || (list = bVar.f13879a) == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<CollageDetailsMenuBoundsViewModel.b> list;
        boolean z;
        if (i == 0) {
            return 0;
        }
        com.oplus.gallery.collagepage.viewmodel.details.bounds.b bVar = this.b;
        if (bVar != null) {
            list = bVar.f13879a;
        } else {
            list = null;
        }
        List<CollageDetailsMenuBoundsViewModel.b> list2 = list;
        int i2 = 1;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 0;
        }
        int i3 = c.f13841a[list.get(i - 1).f13877a.ordinal()];
        if (i3 != 1) {
            i2 = 2;
            if (i3 != 2) {
                i2 = 3;
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<CollageDetailsMenuBoundsViewModel.b> list;
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        if (viewHolder instanceof b) {
            b bVar = (b) viewHolder;
            bVar.getClass();
            CollageColorListAdapter collageColorListAdapter = this.f13838a;
            Intrinsics.checkNotNullParameter(collageColorListAdapter, "adapter");
            bVar.f13840a.setAdapter(collageColorListAdapter);
        } else if (viewHolder instanceof a) {
            com.oplus.gallery.collagepage.viewmodel.details.bounds.b bVar2 = this.b;
            if (bVar2 != null) {
                list = bVar2.f13879a;
            } else {
                list = null;
            }
            List<CollageDetailsMenuBoundsViewModel.b> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                CollageDetailsMenuBoundsViewModel.b bVar3 = list.get(i - 1);
                a aVar = (a) viewHolder;
                d dVar = new d(this, bVar3);
                aVar.getClass();
                Intrinsics.checkNotNullParameter(bVar3, "boundsEditItemData");
                Intrinsics.checkNotNullParameter(dVar, "onProgressChanged");
                aVar.f13839a.setText(bVar3.b);
                int i2 = bVar3.c;
                aVar.b.setText(String.valueOf(i2));
                COUISeekBar cOUISeekBar = aVar.c;
                cOUISeekBar.setProgress(i2);
                cOUISeekBar.setMax(bVar3.d);
                cOUISeekBar.setOnSeekBarChangeListener(new a(aVar, dVar));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i == 0) {
            RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
            recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            recyclerView.setLayoutManager(this.c);
            RecyclerView.ItemDecoration itemDecoration = this.d;
            if (itemDecoration != null) {
                recyclerView.addItemDecoration(itemDecoration);
            }
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsAdapter$onCreateViewHolder$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView recyclerView2, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "rv");
                    Intrinsics.checkNotNullParameter(motionEvent, "e");
                    if (motionEvent.getAction() == 0) {
                        recyclerView2.getParent().requestDisallowInterceptTouchEvent(true);
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        recyclerView2.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final void onTouchEvent(RecyclerView recyclerView2, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "rv");
                    Intrinsics.checkNotNullParameter(motionEvent, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final void onRequestDisallowInterceptTouchEvent(boolean z) {
                }
            });
            return new b(recyclerView);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_collage_details_menu_bounds_view, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new a(inflate);
    }
}
