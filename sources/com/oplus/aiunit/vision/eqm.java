package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceEffectView;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformEffectComponent.kt */
@SourceDebugExtension({"SMAP\nTransformEffectComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformEffectComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/TransformEffectComponent\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,115:1\n17#2,5:116\n22#2:124\n344#3,3:121\n*S KotlinDebug\n*F\n+ 1 TransformEffectComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/TransformEffectComponent\n*L\n69#1:116,5\n69#1:124\n102#1:121,3\n*E\n"})
/* loaded from: classes10.dex */
public final class eqm extends ep1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eqm(ala ala, LayoutInflater layoutInflater, ImageQualityEnhanceSection.d.a aVar, ImageQualityEnhanceSection.d.b bVar) {
        super(ala, layoutInflater, aVar, bVar);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(aVar, "attachView");
        Intrinsics.checkNotNullParameter(bVar, "detachView");
    }

    @Override // com.oplus.aiunit.vision.ep1
    public final void d(Bitmap bitmap, pva pva) {
        Intrinsics.checkNotNullParameter(bitmap, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(pva, "renderBitmapCallback");
        mth mth = (mth) han.b(this.f3788a.K(), "PreviewVM/PreviewAnimationProperties");
        if (mth == null) {
            kg8.P("ImageQualityEnhanceSection", null, dqm.INSTANCE, 2);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        if (rectF.isEmpty()) {
            kg8.P("ImageQualityEnhanceSection", null, new zpm(rectF), 2);
            return;
        }
        RectF a2 = mth.e.a();
        if (a2.isEmpty()) {
            kg8.P("ImageQualityEnhanceSection", null, new aqm(a2), 2);
            return;
        }
        RectF b = mth.g.b();
        float width = a2.width() / rectF.width();
        float f = (b.left - a2.left) / width;
        float f2 = (b.top - a2.top) / width;
        RectF rectF2 = new RectF(f, f2, (b.width() / width) + f, (b.height() / width) + f2);
        int width2 = (int) rectF2.width();
        int height = (int) rectF2.height();
        Bitmap f3 = w42.f(width2, height, Bitmap.Config.ARGB_8888);
        if (f3 == null) {
            f3 = Bitmap.createBitmap(width2, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(f3, "createBitmap(...)");
        }
        new Canvas(f3).drawBitmap(bitmap, tue.a(rectF2), new Rect(0, 0, width2, height), (Paint) null);
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = this.d;
        if (imageQualityEnhanceEffectView != null) {
            imageQualityEnhanceEffectView.setContentDrawingOutBoundGetter(new bqm(b));
        }
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView2 = this.d;
        if (imageQualityEnhanceEffectView2 != null) {
            imageQualityEnhanceEffectView2.p(f3.getWidth(), f3.getHeight());
        }
        pva.invoke((pva) f3);
        kg8.i("ImageQualityEnhanceSection", new cqm(System.currentTimeMillis() - currentTimeMillis), 2);
    }
}
