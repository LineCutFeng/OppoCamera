package com.oplus.vfxsdk.common;

import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.g5j;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.ui2;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.vfxsdk.common.perf.Stat;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\bI\u0010JJ<\u0010\b\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0018\u00010\u0004j\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0018\u0001`\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J0\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0002J \u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JF\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000f2\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001a\u001a\u00020\u0002H\u0002J\u001f\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'JI\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00062\u0006\u0010(\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u000f2\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u0007H\u0002¢\u0006\u0004\b*\u0010+JK\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00062\b\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010\u001b\u001a\u00020\u000f2\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u0007H\u0002¢\u0006\u0004\b.\u0010/JF\u00102\u001a\u00020)2\u0006\u00100\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000f2\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00072\b\b\u0002\u00101\u001a\u00020\u001dH\u0002J\u0010\u00104\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u0002H\u0002JN\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000206052\u0006\u00103\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000f2(\b\u0002\u0010\u001c\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007H\u0002JS\u0010;\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u0006\u0018\u00010\u0004j\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u0006\u0018\u0001`\u00072\b\u00108\u001a\u0004\u0018\u00010\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u00020)0\u0006H\u0002¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J2\u0010@\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020?\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020?\u0018\u0001`\u00072\b\u0010>\u001a\u0004\u0018\u00010#H\u0002J\u0016\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u001b\u001a\u00020\u000fR\u001a\u0010E\u001a\u00020\u00058\u0006XD¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006M"}, d2 = {"Lcom/oplus/vfxsdk/common/COEParse;", "", "Lorg/json/JSONObject;", "jsonObject", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "parseExprRecord", "animKeys", "key", "Ljava/util/ArrayList;", "Lcom/oplus/vfxsdk/common/AnimKey;", "Lkotlin/collections/ArrayList;", "animValues", "", "parseAnimKey", "json", "", "default", "parseFloatArray", "Lcom/oplus/vfxsdk/common/UniformType;", "type", "paramJSON", "parseUniformValue", "(Lcom/oplus/vfxsdk/common/UniformType;Lorg/json/JSONObject;)[Ljava/lang/Object;", "layerJSONObject", "isZip", "urlMap", "", "defaultLayerOrder", "Lcom/oplus/vfxsdk/common/Layer;", "parseLayer", "Lcom/oplus/vfxsdk/common/TransformData;", "parseTransform", "Lorg/json/JSONArray;", "postProcessorJSONArray", "Lcom/oplus/vfxsdk/common/PostProcessorData;", "parsePostProcessor", "(Lorg/json/JSONArray;)[Lcom/oplus/vfxsdk/common/PostProcessorData;", "rendersJSONArray", "Lcom/oplus/vfxsdk/common/RendPass;", "parseRenders", "(Lorg/json/JSONArray;ZLjava/util/HashMap;)[Lcom/oplus/vfxsdk/common/RendPass;", "effectJSONArray", "Lcom/oplus/vfxsdk/common/Effect;", "parseEffects", "(Lorg/json/JSONArray;ZLjava/util/HashMap;)[Lcom/oplus/vfxsdk/common/Effect;", "renderJSONObject", "defaultOrder", "parseRender", "uniformJSONObject", "parseUniformType", "Lkotlin/Pair;", "Lcom/oplus/vfxsdk/common/Uniform;", "parseUniform", "params", "rendPassArray", "Lcom/oplus/vfxsdk/common/PassParams;", "parseParams", "(Lorg/json/JSONObject;[Lcom/oplus/vfxsdk/common/RendPass;)Ljava/util/HashMap;", "getId", "animators", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "parseAnimator", "", "contentBytes", "Lcom/oplus/vfxsdk/common/COEData;", "parse", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCOEParse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEParse.kt\ncom/oplus/vfxsdk/common/COEParse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 6 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,789:1\n1#2:790\n1#2:803\n1603#3,9:791\n1855#3:800\n1856#3:804\n1612#3:805\n1549#3:806\n1620#3,3:807\n1549#3:810\n1620#3,3:811\n1549#3:816\n1620#3,3:817\n1549#3:822\n1620#3,3:823\n1549#3:828\n1620#3,3:829\n37#4,2:801\n37#4,2:814\n37#4,2:820\n37#4,2:826\n37#4,2:832\n37#4,2:838\n37#4,2:840\n37#4,2:843\n37#4,2:845\n37#4,2:847\n37#4,2:849\n37#4,2:851\n37#4,2:853\n37#4,2:855\n37#4,2:857\n26#5:834\n32#6:835\n32#6,2:836\n33#6:842\n*S KotlinDebug\n*F\n+ 1 COEParse.kt\ncom/oplus/vfxsdk/common/COEParse\n*L\n318#1:803\n318#1:791,9\n318#1:800\n318#1:804\n318#1:805\n354#1:806\n354#1:807,3\n460#1:810\n460#1:811,3\n463#1:816\n463#1:817,3\n466#1:822\n466#1:823,3\n469#1:828\n469#1:829,3\n326#1:801,2\n460#1:814,2\n463#1:820,2\n466#1:826,2\n469#1:832,2\n675#1:838,2\n677#1:840,2\n725#1:843,2\n735#1:845,2\n738#1:847,2\n742#1:849,2\n747#1:851,2\n777#1:853,2\n779#1:855,2\n783#1:857,2\n508#1:834\n636#1:835\n642#1:836,2\n636#1:842\n*E\n"})
/* loaded from: classes4.dex */
public final class COEParse {
    public static final a Companion = new a();
    private static final Map<String, String> builtinAnimLineMap = MapsKt.mapOf(TuplesKt.to("_translate_", "builtin_translate"), TuplesKt.to("_scale_", "builtin_scale"), TuplesKt.to("_layout_", "builtin_layout"), TuplesKt.to("_rotate_", "builtin_rotate"));
    private final String TAG = "COEParse";

    /* compiled from: COEParse.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* compiled from: COEParse.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16213a;

        static {
            int[] iArr = new int[UniformType.values().length];
            try {
                iArr[UniformType.Int.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UniformType.Range.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UniformType.Float.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UniformType.Color.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UniformType.Vec2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UniformType.Vec3.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[UniformType.Vec4.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[UniformType.Texture.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[UniformType.fv.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f16213a = iArr;
        }
    }

    private final int getId(JSONObject jSONObject) {
        try {
            return jSONObject.optInt("id");
        } catch (Error unused) {
            return 0;
        }
    }

    private final boolean parseAnimKey(JSONObject jSONObject, String str, ArrayList<AnimKey> arrayList) {
        if (jSONObject.optJSONArray(str) == null) {
            return false;
        }
        int length = jSONObject.getJSONArray(str).length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONObject.getJSONArray(str).getJSONObject(i);
            float optDouble = (float) jSONObject2.optDouble("time");
            float optDouble2 = (float) jSONObject2.optDouble("value");
            String optString = jSONObject2.optString("type");
            String optString2 = jSONObject2.optString("expr", null);
            String optString3 = jSONObject2.optString("ipol", "bezier");
            Intrinsics.checkNotNull(jSONObject2);
            float[] parseFloatArray = parseFloatArray(jSONObject2, "bezier", g5j.h);
            float[] parseFloatArray2 = parseFloatArray(jSONObject2, "spring", g5j.g);
            Intrinsics.checkNotNullParameter(parseFloatArray, "bezier");
            int length2 = parseFloatArray.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (i2 % 2 == 0) {
                    float f = parseFloatArray[i2];
                    if (f < 0.0f) {
                        f = 0.0f;
                    }
                    parseFloatArray[i2] = f;
                }
            }
            Intrinsics.checkNotNull(optString);
            Intrinsics.checkNotNull(optString3);
            arrayList.add(new AnimKey(optDouble, optDouble2, optString, optDouble2, optString3, parseFloatArray, parseFloatArray2, optString2, null, 256, null));
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:81:0x030a  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x030f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.HashMap<java.lang.String, com.oplus.vfxsdk.common.AnimatorValue> parseAnimator(org.json.JSONArray r46) {
        /*
        // Method dump skipped, instructions count: 810
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.COEParse.parseAnimator(org.json.JSONArray):java.util.HashMap");
    }

    private final Effect[] parseEffects(JSONArray jSONArray, boolean z, HashMap<String, Object> hashMap) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new Effect[0];
        }
        int length = jSONArray.length();
        Effect[] effectArr = new Effect[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String optString = jSONObject.optString("cs");
            int optInt = jSONObject.optInt("value");
            JSONArray optJSONArray = jSONObject.optJSONArray("uniforms");
            HashMap hashMap2 = new HashMap();
            if (optJSONArray != null) {
                int length2 = optJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNull(jSONObject2);
                    Pair<String, Uniform> parseUniform = parseUniform(jSONObject2, z, hashMap);
                    hashMap2.put(parseUniform.component1(), parseUniform.component2());
                }
                Unit unit = Unit.INSTANCE;
            }
            effectArr[i] = new Effect(optInt, optString, hashMap2);
        }
        return effectArr;
    }

    private final HashMap<String, String[]> parseExprRecord(JSONObject jSONObject) {
        Pair pair;
        JSONArray optJSONArray = jSONObject.optJSONArray("exprRecord");
        if (optJSONArray == null) {
            return null;
        }
        IntRange until = RangesKt.until(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            JSONArray jSONArray = optJSONArray.getJSONArray(((IntIterator) it).nextInt());
            if (jSONArray.length() >= 2) {
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArray.length();
                for (int i = 1; i < length; i++) {
                    arrayList2.add(jSONArray.get(i).toString());
                }
                pair = TuplesKt.to(jSONArray.getString(0), arrayList2.toArray(new String[0]));
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mutableMap = MapsKt.toMutableMap(MapsKt.toMap(arrayList));
        Intrinsics.checkNotNull(mutableMap, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Array<kotlin.String>>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Array<kotlin.String>> }");
        return (HashMap) mutableMap;
    }

    private final float[] parseFloatArray(JSONObject jSONObject, String str, float[] fArr) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return fArr;
        }
        IntRange until = RangesKt.until(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf((float) optJSONArray.getDouble(((IntIterator) it).nextInt())));
        }
        return CollectionsKt.toFloatArray(arrayList);
    }

    private final Layer parseLayer(JSONObject jSONObject, boolean z, HashMap<String, Object> hashMap, int i) {
        int i2;
        int i3;
        PostProcessorData[] postProcessorDataArr;
        RendPass[] rendPassArr;
        HashMap<String, PassParams[]> hashMap2;
        HashMap<String, AnimatorValue> hashMap3;
        boolean optBoolean = jSONObject.optBoolean("enableBlend", false);
        boolean optBoolean2 = jSONObject.optBoolean("enable", true);
        int optInt = jSONObject.optInt("blendSfactor");
        int optInt2 = jSONObject.optInt("blendDfactor");
        boolean optBoolean3 = jSONObject.optBoolean("enableBlendA", false);
        if (optBoolean3) {
            i2 = jSONObject.optInt("blendSfactorA");
        } else {
            i2 = optInt;
        }
        if (optBoolean3) {
            i3 = jSONObject.optInt("blendDfactorA");
        } else {
            i3 = optInt2;
        }
        String optString = jSONObject.optString("id", "");
        String optString2 = jSONObject.optString("type", "Node");
        String optString3 = jSONObject.optString("name", "");
        int optInt3 = jSONObject.optInt("order", i);
        TransformData parseTransform = parseTransform(jSONObject);
        JSONArray optJSONArray = jSONObject.optJSONArray("postProcessor");
        if (optJSONArray != null) {
            postProcessorDataArr = parsePostProcessor(optJSONArray);
        } else {
            postProcessorDataArr = null;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("render");
        if (optJSONArray2 != null) {
            rendPassArr = parseRenders(optJSONArray2, z, hashMap);
        } else {
            rendPassArr = null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("params");
        if (optJSONObject != null) {
            Intrinsics.checkNotNull(rendPassArr);
            hashMap2 = parseParams(optJSONObject, rendPassArr);
        } else {
            hashMap2 = null;
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("animators");
        if (optJSONArray3 != null) {
            hashMap3 = parseAnimator(optJSONArray3);
        } else {
            hashMap3 = null;
        }
        Intrinsics.checkNotNull(optString);
        Intrinsics.checkNotNull(optString3);
        Intrinsics.checkNotNull(optString2);
        Intrinsics.checkNotNull(rendPassArr);
        return new Layer(optString, optString3, optString2, parseTransform, postProcessorDataArr, rendPassArr, hashMap2, hashMap3, optBoolean, optBoolean2, optInt, optInt2, i2, i3, optInt3);
    }

    public static /* synthetic */ Layer parseLayer$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap hashMap, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseLayer(jSONObject, z, hashMap, i);
    }

    private final HashMap<String, PassParams[]> parseParams(JSONObject jSONObject, RendPass[] rendPassArr) {
        HashMap hashMap;
        Iterator<String> keys;
        Iterator<String> it;
        String str;
        Iterator<String> it2;
        JSONException e;
        Exception e2;
        UniformType uniformType;
        boolean z;
        JSONObject jSONObject2 = jSONObject;
        String str2 = "bezier";
        if (jSONObject2 != null) {
            hashMap = new HashMap();
        } else {
            hashMap = null;
        }
        if (!(jSONObject2 == null || (keys = jSONObject.keys()) == null)) {
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    Iterator<String> keys2 = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(keys2, "keys(...)");
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        try {
                            Uniform uniform = rendPassArr[i].getUniforms().get(next2);
                            if (uniform != null) {
                                uniformType = uniform.getType();
                            } else {
                                uniformType = null;
                            }
                            JSONObject jSONObject4 = jSONObject3.getJSONObject(next2);
                            it2 = keys2;
                            try {
                                int optInt = jSONObject4.optInt("delay");
                                long optLong = jSONObject4.optLong("duration");
                                String optString = jSONObject4.optString("ipol", str2);
                                Intrinsics.checkNotNull(jSONObject4);
                                float[] parseFloatArray = parseFloatArray(jSONObject4, str2, g5j.h);
                                Intrinsics.checkNotNullParameter(parseFloatArray, str2);
                                str = str2;
                                try {
                                    int length2 = parseFloatArray.length;
                                    it = keys;
                                    for (int i2 = 0; i2 < length2; i2++) {
                                        try {
                                            if (i2 % 2 == 0) {
                                                float f = parseFloatArray[i2];
                                                if (f < 0.0f) {
                                                    f = 0.0f;
                                                }
                                                parseFloatArray[i2] = f;
                                            }
                                        } catch (JSONException e3) {
                                            e = e3;
                                            e.printStackTrace();
                                            Log.e("VFX:COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + next2, e);
                                            keys2 = it2;
                                            str2 = str;
                                            keys = it;
                                        } catch (Exception e4) {
                                            e2 = e4;
                                            e2.printStackTrace();
                                            Log.e("VFX:COE_LOGGER", this.TAG + "=>Error processing uniform " + next2, e2);
                                            keys2 = it2;
                                            str2 = str;
                                            keys = it;
                                        }
                                    }
                                    float[] parseFloatArray2 = parseFloatArray(jSONObject4, "spring", g5j.g);
                                    Object[] parseUniformValue = parseUniformValue(uniformType, jSONObject4);
                                    if (parseUniformValue.length == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if ((!z) && uniformType != null) {
                                        Intrinsics.checkNotNull(next2);
                                        Intrinsics.checkNotNull(optString);
                                        arrayList2.add(new UniformValue(next2, uniformType, parseUniformValue, optInt, optLong, optString, parseFloatArray, parseFloatArray2));
                                    }
                                } catch (JSONException e5) {
                                    e = e5;
                                    it = keys;
                                    e.printStackTrace();
                                    Log.e("VFX:COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + next2, e);
                                    keys2 = it2;
                                    str2 = str;
                                    keys = it;
                                } catch (Exception e6) {
                                    e2 = e6;
                                    it = keys;
                                    e2.printStackTrace();
                                    Log.e("VFX:COE_LOGGER", this.TAG + "=>Error processing uniform " + next2, e2);
                                    keys2 = it2;
                                    str2 = str;
                                    keys = it;
                                }
                            } catch (JSONException e7) {
                                e = e7;
                                str = str2;
                            } catch (Exception e8) {
                                e2 = e8;
                                str = str2;
                            }
                        } catch (JSONException e9) {
                            e = e9;
                            str = str2;
                            it2 = keys2;
                        } catch (Exception e10) {
                            e2 = e10;
                            str = str2;
                            it2 = keys2;
                        }
                        keys2 = it2;
                        str2 = str;
                        keys = it;
                    }
                    arrayList.add(new PassParams((UniformValue[]) arrayList2.toArray(new UniformValue[0])));
                    i++;
                    str2 = str2;
                }
                if (hashMap != null) {
                    Intrinsics.checkNotNull(next);
                    hashMap.put(next, arrayList.toArray(new PassParams[0]));
                }
                jSONObject2 = jSONObject;
                str2 = str2;
                keys = keys;
            }
        }
        return hashMap;
    }

    private final PostProcessorData[] parsePostProcessor(JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return null;
        }
        int length = jSONArray.length();
        PostProcessorData[] postProcessorDataArr = new PostProcessorData[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String optString = jSONObject.optString("id");
            JSONArray optJSONArray = jSONObject.optJSONArray("properties");
            HashMap hashMap = new HashMap();
            if (optJSONArray != null) {
                int length2 = optJSONArray.length();
                Unit[] unitArr = new Unit[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNull(jSONObject2);
                    Pair parseUniform$default = parseUniform$default(this, jSONObject2, false, null, 4, null);
                    hashMap.put((String) parseUniform$default.component1(), (Uniform) parseUniform$default.component2());
                    unitArr[i2] = Unit.INSTANCE;
                }
            }
            Intrinsics.checkNotNull(optString);
            postProcessorDataArr[i] = new PostProcessorData(optString, hashMap);
        }
        return postProcessorDataArr;
    }

    private final RendPass parseRender(JSONObject jSONObject, boolean z, HashMap<String, Object> hashMap, int i) {
        String str;
        String str2;
        int i2;
        String str3;
        Effect[] effectArr;
        StatusAnim[] statusAnimArr;
        String optString = jSONObject.optString("vs");
        String optString2 = jSONObject.optString("fs");
        String optString3 = jSONObject.optString("cs");
        int optInt = jSONObject.optInt("order", i);
        JSONArray optJSONArray = jSONObject.optJSONArray("uniforms");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("status");
        Effect[] parseEffects = parseEffects(jSONObject.optJSONArray("effects"), z, hashMap);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (optJSONArray2 != null) {
            int length = optJSONArray2.length();
            StatusAnim[] statusAnimArr2 = new StatusAnim[length];
            int i3 = 0;
            while (i3 < length) {
                JSONObject jSONObject2 = optJSONArray2.getJSONObject(i3);
                String optString4 = jSONObject2.optString("name");
                JSONArray optJSONArray3 = jSONObject2.optJSONArray("anims");
                int length2 = optJSONArray3.length();
                Anim[] animArr = new Anim[length2];
                int i4 = 0;
                while (i4 < length2) {
                    JSONObject jSONObject3 = optJSONArray3.getJSONObject(i4);
                    String optString5 = jSONObject3.optString("uniformName");
                    String optString6 = jSONObject3.optString("type");
                    JSONArray optJSONArray4 = jSONObject3.optJSONArray("beizer");
                    Object opt = jSONObject3.opt("value");
                    long optLong = jSONObject3.optLong("duration");
                    int length3 = optJSONArray4.length();
                    Float[] fArr = new Float[length3];
                    int i5 = 0;
                    while (i5 < length3) {
                        fArr[i5] = Float.valueOf((float) optJSONArray4.getDouble(i5));
                        i5++;
                        optString = optString;
                        optString2 = optString2;
                    }
                    Intrinsics.checkNotNull(optString5);
                    Intrinsics.checkNotNull(optString6);
                    Intrinsics.checkNotNull(opt);
                    animArr[i4] = new Anim(optString5, optString6, fArr, opt, optLong);
                    i4++;
                    length2 = length2;
                    optJSONArray3 = optJSONArray3;
                    optString3 = optString3;
                    optInt = optInt;
                }
                Intrinsics.checkNotNull(optString4);
                statusAnimArr2[i3] = new StatusAnim(optString4, animArr);
                i3++;
                optJSONArray2 = optJSONArray2;
                length = length;
                parseEffects = parseEffects;
            }
            str2 = optString;
            str = optString2;
            i2 = optInt;
            str3 = optString3;
            effectArr = parseEffects;
            statusAnimArr = statusAnimArr2;
        } else {
            str2 = optString;
            str = optString2;
            i2 = optInt;
            str3 = optString3;
            effectArr = parseEffects;
            statusAnimArr = null;
        }
        if (optJSONArray != null) {
            int length4 = optJSONArray.length();
            for (int i6 = 0; i6 < length4; i6++) {
                JSONObject jSONObject4 = optJSONArray.getJSONObject(i6);
                Intrinsics.checkNotNull(jSONObject4);
                Pair<String, Uniform> parseUniform = parseUniform(jSONObject4, z, hashMap);
                linkedHashMap.put(parseUniform.component1(), parseUniform.component2());
            }
        }
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str);
        return new RendPass(str2, str, i2, linkedHashMap, statusAnimArr, str3, effectArr);
    }

    public static /* synthetic */ RendPass parseRender$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap hashMap, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseRender(jSONObject, z, hashMap, i);
    }

    private final RendPass[] parseRenders(JSONArray jSONArray, boolean z, HashMap<String, Object> hashMap) {
        int length = jSONArray.length();
        RendPass[] rendPassArr = new RendPass[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.checkNotNull(jSONObject);
            rendPassArr[i] = parseRender(jSONObject, z, hashMap, i2);
            i++;
            i2++;
        }
        return rendPassArr;
    }

    private final TransformData parseTransform(JSONObject jSONObject) {
        Float[] fArr;
        String[] strArr;
        Float[] fArr2;
        Float[] fArr3;
        JSONArray optJSONArray = jSONObject.optJSONArray("layout");
        if (optJSONArray != null) {
            IntRange until = RangesKt.until(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf((float) optJSONArray.getDouble(((IntIterator) it).nextInt())));
            }
            fArr = (Float[]) arrayList.toArray(new Float[0]);
        } else {
            fArr = null;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("layout_expr");
        if (optJSONArray2 != null) {
            IntRange until2 = RangesKt.until(0, optJSONArray2.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until2, 10));
            Iterator<Integer> it2 = until2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(optJSONArray2.optString(((IntIterator) it2).nextInt()));
            }
            strArr = (String[]) arrayList2.toArray(new String[0]);
        } else {
            strArr = null;
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("scale");
        if (optJSONArray3 != null) {
            IntRange until3 = RangesKt.until(0, optJSONArray3.length());
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until3, 10));
            Iterator<Integer> it3 = until3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Float.valueOf((float) optJSONArray3.getDouble(((IntIterator) it3).nextInt())));
            }
            fArr2 = (Float[]) arrayList3.toArray(new Float[0]);
        } else {
            fArr2 = null;
        }
        JSONArray optJSONArray4 = jSONObject.optJSONArray(FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
        if (optJSONArray4 != null) {
            IntRange until4 = RangesKt.until(0, optJSONArray4.length());
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until4, 10));
            Iterator<Integer> it4 = until4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Float.valueOf((float) optJSONArray4.getDouble(((IntIterator) it4).nextInt())));
            }
            fArr3 = (Float[]) arrayList4.toArray(new Float[0]);
        } else {
            fArr3 = null;
        }
        if (fArr == null || fArr2 == null || fArr3 == null) {
            return null;
        }
        return new TransformData(fArr, strArr, fArr2, fArr3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0140  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlin.Pair<java.lang.String, com.oplus.vfxsdk.common.Uniform> parseUniform(org.json.JSONObject r29, boolean r30, java.util.HashMap<java.lang.String, java.lang.Object> r31) {
        /*
        // Method dump skipped, instructions count: 387
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.COEParse.parseUniform(org.json.JSONObject, boolean, java.util.HashMap):kotlin.Pair");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.vfxsdk.common.COEParse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair parseUniform$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap hashMap, int i, Object obj) {
        if ((i & 4) != 0) {
            hashMap = null;
        }
        return cOEParse.parseUniform(jSONObject, z, hashMap);
    }

    private final UniformType parseUniformType(JSONObject jSONObject) {
        UniformType uniformType;
        String optString = jSONObject.optString("type");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String lowerCase = optString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        UniformType[] values = UniformType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                uniformType = null;
                break;
            }
            uniformType = values[i];
            String lowerCase2 = uniformType.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                break;
            }
            i++;
        }
        if (uniformType == null) {
            return UniformType.Float;
        }
        return uniformType;
    }

    private final Object[] parseUniformValue(UniformType uniformType, JSONObject jSONObject) {
        int i;
        if (uniformType == null) {
            i = -1;
        } else {
            i = b.f16213a[uniformType.ordinal()];
        }
        switch (i) {
            case 1:
                return new Object[]{Integer.valueOf(jSONObject.getInt("value"))};
            case 2:
            case 3:
                return new Object[]{Float.valueOf((float) jSONObject.getDouble("value"))};
            case 4:
                JSONArray jSONArray = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray.getDouble(0)), Float.valueOf((float) jSONArray.getDouble(1)), Float.valueOf((float) jSONArray.getDouble(2)), Float.valueOf((float) jSONArray.getDouble(3))};
            case 5:
                JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray2.getDouble(0)), Float.valueOf((float) jSONArray2.getDouble(1))};
            case 6:
                JSONArray jSONArray3 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray3.getDouble(0)), Float.valueOf((float) jSONArray3.getDouble(1)), Float.valueOf((float) jSONArray3.getDouble(2))};
            case 7:
                JSONArray jSONArray4 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray4.getDouble(0)), Float.valueOf((float) jSONArray4.getDouble(1)), Float.valueOf((float) jSONArray4.getDouble(2)), Float.valueOf((float) jSONArray4.getDouble(3))};
            default:
                return new Object[0];
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r44v0, types: [com.oplus.vfxsdk.common.COEParse] */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r35v2 */
    public final COEData parse(byte[] bArr, boolean z) {
        HashMap<String, AnimatorValue> hashMap;
        int i;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        JSONArray jSONArray3;
        HashMap<String, String[]> hashMap2;
        int i2;
        Layer layer;
        PostProcessorData[] postProcessorDataArr;
        int i3;
        Intrinsics.checkNotNullParameter(bArr, "contentBytes");
        Trace.beginSection("parseProtocl");
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap3 = new HashMap();
        th = null;
        int i4 = 0;
        String str = "";
        if (z) {
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        String name = nextEntry.getName();
                        if (Intrinsics.areEqual("data", name)) {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArr2 = new byte[CacheDataSink.DEFAULT_BUFFER_SIZE];
                            while (true) {
                                int read = zipInputStream.read(bArr2);
                                if (read <= 0) {
                                    break;
                                }
                                Charset charset = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                                sb.append(new String(bArr2, 0, read, charset));
                            }
                            String sb2 = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                            String substring = sb2.substring(2);
                            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                            byte[] decode = Base64.decode(substring, 0);
                            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
                            str = StringsKt.decodeToString(decode);
                        } else if (((int) nextEntry.getSize()) != 0) {
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect((int) nextEntry.getSize());
                            Channels.newChannel(zipInputStream).read(allocateDirect);
                            Intrinsics.checkNotNull(name);
                            Intrinsics.checkNotNull(allocateDirect);
                            hashMap3.put(name, allocateDirect);
                        }
                    }
                    zipInputStream.closeEntry();
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!z) {
            str = new String(bArr, Charsets.UTF_8);
        }
        JSONObject jSONObject2 = new JSONObject(str);
        String optString = jSONObject2.optString("name");
        int optInt = jSONObject2.optInt("v");
        int optInt2 = jSONObject2.optInt("mV");
        long optLong = jSONObject2.optLong("cT");
        long optLong2 = jSONObject2.optLong("coeV");
        TransformData parseTransform = parseTransform(jSONObject2);
        JSONArray optJSONArray = jSONObject2.optJSONArray("postProcessor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("render");
        JSONObject optJSONObject = jSONObject2.optJSONObject("params");
        JSONArray optJSONArray3 = jSONObject2.optJSONArray("animators");
        HashMap<String, String[]> parseExprRecord = parseExprRecord(jSONObject2);
        JSONArray optJSONArray4 = jSONObject2.optJSONArray("layers");
        if (optJSONArray2 != null) {
            i = 1;
            hashMap = th;
        } else {
            hashMap = parseAnimator(optJSONArray3);
            i = 0;
        }
        if (optJSONArray4 != null) {
            i = optJSONArray4.length() + i;
        }
        Layer[] layerArr = new Layer[i];
        int i5 = 0;
        while (i4 < i) {
            if (i4 != 0 || optJSONArray2 == null) {
                i2 = i;
                hashMap2 = parseExprRecord;
                jSONObject = optJSONObject;
                jSONArray3 = optJSONArray3;
                jSONArray2 = optJSONArray2;
                jSONArray = optJSONArray;
                Intrinsics.checkNotNull(optJSONArray4);
                JSONObject jSONObject3 = optJSONArray4.getJSONObject(i4);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                layer = parseLayer(jSONObject3, z, hashMap3, i5);
                i5++;
            } else {
                if (optJSONArray != null) {
                    i3 = i;
                    postProcessorDataArr = parsePostProcessor(optJSONArray);
                } else {
                    i3 = i;
                    postProcessorDataArr = null;
                }
                RendPass[] parseRenders = parseRenders(optJSONArray2, z, hashMap3);
                HashMap<String, PassParams[]> parseParams = parseParams(optJSONObject, parseRenders);
                HashMap<String, AnimatorValue> parseAnimator = parseAnimator(optJSONArray3);
                i2 = i3;
                hashMap2 = parseExprRecord;
                Intrinsics.checkNotNull(optString);
                jSONArray3 = optJSONArray3;
                jSONObject = optJSONObject;
                jSONArray2 = optJSONArray2;
                jSONArray = optJSONArray;
                layer = new Layer("", optString, "Node", parseTransform, postProcessorDataArr, parseRenders, parseParams, parseAnimator, false, false, 0, 0, 0, 0, 0, 32256, null);
            }
            layerArr[i4] = layer;
            i4++;
            i = i2;
            parseExprRecord = hashMap2;
            optJSONArray3 = jSONArray3;
            optJSONObject = jSONObject;
            optJSONArray2 = jSONArray2;
            optJSONArray = jSONArray;
        }
        hashMap3.clear();
        Log.d("VFX:COE_LOGGER", this.TAG + "=>parse time: " + (System.currentTimeMillis() - currentTimeMillis));
        Stat stat = i7l.f5379a;
        Intrinsics.checkNotNull(optString);
        if (i7l.a.a(optString) != null) {
            Intrinsics.checkNotNullParameter(optString, "<set-?>");
            int length = bArr.length;
            System.currentTimeMillis();
        }
        Trace.endSection();
        return new COEData(optString, optInt, optInt2, optLong, optLong2, layerArr, new ui2(parseExprRecord), hashMap);
    }
}
