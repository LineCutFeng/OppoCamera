package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneViewDataBinding.kt */
/* loaded from: classes5.dex */
public final class smk extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ String $id;
    final /* synthetic */ WeakReference<View> $refContentView;
    final /* synthetic */ com.coloros.gallery3d.app.sidepane.ui.a this$0;

    /* compiled from: SidePaneViewDataBinding.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processThumbnailLoaded, viewData is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public smk(WeakReference<View> weakReference, String str, com.coloros.gallery3d.app.sidepane.ui.a aVar) {
        super(1);
        this.$refContentView = weakReference;
        this.$id = str;
        this.this$0 = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        View view = this.$refContentView.get();
        Unit unit = null;
        AppCompatImageView appCompatImageView = null;
        Object tag = view != null ? view.getTag() : null;
        AlbumViewData albumViewData = tag instanceof AlbumViewData ? (AlbumViewData) tag : null;
        if (albumViewData != null) {
            String str = this.$id;
            com.coloros.gallery3d.app.sidepane.ui.a aVar = this.this$0;
            if (Intrinsics.areEqual(str, albumViewData.getId())) {
                if (drawable == null) {
                    drawable = aVar.i;
                }
                int i = com.coloros.gallery3d.app.sidepane.ui.a.r;
                if (drawable != null) {
                    AppCompatImageView appCompatImageView2 = aVar.j;
                    if (appCompatImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iconView");
                    } else {
                        appCompatImageView = appCompatImageView2;
                    }
                    appCompatImageView.setImageDrawable(drawable);
                } else {
                    aVar.getClass();
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.c("SidePaneViewDataBinding", 3, a.INSTANCE);
        }
    }
}
