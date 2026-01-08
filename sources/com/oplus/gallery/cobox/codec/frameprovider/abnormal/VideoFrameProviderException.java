package com.oplus.gallery.cobox.codec.frameprovider.abnormal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderException.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/FrameProviderException;", "message", "", "(Ljava/lang/String;)V", "VideoIllegalTrackCountException", "VideoIllegalTrackIndexException", "VideoMediaCodecConfigFailureException", "VideoMediaCodecCreateException", "VideoMediaCodecStartFailureException", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoIllegalTrackCountException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoIllegalTrackIndexException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoMediaCodecConfigFailureException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoMediaCodecCreateException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoMediaCodecStartFailureException;", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class VideoFrameProviderException extends FrameProviderException {

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoIllegalTrackCountException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class VideoIllegalTrackCountException extends VideoFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public VideoIllegalTrackCountException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoIllegalTrackIndexException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class VideoIllegalTrackIndexException extends VideoFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public VideoIllegalTrackIndexException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoMediaCodecConfigFailureException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class VideoMediaCodecConfigFailureException extends VideoFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public VideoMediaCodecConfigFailureException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoMediaCodecCreateException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class VideoMediaCodecCreateException extends VideoFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public VideoMediaCodecCreateException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException$VideoMediaCodecStartFailureException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/VideoFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class VideoMediaCodecStartFailureException extends VideoFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public VideoMediaCodecStartFailureException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    public /* synthetic */ VideoFrameProviderException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private VideoFrameProviderException(String str) {
        super(str);
    }
}
