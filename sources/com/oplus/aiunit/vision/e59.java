package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;

/* compiled from: GifSynthesisTrackHelper.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class e59 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f3547a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ClipRatio.values().length];
        try {
            iArr[ClipRatio.RATIO_ORIGINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ClipRatio.RATIO_1X1.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ClipRatio.RATIO_4X3.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ClipRatio.RATIO_3X4.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ClipRatio.RATIO_16X9.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ClipRatio.RATIO_9X16.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f3547a = iArr;
        int[] iArr2 = new int[PlayOrder.values().length];
        try {
            iArr2[PlayOrder.ORDER_POSITIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[PlayOrder.ORDER_REVERSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[PlayOrder.ORDER_FETCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
    }
}
