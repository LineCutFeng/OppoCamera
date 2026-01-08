package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ int $selectable;
    final /* synthetic */ WatermarkMasterTypeAdapter.WatermarkStyleViewHolder $this_with;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(WatermarkMasterTypeAdapter.WatermarkStyleViewHolder watermarkStyleViewHolder, int i) {
        super(1);
        this.$this_with = watermarkStyleViewHolder;
        this.$selectable = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.$this_with.y(this.$selectable, drawable);
    }
}
