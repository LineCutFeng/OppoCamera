package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;

/* compiled from: IThumbLineContractCollaborator.kt */
/* loaded from: classes9.dex */
public interface b {
    void a(int i);

    boolean b(int i, PhotoCoordinateLayoutInfoManager.PresentationType presentationType);

    PhotoItemViewData c(int i);

    double d(int i, PhotoCoordinateLayoutInfoManager.PresentationType presentationType);

    MutableLiveData e();
}
