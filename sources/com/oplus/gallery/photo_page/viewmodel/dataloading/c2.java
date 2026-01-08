package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.z55;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDataLoadingViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoDataLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1958:1\n1569#2,11:1959\n1864#2,2:1970\n1866#2:1973\n1580#2:1974\n1549#2:1975\n1620#2,3:1976\n1#3:1972\n*S KotlinDebug\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModelKt\n*L\n1918#1:1959,11\n1918#1:1970,2\n1918#1:1973\n1918#1:1974\n1937#1:1975\n1937#1:1976,3\n1918#1:1972\n*E\n"})
/* loaded from: classes7.dex */
public final class c2 {
    public static final z55 a(pzk pzk) {
        PhotoItemViewData photoItemViewData;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : pzk.d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            qlc qlc = (qlc) obj;
            int first = pzk.c.getFirst() + i;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (!qlc.W()) {
                photoItemViewData = null;
            } else {
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                photoItemViewData = new PhotoItemViewData(qlc, first);
            }
            if (photoItemViewData != null) {
                arrayList.add(photoItemViewData);
            }
            i = i2;
        }
        return new z55(pzk.f8758a, pzk.b, pzk.c, arrayList);
    }
}
