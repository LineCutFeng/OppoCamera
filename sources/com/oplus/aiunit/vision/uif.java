package com.oplus.aiunit.vision;

import android.view.Window;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class uif<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f10825a;

    public uif(PhotoContainerSection photoContainerSection) {
        this.f10825a = photoContainerSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        PhotoItemViewData photoItemViewData;
        c7a c7a;
        ExtraMap extraMap;
        jj5 jj5 = (jj5) obj;
        PhotoContainerSection photoContainerSection = this.f10825a;
        jj5 value = PhotoContainerSection.c0(photoContainerSection).H().f.getValue();
        if (value != null) {
            photoItemViewData = value.b;
        } else {
            photoItemViewData = null;
        }
        boolean z = false;
        if (!(photoItemViewData == null || (extraMap = photoItemViewData.k) == null)) {
            z = ExtraMap.getBoolean$default(extraMap, "isYuvFormat", false, 2, null);
        }
        Window h2 = ((PhotoFragment) photoContainerSection.f13946a.w1()).h2();
        if (!(h2 == null || (c7a = photoContainerSection.q) == null)) {
            c7a.g3(h2, z);
        }
        return Unit.INSTANCE;
    }
}
