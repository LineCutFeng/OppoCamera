package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetViewHolder;
import com.oplus.gallery.basebiz.widget.SlotView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class r3h extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ j4h $bindingData;
    final /* synthetic */ WeakReference<View> $refContentView;
    final /* synthetic */ PickedAlbumSetViewHolder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r3h(j4h j4h, WeakReference<View> weakReference, PickedAlbumSetViewHolder pickedAlbumSetViewHolder) {
        super(1);
        this.$bindingData = j4h;
        this.$refContentView = weakReference;
        this.this$0 = pickedAlbumSetViewHolder;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        PickedAlbumSetType pickedAlbumSetType = this.$bindingData.b;
        View view = this.$refContentView.get();
        PickedAlbumSetType pickedAlbumSetType2 = null;
        Object tag = view != null ? view.getTag() : null;
        if (tag instanceof PickedAlbumSetType) {
            pickedAlbumSetType2 = (PickedAlbumSetType) tag;
        }
        if (pickedAlbumSetType == pickedAlbumSetType2) {
            SlotView slotView = this.this$0.b;
            if (drawable != null) {
                slotView.setImageDrawable(drawable);
            }
        }
    }
}
