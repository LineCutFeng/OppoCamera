package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.baidu.mapauto.auth.net.a;
import com.meicam.sdk.NvsColor;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;

/* compiled from: ColorUtil.java */
/* loaded from: classes11.dex */
public final class ll4 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6822a = {"0", "1", "2", "3", "4", TrackHelper.VALUE_SOURCE_QQ_0, TrackHelper.VALUE_SOURCE_QQ_1, "7", "8", TrackHelper.VALUE_SOURCE_DD, a.b, "b", "c", "d", "e", "f"};

    public static NvsColor a(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        NvsColor nvsColor = new NvsColor(1.0f, 1.0f, 1.0f, 1.0f);
        int parseColor = Color.parseColor(str);
        nvsColor.f1589a = ((float) ((-16777216 & parseColor) >>> 24)) / 255.0f;
        nvsColor.r = ((float) ((16711680 & parseColor) >> 16)) / 255.0f;
        nvsColor.g = ((float) ((65280 & parseColor) >> 8)) / 255.0f;
        nvsColor.b = ((float) (parseColor & 255)) / 255.0f;
        return nvsColor;
    }

    public static String b(NvsColor nvsColor) {
        int[] iArr = {255, 255, 255, 255};
        if (nvsColor != null) {
            int floor = (int) Math.floor(((double) (nvsColor.r * 255.0f)) + 0.5d);
            int floor2 = (int) Math.floor(((double) (nvsColor.b * 255.0f)) + 0.5d);
            iArr[0] = (int) Math.floor(((double) (nvsColor.f1589a * 255.0f)) + 0.5d);
            iArr[1] = floor;
            iArr[2] = (int) Math.floor(((double) (nvsColor.g * 255.0f)) + 0.5d);
            iArr[3] = floor2;
            for (int i = 0; i < 4; i++) {
                int i2 = iArr[i];
                if (i2 < 0) {
                    iArr[i] = 0;
                } else if (i2 > 255) {
                    iArr[i] = 255;
                }
            }
        }
        String str = "#";
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr[i3];
            StringBuilder a2 = wdo.a(str);
            String[] strArr = f6822a;
            a2.append(strArr[i4 / 16]);
            StringBuilder a3 = wdo.a(a2.toString());
            a3.append(strArr[i4 % 16]);
            str = a3.toString();
        }
        return str;
    }
}
