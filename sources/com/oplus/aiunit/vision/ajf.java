package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.a;
import com.oplus.gallery.basebiz.transition.l;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ajf extends Lambda implements Function1<PhotoPageTransitionManager.b, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ajf(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageTransitionManager.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageTransitionManager.b bVar) {
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.this$0.z.getValue();
        a aVar = photoPageTransitionManager.e;
        PhotoPageTransitionManager.b h = aVar.h();
        if (h instanceof PhotoPageTransitionManager.b.a) {
            PhotoPageTransitionManager.b.a aVar2 = (PhotoPageTransitionManager.b.a) h;
            Intrinsics.checkNotNullParameter(aVar2, "argument");
            photoPageTransitionManager.f = PhotoPageTransitionManager.a.EXIT_FINISHED;
            aVar.m(false);
            aVar.e();
            FragmentActivity activity = photoPageTransitionManager.f13477a.getActivity();
            if (activity != null) {
                activity.overridePendingTransition(aVar2.f13478a, aVar2.b);
            }
            kg8.e("PhotoPageTransitionManager", "[doExitActivityTransition]", null);
        } else if (h instanceof PhotoPageTransitionManager.b.C0640b) {
            PhotoPageTransitionManager.b.C0640b bVar2 = (PhotoPageTransitionManager.b.C0640b) h;
            Intrinsics.checkNotNullParameter(bVar2, "exitThumbnailTransition");
            aVar.v(new pmg(new l(photoPageTransitionManager, bVar2)));
        } else {
            aVar.e();
        }
    }
}
