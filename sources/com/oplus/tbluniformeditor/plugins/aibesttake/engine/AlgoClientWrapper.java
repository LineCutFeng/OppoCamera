package com.oplus.tbluniformeditor.plugins.aibesttake.engine;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.open.aiface.AIFaceClient;
import com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceInfo;
import com.oplus.aiunit.vision.cj0;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.aibesttake.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceBestFaceInfoMirror;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceGroupInfoMirror;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceInfoMirror;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.FaceDataConvertKt;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.JsonHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;

/* compiled from: AlgoClientWrapper.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n0\bJ<\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/engine/AlgoClientWrapper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "aiFaceClient", "Lcom/oplus/aiunit/open/aiface/AIFaceClient;", "batchVerify", "", "", "", "refFacesMap", "Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceInfoMirror;", "bestTake", "groupInfoList", "Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceGroupInfoMirror;", "srcBitmaps", "Landroid/graphics/Bitmap;", "dstBitmaps", TrackHelper.KEY_CANCEL, "", "filtrateFace", "Lcom/oplus/aiunit/open/aiface/plugin/AIFaceInfo;", "faceInfoList", "Companion", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlgoClientWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoClientWrapper.kt\ncom/oplus/tbluniformeditor/plugins/aibesttake/engine/AlgoClientWrapper\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,133:1\n17#2,6:134\n17#2,5:143\n22#2:152\n1864#3,3:140\n1549#3:148\n1620#3,3:149\n1549#3:153\n1620#3,3:154\n1855#3,2:157\n1603#3,9:159\n1855#3:168\n1856#3:170\n1612#3:171\n2634#3:174\n1549#3:176\n1620#3,3:177\n1603#3,9:181\n1855#3:190\n1856#3:192\n1612#3:193\n1#4:169\n1#4:173\n1#4:175\n1#4:191\n563#5:172\n215#5:180\n216#5:194\n*S KotlinDebug\n*F\n+ 1 AlgoClientWrapper.kt\ncom/oplus/tbluniformeditor/plugins/aibesttake/engine/AlgoClientWrapper\n*L\n51#1:134,6\n76#1:143,5\n76#1:152\n71#1:140,3\n77#1:148\n77#1:149,3\n81#1:153\n81#1:154,3\n83#1:157,2\n88#1:159,9\n88#1:168\n88#1:170\n88#1:171\n103#1:174\n111#1:176\n111#1:177,3\n117#1:181,9\n117#1:190\n117#1:192\n117#1:193\n88#1:169\n100#1:173\n103#1:175\n117#1:191\n100#1:172\n115#1:180\n115#1:194\n*E\n"})
/* loaded from: classes12.dex */
public final class AlgoClientWrapper {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AlgoClientWrapper";
    private final AIFaceClient aiFaceClient;

