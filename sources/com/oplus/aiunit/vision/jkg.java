package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class jkg extends Lambda implements Function1<PhotoReactiveFoldViewModel.b, Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jkg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(1);
        this.this$0 = photoPageManagementViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoReactiveFoldViewModel.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoReactiveFoldViewModel.b bVar) {
        int i;
        boolean z = false;
        if (bVar != null && bVar.c) {
            z = true;
        }
        if (z) {
            boolean isOpened = bVar.b.isOpened();
            PhotoPageManagementViewModel photoPageManagementViewModel = this.this$0;
            MutableLiveData<Integer> mutableLiveData = photoPageManagementViewModel.e0;
            if (isOpened) {
                i = photoPageManagementViewModel.c.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_bottom_fab_ml_screen_center_to_bottom);
            } else {
                i = photoPageManagementViewModel.c.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_bottom_fab_center_to_bottom);
            }
            bd2.g(mutableLiveData, Integer.valueOf(i));
            PhotoPageManagementViewModel photoPageManagementViewModel2 = this.this$0;
            bd2.g(photoPageManagementViewModel2.b0, Integer.valueOf(photoPageManagementViewModel2.j(bVar.b)));
        }
    }
}
