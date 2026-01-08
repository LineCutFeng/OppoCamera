package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;
import com.oplus.nearx.track.internal.record.TrackBean;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: Metadata.kt */
@SourceDebugExtension({"SMAP\nMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Metadata.kt\ncom/oplus/gallery/cobox/codec/metadata/MetadataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,530:1\n1271#2,2:531\n1285#2,4:533\n1285#2,4:537\n*S KotlinDebug\n*F\n+ 1 Metadata.kt\ncom/oplus/gallery/cobox/codec/metadata/MetadataKt\n*L\n523#1:531,2\n523#1:533,4\n529#1:537,4\n*E\n"})
/* loaded from: classes8.dex */
public final class lzc implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static String f6986a = "";

    public static void a(String str, TrackBean trackBean) {
        boolean z = false;
        if (TextUtils.equals("[", String.valueOf(str.charAt(0))) && TextUtils.equals("]", String.valueOf(str.charAt(str.length() - 1)))) {
            String obj = StringsKt.trim((CharSequence) str).toString();
            int length = str.length() - 1;
            if (obj != null) {
                str = obj.substring(1, length);
                Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        if (str == null || str.length() == 0) {
            z = true;
        }
        if (!z) {
            for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) {
                try {
                    JSONObject jSONObject = new JSONObject(trackBean.getEvent_info());
                    if (jSONObject.has(str2)) {
                        jSONObject.remove(str2);
                        String jSONObject2 = jSONObject.toString();
                        Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "jsonObj.toString()");
                        trackBean.setEvent_info(jSONObject2);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static final s7c b(Map map) {
        Intrinsics.checkNotNullParameter(map, "data");
        return new s7c(map);
    }

    public static final LinkedHashMap c(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, "<this>");
        Set<String> keys = qyc.getKeys();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(keys, 10)), 16));
        for (Object obj : keys) {
            linkedHashMap.put(obj, qyc.a((String) obj));
        }
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("state", (Integer) 1);
        return contentValues;
    }
}
