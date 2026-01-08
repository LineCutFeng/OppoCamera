package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceStatus.kt */
/* loaded from: classes10.dex */
public final class zva {

    /* compiled from: ImageQualityEnhanceStatus.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13152a;

        static {
            int[] iArr = new int[ImageQualityEnhanceStatus.values().length];
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_RECORD_OPT_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_CANCEL_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_CANCEL_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_FAIL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.SERVER_BUSY_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.TIMEOUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.NETWORK_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.NETWORK_DISCONNECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.CONTENT_DOUBTFUL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.CONTENT_REFUSE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.CONTENT_REFUSE_PUNISH.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.UNKNOWN_ERROR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f13152a = iArr;
        }
    }

    public static final boolean a(ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
        Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "<this>");
        int i = a.f13152a[imageQualityEnhanceStatus.ordinal()];
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public static final boolean b(ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
        Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "<this>");
        switch (a.f13152a[imageQualityEnhanceStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return false;
            default:
                return true;
        }
    }
}
