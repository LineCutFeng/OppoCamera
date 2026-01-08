package com.oplus.gallery.cobox.codec.frameprovider.abnormal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderException.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/ImageFrameProviderException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/FrameProviderException;", "message", "", "(Ljava/lang/String;)V", "ImageDecodeException", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/ImageFrameProviderException$ImageDecodeException;", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class ImageFrameProviderException extends FrameProviderException {

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/ImageFrameProviderException$ImageDecodeException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/ImageFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ImageDecodeException extends ImageFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ImageDecodeException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    public /* synthetic */ ImageFrameProviderException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private ImageFrameProviderException(String str) {
        super(str);
    }
}
