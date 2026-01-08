package com.oplus.gallery.cobox.codec.frameprovider.abnormal;

import com.oplus.gallery.cobox.systemdependencies.abnormal.CoBoxException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderException.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/FrameProviderException;", "Lcom/oplus/gallery/cobox/systemdependencies/abnormal/CoBoxException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public class FrameProviderException extends CoBoxException {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FrameProviderException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
