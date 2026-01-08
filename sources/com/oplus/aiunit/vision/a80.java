package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailighting.track.AiLightingGalleryError;

/* compiled from: AiLightingTrackHelper.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class a80 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f1821a;

    static {
        int[] iArr = new int[AiLightingGalleryError.values().length];
        try {
            iArr[AiLightingGalleryError.ERROR_ALGORITHM_OFFLINE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiLightingGalleryError.ERROR_FUNCTION_BANNED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiLightingGalleryError.ERROR_AIUNIT_ALGORITHM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f1821a = iArr;
    }
}
