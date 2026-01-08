package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaExpandUtils.kt */
/* loaded from: classes9.dex */
public final class ukc implements s7a {
    @JvmStatic
    public static final String a(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "extraMsgMap");
        e7c.d(hashMap, "1", lkc.INSTANCE);
        e7c.d(hashMap, "2", mkc.INSTANCE);
        e7c.d(hashMap, "3", nkc.INSTANCE);
        e7c.d(hashMap, "4", okc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_QQ_0, pkc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_QQ_1, qkc.INSTANCE);
        e7c.d(hashMap, "7", rkc.INSTANCE);
        e7c.d(hashMap, "8", skc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_DD, tkc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_WHATSAPP, fkc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_MESSENGER_0, gkc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_MESSENGER_1, hkc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_MESSENGER_2, ikc.INSTANCE);
        e7c.d(hashMap, "14", jkc.INSTANCE);
        e7c.d(hashMap, TrackHelper.VALUE_SOURCE_IS_IM, kkc.INSTANCE);
        return ydb.h(hashMap);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        int[] iArr = new int[cursor.getCount()];
        int i = 0;
        while (cursor.moveToNext()) {
            iArr[i] = cursor.getInt(0);
            i++;
        }
        return iArr;
    }
}
