package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.iae;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nal;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.xs7;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.common.FilePathImageView;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StickerManagementAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerManagementAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/data/StickerItem;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerManagementAdapter$StickerViewHolder;", "StickerDiffCallback", "StickerViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerManagementAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerManagementAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerManagementAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerManagementAdapter extends ListAdapter<StickerItem, StickerViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15022a;
    public final int b;
    public final CoroutineScope c;
    public final iae d;
    public final int e;
    public boolean f;

    /* compiled from: StickerManagementAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerManagementAdapter$StickerDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/data/StickerItem;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class StickerDiffCallback extends DiffUtil.ItemCallback<StickerItem> {

        /* renamed from: a  reason: collision with root package name */
        public static final StickerDiffCallback f15023a = new StickerDiffCallback();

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

    /* compiled from: StickerManagementAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerManagementAdapter$StickerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class StickerViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int e = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f15024a;
        public final FilePathImageView b;
        public final ImageView c;
        public final /* synthetic */ StickerManagementAdapter d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public StickerViewHolder(StickerManagementAdapter stickerManagementAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = stickerManagementAdapter;
            this.f15024a = view;
            View findViewById = view.findViewById(R$id.sticker_thumbnail);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.b = (FilePathImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.sticker_check_box);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.c = (ImageView) findViewById2;
            bt7.d(new xs7(view, 0), view);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StickerManagementAdapter(Context context, int i, CoroutineScope coroutineScope, nal nal) {
        super(StickerDiffCallback.f15023a);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "lifeCycleScope");
        Intrinsics.checkNotNullParameter(nal, "onItemClickListener");
        this.f15022a = context;
        this.b = i;
        this.c = coroutineScope;
        this.d = nal;
        this.e = context.getResources().getDimensionPixelSize(R$dimen.picture3d_sticker_grid_view_outline_radius);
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
        int i2 = R$id.picture_editor_sticker_item_view_id;
        Integer valueOf = Integer.valueOf(stickerItem.getId());
        FilePathImageView filePathImageView = stickerViewHolder.b;
        filePathImageView.setTag(i2, valueOf);
        StickerManagementAdapter stickerManagementAdapter = stickerViewHolder.d;
        Job unused = BuildersKt__Builders_commonKt.launch$default(stickerManagementAdapter.c, tfj.b(Dispatchers.INSTANCE), null, new b(stickerItem, stickerManagementAdapter, stickerViewHolder, null), 2, null);
        boolean z = stickerManagementAdapter.f;
        ImageView imageView = stickerViewHolder.c;
        if (z) {
            imageView.setVisibility(0);
            imageView.setSelected(stickerItem.isSelected());
            filePathImageView.setOnClickListener(new View.OnClickListener(stickerItem, i) { // from class: com.oplus.aiunit.vision.jal
                public final /* synthetic */ StickerItem b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = StickerManagementAdapter.StickerViewHolder.e;
                    StickerManagementAdapter stickerManagementAdapter2 = StickerManagementAdapter.this;
                    Intrinsics.checkNotNullParameter(stickerManagementAdapter2, "this$0");
                    StickerItem stickerItem2 = this.b;
                    Intrinsics.checkNotNullParameter(stickerItem2, "$stickerItem");
                    stickerManagementAdapter2.d.W(stickerItem2, MeicamStickerEffect.JSON_TYPE_NAME, Integer.valueOf(this.c));
                }
            });
            return;
        }
        imageView.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_sticker_recycle_bin_item_layout, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        int i2 = this.b;
        layoutParams.width = i2;
        layoutParams.height = i2;
        inflate.setLayoutParams(layoutParams);
        Intrinsics.checkNotNull(inflate);
        FilePathImageView filePathImageView = new StickerViewHolder(this, inflate).b;
        ViewGroup.LayoutParams layoutParams2 = filePathImageView.getLayoutParams();
        layoutParams2.width = i2;
        layoutParams2.height = i2;
        filePathImageView.setLayoutParams(layoutParams2);
        if (i2 == 0) {
            kg8.n("FilePathImageView", "setItemRadiusWidth itemWidth cannot be 0");
        } else {
            int i3 = this.e;
            filePathImageView.e = i3;
            filePathImageView.f = i2;
            filePathImageView.g = ((float) i3) / ((float) i2);
        }
        return new StickerViewHolder(this, inflate);
    }
}
