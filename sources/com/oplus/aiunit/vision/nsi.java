package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;

/* compiled from: RenderingRequestTools.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class nsi {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f7751a;

    static {
        int[] iArr = new int[IAvTrack.AvTrackType.values().length];
        try {
            iArr[IAvTrack.AvTrackType.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IAvTrack.AvTrackType.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[IAvTrack.AvTrackType.SUBTITLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f7751a = iArr;
    }
}
