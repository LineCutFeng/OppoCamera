package com.oplus.gallery.sharepage;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareGalleryAdapter.kt */
/* loaded from: classes10.dex */
public final class e extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ ShareGalleryAdapter.ItemViewHolder this$0;
    final /* synthetic */ ShareGalleryAdapter this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(ShareGalleryAdapter.ItemViewHolder itemViewHolder, ShareGalleryAdapter shareGalleryAdapter, Drawable drawable) {
        super(1);
        this.this$0 = itemViewHolder;
        this.this$1 = shareGalleryAdapter;
        this.$drawable = drawable;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.f15465a.setBackground(i < 255 ? this.this$1.h : null);
        this.$drawable.setAlpha(i);
        this.this$0.f15465a.invalidate();
    }
}
