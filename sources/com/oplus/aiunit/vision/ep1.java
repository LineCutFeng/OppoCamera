package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceEffectView;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseEffectComponent.kt */
@SourceDebugExtension({"SMAP\nBaseEffectComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseEffectComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseEffectComponent\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,166:1\n260#2:167\n262#2,2:168\n*S KotlinDebug\n*F\n+ 1 BaseEffectComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseEffectComponent\n*L\n61#1:167\n63#1:168,2\n*E\n"})
/* loaded from: classes10.dex */
public class ep1 implements fla {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f3788a;
    public final Function1<View, Unit> b;
    public final Function1<View, Unit> c;
    public ImageQualityEnhanceEffectView d;

    public ep1(ala ala, LayoutInflater layoutInflater, ImageQualityEnhanceSection.d.a aVar, ImageQualityEnhanceSection.d.b bVar) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(aVar, "attachView");
        Intrinsics.checkNotNullParameter(bVar, "detachView");
        this.f3788a = ala;
        this.b = aVar;
        this.c = bVar;
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void a() {
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = this.d;
        if (imageQualityEnhanceEffectView != null) {
            imageQualityEnhanceEffectView.post(new b31(this, 7));
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void b() {
        if (this.d == null) {
            ala<EditingFragment, EditingVM> ala = this.f3788a;
            Context context = ala.Y().getContext();
            if (context == null) {
                kg8.o("BaseEffectComponent", "[ensureEffectView] can't create effect's view because context from fragment is null", null);
                return;
            }
            ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = new ImageQualityEnhanceEffectView(context, null);
            this.b.invoke(imageQualityEnhanceEffectView);
            kg8.e("ImageQualityEnhanceEffectView", "[init] init this view", null);
            imageQualityEnhanceEffectView.A();
            imageQualityEnhanceEffectView.I();
            imageQualityEnhanceEffectView.setImageQualityEnhanceProgressListener(new vi7(imageQualityEnhanceEffectView, 2));
            imageQualityEnhanceEffectView.setContentDrawingOutBoundGetter(new cp1(this));
            mth mth = (mth) han.b(ala.K(), "PreviewVM/PreviewAnimationProperties");
            if (mth != null) {
                imageQualityEnhanceEffectView.p(mth.b(), mth.a());
            }
            imageQualityEnhanceEffectView.setOnEffectEnd(new Function0<Unit>(this) { // from class: com.oplus.aiunit.vision.dp1
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    han.e(((ep1) this.receiver).f3788a.K(), "ImageQualityEnhanceVM/PushStack", new Object[0]);
                }
            });
            this.d = imageQualityEnhanceEffectView;
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void c() {
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = this.d;
        if (imageQualityEnhanceEffectView != null) {
            imageQualityEnhanceEffectView.setEnabled(true);
        }
    }

    public void d(Bitmap bitmap, pva pva) {
        Intrinsics.checkNotNullParameter(bitmap, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(pva, "renderBitmapCallback");
        pva.invoke((pva) bitmap);
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void destroy() {
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = this.d;
        if (imageQualityEnhanceEffectView != null) {
            imageQualityEnhanceEffectView.setImageQualityEnhanceProgressListener(null);
            imageQualityEnhanceEffectView.e();
            imageQualityEnhanceEffectView.setContentDrawingOutBoundGetter(null);
            this.c.invoke(imageQualityEnhanceEffectView);
            this.d = null;
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void setVisible(boolean z) {
        int i;
        ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = this.d;
        if (imageQualityEnhanceEffectView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageQualityEnhanceEffectView.setVisibility(i);
        }
    }
}
