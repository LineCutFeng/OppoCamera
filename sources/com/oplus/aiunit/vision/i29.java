package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifPhotoAddEditorUIController.kt */
/* loaded from: classes10.dex */
public final class i29 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ GifPhotoAddEditorUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i29(GifPhotoAddEditorUIController gifPhotoAddEditorUIController) {
        super(1);
        this.this$0 = gifPhotoAddEditorUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        Resources resources = this.this$0.c.getResources();
        int i = R$plurals.gif_synthesis_enter_success_hint_image_error_count_tip;
        Intrinsics.checkNotNull(num);
        kim.f(resources.getQuantityString(i, num.intValue(), num));
    }
}
