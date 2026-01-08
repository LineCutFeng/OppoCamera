package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.frameprovider.ContentType;

/* compiled from: CoboxAssetError.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class l54 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f6621a;

    static {
        int[] iArr = new int[ContentType.values().length];
        try {
            iArr[ContentType.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ContentType.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ContentType.IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ContentType.WATERMARK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f6621a = iArr;
    }
}
