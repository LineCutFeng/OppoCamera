package com.oplus.gallery.sharepage;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareGalleryAdapter.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ int $galleryHeight;
    final /* synthetic */ int $imageWith;
    final /* synthetic */ ShareGalleryAdapter.ItemViewHolder this$0;
    final /* synthetic */ ShareGalleryAdapter this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(ShareGalleryAdapter.ItemViewHolder itemViewHolder, Drawable drawable, ShareGalleryAdapter shareGalleryAdapter, int i, int i2) {
        super(0);
        this.this$0 = itemViewHolder;
        this.$drawable = drawable;
        this.this$1 = shareGalleryAdapter;
        this.$galleryHeight = i;
        this.$imageWith = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setImage] position=");
        sb.append(this.this$0.getLayoutPosition());
        sb.append(". ");
        sb.append(Intrinsics.areEqual(this.$drawable, this.this$1.h) ? "use placeHolder!" : "");
        sb.append(". galleryHeight=");
        sb.append(this.$galleryHeight);
        sb.append(", imageWith=");
        sb.append(this.$imageWith);
        return sb.toString();
    }
}
