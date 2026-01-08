package com.oplus.aiunit.vision;

import java.math.RoundingMode;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CommonEditorTracker.kt */
@SourceDebugExtension({"SMAP\nCommonEditorTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonEditorTracker.kt\ncom/oplus/gallery/photoeditor/track/CommonEditorTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n1855#2,2:477\n1#3:479\n*S KotlinDebug\n*F\n+ 1 CommonEditorTracker.kt\ncom/oplus/gallery/photoeditor/track/CommonEditorTracker\n*L\n77#1:477,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gm4 {

    /* renamed from: a  reason: collision with root package name */
    public static String f4647a = "null";
    public static int b;

    public static int a(String str) {
        switch (str.hashCode()) {
            case -2076080131:
                if (str.equals("TransformEffect")) {
                    return 1;
                }
                break;
            case -1716434415:
                if (str.equals("PmStickerEffect")) {
                    return 10;
                }
                break;
            case -1685602995:
                if (str.equals("BeautyEffect")) {
                    return 6;
                }
                break;
            case -1639134166:
                if (str.equals("DoodleEffect")) {
                    return 5;
                }
                break;
            case -863735490:
                if (str.equals("TextEffect")) {
                    return 7;
                }
                break;
            case -575048453:
                if (str.equals("ImageQualityEnhanceEffect")) {
                    return 31;
                }
                break;
            case -294944239:
                if (str.equals("OliveImageEffect")) {
                    return 13;
                }
                break;
            case 184076053:
                if (str.equals("WaterMarkEffect")) {
                    return 11;
                }
                break;
            case 197757176:
                if (str.equals("BlurEffect")) {
                    return 9;
                }
                break;
            case 623249952:
                if (str.equals("AdjustEffect")) {
                    return 2;
                }
                break;
            case 827292403:
                if (str.equals("PortraitBlurEffect")) {
                    return 15;
                }
                break;
            case 1069448427:
                if (str.equals("AiEliminateEffect")) {
                    return 30;
                }
                break;
            case 1087142150:
                if (str.equals("MagicEliminateEffect")) {
                    return 14;
                }
                break;
            case 1146002685:
                if (str.equals("BorderEffect")) {
                    return 12;
                }
                break;
            case 1450448603:
                if (str.equals("MosaicEffect")) {
                    return 8;
                }
                break;
            case 1504787726:
                if (str.equals("StickerEffect")) {
                    return 4;
                }
                break;
            case 1883720521:
                if (str.equals("FilterEffect")) {
                    return 3;
                }
                break;
            case 2111550564:
                if (str.equals("AiBestTakeEffect")) {
                    return 35;
                }
                break;
        }
        return -1;
    }

    public static String b(float f) {
        return String.valueOf(tgc.z(f, 2, RoundingMode.HALF_EVEN));
    }
}
