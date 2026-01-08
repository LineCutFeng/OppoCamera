package com.oplus.gallery.photo_page.viewmodel.dataloading;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.oplus.aiunit.vision.ki5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDataLoadingViewModel.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$1", "Landroidx/recyclerview/widget/ListUpdateCallback;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDataLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1958:1\n1#2:1959\n*E\n"})
/* loaded from: classes7.dex */
public final class PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$1 implements ListUpdateCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List<ki5> f14557a;

    public PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$1(ArrayList arrayList) {
        this.f14557a = arrayList;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
        this.f14557a.add(new ki5.b(i, i2));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        this.f14557a.add(new ki5.a(i, i2));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        this.f14557a.add(new ki5.c(i, i2));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        this.f14557a.add(new ki5.d(i, i2));
    }
}