    /* compiled from: AlgoClientWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/engine/AlgoClientWrapper$Companion;", "", "()V", "TAG", "", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AlgoClientWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aiFaceClient = new AIFaceClient(context);
    }

    private final List<AIFaceInfo> filtrateFace(List<AIFaceInfo> list) {
        long currentTimeMillis = System.currentTimeMillis();
        List<AIFaceInfo> filtrateFaceV2 = this.aiFaceClient.filtrateFaceV2(list);
        Intrinsics.checkNotNullExpressionValue(filtrateFaceV2, "aiFaceClient.filtrateFaceV2(faceInfoList)");
        cj0.c(TAG, "aiFaceClient filtrateFace cost time " + (System.currentTimeMillis() - currentTimeMillis));
        return filtrateFaceV2;
    }

    public final Map<String, List<String>> batchVerify(Map<AIFaceInfoMirror, ? extends List<AIFaceInfoMirror>> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "refFacesMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<AIFaceInfoMirror, ? extends List<AIFaceInfoMirror>> entry : map.entrySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(FaceDataConvertKt.asFaceInfo(entry.getKey()));
            for (AIFaceInfoMirror aIFaceInfoMirror : (Iterable) entry.getValue()) {
                arrayList.add(FaceDataConvertKt.asFaceInfo(aIFaceInfoMirror));
            }
            List<AIFaceInfo> filtrateFace = filtrateFace(arrayList);
            List<AIFaceInfo> list = filtrateFace;
            if (list == null || list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                AIFaceInfoMirror asFaceInfoMirror = FaceDataConvertKt.asFaceInfoMirror((AIFaceInfo) CollectionsKt.first((List<? extends Object>) filtrateFace));
                List<AIFaceInfo> list2 = filtrateFace;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (AIFaceInfo aIFaceInfo : list2) {
                    arrayList2.add(FaceDataConvertKt.asFaceInfoMirror(aIFaceInfo));
                }
                linkedHashMap.put(asFaceInfoMirror, arrayList2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String json = JsonHelper.INSTANCE.toJson(entry2.getKey());
            if (json == null) {
                json = "";
            }
            ArrayList arrayList3 = new ArrayList();
            for (AIFaceInfoMirror aIFaceInfoMirror2 : (Iterable) entry2.getValue()) {
                String json2 = JsonHelper.INSTANCE.toJson(aIFaceInfoMirror2);
                if (json2 != null) {
                    arrayList3.add(json2);
                }
            }
            linkedHashMap2.put(json, arrayList3);
        }
        return linkedHashMap2;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x00c2: INVOKE  (r1v5 int A[REMOVE]) = (r8v4 com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceBestFaceInfoMirror) type: VIRTUAL call: com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceBestFaceInfoMirror.getId():int), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: int : 0x00ce: INVOKE  (r1v7 int A[REMOVE]) = (r8v4 com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceBestFaceInfoMirror) type: VIRTUAL call: com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceBestFaceInfoMirror.getFaceId():int)] */
    public final Map<String, Object> bestTake(List<AIFaceGroupInfoMirror> list, List<Bitmap> list2, List<Bitmap> list3) {
        Intrinsics.checkNotNullParameter(list, "groupInfoList");
        Intrinsics.checkNotNullParameter(list2, "srcBitmaps");
        Intrinsics.checkNotNullParameter(list3, "dstBitmaps");
        List<AIFaceGroupInfoMirror> list4 = list;
        int i = 0;
        for (Object obj : list4) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AIFaceGroupInfoMirror aIFaceGroupInfoMirror = (AIFaceGroupInfoMirror) obj;
            aIFaceGroupInfoMirror.setSrcImage(list2.get(i));
            aIFaceGroupInfoMirror.setDstImage(list3.get(i));
            i = i2;
        }
        long currentTimeMillis = System.currentTimeMillis();
        AIFaceClient aIFaceClient = this.aiFaceClient;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (AIFaceGroupInfoMirror aIFaceGroupInfoMirror2 : list4) {
            arrayList.add(FaceDataConvertKt.asFaceGroupInfo(aIFaceGroupInfoMirror2));
        }
        List<AIFaceBestFaceInfo> bestTake = aIFaceClient.bestTake(arrayList);
        Intrinsics.checkNotNullExpressionValue(bestTake, "aiFaceClient.bestTake(gr…{ it.asFaceGroupInfo() })");
        cj0.c(TAG, "aiFaceClient bestTake cost time " + (System.currentTimeMillis() - currentTimeMillis));
        List<AIFaceBestFaceInfo> list5 = bestTake;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (AIFaceBestFaceInfo aIFaceBestFaceInfo : list5) {
            arrayList2.add(FaceDataConvertKt.asBestFaceInfoMirror(aIFaceBestFaceInfo));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AIFaceBestFaceInfoMirror aIFaceBestFaceInfoMirror = (AIFaceBestFaceInfoMirror) it.next();
            StringBuilder sb = new StringBuilder();
            sb.append(aIFaceBestFaceInfoMirror.getId());
            sb.append(Soundex.SILENT_MARKER);
            sb.append(aIFaceBestFaceInfoMirror.getFaceId());
            linkedHashMap.put(sb.toString(), aIFaceBestFaceInfoMirror.getDstImg());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String json = JsonHelper.INSTANCE.toJson((AIFaceBestFaceInfoMirror) it2.next());
            if (json != null) {
                arrayList3.add(json);
            }
        }
        linkedHashMap2.put(Const.PARAM_KEY_BEST_TAKE_OPTIMIZING_OUTPUT_JSON, arrayList3);
        linkedHashMap2.put(Const.PARAM_KEY_BEST_TAKE_OPTIMIZING_OUTPUT_DST_BITMAPS, linkedHashMap);
        return linkedHashMap2;
    }

    public final void cancel() {
        this.aiFaceClient.stop();
    }
}
