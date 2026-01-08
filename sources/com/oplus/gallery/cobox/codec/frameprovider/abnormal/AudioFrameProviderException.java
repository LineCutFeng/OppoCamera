package com.oplus.gallery.cobox.codec.frameprovider.abnormal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderException.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/FrameProviderException;", "message", "", "(Ljava/lang/String;)V", "AudioIllegalTrackCountException", "AudioIllegalTrackIndexException", "AudioMediaCodecConfigFailureException", "AudioMediaCodecCreateException", "AudioMediaCodecStartFailureException", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioIllegalTrackCountException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioIllegalTrackIndexException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioMediaCodecConfigFailureException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioMediaCodecCreateException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioMediaCodecStartFailureException;", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class AudioFrameProviderException extends FrameProviderException {

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioIllegalTrackCountException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioIllegalTrackCountException extends AudioFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AudioIllegalTrackCountException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioIllegalTrackIndexException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioIllegalTrackIndexException extends AudioFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AudioIllegalTrackIndexException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioMediaCodecConfigFailureException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioMediaCodecConfigFailureException extends AudioFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AudioMediaCodecConfigFailureException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioMediaCodecCreateException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioMediaCodecCreateException extends AudioFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AudioMediaCodecCreateException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* compiled from: FrameProviderException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException$AudioMediaCodecStartFailureException;", "Lcom/oplus/gallery/cobox/codec/frameprovider/abnormal/AudioFrameProviderException;", "message", "", "(Ljava/lang/String;)V", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioMediaCodecStartFailureException extends AudioFrameProviderException {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AudioMediaCodecStartFailureException(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    public /* synthetic */ AudioFrameProviderException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private AudioFrameProviderException(String str) {
        super(str);
    }
}
