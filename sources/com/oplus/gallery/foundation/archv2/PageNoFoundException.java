package com.oplus.gallery.foundation.archv2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PageNavigator.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/archv2/PageNoFoundException;", "Lcom/oplus/gallery/foundation/archv2/PageLaunchException;", "message", "", "(Ljava/lang/String;)V", "libarchv2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PageNoFoundException extends PageLaunchException {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PageNoFoundException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
