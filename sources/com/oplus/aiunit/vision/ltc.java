package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemoriesAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class ltc extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ WeakReference<View> $refContentView;
    final /* synthetic */ ax1 $thumbnailTask;
    final /* synthetic */ AlbumViewData $viewData;
    final /* synthetic */ itc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ltc(AlbumViewData albumViewData, WeakReference<View> weakReference, itc itc, ax1 ax1) {
        super(1);
        this.$viewData = albumViewData;
        this.$refContentView = weakReference;
        this.this$0 = itc;
        this.$thumbnailTask = ax1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        String id = this.$viewData.getId();
        View view = this.$refContentView.get();
        Bitmap bitmap = null;
        Object tag = view != null ? view.getTag() : null;
        uln uln = tag instanceof uln ? (uln) tag : null;
        if (Intrinsics.areEqual(id, uln != null ? uln.getId() : null)) {
            itc itc = this.this$0;
            AlbumViewData albumViewData = this.$viewData;
            itc.getClass();
            Intrinsics.checkNotNullParameter(albumViewData, "viewData");
            itc itc2 = this.this$0;
            ax1 ax1 = this.$thumbnailTask;
            itc2.getClass();
            if (ax1 instanceof kdd) {
                bitmap = ((kdd) ax1).r;
            } else if (ax1 instanceof qvc) {
                bitmap = ((qvc) ax1).o;
            } else {
                kg8.c("MemoriesAlbumSetViewDataBinding", 3, htc.INSTANCE);
            }
            itc.v(drawable, bitmap);
        }
    }
}
