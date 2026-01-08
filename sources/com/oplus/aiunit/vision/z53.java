package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import com.heytap.cloudkit.libsync.cloudswitch.compat.ICloudOldSwitchCompat;
import com.oplus.gallery.framework.abilities.ocloudsync.a;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class z53 implements s7a, ListenerSet.Event, ICloudOldSwitchCompat {
    public static int a(Iterable iterable, int i) {
        return RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10)), i);
    }

    public static String b(ArrayList arrayList, StringBuilder sb) {
        sb.append(arrayList.size());
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("card_case_type", (Integer) -1);
        return contentValues;
    }

    @Override // com.heytap.cloudkit.libsync.cloudswitch.compat.ICloudOldSwitchCompat
    public int getOldSyncSwitchState(Context context) {
        Lazy lazy = a.f14171a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context == null || !qd3.a(context)) {
            return -1;
        }
        return qr3.d(context, "key_sync_switch_state", true);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }
}
