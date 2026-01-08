package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ftc;
import com.oplus.aiunit.vision.i1l;
import com.oplus.aiunit.vision.iae;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerIconView;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerItemAnimRelativeLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StickerAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/data/StickerItem;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerAdapter$StickerViewHolder;", "StickerDiffCallback", "StickerViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerAdapter extends ListAdapter<StickerItem, StickerViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15016a;
    public final int b;
    public final iae c;
    public final int d;
    public final CoroutineScope e;
    public final int f;
    public final int g;
    public boolean h;
    public final a i = new a(this);

    /* compiled from: StickerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerAdapter$StickerDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/data/StickerItem;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class StickerDiffCallback extends DiffUtil.ItemCallback<StickerItem> {

        /* renamed from: a  reason: collision with root package name */
        public static final StickerDiffCallback f15017a = new StickerDiffCallback();

        private StickerDiffCallback() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(StickerItem stickerItem, StickerItem stickerItem2) {
            StickerItem stickerItem3 = stickerItem;
            StickerItem stickerItem4 = stickerItem2;
            Intrinsics.checkNotNullParameter(stickerItem3, "oldItem");
            Intrinsics.checkNotNullParameter(stickerItem4, "newItem");
            return Intrinsics.areEqual(stickerItem3, stickerItem4);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(StickerItem stickerItem, StickerItem stickerItem2) {
            StickerItem stickerItem3 = stickerItem;
            StickerItem stickerItem4 = stickerItem2;
            Intrinsics.checkNotNullParameter(stickerItem3, "oldItem");
            Intrinsics.checkNotNullParameter(stickerItem4, "newItem");
            if (stickerItem3.getId() == stickerItem4.getId()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: StickerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerAdapter$StickerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class StickerViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int e = 0;

        /* renamed from: a  reason: collision with root package name */
        public final StickerItemAnimRelativeLayout f15018a;
        public final StickerIconView b;
        public final ImageView c;
        public final /* synthetic */ StickerAdapter d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public StickerViewHolder(StickerAdapter stickerAdapter, StickerItemAnimRelativeLayout stickerItemAnimRelativeLayout) {
            super(stickerItemAnimRelativeLayout);
            Intrinsics.checkNotNullParameter(stickerItemAnimRelativeLayout, "view");
            this.d = stickerAdapter;
            this.f15018a = stickerItemAnimRelativeLayout;
            this.b = stickerItemAnimRelativeLayout.getStickerIconView();
            this.c = stickerItemAnimRelativeLayout.getDeleteIconView();
        }
    }

    /* compiled from: StickerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ StickerAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(StickerAdapter stickerAdapter) {
            super(1);
            this.this$0 = stickerAdapter;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            StickerAdapter stickerAdapter = this.this$0;
            stickerAdapter.h = z;
            stickerAdapter.notifyItemRangeChanged(0, stickerAdapter.getItemCount());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StickerAdapter(Context context, int i, iae iae, int i2, CoroutineScope coroutineScope) {
        super(StickerDiffCallback.f15017a);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iae, "onItemClickListener");
        Intrinsics.checkNotNullParameter(coroutineScope, "lifecycleScope");
        this.f15016a = context;
        this.b = i;
        this.c = iae;
        this.d = i2;
        this.e = coroutineScope;
        this.f = context.getResources().getDimensionPixelSize(R$dimen.picture3d_sticker_grid_view_width);
        this.g = context.getResources().getDimensionPixelSize(R$dimen.picture3d_sticker_grid_view_height);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        StickerViewHolder stickerViewHolder = (StickerViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(stickerViewHolder, "holder");
        StickerItem item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        StickerItem stickerItem = item;
        stickerViewHolder.getClass();
        Intrinsics.checkNotNullParameter(stickerItem, "stickerItem");
        StickerIconView stickerIconView = stickerViewHolder.b;
        if (stickerIconView != null) {
            if (Intrinsics.areEqual(stickerItem.getStickerCategoryId(), "custom")) {
                stickerIconView.setThumbnailHorizontalPadding(0);
                stickerIconView.setThumbnailVerticalPadding(0);
                stickerIconView.setViewOutlineRadius(0);
            }
            stickerIconView.setTag(R$id.picture_editor_sticker_item_view_id, Integer.valueOf(stickerItem.getId()));
            StickerAdapter stickerAdapter = stickerViewHolder.d;
            Job unused = BuildersKt__Builders_commonKt.launch$default(stickerAdapter.e, tfj.b(Dispatchers.INSTANCE), null, new a(stickerViewHolder, stickerItem, stickerIconView, null), 2, null);
            if (stickerIconView.n) {
                stickerIconView.n = false;
                stickerIconView.invalidate();
            }
            stickerIconView.setSelected(false);
            stickerViewHolder.f15018a.setSelectedState(2);
            stickerIconView.setDownloadState(StickerIconView.DownloadState.DOWNLOADED);
            stickerViewHolder.itemView.setOnClickListener(new ftc(1, stickerItem, stickerAdapter));
            ImageView imageView = stickerViewHolder.c;
            int i2 = stickerAdapter.b;
            if ((i2 != 1 || TextUtils.equals(stickerItem.getName(), "sticker-enter-custom")) && i2 != 0) {
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
            } else if (stickerAdapter.h) {
                stickerViewHolder.itemView.setOnLongClickListener(null);
                if (imageView != null) {
                    if (imageView.getVisibility() != 0) {
                        imageView.setVisibility(0);
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(180);
                        alphaAnimation.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                        imageView.startAnimation(alphaAnimation);
                    }
                    imageView.setOnClickListener(new i1l(2, stickerAdapter, stickerItem));
                }
            } else {
                if (imageView != null) {
                    imageView.setVisibility(4);
                    imageView.setOnClickListener(null);
                }
                stickerViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.e9l
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        int i3 = StickerAdapter.StickerViewHolder.e;
                        StickerAdapter stickerAdapter2 = StickerAdapter.this;
                        Intrinsics.checkNotNullParameter(stickerAdapter2, "this$0");
                        stickerAdapter2.c.M(stickerAdapter2.i, true);
                        return true;
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StickerItemAnimRelativeLayout stickerItemAnimRelativeLayout = new StickerItemAnimRelativeLayout(context, null, 0, 14);
        stickerItemAnimRelativeLayout.setForceDarkAllowed(false);
        stickerItemAnimRelativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(this.f, this.g));
        StickerViewHolder stickerViewHolder = new StickerViewHolder(this, stickerItemAnimRelativeLayout);
        ViewGroup.LayoutParams layoutParams = stickerItemAnimRelativeLayout.getLayoutParams();
        int i2 = this.d;
        layoutParams.width = i2;
        layoutParams.height = i2;
        stickerItemAnimRelativeLayout.setLayoutParams(layoutParams);
        return stickerViewHolder;
    }
}
