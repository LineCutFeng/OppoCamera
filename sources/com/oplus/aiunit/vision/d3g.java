package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoViewModel.kt */
/* loaded from: classes7.dex */
public final class d3g implements Function1<Integer, qlc> {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<PhotoViewModel> f3104a;

    public d3g(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "photoViewModel");
        this.f3104a = new WeakReference<>(photoViewModel);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final qlc invoke(Integer num) {
        int intValue = num.intValue();
        PhotoViewModel photoViewModel = this.f3104a.get();
        if (photoViewModel == null) {
            kg8.P("PhotoMediaItemGetter", null, new c3g(intValue), 2);
            return null;
        }
        j H = photoViewModel.H();
        v2h i = e7j.i(H);
        if (i == null) {
            kg8.P("PhotoMediaItemGetter", null, new a3g(intValue, H), 2);
            return null;
        }
        PhotoItemViewData a2 = i.a(intValue);
        if (a2 != null) {
            return j.u(a2);
        }
        kg8.P("PhotoMediaItemGetter", null, new b3g(intValue, i), 2);
        return null;
    }
}
