package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.platform.usercenter.basic.core.mvvm.NetworkResource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class jzg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6101a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jzg(Object obj, int i) {
        this.f6101a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        asf asf;
        int i = this.f6101a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoThumbLineSection photoThumbLineSection = (PhotoThumbLineSection) obj2;
                ij5 ij5 = (ij5) obj;
                Intrinsics.checkNotNullParameter(photoThumbLineSection, "this$0");
                if (ij5 != null && (asf = ij5.b) != null) {
                    qi8.c(qzg.INSTANCE, new rzg(photoThumbLineSection, ij5, asf));
                    return;
                }
                return;
            case 1:
                PhotoOliveViewModel photoOliveViewModel = (PhotoOliveViewModel) obj2;
                a aVar = (a) obj;
                List<String> list = PhotoOliveViewModel.A;
                Intrinsics.checkNotNullParameter(photoOliveViewModel, "this$0");
                Intrinsics.checkNotNullParameter(aVar, "operationState");
                if (aVar.a(a.o.b) && photoOliveViewModel.h()) {
                    photoOliveViewModel.x();
                    return;
                }
                return;
            default:
                ((NetworkResource) obj2).lambda$fetchFromNetwork$0(obj);
                return;
        }
    }
}
