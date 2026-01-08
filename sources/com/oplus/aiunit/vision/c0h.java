package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class c0h extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0h(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.this$0.g;
        PhotoThumbLineAnimator photoThumbLineAnimator = null;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        RecyclerView.ItemAnimator itemAnimator = thumbLineRecyclerView.getItemAnimator();
        if (itemAnimator instanceof PhotoThumbLineAnimator) {
            photoThumbLineAnimator = (PhotoThumbLineAnimator) itemAnimator;
        }
        if (photoThumbLineAnimator != null) {
            boolean z = !bool.booleanValue();
            photoThumbLineAnimator.q = z;
            if (z) {
                photoThumbLineAnimator.setRemoveDuration(200);
                photoThumbLineAnimator.setMoveDuration(400);
                return;
            }
            photoThumbLineAnimator.setRemoveDuration(120);
            photoThumbLineAnimator.setMoveDuration(200);
        }
    }
}
