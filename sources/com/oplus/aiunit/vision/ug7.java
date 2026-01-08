package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerViewModel.kt */
/* loaded from: classes8.dex */
public final class ug7 extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ Function2<Integer, AlbumViewData, Unit> $contentCallback;
    final /* synthetic */ int $layoutPosition;
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ug7(Function2<? super Integer, ? super AlbumViewData, Unit> function2, int i, AlbumViewData albumViewData) {
        super(1);
        this.$contentCallback = function2;
        this.$layoutPosition = i;
        this.$viewData = albumViewData;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        Function2<Integer, AlbumViewData, Unit> function2 = this.$contentCallback;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(this.$layoutPosition), this.$viewData);
        }
    }
}
