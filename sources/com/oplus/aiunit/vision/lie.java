package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OplusVideoMetadataRetriever.kt */
@SourceDebugExtension({"SMAP\nOplusVideoMetadataRetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusVideoMetadataRetriever.kt\ncom/oplus/gallery/standard_lib/codec/retriever/OplusVideoMetadataRetriever\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n766#2:105\n857#2,2:106\n*S KotlinDebug\n*F\n+ 1 OplusVideoMetadataRetriever.kt\ncom/oplus/gallery/standard_lib/codec/retriever/OplusVideoMetadataRetriever\n*L\n76#1:105\n76#1:106,2\n*E\n"})
/* loaded from: classes10.dex */
public final class lie {
    @JvmStatic
    public static final LinkedHashMap a(String str) {
        if (str == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt__StringsKt.split$default(str, new String[]{"$"}, false, 0, 6, (Object) null).iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((String) next).length() <= 0) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List list = StringsKt__StringsKt.split$default((String) it2.next(), new String[]{"^"}, false, 0, 6, (Object) null);
            if (list.size() >= 2) {
                linkedHashMap.put(StringsKt.trim((CharSequence) ((String) list.get(0))).toString(), StringsKt.trim((CharSequence) ((String) list.get(1))).toString());
            }
        }
        return linkedHashMap;
    }
}
