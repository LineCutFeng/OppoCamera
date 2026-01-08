package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SqlGenerator.kt */
@SourceDebugExtension({"SMAP\nSqlGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SqlGenerator.kt\ncom/oplus/andes/photos/kit/utils/SqlGenerator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,873:1\n1549#2:874\n1620#2,3:875\n1360#2:879\n1446#2,5:880\n1747#2,3:885\n1855#2,2:888\n1864#2,3:890\n1747#2,3:893\n1747#2,3:896\n1747#2,3:899\n731#2,9:902\n731#2,9:913\n731#2,9:924\n1864#2,3:935\n1864#2,3:938\n1#3:878\n37#4,2:911\n37#4,2:922\n37#4,2:933\n*S KotlinDebug\n*F\n+ 1 SqlGenerator.kt\ncom/oplus/andes/photos/kit/utils/SqlGenerator\n*L\n63#1:874\n63#1:875,3\n271#1:879\n271#1:880,5\n399#1:885,3\n471#1:888,2\n483#1:890,3\n545#1:893,3\n552#1:896,3\n554#1:899,3\n614#1:902,9\n618#1:913,9\n635#1:924,9\n715#1:935,3\n754#1:938,3\n614#1:911,2\n618#1:922,2\n635#1:933,2\n*E\n"})
/* loaded from: classes7.dex */
public final class z4l {
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e4, code lost:
        if (r6.equals("九") == false) goto L_0x0108;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0257  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0376  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.util.ArrayList r18) {
        /*
        // Method dump skipped, instructions count: 1136
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z4l.a(java.util.ArrayList):java.lang.String");
    }

    @JvmStatic
    public static final String b(ArrayList arrayList) {
        String str;
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (!(arrayList == null || (str = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null)) == null)) {
            Map<Integer, u8j> map = mt0.f7319a;
            String a2 = if3.a(" SELECT local_media.media_id,local_media._id,local_media.media_type,local_media.datetaken FROM local_media WHERE _id IN (", str, ") AND (local_media.is_trashed = 0 ) AND (local_media.invalid IN (0,4))");
            if (a2 != null) {
                return a2;
            }
        }
        return "";
    }

    public static String c(int i, ArrayList arrayList) {
        int size = arrayList.size();
        Collection collection = arrayList;
        if (size > i) {
            collection = CollectionsKt.take(arrayList, i);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(collection, ", ", null, null, 0, null, null, 62, null);
    }
}
