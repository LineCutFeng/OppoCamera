package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.toolkits.callback.RequestCallback;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClickUtil.java */
@Deprecated
/* loaded from: classes10.dex */
public final class bc3 implements RequestCallback, s7a {

    /* renamed from: a  reason: collision with root package name */
    public static long f2302a;

    public static boolean a() {
        return b(500);
    }

    public static boolean b(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - f2302a) <= j) {
            return false;
        }
        f2302a = currentTimeMillis;
        return true;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    linkedHashSet.add(string);
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return linkedHashSet;
    }

    @Override // com.oplus.aiunit.toolkits.callback.RequestCallback
    public void onResult(int i) {
        mq.b("[requestAIUnitConfig] request end:", i, "AIUnitDownloadAbility", 3);
    }
}
