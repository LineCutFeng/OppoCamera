package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalBgColor;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class xrn {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f12242a;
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
            iArr[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[WatermarkPattern.PATTERN_AI_MASTER.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f12242a = iArr;
        int[] iArr2 = new int[SpringFestivalStyle.values().length];
        try {
            iArr2[SpringFestivalStyle.GREETING.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[SpringFestivalStyle.LOTS.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[SpringFestivalStyle.CUSTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
        int[] iArr3 = new int[SpringFestivalBgColor.values().length];
        try {
            iArr3[SpringFestivalBgColor.RED.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[SpringFestivalBgColor.GOLD.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        c = iArr3;
    }
}
