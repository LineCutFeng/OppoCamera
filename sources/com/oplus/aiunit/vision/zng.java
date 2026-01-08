package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.Lifecycle;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.ui.PhotoExitExecutor;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSectionMode;
import com.oplus.gallery.photo_page.viewmodel.dataloading.d2;
import com.oplus.gallery.photo_page.viewmodel.dataloading.i;
import com.oplus.gallery.photopager.PhotoPager;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPagerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPagerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerSection.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection$diffedPhotoViewDataSetChangeObserver$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3044:1\n1#2:3045\n*E\n"})
/* loaded from: classes9.dex */
public final class zng extends Lambda implements Function0<Unit> {
    final /* synthetic */ lj5 $diff;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zng(lj5 lj5, PhotoPagerSection photoPagerSection) {
        super(0);
        this.$diff = lj5;
        this.this$0 = photoPagerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        lj5 lj5 = this.$diff;
        if (lj5 != null) {
            PhotoPagerSection photoPagerSection = this.this$0;
            PathInterpolator pathInterpolator = PhotoPagerSection.X;
            photoPagerSection.getClass();
            kg8.i("PhotoPagerSection", new gpg(photoPagerSection, lj5), 2);
            int j = e7j.j(photoPagerSection.D().H());
            PhotoPager photoPager = null;
            qig qig = null;
            if (j <= 0) {
                if (photoPagerSection.Q) {
                    photoPagerSection.P = 2;
                } else {
                    kg8.e("PhotoPagerSection", "[updatePhotoPagerDataSet] invalid dataCount(" + j + "), try exit", null);
                    if (photoPagerSection.b.getCurrentState() == Lifecycle.State.CREATED || lpg.a(photoPagerSection) == PhotoPagerSectionMode.MULTIPLE) {
                        kg8.b("PhotoPagerSection", 5, "[updatePhotoPagerDataSet] have multiple photoFragment,exit later");
                        photoPagerSection.P = 2;
                    } else {
                        PhotoExitExecutor.b((PhotoExitExecutor) ((PhotoFragment) photoPagerSection.f13946a.w1()).j0.getValue());
                        return;
                    }
                }
            }
            boolean a2 = lj5.a();
            LinkedHashSet linkedHashSet = photoPagerSection.g;
            if (a2) {
                for (PhotoPagerSection.c cVar : CollectionsKt.toList(linkedHashSet)) {
                    cVar.e();
                }
                qig qig2 = photoPagerSection.e;
                if (qig2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                } else {
                    qig = qig2;
                }
                qig.f13059a.a(umg.INSTANCE);
                return;
            }
            boolean z = !lj5.a();
            PhotoPagerSection.d dVar = photoPagerSection.f;
            Intrinsics.checkNotNullParameter(dVar, Constants.METHOD_CALLBACK);
            d2 d2Var = lj5.b;
            if (d2Var != null) {
                Intrinsics.checkNotNullParameter(dVar, Constants.METHOD_CALLBACK);
                for (i iVar : d2Var.c) {
                    if (iVar instanceof i.b) {
                        i.b bVar = (i.b) iVar;
                        dVar.b(bVar.f14586a, bVar.b);
                    } else if (iVar instanceof i.d) {
                        i.d dVar2 = (i.d) iVar;
                        dVar.d(dVar2.f14588a, dVar2.b);
                    } else if (iVar instanceof i.c) {
                        i.c cVar2 = (i.c) iVar;
                        dVar.c(cVar2.f14587a, cVar2.b);
                    } else if (iVar instanceof i.a) {
                        i.a aVar = (i.a) iVar;
                        dVar.a(aVar.f14585a, aVar.b);
                    }
                }
            }
            if (z) {
                for (PhotoPagerSection.c cVar3 : CollectionsKt.toList(linkedHashSet)) {
                    cVar3.b();
                }
                qig qig3 = photoPagerSection.e;
                if (qig3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                    qig3 = null;
                }
                qig3.f13059a.a(vmg.INSTANCE);
                PhotoPager photoPager2 = photoPagerSection.d;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager2;
                }
                photoPager.postOnAnimation(new y5i(photoPagerSection, 2));
            }
        }
    }
}
