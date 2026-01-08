package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class f4m extends Lambda implements Function0<String> {
    final /* synthetic */ Drawable $it;
    final /* synthetic */ i4m $thumbLineSlot;
    final /* synthetic */ PhotoItemViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f4m(Drawable drawable, PhotoItemViewData photoItemViewData, i4m i4m) {
        super(0);
        this.$it = drawable;
        this.$viewData = photoItemViewData;
        this.$thumbLineSlot = i4m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadContent] content:");
        Drawable drawable = this.$it;
        sb.append(drawable != null ? drawable.hashCode() : 0);
        sb.append(", but viewData:");
        sb.append(this.$viewData);
        sb.append(", slotViewData:");
        sb.append(this.$thumbLineSlot.b);
        sb.append(", not equals");
        return sb.toString();
    }
}
