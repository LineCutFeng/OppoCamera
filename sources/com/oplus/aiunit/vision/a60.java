package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* compiled from: AiIDPhotoUtils.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoUtils.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1549#2:71\n1620#2,3:72\n1549#2:75\n1620#2,3:76\n*S KotlinDebug\n*F\n+ 1 AiIDPhotoUtils.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoUtilsKt\n*L\n50#1:71\n50#1:72,3\n58#1:75\n58#1:76,3\n*E\n"})
/* loaded from: classes10.dex */
public final class a60 {
    public static final Bitmap a(String str, Map map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            String str2 = (String) map.get(str);
            if (str2 == null) {
                return null;
            }
            byte[] decode = Base64.getDecoder().decode(str2);
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            Intrinsics.checkNotNullParameter(decode, "bytes");
            if (decode.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return BitmapFactory.decodeByteArray(decode, 0, decode.length);
            }
            return null;
        } catch (Exception e) {
            kg8.o("AiIDPhotoUtils", "[Map.getBitmap] " + str + " error: e=" + e, null);
            return null;
        }
    }

    public static final int b(String str, int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Integer num = null;
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                num = Integer.valueOf(Integer.parseInt(str2));
            }
        } catch (NumberFormatException e) {
            kg8.o("AiIDPhotoUtils", "[Map.getInt] " + str + " error: e=" + e, null);
        }
        if (num != null) {
            return num.intValue();
        }
        return i;
    }

    public static final int[] c(String str, Map map) {
        List<String> split;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            String str2 = (String) map.get(str);
            if (str2 == null || (split = new Regex(",").split(str2, 0)) == null) {
                return null;
            }
            List<String> list = split;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str3 : list) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str3)));
            }
            return CollectionsKt.toIntArray(arrayList);
        } catch (Exception e) {
            kg8.o("AiIDPhotoUtils", "[getIntArray.getIntArray] " + str + " error: e=" + e, null);
            return null;
        }
    }
}
