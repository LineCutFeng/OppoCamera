package com.oplus.aiunit.vision;

import android.hardware.DataSpace;
import androidx.profileinstaller.ProfileVerifier;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.tblplayer.misc.MediaInfo;

/* compiled from: ColorStandards.kt */
/* loaded from: classes8.dex */
public final class f65 {

    /* renamed from: a  reason: collision with root package name */
    public static final f65 f4006a = new f65();
    public static final int b = DataSpace.pack(655360, (int) CastModeFlagInfo.MODE_SINGLE_APP_CAST, 134217728);
    public static final int c = DataSpace.pack(655360, 8388608, (int) androidx.hardware.DataSpace.RANGE_EXTENDED);
    public static final int d = DataSpace.pack(655360, 4194304, (int) androidx.hardware.DataSpace.RANGE_EXTENDED);
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;

    static {
        int i2;
        boolean c2 = il4.c();
        int i3 = androidx.hardware.DataSpace.DATASPACE_BT2020;
        if (c2) {
            i2 = androidx.hardware.DataSpace.DATASPACE_BT2020_HLG;
        } else {
            i2 = 147193856;
        }
        e = i2;
        if (il4.c()) {
            i3 = androidx.hardware.DataSpace.DATASPACE_BT2020_PQ;
        }
        f = i3;
        g = DataSpace.pack(393216, 4194304, (int) androidx.hardware.DataSpace.RANGE_EXTENDED);
        DataSpace.pack(393216, 12582912, 268435456);
        h = DataSpace.pack(393216, (int) CastModeFlagInfo.MODE_SINGLE_APP_CAST, 268435456);
        i = DataSpace.pack(393216, 29360128, 268435456);
    }

    public static String a(int i2) {
        String str;
        String str2;
        int standard = DataSpace.getStandard(i2);
        String str3 = MediaInfo.RENDERER_TYPE_UNKNOWN;
        switch (standard) {
            case 65536:
                str = "BT709";
                break;
            case 131072:
                str = "BT601_625";
                break;
            case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE:
                str = "BT601_625_UNADJUSTED";
                break;
            case 262144:
                str = "BT601_525";
                break;
            case 327680:
                str = "BT601_525_UNADJUSTED";
                break;
            case 393216:
                str = "BT2020";
                break;
            case 458752:
                str = "BT2020_CONSTANT_LUMINANCE";
                break;
            case 524288:
                str = "BT470M";
                break;
            case 589824:
                str = "FILM";
                break;
            case 655360:
                str = "DCI_P3";
                break;
            case 720896:
                str = "ADOBE_RGB";
                break;
            default:
                str = str3;
                break;
        }
        int transfer = DataSpace.getTransfer(i2);
        if (transfer == 4194304) {
            str2 = "LINEAR";
        } else if (transfer == 8388608) {
            str2 = "SRGB";
        } else if (transfer == 12582912) {
            str2 = "SMPTE_170M";
        } else if (transfer == 16777216) {
            str2 = "GAMMA2_2";
        } else if (transfer == 20971520) {
            str2 = "GAMMA2_6";
        } else if (transfer == 25165824) {
            str2 = "GAMMA2_8";
        } else if (transfer == 29360128) {
            str2 = "ST2084";
        } else if (transfer != 33554432) {
            str2 = str3;
        } else {
            str2 = "HLG";
        }
        int range = DataSpace.getRange(i2);
        if (range == 134217728) {
            str3 = "FULL";
        } else if (range == 268435456) {
            str3 = "LIMITED";
        } else if (range == 402653184) {
            str3 = "EXTENDED";
        }
        return vdo.a(xdo.a("DataSpace(standard=", str, ", transfer=", str2, ", range="), str3, ")");
    }
}
