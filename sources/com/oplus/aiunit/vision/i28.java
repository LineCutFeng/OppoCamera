package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.aiunit.eraser.BuildConfig;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.foundation.ai.FlawDetectApi;
import com.oplus.gallery.framework.abilities.scan.flaw.FlawDetectFlag;
import com.oplus.gallery.framework.abilities.scan.flaw.FlawDetectType;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FlawDetectAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nFlawDetectAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlawDetectAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/scan2/flaw/FlawDetectAbilityImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n1855#2,2:477\n766#2:483\n857#2,2:484\n1603#2,9:486\n1855#2:495\n1856#2:497\n1612#2:498\n766#2:499\n857#2:500\n288#2,2:501\n288#2,2:503\n1747#2,3:505\n858#2:508\n766#2:509\n857#2,2:510\n12271#3,2:479\n215#4,2:481\n1#5:496\n*S KotlinDebug\n*F\n+ 1 FlawDetectAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/scan2/flaw/FlawDetectAbilityImpl\n*L\n146#1:477,2\n229#1:483\n229#1:484,2\n246#1:486,9\n246#1:495\n246#1:497\n246#1:498\n282#1:499\n282#1:500\n285#1:501,2\n291#1:503,2\n297#1:505,3\n282#1:508\n321#1:509\n321#1:510,2\n163#1:479,2\n164#1:481,2\n246#1:496\n*E\n"})
/* loaded from: classes9.dex */
public final class i28 extends fl implements qaa {
    public static final int[] h = {3, 4, 15, 16, 18, 20, 26, 27, 45, 46, 47, 48, 70, 81, 85, 86, 88, 100, 101, 102, 106, 118, 119, 120, BuildConfig.API_LEVEL, 159, 168, 207, EventType.SCENE_MODE_VPN, 222, 223, 246, 254, 266, 268, 284, 292, 294, Constant.CODE_SEGMENT_RESULT_NULL, Constant.CODE_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE, 344, 345, 347, 355, 356, 357, 358, 377, 385, 399, CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT, 449, 484, Downloads.Impl.STATUS_CANNOT_RESUME, Downloads.Impl.STATUS_UNHANDLED_REDIRECT, 501, 502, 503, 511, 516, 532, 544, 546, 559, 562, 563, 565, 566, 567, 573, 585, 586, 590, 593, 594, 601, 676, 682, Const.CODE_INPUT_MAP_INDEX_NULL, Const.CODE_INVALID_INPUT_MAP_INDEX, Const.CODE_INVALID_OUTPUT_MAP_INDEX, 745, 763, 817, 826, 847, 849, 870, 875, 876, 900, 929, 969, 971, 982, 1085, 1105, 1127, 1136, 1146, 1254, 1267, 1276, 1435, 1443, 1448, 1476, 1488, 1491, 1559, 1587};
    public static final int[] i;
    public static final int[] j;
    public dka e;
    public volatile boolean g;
    public final i28 b = this;
    public final Lazy c = LazyKt.lazy(b.INSTANCE);
    public final LinkedHashMap d = new LinkedHashMap();
    public final IScanDM f = e01.i();

