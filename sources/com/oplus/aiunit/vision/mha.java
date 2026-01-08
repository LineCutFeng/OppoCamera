package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;

/* compiled from: IPUWatermarkEditor.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class mha {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f7185a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[WatermarkPattern.values().length];
        try {
            iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f7185a = iArr;
        int[] iArr2 = new int[WatermarkPosition.values().length];
        try {
            iArr2[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[WatermarkPosition.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[WatermarkPosition.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[WatermarkPosition.RIGHT_TOP.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
        int[] iArr3 = new int[WatermarkTextSize.values().length];
        try {
            iArr3[WatermarkTextSize.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[WatermarkTextSize.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[WatermarkTextSize.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        c = iArr3;
    }
}
