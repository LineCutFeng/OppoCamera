package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import com.oplus.tbl.exoplayer2.util.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class z95 implements Consumer {
    public static Object a(Cursor cursor, int i, d6n d6n, Integer num) {
        return d6n.a(num, Integer.valueOf(cursor.getInt(i)));
    }

    @Override // com.oplus.tbl.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRestored();
    }
}