    /* compiled from: FlawDetectAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5325a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[FlawDetectType.values().length];
            try {
                iArr[FlawDetectType.DEBLUR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlawDetectType.DEREFLECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlawDetectType.PASSERBY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FlawDetectType.IMAGE_QUALITY_ENHANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FlawDetectType.BEST_TAKE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FlawDetectType.AILIGHTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f5325a = iArr;
            int[] iArr2 = new int[FlawDetectApi.FlawType.values().length];
            try {
                iArr2[FlawDetectApi.FlawType.PASSERBY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FlawDetectApi.FlawType.DEREFLECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[FlawDetectApi.FlawType.DEBLUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[FlawDetectApi.FlawType.AI_LIGHTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            b = iArr2;
            int[] iArr3 = new int[FlawDetectApi.FlawFlag.values().length];
            try {
                iArr3[FlawDetectApi.FlawFlag.RECOMMEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[FlawDetectApi.FlawFlag.NOT_RECOMMEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            c = iArr3;
        }
    }

    /* compiled from: FlawDetectAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<FlawDetectApi> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FlawDetectApi invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new FlawDetectApi(context);
        }
    }

    static {
        int[] iArr = new int[Downloads.Impl.STATUS_DEVICE_NOT_FOUND_ERROR];
        // fill-array-data instruction
        iArr[0] = 42;
        iArr[1] = 90;
        iArr[2] = 91;
        iArr[3] = 92;
        iArr[4] = 113;
        iArr[5] = 114;
        iArr[6] = 115;
        iArr[7] = 116;
        iArr[8] = 117;
        iArr[9] = 128;
        iArr[10] = 129;
        iArr[11] = 130;
        iArr[12] = 131;
        iArr[13] = 132;
        iArr[14] = 145;
        iArr[15] = 151;
        iArr[16] = 155;
        iArr[17] = 156;
        iArr[18] = 158;
        iArr[19] = 162;
        iArr[20] = 167;
        iArr[21] = 169;
        iArr[22] = 170;
        iArr[23] = 174;
        iArr[24] = 176;
        iArr[25] = 179;
        iArr[26] = 186;
        iArr[27] = 187;
        iArr[28] = 189;
        iArr[29] = 190;
        iArr[30] = 197;
        iArr[31] = 200;
        iArr[32] = 201;
        iArr[33] = 209;
        iArr[34] = 210;
        iArr[35] = 211;
        iArr[36] = 213;
        iArr[37] = 215;
        iArr[38] = 216;
        iArr[39] = 221;
        iArr[40] = 226;
        iArr[41] = 227;
        iArr[42] = 232;
        iArr[43] = 239;
        iArr[44] = 240;
        iArr[45] = 241;
        iArr[46] = 248;
        iArr[47] = 262;
        iArr[48] = 278;
        iArr[49] = 302;
        iArr[50] = 310;
        iArr[51] = 337;
        iArr[52] = 342;
        iArr[53] = 343;
        iArr[54] = 350;
        iArr[55] = 365;
        iArr[56] = 370;
        iArr[57] = 374;
        iArr[58] = 376;
        iArr[59] = 402;
        iArr[60] = 406;
        iArr[61] = 414;
        iArr[62] = 419;
        iArr[63] = 428;
        iArr[64] = 430;
        iArr[65] = 439;
        iArr[66] = 443;
        iArr[67] = 456;
        iArr[68] = 466;
        iArr[69] = 468;
        iArr[70] = 476;
        iArr[71] = 493;
        iArr[72] = 498;
        iArr[73] = 504;
        iArr[74] = 506;
        iArr[75] = 507;
        iArr[76] = 524;
        iArr[77] = 548;
        iArr[78] = 554;
        iArr[79] = 558;
        iArr[80] = 564;
        iArr[81] = 574;
        iArr[82] = 576;
        iArr[83] = 579;
        iArr[84] = 595;
        iArr[85] = 596;
        iArr[86] = 600;
        iArr[87] = 602;
        iArr[88] = 605;
        iArr[89] = 618;
        iArr[90] = 629;
        iArr[91] = 644;
        iArr[92] = 647;
        iArr[93] = 665;
        iArr[94] = 672;
        iArr[95] = 690;
        iArr[96] = 693;
        iArr[97] = 694;
        iArr[98] = 710;
        iArr[99] = 712;
        iArr[100] = 716;
        iArr[101] = 719;
        iArr[102] = 727;
        iArr[103] = 743;
        iArr[104] = 748;
        iArr[105] = 749;
        iArr[106] = 753;
        iArr[107] = 764;
        iArr[108] = 768;
        iArr[109] = 772;
        iArr[110] = 774;
        iArr[111] = 783;
        iArr[112] = 784;
        iArr[113] = 798;
        iArr[114] = 799;
        iArr[115] = 819;
        iArr[116] = 824;
        iArr[117] = 825;
        iArr[118] = 831;
        iArr[119] = 843;
        iArr[120] = 845;
        iArr[121] = 851;
        iArr[122] = 853;
        iArr[123] = 857;
        iArr[124] = 860;
        iArr[125] = 862;
        iArr[126] = 872;
        iArr[127] = 874;
        iArr[128] = 892;
        iArr[129] = 899;
        iArr[130] = 905;
        iArr[131] = 907;
        iArr[132] = 918;
        iArr[133] = 923;
        iArr[134] = 956;
        iArr[135] = 957;
        iArr[136] = 959;
        iArr[137] = 961;
        iArr[138] = 970;
        iArr[139] = 978;
        iArr[140] = 995;
        iArr[141] = 1013;
        iArr[142] = 1017;
        iArr[143] = 1027;
        iArr[144] = 1033;
        iArr[145] = 1045;
        iArr[146] = 1051;
        iArr[147] = 1060;
        iArr[148] = 1061;
        iArr[149] = 1062;
        iArr[150] = 1064;
        iArr[151] = 1071;
        iArr[152] = 1072;
        iArr[153] = 1073;
        iArr[154] = 1086;
        iArr[155] = 1097;
        iArr[156] = 1132;
        iArr[157] = 1154;
        iArr[158] = 1201;
        iArr[159] = 1208;
        iArr[160] = 1237;
        iArr[161] = 1250;
        iArr[162] = 1262;
        iArr[163] = 1290;
        iArr[164] = 1296;
        iArr[165] = 1297;
        iArr[166] = 1298;
        iArr[167] = 1299;
        iArr[168] = 1306;
        iArr[169] = 1308;
        iArr[170] = 1312;
        iArr[171] = 1328;
        iArr[172] = 1331;
        iArr[173] = 1333;
        iArr[174] = 1378;
        iArr[175] = 1389;
        iArr[176] = 1397;
        iArr[177] = 1421;
        iArr[178] = 1430;
        iArr[179] = 1431;
        iArr[180] = 1440;
        iArr[181] = 1454;
        iArr[182] = 1500;
        iArr[183] = 1501;
        iArr[184] = 1505;
        iArr[185] = 1508;
        iArr[186] = 1521;
        iArr[187] = 1536;
        iArr[188] = 1538;
        iArr[189] = 1561;
        iArr[190] = 1562;
        iArr[191] = 1563;
        iArr[192] = 1572;
        iArr[193] = 1576;
        iArr[194] = 1577;
        iArr[195] = 1584;
        iArr[196] = 1585;
        iArr[197] = 1591;
        iArr[198] = 1619;
        i = iArr;
        int[] iArr2 = new int[EventType.SCENE_MODE_DOWNLOAD];
        // fill-array-data instruction
        iArr2[0] = 41;
        iArr2[1] = 42;
        iArr2[2] = 43;
        iArr2[3] = 46;
        iArr2[4] = 47;
        iArr2[5] = 48;
        iArr2[6] = 77;
        iArr2[7] = 78;
        iArr2[8] = 80;
        iArr2[9] = 89;
        iArr2[10] = 90;
        iArr2[11] = 91;
        iArr2[12] = 92;
        iArr2[13] = 113;
        iArr2[14] = 114;
        iArr2[15] = 115;
        iArr2[16] = 116;
        iArr2[17] = 117;
        iArr2[18] = 127;
        iArr2[19] = 128;
        iArr2[20] = 129;
        iArr2[21] = 130;
        iArr2[22] = 131;
        iArr2[23] = 132;
        iArr2[24] = 144;
        iArr2[25] = 145;
        iArr2[26] = 150;
        iArr2[27] = 151;
        iArr2[28] = 155;
        iArr2[29] = 156;
        iArr2[30] = 158;
        iArr2[31] = 159;
        iArr2[32] = 161;
        iArr2[33] = 162;
        iArr2[34] = 169;
        iArr2[35] = 170;
        iArr2[36] = 173;
        iArr2[37] = 174;
        iArr2[38] = 175;
        iArr2[39] = 179;
        iArr2[40] = 182;
        iArr2[41] = 186;
        iArr2[42] = 187;
        iArr2[43] = 189;
        iArr2[44] = 191;
        iArr2[45] = 201;
        iArr2[46] = 210;
        iArr2[47] = 211;
        iArr2[48] = 213;
        iArr2[49] = 216;
        iArr2[50] = 221;
        iArr2[51] = 223;
        iArr2[52] = 225;
        iArr2[53] = 226;
        iArr2[54] = 227;
        iArr2[55] = 241;
        iArr2[56] = 245;
        iArr2[57] = 248;
        iArr2[58] = 266;
        iArr2[59] = 302;
        iArr2[60] = 337;
        iArr2[61] = 342;
        iArr2[62] = 343;
        iArr2[63] = 344;
        iArr2[64] = 347;
        iArr2[65] = 359;
        iArr2[66] = 370;
        iArr2[67] = 399;
        iArr2[68] = 402;
        iArr2[69] = 414;
        iArr2[70] = 428;
        iArr2[71] = 430;
        iArr2[72] = 456;
        iArr2[73] = 468;
        iArr2[74] = 480;
        iArr2[75] = 487;
        iArr2[76] = 493;
        iArr2[77] = 498;
        iArr2[78] = 506;
        iArr2[79] = 507;
        iArr2[80] = 511;
        iArr2[81] = 524;
        iArr2[82] = 548;
        iArr2[83] = 553;
        iArr2[84] = 554;
        iArr2[85] = 564;
        iArr2[86] = 574;
        iArr2[87] = 576;
        iArr2[88] = 595;
        iArr2[89] = 596;
        iArr2[90] = 600;
        iArr2[91] = 602;
        iArr2[92] = 605;
        iArr2[93] = 614;
        iArr2[94] = 618;
        iArr2[95] = 629;
        iArr2[96] = 633;
        iArr2[97] = 644;
        iArr2[98] = 647;
        iArr2[99] = 655;
        iArr2[100] = 665;
        iArr2[101] = 667;
        iArr2[102] = 671;
        iArr2[103] = 672;
        iArr2[104] = 681;
        iArr2[105] = 690;
        iArr2[106] = 694;
        iArr2[107] = 710;
        iArr2[108] = 712;
        iArr2[109] = 713;
        iArr2[110] = 719;
        iArr2[111] = 727;
        iArr2[112] = 742;
        iArr2[113] = 743;
        iArr2[114] = 760;
        iArr2[115] = 764;
        iArr2[116] = 768;
        iArr2[117] = 774;
        iArr2[118] = 778;
        iArr2[119] = 784;
        iArr2[120] = 799;
        iArr2[121] = 824;
        iArr2[122] = 825;
        iArr2[123] = 831;
        iArr2[124] = 843;
        iArr2[125] = 845;
        iArr2[126] = 851;
        iArr2[127] = 853;
        iArr2[128] = 857;
        iArr2[129] = 860;
        iArr2[130] = 862;
        iArr2[131] = 872;
        iArr2[132] = 874;
        iArr2[133] = 892;
        iArr2[134] = 905;
        iArr2[135] = 907;
        iArr2[136] = 910;
        iArr2[137] = 918;
        iArr2[138] = 925;
        iArr2[139] = 945;
        iArr2[140] = 959;
        iArr2[141] = 970;
        iArr2[142] = 987;
        iArr2[143] = 1017;
        iArr2[144] = 1025;
        iArr2[145] = 1027;
        iArr2[146] = 1045;
        iArr2[147] = 1062;
        iArr2[148] = 1064;
        iArr2[149] = 1066;
        iArr2[150] = 1071;
        iArr2[151] = 1073;
        iArr2[152] = 1078;
        iArr2[153] = 1086;
        iArr2[154] = 1110;
        iArr2[155] = 1132;
        iArr2[156] = 1154;
        iArr2[157] = 1182;
        iArr2[158] = 1195;
        iArr2[159] = 1201;
        iArr2[160] = 1208;
        iArr2[161] = 1237;
        iArr2[162] = 1262;
        iArr2[163] = 1290;
        iArr2[164] = 1296;
        iArr2[165] = 1301;
        iArr2[166] = 1312;
        iArr2[167] = 1317;
        iArr2[168] = 1324;
        iArr2[169] = 1389;
        iArr2[170] = 1397;
        iArr2[171] = 1400;
        iArr2[172] = 1421;
        iArr2[173] = 1428;
        iArr2[174] = 1430;
        iArr2[175] = 1431;
        iArr2[176] = 1434;
        iArr2[177] = 1440;
        iArr2[178] = 1454;
        iArr2[179] = 1486;
        iArr2[180] = 1500;
        iArr2[181] = 1501;
        iArr2[182] = 1505;
        iArr2[183] = 1508;
        iArr2[184] = 1510;
        iArr2[185] = 1511;
        iArr2[186] = 1513;
        iArr2[187] = 1518;
        iArr2[188] = 1519;
        iArr2[189] = 1521;
        iArr2[190] = 1522;
        iArr2[191] = 1534;
        iArr2[192] = 1536;
        iArr2[193] = 1538;
        iArr2[194] = 1561;
        iArr2[195] = 1562;
        iArr2[196] = 1563;
        iArr2[197] = 1572;
        iArr2[198] = 1576;
        iArr2[199] = 1577;
        iArr2[200] = 1584;
        iArr2[201] = 1585;
        iArr2[202] = 1591;
        iArr2[203] = 1597;
        iArr2[204] = 1604;
        iArr2[205] = 1619;
        j = iArr2;
    }

    public static FlawDetectFlag F2(FlawDetectApi.FlawFlag flawFlag) {
        if (flawFlag == null) {
            return FlawDetectFlag.UNDETECTED;
        }
        int i2 = a.c[flawFlag.ordinal()];
        if (i2 == 1) {
            return FlawDetectFlag.RECOMMEND;
        }
        if (i2 == 2) {
            return FlawDetectFlag.NOT_RECOMMEND;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static long L1(long j2, p28 p28) {
        FlawDetectFlag flawDetectFlag = FlawDetectFlag.UNDETECTED;
        FlawDetectFlag flawDetectFlag2 = p28.b;
        if (flawDetectFlag2 != flawDetectFlag) {
            j2 = e3(36, j2, u2(flawDetectFlag2));
        }
        FlawDetectFlag flawDetectFlag3 = p28.f8320a;
        if (flawDetectFlag3 != flawDetectFlag) {
            j2 = e3(32, j2, u2(flawDetectFlag3));
        }
        FlawDetectFlag flawDetectFlag4 = p28.c;
        if (flawDetectFlag4 != flawDetectFlag) {
            j2 = e3(34, j2, u2(flawDetectFlag4));
        }
        FlawDetectFlag flawDetectFlag5 = p28.d;
        if (flawDetectFlag5 != flawDetectFlag) {
            j2 = e3(38, j2, u2(flawDetectFlag5));
        }
        FlawDetectFlag flawDetectFlag6 = p28.e;
        if (flawDetectFlag6 != flawDetectFlag) {
            j2 = e3(44, j2, u2(flawDetectFlag6));
        }
        FlawDetectFlag flawDetectFlag7 = p28.f;
        if (flawDetectFlag7 != flawDetectFlag) {
            return e3(42, j2, u2(flawDetectFlag7));
        }
        return j2;
    }

    public static long e3(int i2, long j2, long j3) {
        return (j3 << i2) | (j2 & (~(3 << i2)));
    }

    public static boolean m2(int i2, long j2) {
        if (((j2 >> i2) & 3) == 0) {
            return true;
        }
        return false;
    }

    public static long u2(FlawDetectFlag flawDetectFlag) {
        if (flawDetectFlag == FlawDetectFlag.RECOMMEND) {
            return 3;
        }
        return 1;
    }

    @Override // com.oplus.aiunit.vision.qaa
    public final p28 F6(hg5 hg5, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(hg5, "detectItem");
        Intrinsics.checkNotNullParameter(arrayList, "detectTypes");
        ArrayList Y0 = Y0(arrayList);
        if (Y0.isEmpty()) {
            kg8.G(3, "FlawDetectAbilityImpl", "detect types is empty, detectTypes:" + arrayList + ", detectTypeSupportMap:" + this.d);
            return null;
        }
        p28 q1 = q1(hg5, Y0);
        if (q1 == null) {
            return null;
        }
        qlc qlc = hg5.f5049a;
        long L1 = L1(qlc.u(), q1);
        if (L1 != qlc.u()) {
            Integer a2 = a1(L1, qlc).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            if (a2.intValue() > 0) {
                u7n.b(null, 0, 0);
                qlc.b0(L1);
            }
        }
        return q1;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        j1();
        this.e = (dka) ((AppAbilityBrokerImpl) z1a).c(dka.class);
        this.g = true;
    }

    @Override // com.oplus.aiunit.vision.qaa
    public final ArrayList J3(List list, List list2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "detectItems");
        Intrinsics.checkNotNullParameter(list2, "detectTypes");
        ArrayList arrayList = new ArrayList(list.size());
        if (list.isEmpty()) {
            kg8.l("FlawDetectAbilityImpl", 3, "detect mediaItems isEmpty", null);
            return arrayList;
        }
        ArrayList Y0 = Y0(list2);
        if (Y0.isEmpty()) {
            kg8.G(3, "FlawDetectAbilityImpl", "detect types is empty, detectTypes:" + list2 + ", detectTypeSupportMap:" + this.d);
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        nz1.a aVar = new nz1.a();
        boolean z3 = false;
        aVar.f6623a = 0;
        aVar.b = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hg5 hg5 = (hg5) it.next();
            p28 q1 = q1(hg5, Y0);
            arrayList.add(q1);
            if (q1 != null) {
                qlc qlc = hg5.f5049a;
                long L1 = L1(qlc.u(), q1);
                if (L1 != qlc.u()) {
                    linkedHashMap.put(qlc, Long.valueOf(L1));
                    aVar.a(a1(L1, qlc));
                }
            }
        }
        oz1[] a2 = new nz1(aVar).a();
        u7n.b(null, 0, 0);
        Intrinsics.checkNotNull(a2);
        if (a2.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int length = a2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z3 = true;
                    break;
                }
                Integer num = a2[i2].b;
                if (num != null && num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    break;
                }
                i2++;
            }
            if (z3) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ((qlc) entry.getKey()).b0(((Number) entry.getValue()).longValue());
                }
            }
        }
        return arrayList;
    }

    public final ArrayList Y0(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(this.d.get((FlawDetectType) obj), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final h6n a1(long j2, qlc qlc) {
        h6n.a aVar = new h6n.a();
        aVar.g = "_id=" + qlc.z();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.e.put("no-notify", "1");
        ContentValues contentValues = new ContentValues();
        contentValues.put("ext_tag_flags", Long.valueOf(j2));
        aVar.f = new ut4(contentValues);
        h6n h6n = new h6n(aVar);
        Intrinsics.checkNotNullExpressionValue(h6n, "build(...)");
        return h6n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.qaa
    public final void j1() {
        h7a h7a = (yla) U0().c(yla.class);
        th = 0;
        if (h7a != null) {
            try {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                h7a.U6(context, "flaw_recognize_detect_state", "is_agree_ai_unit_privacy");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        h7a = (h7a) U0().c(h7a.class);
        if (h7a != null) {
            try {
                Boolean l6 = h7a.l6("feature_is_support_flaw_recommend", false);
                Boolean bool = Boolean.TRUE;
                boolean areEqual = Intrinsics.areEqual(l6, bool);
                Boolean valueOf = Boolean.valueOf(areEqual);
                LinkedHashMap linkedHashMap = this.d;
                linkedHashMap.put(FlawDetectType.PASSERBY, valueOf);
                linkedHashMap.put(FlawDetectType.DEBLUR, Boolean.valueOf(areEqual));
                linkedHashMap.put(FlawDetectType.DEREFLECTION, Boolean.valueOf(areEqual));
                linkedHashMap.put(FlawDetectType.AILIGHTING, Boolean.valueOf(Intrinsics.areEqual(h7a.l6("feature_is_support_ai_lighting_recommend", false), bool)));
                linkedHashMap.put(FlawDetectType.IMAGE_QUALITY_ENHANCE, Boolean.valueOf(Intrinsics.areEqual(h7a.l6("feature_is_support_image_quality_enhance_recommend", false), bool)));
                linkedHashMap.put(FlawDetectType.BEST_TAKE, Boolean.valueOf(Intrinsics.areEqual(h7a.l6("feature_is_support_ai_best_take_recommend", false), bool)));
                Unit unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x0150 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0158 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:337:0x0495 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:339:0x0495 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r10v35. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v23, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01f8, code lost:
        if (r7 == null) goto L_0x0233;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0231, code lost:
        if (r7 == null) goto L_0x0233;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0233, code lost:
        r7 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0235, code lost:
        r7 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0134, code lost:
        if (r6 != null) goto L_0x0138;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0184, code lost:
        if (r14 != 4) goto L_0x0235;
     */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0365  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x03b1  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x03ca  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x03e2  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x03f3  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x045f  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0468  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.p28 q1(com.oplus.aiunit.vision.hg5 r22, java.util.ArrayList r23) {
        /*
        // Method dump skipped, instructions count: 1468
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i28.q1(com.oplus.aiunit.vision.hg5, java.util.ArrayList):com.oplus.aiunit.vision.p28");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Object obj;
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        FlawDetectApi flawDetectApi = (FlawDetectApi) this.c.getValue();
        flawDetectApi.getClass();
        try {
            Result.Companion companion = Result.Companion;
            flawDetectApi.f13944a.destroy();
            kg8.b("FlawDetectApi", 5, "release");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.l("FlawDetectApi", 3, "release fail:", r3);
        }
        dka dka = this.e;
        if (dka != null) {
            dka.close();
        }
        this.g = false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
