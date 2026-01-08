package com.oplus.aiunit.vision;

import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;

/* compiled from: ContentFactory.kt */
@VisibleForTesting(otherwise = 3)
/* loaded from: classes8.dex */
public interface ls4 {

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    @UiThread
    void a(PhotoItemViewData photoItemViewData, int i, tt4 tt4);

    @UiThread
    void b(PhotoItemViewData photoItemViewData, int i, tt4 tt4);

    @UiThread
    void c(PhotoItemViewData photoItemViewData, etk etk, tt4 tt4, etb etb, boolean z, tv5 tv5);

    @UiThread
    void release();
}
