package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.BackgroundType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.Type;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditPictureItem.kt */
/* loaded from: classes10.dex */
public final class rwn extends fy1 {

    /* renamed from: a  reason: collision with root package name */
    public final Type f9674a;
    public BackgroundType b;
    public final Integer c;
    public final Integer d;
    public String e;
    public final Bitmap f;
    public final String g;
    public final String h;
    public final String i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rwn(int i, Type type, BackgroundType backgroundType, Integer num, Integer num2, String str, Bitmap bitmap, String str2, String str3, String str4, int i2) {
        super(i, true, true, false, 8, null);
        BackgroundType backgroundType2;
        Integer num3;
        Integer num4;
        String str5;
        Bitmap bitmap2;
        String str6;
        String str7;
        if ((i2 & 4) != 0) {
            backgroundType2 = BackgroundType.LIGHT;
        } else {
            backgroundType2 = backgroundType;
        }
        String str8 = null;
        if ((i2 & 8) != 0) {
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i2 & 16) != 0) {
            num4 = null;
        } else {
            num4 = num2;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        } else {
            str5 = str;
        }
        if ((i2 & 64) != 0) {
            bitmap2 = null;
        } else {
            bitmap2 = bitmap;
        }
        if ((i2 & 128) != 0) {
            str6 = null;
        } else {
            str6 = str2;
        }
        if ((i2 & 256) != 0) {
            str7 = null;
        } else {
            str7 = str3;
        }
        str8 = (i2 & 512) == 0 ? str4 : str8;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(backgroundType2, MasterWatermarkJsonReader.Background.BACKGROUND_TYPE);
        this.f9674a = type;
        this.b = backgroundType2;
        this.c = num3;
        this.d = num4;
        this.e = str5;
        this.f = bitmap2;
        this.g = str6;
        this.h = str7;
        this.i = str8;
    }
}
