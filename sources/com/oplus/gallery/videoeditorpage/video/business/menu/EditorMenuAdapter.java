package com.oplus.gallery.videoeditorpage.video.business.menu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.bmn;
import com.oplus.aiunit.vision.qqa;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuAdapter;
import com.oplus.gallery.videoeditorpage.video.business.menu.a;
import com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/menu/EditorMenuAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/oplus/aiunit/vision/qqa;", "Lcom/oplus/gallery/videoeditorpage/video/business/menu/EditorMenuAdapter$MenuViewHolder;", "<init>", "()V", "MenuDataDiffCallback", "MenuViewHolder", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorMenuAdapter extends ListAdapter<qqa, MenuViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15745a = true;
    public View b;
    public int c;
    public BaseRecycleAdapter.a<qqa> d;

    /* compiled from: EditorMenuAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/menu/EditorMenuAdapter$MenuDataDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/oplus/aiunit/vision/qqa;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static final class MenuDataDiffCallback extends DiffUtil.ItemCallback<qqa> {

        /* renamed from: a  reason: collision with root package name */
        public static final MenuDataDiffCallback f15746a = new MenuDataDiffCallback();

        private MenuDataDiffCallback() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(qqa qqa, qqa qqa2) {
            qqa qqa3 = qqa;
            qqa qqa4 = qqa2;
            Intrinsics.checkNotNullParameter(qqa3, "oldItem");
            Intrinsics.checkNotNullParameter(qqa4, "newItem");
            return Intrinsics.areEqual(qqa3, qqa4);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(qqa qqa, qqa qqa2) {
            qqa qqa3 = qqa;
            qqa qqa4 = qqa2;
            Intrinsics.checkNotNullParameter(qqa3, "oldItem");
            Intrinsics.checkNotNullParameter(qqa4, "newItem");
            if (qqa3.c == qqa4.c) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: EditorMenuAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/menu/EditorMenuAdapter$MenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public final class MenuViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int c = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f15747a;
        public final /* synthetic */ EditorMenuAdapter b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public MenuViewHolder(EditorMenuAdapter editorMenuAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
            this.b = editorMenuAdapter;
            this.f15747a = view;
        }
    }

    public EditorMenuAdapter() {
        super(MenuDataDiffCallback.f15746a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int i2;
        MenuViewHolder menuViewHolder = (MenuViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(menuViewHolder, "holder");
        qqa item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        qqa qqa = item;
        menuViewHolder.getClass();
        Intrinsics.checkNotNullParameter(qqa, "iconTextMenuData");
        View view = menuViewHolder.f15747a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(view.getContext().getResources().getDimensionPixelOffset(R$dimen.videoeditor_preview_item_text_max_width), view.getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_bottom_tab_bar_height));
        }
        view.setLayoutParams(layoutParams);
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(R$dimen.videoeditor_preview_item_text_drawable_padding);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.coui.appcompat.textview.COUITextView");
        COUITextView cOUITextView = (COUITextView) view;
        Context context = cOUITextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        if (((int) ((((float) UIUtil.LARGE_WIDTH_DP) * context.getResources().getDisplayMetrics().density) + 0.5f)) < context.getResources().getDisplayMetrics().widthPixels) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = R$dimen.videoeditor_menu_layout_margin_large;
        } else if (yfj.v(context)) {
            i2 = R$dimen.videoeditor_menu_layout_margin_middle;
        } else {
            i2 = R$dimen.videoeditor_menu_layout_margin;
        }
        bmn.a(context.getResources().getDimensionPixelSize(i2), cOUITextView);
        cOUITextView.setText(qqa.c);
        cOUITextView.setId(qqa.f7718a);
        cOUITextView.setCompoundDrawablesWithIntrinsicBounds(0, qqa.b, 0, 0);
        cOUITextView.setCompoundDrawablePadding(dimensionPixelOffset);
        cOUITextView.setOnClickListener(new View.OnClickListener(menuViewHolder, i, qqa, cOUITextView) { // from class: com.oplus.aiunit.vision.pl6
            public final /* synthetic */ EditorMenuAdapter.MenuViewHolder b;
            public final /* synthetic */ int c;
            public final /* synthetic */ qqa d;
            public final /* synthetic */ COUITextView e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = EditorMenuAdapter.MenuViewHolder.c;
                EditorMenuAdapter editorMenuAdapter = EditorMenuAdapter.this;
                Intrinsics.checkNotNullParameter(editorMenuAdapter, "this$0");
                EditorMenuAdapter.MenuViewHolder menuViewHolder2 = this.b;
                Intrinsics.checkNotNullParameter(menuViewHolder2, "this$1");
                qqa qqa2 = this.d;
                Intrinsics.checkNotNullParameter(qqa2, "$iconTextMenuData");
                COUITextView cOUITextView2 = this.e;
                Intrinsics.checkNotNullParameter(cOUITextView2, "$textView");
                boolean b = hel.b();
                int i4 = this.c;
                if (b) {
                    kg8.H("EditorMenuAdapter", 3, new a(i4));
                    return;
                }
                BaseRecycleAdapter.a<qqa> aVar = editorMenuAdapter.d;
                if (aVar != null) {
                    aVar.i(menuViewHolder2.f15747a, i4, qqa2);
                }
                if (editorMenuAdapter.c != i4) {
                    cOUITextView2.setSelected(true);
                    View view3 = editorMenuAdapter.b;
                    if (view3 != null) {
                        view3.setSelected(false);
                    }
                    editorMenuAdapter.c = i4;
                    editorMenuAdapter.b = cOUITextView2;
                    BaseRecycleAdapter.a<qqa> aVar2 = editorMenuAdapter.d;
                    if (aVar2 != null) {
                        aVar2.c(i4, menuViewHolder2.f15747a, qqa2);
                    }
                }
            }
        });
        EditorMenuAdapter editorMenuAdapter = menuViewHolder.b;
        if (i == editorMenuAdapter.c) {
            cOUITextView.setSelected(true);
            View view2 = editorMenuAdapter.b;
            if (view2 != null) {
                view2.setSelected(false);
            }
            editorMenuAdapter.b = cOUITextView;
            if (editorMenuAdapter.f15745a) {
                BaseRecycleAdapter.a<qqa> aVar = editorMenuAdapter.d;
                if (aVar != null) {
                    aVar.c(i, view, qqa);
                }
                editorMenuAdapter.f15745a = false;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.videoeditor_preview_menu_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new MenuViewHolder(this, inflate);
    }
}
