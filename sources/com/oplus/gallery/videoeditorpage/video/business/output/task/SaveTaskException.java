package com.oplus.gallery.videoeditorpage.video.business.output.task;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ISaveTask.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/output/task/SaveTaskException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "code", "", "message", "", "(ILjava/lang/String;)V", "getCode", "()I", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SaveTaskException extends RuntimeException {
    private final int code;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SaveTaskException(int i, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
