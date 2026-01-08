package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageEditScene.kt */
/* loaded from: classes10.dex */
public final class eq9 extends Lambda implements Function1<gr9, Unit> {
    final /* synthetic */ vn6.g $textureDrum;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eq9(vn6.g gVar) {
        super(1);
        this.$textureDrum = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(gr9 gr9) {
        invoke(gr9);
        return Unit.INSTANCE;
    }

    public final void invoke(gr9 gr9) {
        up9 up9;
        vn6.g gVar = this.$textureDrum;
        EditCacheType editCacheType = EditCacheType.HDR_IMAGE;
        gr9 gr92 = null;
        up9 up92 = null;
        if (gr9 != null) {
            up9 up93 = gr9.f4714a;
            if (up93 != null) {
                Bitmap bitmap = up93.f10921a;
                Bitmap copy = bitmap.copy(a42.f(bitmap), true);
                Intrinsics.checkNotNullExpressionValue(copy, "copy(...)");
                up9 = new up9(copy, up93.b.copy());
            } else {
                up9 = null;
            }
            gr9 gr93 = new gr9(up9);
            up9 up94 = gr9.b;
            if (up94 != null) {
                Bitmap bitmap2 = up94.f10921a;
                Bitmap copy2 = bitmap2.copy(a42.f(bitmap2), true);
                Intrinsics.checkNotNullExpressionValue(copy2, "copy(...)");
                up92 = new up9(copy2, up94.b.copy());
            }
            gr93.b = up92;
            gr93.c = gr9.c;
            gr93.g.set(gr9.g);
            gr93.h = gr9.h;
            gr93.f = gr9.f;
            gr92 = gr93;
        }
        gVar.b(editCacheType, gr92);
        gVar.a(editCacheType, gr9);
    }
}
