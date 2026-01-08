package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.iae;
import com.oplus.aiunit.vision.o9l;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerCategoryAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerCategoryAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/oplus/aiunit/vision/o9l;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerCategoryAdapter$StickerCategoryViewHolder;", "<init>", "()V", "StickerCategoryDiffCallback", "StickerCategoryViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerCategoryAdapter extends ListAdapter<o9l, StickerCategoryViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f15019a = -1;
    public iae b;

    /* compiled from: StickerCategoryAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerCategoryAdapter$StickerCategoryDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/oplus/aiunit/vision/o9l;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class StickerCategoryDiffCallback extends DiffUtil.ItemCallback<o9l> {

        /* renamed from: a  reason: collision with root package name */
        public static final StickerCategoryDiffCallback f15020a = new StickerCategoryDiffCallback();

        private StickerCategoryDiffCallback() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(o9l o9l, o9l o9l2) {
            o9l o9l3 = o9l;
            o9l o9l4 = o9l2;
            Intrinsics.checkNotNullParameter(o9l3, "oldItem");
            Intrinsics.checkNotNullParameter(o9l4, "newItem");
            return Intrinsics.areEqual(o9l3, o9l4);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(o9l o9l, o9l o9l2) {
            o9l o9l3 = o9l;
            o9l o9l4 = o9l2;
            Intrinsics.checkNotNullParameter(o9l3, "oldItem");
            Intrinsics.checkNotNullParameter(o9l4, "newItem");
            if (o9l3.f7951a == o9l4.f7951a) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: StickerCategoryAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerCategoryAdapter$StickerCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class StickerCategoryViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int d = 0;

        /* renamed from: a  reason: collision with root package name */
        public final String f15021a = "_unselected";
        public final String b = "_selected";
        public final /* synthetic */ StickerCategoryAdapter c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public StickerCategoryViewHolder(StickerCategoryAdapter stickerCategoryAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.c = stickerCategoryAdapter;
        }
    }

    public StickerCategoryAdapter() {
        super(StickerCategoryDiffCallback.f15020a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0130  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
        // Method dump skipped, instructions count: 445
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerCategoryAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_category_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new StickerCategoryViewHolder(this, inflate);
    }
}
