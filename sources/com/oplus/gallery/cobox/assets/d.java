package com.oplus.gallery.cobox.assets;

import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.frameprovider.abnormal.AudioFrameProviderException;
import com.oplus.gallery.cobox.codec.frameprovider.abnormal.VideoFrameProviderException;
import com.oplus.gallery.cobox.systemdependencies.abnormal.CoBoxException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaAsset.kt */
/* loaded from: classes8.dex */
public final class d {
    public static final b a(CoBoxException coBoxException, ContentType contentType) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(coBoxException, "<this>");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        boolean z8 = true;
        if (coBoxException instanceof VideoFrameProviderException.VideoIllegalTrackCountException) {
            z = true;
        } else {
            z = coBoxException instanceof VideoFrameProviderException.VideoIllegalTrackIndexException;
        }
        if (z) {
            z2 = true;
        } else {
            z2 = coBoxException instanceof AudioFrameProviderException.AudioIllegalTrackCountException;
        }
        if (z2) {
            z3 = true;
        } else {
            z3 = coBoxException instanceof AudioFrameProviderException.AudioIllegalTrackIndexException;
        }
        if (z3) {
            return new b.a(contentType);
        }
        if (coBoxException instanceof VideoFrameProviderException.VideoMediaCodecCreateException) {
            z4 = true;
        } else {
            z4 = coBoxException instanceof VideoFrameProviderException.VideoMediaCodecStartFailureException;
        }
        if (z4) {
            z5 = true;
        } else {
            z5 = coBoxException instanceof VideoFrameProviderException.VideoMediaCodecConfigFailureException;
        }
        if (z5) {
            z6 = true;
        } else {
            z6 = coBoxException instanceof AudioFrameProviderException.AudioMediaCodecCreateException;
        }
        if (z6) {
            z7 = true;
        } else {
            z7 = coBoxException instanceof AudioFrameProviderException.AudioMediaCodecConfigFailureException;
        }
        if (!z7) {
            z8 = coBoxException instanceof AudioFrameProviderException.AudioMediaCodecStartFailureException;
        }
        if (z8) {
            return new b.c(contentType);
        }
        return new b.d(contentType);
    }
}
