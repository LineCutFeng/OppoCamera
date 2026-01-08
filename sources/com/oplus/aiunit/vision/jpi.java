package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.cu1;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;

/* compiled from: BaseReloadAllTask.kt */
/* loaded from: classes8.dex */
public interface jpi<Data, ViewData, TASK extends cu1<?, ?, ?>> {
    void onReloadFinish(TASK task, bu1<Data, ViewData> bu1, po1<BaseDiffUpdateEventCallback> po1);

    void onReloadStart(TASK task);

    ViewData onReloadViewData(ViewData viewdata, int i, Data data);
}
