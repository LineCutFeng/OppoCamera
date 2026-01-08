package com.oplus.aiunit.vision;

import androidx.profileinstaller.ProfileVerifier;
import com.google.android.material.internal.ViewUtils;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.q03;
import com.oplus.aiunit.vision.wbd;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AndesEntityUtil.kt */
@SourceDebugExtension({"SMAP\nAndesEntityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesEntityUtil.kt\ncom/oplus/andes/photos/kit/utils/AndesEntityUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,744:1\n1855#2,2:745\n1549#2:747\n1620#2,3:748\n1549#2:751\n1620#2,3:752\n1549#2:755\n1620#2,3:756\n1549#2:759\n1620#2,3:760\n1549#2:764\n1620#2,3:765\n1549#2:768\n1620#2,3:769\n1549#2:772\n1620#2,3:773\n1549#2:776\n1620#2,3:777\n766#2:780\n857#2,2:781\n1549#2:783\n1620#2,3:784\n766#2:787\n857#2,2:788\n1855#2,2:790\n1747#2,3:792\n1#3:763\n1083#4,2:795\n*S KotlinDebug\n*F\n+ 1 AndesEntityUtil.kt\ncom/oplus/andes/photos/kit/utils/AndesEntityUtil\n*L\n94#1:745,2\n176#1:747\n176#1:748,3\n181#1:751\n181#1:752,3\n265#1:755\n265#1:756,3\n270#1:759\n270#1:760,3\n310#1:764\n310#1:765,3\n311#1:768\n311#1:769,3\n315#1:772\n315#1:773,3\n319#1:776\n319#1:777,3\n464#1:780\n464#1:781,2\n545#1:783\n545#1:784,3\n592#1:787\n592#1:788,2\n610#1:790,2\n689#1:792,3\n710#1:795,2\n*E\n"})
/* loaded from: classes7.dex */
public final class st0 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f10066a = CollectionsKt.listOf((Object[]) new String[]{"北京", "上海", "天津", "重庆", "香港", "澳门"});
    public static final List<Integer> b = CollectionsKt.listOf(90);
    public static final List<Integer> c = CollectionsKt.listOf((Object[]) new Integer[]{89, 90, 130, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL), 155, 156, 169, 170, 179, 201, Integer.valueOf((int) EventType.SCENE_MODE_GAME), Integer.valueOf((int) EventType.SCENE_MODE_BT_DEVICE), 226, 370, 498, 596, 618, 774, 905, Integer.valueOf((int) VideoUtils.VIDEO_RESOLUTION_1440), 1584, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL), 91, Integer.valueOf((int) EventType.SCENE_MODE_FILE_DOWNLOAD), 161, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_AC3), 128, 173, 1064});

    @JvmStatic
    public static final String a(int i) {
        String str;
        if (i == 1) {
            str = "TYPE_DATETIME";
        } else if (i == 2) {
            str = "TYPE_FESTIVAL";
        } else if (i == 3) {
            str = "TYPE_LOCATION";
        } else if (i == 4) {
            str = "TYPE_LABEL";
        } else if (i == 5) {
            str = "TYPE_PERSON";
        } else if (i != 7) {
            str = "TYPE_ALBUM";
        } else {
            str = "TYPE_MEMORIES_ALBUM";
        }
        return "CompletionType: ".concat(str);
    }

    @JvmStatic
    public static final int b(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        int i = 0;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 0;
        }
        int i2 = 0;
        while (i < str.length()) {
            if (Character.isDigit(str.charAt(i))) {
                while (i < str.length() && Character.isDigit(str.charAt(i))) {
                    i++;
                }
            } else {
                i++;
            }
            i2++;
        }
        return i2;
    }

    @JvmStatic
    public static final float c(float f, int i) {
        float f2 = 0.65f;
        if (i == 32768) {
            float f3 = f * 0.1f;
            if (f < 0.1f) {
                f2 = 0.3f;
            } else if (f < 0.14f) {
                f2 = 0.5f;
            } else if (f >= 0.18f) {
                f2 = 0.8f;
            }
            return f3 + f2;
        } else if (i != 262144) {
            return f;
        } else {
            float f4 = 0.1f * f;
            if (((double) f) >= 0.5d) {
                if (f < 0.62f) {
                    f = 0.65f;
                } else if (f < 0.7f) {
                    f = 0.8f;
                } else {
                    f = 0.9f;
                }
            }
            return f + f4;
        }
    }

    @JvmStatic
    public static final String d(bbi bbi) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(bbi, "queryParseData");
        ArrayList arrayList = bbi.b;
        String str = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = bbi.b.iterator();
            while (it.hasNext()) {
                rqj rqj = (rqj) it.next();
                ArrayList arrayList2 = rqj.f9581a;
                ArrayList arrayList3 = rqj.b;
                if (!(arrayList2 == null || arrayList3 == null || arrayList2.size() != arrayList3.size())) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        String str2 = (String) arrayList2.get(i);
                        List list = (List) arrayList3.get(i);
                        Intrinsics.checkNotNull(str2);
                        Intrinsics.checkNotNullParameter(str2, "text");
                        int i2 = 0;
                        while (true) {
                            z = true;
                            if (i2 >= str2.length()) {
                                z2 = false;
                                break;
                            } else if (Character.isDigit(str2.charAt(i2))) {
                                z2 = true;
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (z2 && str2.length() > 1) {
                            Intrinsics.checkNotNull(list);
                            List<Integer> list2 = list;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                for (Integer num : list2) {
                                    if ((num.intValue() & 15) > 0) {
                                        z3 = true;
                                        continue;
                                    } else {
                                        z3 = false;
                                        continue;
                                    }
                                    if (z3) {
                                        break;
                                    }
                                }
                            }
                            z = false;
                            if (!z && str2.length() > str.length()) {
                                yzb.a("AndesEntityUtil", "[findLongestDigitButNotDateWordInQuery] Found digit word: ".concat(str2));
                                str = str2;
                            }
                        }
                    }
                }
            }
            yzb.a("AndesEntityUtil", "[findLongestDigitButNotDateWordInQuery] Longest digit word found: " + str);
        }
        return str;
    }

    @JvmStatic
    public static final float e(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "sortedScores");
        if (list.size() < 3) {
            Float f = (Float) CollectionsKt.firstOrNull((List<? extends Object>) list);
            if (f != null) {
                return f.floatValue();
            }
            return 0.0f;
        }
        int size = list.size() - 2;
        int i = 0;
        float f2 = 0.0f;
        int i2 = 0;
        while (i < size) {
            int i3 = i + 1;
            float floatValue = (list.get(i).floatValue() - list.get(i3).floatValue()) - (list.get(i3).floatValue() - list.get(i + 2).floatValue());
            if (floatValue > f2) {
                f2 = floatValue;
                i2 = i3;
            }
            i = i3;
        }
        return list.get(i2).floatValue();
    }

    @JvmStatic
    public static final ArrayList f(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        HashMap hashMap = new HashMap();
        int i = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            int intValue2 = ((Number) entry.getValue()).intValue();
            i = RangesKt.coerceAtLeast(i, intValue2);
            xt0 xt0 = (xt0) linkedHashMap2.get(Integer.valueOf(intValue));
            if (xt0 != null) {
                Object orDefault = hashMap.getOrDefault(Integer.valueOf(intValue2), new ArrayList());
                Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
                List list = (List) orDefault;
                list.add(xt0);
                hashMap.put(Integer.valueOf(intValue2), list);
            }
        }
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            List list2 = (List) hashMap.get(Integer.valueOf(i));
            if (list2 != null) {
                arrayList.addAll(CollectionsKt.sorted(list2));
            }
            i--;
        }
        return arrayList;
    }

    @JvmStatic
    public static final float g(boolean z) {
        float f;
        float f2;
        String str;
        Lazy<q03> lazy = q03.e;
        float b2 = q03.b.a().b();
        if (z) {
            f = 0.4f;
        } else {
            f = 0.3f;
        }
        if (z) {
            f2 = 0.95f;
        } else {
            f2 = 0.94f;
        }
        float f3 = (f2 * b2) + (f * b2 * b2);
        if (z) {
            str = "shortQuery";
        } else {
            str = "normalQuery";
        }
        yzb.a("AndesEntityUtil", "[getBetterCaptionEmbeddingThreshold] " + str + ", originalThreshold: " + b2 + ", betterThreshold: " + f3);
        return f3;
    }

    @JvmStatic
    public static final String h(int i) {
        String i2 = i(i);
        return "EntityType: " + i + "(" + i2 + ")";
    }

    @JvmStatic
    public static final String i(int i) {
        String str;
        if (i == 1) {
            return "ENTITY_YEAR";
        }
        if (i == 2) {
            return "ENTITY_MONTH";
        }
        if (i == 3) {
            return "ENTITY_DAY";
        }
        if (i == 5) {
            return "ENTITY_TIME_RANGE";
        }
        if (i == 6) {
            return "ENTITY_YEAR_RANGE";
        }
        if (i == 7) {
            return "ENTITY_MONTH_RANGE";
        }
        if (i == 8) {
            return "ENTITY_DAY_RANGE";
        }
        if (i == 15) {
            return "ENTITY_DATE_MASK";
        }
        if (i == 16) {
            return "ENTITY_ALBUM_NORMAL";
        }
        switch (i) {
            case -1:
                return "ENTITY_ALL_MASK";
            case 10:
                return "ENTITY_FESTIVAL";
            case 32:
                return "ENTITY_ALBUM_VIDEO";
            case 48:
                return "ENTITY_ALBUM_PRECAMERA";
            case 64:
                return "ENTITY_ALBUM_RECYCLE";
            case 80:
                return "ENTITY_ALBUM_ENHANCE_TEXT";
            case 96:
                return "ENTITY_ALBUM_CAMERA";
            case 112:
                return "ENTITY_ALBUM_CARD_CASE";
            case 128:
                return "ENTITY_PORTRAIT_BLUR";
            case 144:
                return "ENTITY_PERSON";
            case 160:
                return "ENTITY_MEMORIES";
            case 176:
                return "ENTITY_ALBUM_FACE";
            case 192:
                return "ENTITY_ALBUM_OTHER";
            case PsExtractor.VIDEO_STREAM_MASK:
                return "ENTITY_ALBUM_MASK";
            default:
                switch (i) {
                    case 256:
                        str = "ENTITY_ADDRESS";
                        break;
                    case 512:
                        str = "ENTITY_COUNTRY";
                        break;
                    case ViewUtils.EDGE_TO_EDGE_FLAGS:
                        str = "ENTITY_PROVINCE";
                        break;
                    case 1024:
                        str = "ENTITY_CITY";
                        break;
                    case VideoUtils.VIDEO_RESOLUTION_1280:
                        str = "ENTITY_DISTRICT";
                        break;
                    case 1536:
                        str = "ENTITY_STREET";
                        break;
                    case 1792:
                        str = "ENTITY_POI";
                        break;
                    case 3840:
                        str = "ENTITY_LOCATION_MASK";
                        break;
                    case 4096:
                        str = "ENTITY_LABEL";
                        break;
                    case 8192:
                        str = "ENTITY_CHILD_LABEL";
                        break;
                    case MessageConstant$CommandId.COMMAND_BASE:
                        str = "ENTITY_GUIDE_LABEL";
                        break;
                    case 16384:
                        str = "ENTITY_MULTI_LABEL";
                        break;
                    case CacheDataSink.DEFAULT_BUFFER_SIZE /* 20480 */:
                        str = "ENTITY_SPECIAL_LABEL";
                        break;
                    case 61440:
                        str = "ENTITY_LABEL_MASK";
                        break;
                    case 65536:
                        str = "ENTITY_OCR";
                        break;
                    case 131072:
                        str = "ENTITY_FILE_NAME";
                        break;
                    case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE:
                        str = "ENTITY_RECENT_TIME";
                        break;
                    case 262144:
                        str = "ENTITY_RECORD";
                        break;
                    case 327680:
                        str = "ENTITY_ALL_PHOTO";
                        break;
                    case 393216:
                        str = "ENTITY_RELATION";
                        break;
                    case 524288:
                        str = "ENTITY_STOP_WORD";
                        break;
                    case 589824:
                        str = "ENTITY_ILLEGAL";
                        break;
                    case 655360:
                        str = "ENTITY_ABNORMAL";
                        break;
                    case 720896:
                        str = "ENTITY_SENSITIVE";
                        break;
                    case 786432:
                        str = "ENTITY_MULTI_MODAL";
                        break;
                    case 851968:
                        str = "ENTITY_INDEX_SEARCH";
                        break;
                    case 917504:
                        str = "ENTITY_SQLITE_SEARCH";
                        break;
                    case 983040:
                        str = "ENTITY_OCR_SEMANTIC";
                        break;
                    case 1048576:
                        str = "ENTITY_CAPTION_SEARCH";
                        break;
                    case 2097152:
                        str = "ENTITY_RESOLUTION";
                        break;
                    case 3145728:
                        str = "ENTITY_MEDIA_TYPE";
                        break;
                    case 4194304:
                        str = "ENTITY_OCR_COPY";
                        break;
                    case 16711680:
                        str = "ENTITY_OTHERS";
                        break;
                    default:
                        return "ENTITY_ALL_MASK";
                }
                return str;
        }
    }

    @JvmStatic
    public static final float j() {
        return ((wbd.a.f11634a.a().floatValue() * ((float) 100)) + ((float) Math.log((double) (10.0f - ((float) Math.log((double) 10.0f)))))) / 100.0f;
    }

    @JvmStatic
    public static final int k(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "mimeType");
        int hashCode = str.hashCode();
        if (hashCode == 3322092) {
            str2 = "live";
        } else if (hashCode == 100313435) {
            str2 = "image";
        } else if (hashCode == 112202875 && str.equals("video")) {
            return 3;
        } else {
            return 1;
        }
        str.equals(str2);
        return 1;
    }

    @JvmStatic
    public static final boolean l(String str) {
        Intrinsics.checkNotNullParameter(str, "rawQuery");
        for (String str2 : f10066a) {
            if (StringsKt__StringsKt.contains$default(str, str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
