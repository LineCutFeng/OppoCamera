package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceEffectView;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceSection.kt */
/* loaded from: classes10.dex */
public final class pva extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ ImageQualityEnhanceSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pva(ImageQualityEnhanceSection imageQualityEnhanceSection) {
        super(1);
        this.this$0 = imageQualityEnhanceSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "effectBmp");
        ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
        doj doj = ImageQualityEnhanceSection.C;
        ep1 x0 = imageQualityEnhanceSection.x0();
        x0.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = x0.d;
        if (imageQualityEnhanceEffectView != null) {
            imageQualityEnhanceEffectView.setImageBitmap(bitmap);
        }
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView2 = this.this$0.x0().d;
        if (imageQualityEnhanceEffectView2 != null) {
            kg8.e("ImageQualityEnhanceEffectView", "[startRecognizeAnimation]", null);
            imageQualityEnhanceEffectView2.K();
            imageQualityEnhanceEffectView2.D();
        }
    }
}
