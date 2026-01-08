package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Arrays;

/* compiled from: DbAccessUtil.java */
/* loaded from: classes9.dex */
public final class x65 {
    public static <T> T[] a(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static void b(ContentValues contentValues) {
        if (contentValues.containsKey("cshot_id")) {
            contentValues.remove("cshot_id");
            kg8.n("DbAccessUtil", "verifyCustomMediaStoreValues  insert  MediaStore Should not contain cshot_id");
        }
        if (contentValues.containsKey("tagflags")) {
            contentValues.remove("tagflags");
            kg8.n("DbAccessUtil", "verifyCustomMediaStoreValues insert MediaStore Should not contain tagflags");
        }
    }
}
