package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.concurrent.CompletableFuture;

/* compiled from: ISuperSharingAbility.kt */
/* loaded from: classes9.dex */
public interface nna extends AutoCloseable {
    void C(OneTouchShareController.d dVar);

    void e(OneTouchShareController.d dVar);

    void u();

    CompletableFuture<TaskResult> u6();
}
