package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPagerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPagerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerSection.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection$subscribeLiveDataFromViewModel$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3044:1\n1#2:3045\n*E\n"})
/* loaded from: classes9.dex */
public final class zog extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zog(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        zv5<View, Drawable> zv5;
        if (bool != null) {
            PhotoPagerSection photoPagerSection = this.this$0;
            boolean booleanValue = bool.booleanValue();
            PathInterpolator pathInterpolator = PhotoPagerSection.X;
            photoPagerSection.getClass();
            View view = null;
            kg8.z("PhotoPagerSection", null, new hpg(booleanValue));
            int i = booleanValue ? 0 : 4;
            PhotoPager photoPager = photoPagerSection.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.setVisibility(i);
            d e0 = photoPagerSection.e0(photoPagerSection.W());
            if (!(e0 == null || (zv5 = e0.k) == null)) {
                view = zv5.v();
            }
            if (view != null) {
                view.setVisibility(i);
            }
        }
    }
}
