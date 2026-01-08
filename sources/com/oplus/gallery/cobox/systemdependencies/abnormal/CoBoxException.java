package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxException.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/CoBoxException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public class CoBoxException extends RuntimeException {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CoBoxException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
