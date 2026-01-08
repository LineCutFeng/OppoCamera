package com.oplus.andes.photos.kit.search.db.converter;

import androidx.room.TypeConverter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StringListTypeConverter.kt */
/* loaded from: classes7.dex */
public final class StringListTypeConverter {
    @TypeConverter
    public static String a(List list) {
        return new Gson().toJson(list);
    }

    @TypeConverter
    public static List b(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || Intrinsics.areEqual(str, "null")) {
            return null;
        }
        return (List) new Gson().fromJson(str, new TypeToken<List<? extends String>>() { // from class: com.oplus.andes.photos.kit.search.db.converter.StringListTypeConverter$revert$type$1
        }.getType());
    }
}
