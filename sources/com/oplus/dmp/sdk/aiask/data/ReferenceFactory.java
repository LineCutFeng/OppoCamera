package com.oplus.dmp.sdk.aiask.data;

import android.content.Intent;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.vk4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ReferenceFactory.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\bH\u0002J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0012\u001a\u00020\u00042\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\nJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0012\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/ReferenceFactory;", "", "()V", "CHUNK_HIGHLIGHT", "", "CHUNK_ID", "TAG", "currentIntentIndex", "", "createData", "", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", "jsonObject", "Lorg/json/JSONObject;", "intents", "Landroid/content/Intent;", "index", "createDatas", "info", "createProbe", "textHighlightToBean", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "highlight", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReferenceFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReferenceFactory.kt\ncom/oplus/dmp/sdk/aiask/data/ReferenceFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,394:1\n1855#2,2:395\n2634#2:398\n1549#2:400\n1620#2,3:401\n1#3:397\n1#3:399\n*S KotlinDebug\n*F\n+ 1 ReferenceFactory.kt\ncom/oplus/dmp/sdk/aiask/data/ReferenceFactory\n*L\n66#1:395,2\n364#1:398\n374#1:400\n374#1:401,3\n364#1:399\n*E\n"})
/* loaded from: classes5.dex */
public final class ReferenceFactory {
    private static final String CHUNK_HIGHLIGHT = "highlight";
    private static final String CHUNK_ID = "chunkID";
    public static final ReferenceFactory INSTANCE = new ReferenceFactory();
    private static final String TAG = "ReferenceFactory";
    private static int currentIntentIndex;

    private ReferenceFactory() {
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0262  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x032b  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x032d  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x033d  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0355  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0357  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0392  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x044e  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x046f A[LOOP:0: B:193:0x0469->B:195:0x046f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0252  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<com.oplus.dmp.sdk.aiask.data.Reference> createData(org.json.JSONObject r26, java.util.List<? extends android.content.Intent> r27, int r28) {
        /*
        // Method dump skipped, instructions count: 1192
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.aiask.data.ReferenceFactory.createData(org.json.JSONObject, java.util.List, int):java.util.List");
    }

    public static /* synthetic */ List createData$default(ReferenceFactory referenceFactory, JSONObject jSONObject, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        return referenceFactory.createData(jSONObject, list, i);
    }

    private final StringHighlight textHighlightToBean(JSONObject jSONObject) {
        ArrayList arrayList;
        String optString = jSONObject.optString("content");
        String optString2 = jSONObject.optString("position");
        if (optString2 != null) {
            List<String> list = StringsKt__StringsKt.split$default(optString2, new String[]{SysPerformanceCollector.APP_CPU_INFO_SEPARATOR}, false, 0, 6, (Object) null);
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
        } else {
            arrayList = null;
        }
        return new StringHighlight(optString, arrayList, jSONObject.getBoolean("hasPrefix"), jSONObject.getBoolean("hasSuffix"));
    }

    public final List<Reference> createDatas(String str, List<? extends Intent> list) {
        String string;
        ArrayList b = vk4.b(str, "info");
        currentIntentIndex = 0;
        try {
            string = new JSONObject(str).getString(AIAskManager.KEY_AI_SEARCH_DOC_INFO);
            if (string == null) {
                string = "";
            }
        } catch (NumberFormatException e) {
            Logger.e(TAG, if3.a("number format error: [", e.getMessage(), "]"), new Object[0]);
        } catch (JSONException e2) {
            Logger.e(TAG, if3.a("json covert error: [", e2.getMessage(), "]"), new Object[0]);
        }
        if (!(StringsKt__StringsJVMKt.startsWith$default(string, "[", false, 2, null)) || !(StringsKt__StringsJVMKt.endsWith$default(string, "]", false, 2, null))) {
            List createData$default = createData$default(this, new JSONObject(string), list, 0, 4, null);
            if (createData$default != null) {
                b.addAll(createData$default);
            }
            return b;
        }
        JSONArray jSONArray = new JSONArray(string);
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string2 = jSONObject.getString("resource");
            Intrinsics.checkNotNull(string2);
            if (StringsKt__StringsKt.contains$default(string2, "#", false, 2, (Object) null)) {
                string2 = StringsKt__StringsKt.substringAfter$default(string2, "#", (String) null, 2, (Object) null);
            }
            if (Intrinsics.areEqual(string2, BusinessConstants.AI_RECALL_RESOURCE_GALLERY)) {
                arrayList.add(String.valueOf(jSONObject.optInt(GalleryOpenProvider.COLUMN_MEDIA_ID, -1)));
            }
            Intrinsics.checkNotNull(jSONObject);
            List<Reference> createData = createData(jSONObject, list, i);
            if (createData != null) {
                b.addAll(createData);
            }
        }
        Iterator it = b.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference instanceof GalleryReference) {
                ((GalleryReference) reference).getMediaIdList().addAll(arrayList);
            }
        }
        return b;
    }

    public final List<String> createProbe(String str) {
        Intrinsics.checkNotNullParameter(str, "info");
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getString("probeResult"));
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (JSONException unused) {
            Logger.e(TAG, "json covert error", new Object[0]);
            return CollectionsKt.emptyList();
        }
    }
}
