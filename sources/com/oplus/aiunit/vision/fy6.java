package com.oplus.aiunit.vision;

import android.app.KeyguardManager;
import android.database.Cursor;
import com.oplus.breakpad.SceneCrashInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EffectTrackRangeHelper.kt */
@SourceDebugExtension({"SMAP\nEffectTrackRangeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectTrackRangeHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/EffectTrackRangeHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1747#2,3:96\n766#2:99\n857#2,2:100\n1045#2:102\n*S KotlinDebug\n*F\n+ 1 EffectTrackRangeHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/EffectTrackRangeHelper\n*L\n44#1:96,3\n58#1:99\n58#1:100,2\n74#1:102\n*E\n"})
/* loaded from: classes11.dex */
public final class fy6 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f4338a = {111, 112, 112, 111};
    public static final byte[] b = {109, 111, 98, 105};
    public static final byte[] c = {104, 101, 121, 116, 97, 112};
    public static volatile KeyguardManager d;

    public static ArrayList a(long j, List list) {
        by6 by6;
        ArrayList a2 = k90.a(list, "effectLists");
        if (list.isEmpty()) {
            a2.add(new by6(0, j));
            return a2;
        }
        List sortedWith = CollectionsKt.sortedWith(list, new ey6());
        if ((!sortedWith.isEmpty()) && ((IBaseClip) sortedWith.get(0)).getInPoint() > 0) {
            a2.add(new by6(0, RangesKt.coerceAtMost(((IBaseClip) sortedWith.get(0)).getInPoint(), j)));
        }
        int size = sortedWith.size();
        for (int i = 0; i < size; i++) {
            IBaseClip iBaseClip = (IBaseClip) sortedWith.get(i);
            if (iBaseClip.getInPoint() < j) {
                if (i < sortedWith.size() - 1) {
                    by6 = new by6(iBaseClip.getOutPoint(), ((IBaseClip) sortedWith.get(i + 1)).getInPoint());
                } else {
                    by6 = new by6(iBaseClip.getOutPoint(), j);
                }
                a2.add(by6);
            }
        }
        return a2;
    }

    public static boolean b(long j, List list) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "listEmptyRange");
        List list2 = list;
        boolean z3 = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                by6 by6 = (by6) it.next();
                long j2 = by6.f2583a;
                long j3 = by6.b;
                if (j > j3 || j2 > j) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || j3 - j > 100000) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    z3 = true;
                    break;
                }
            }
        }
        return !z3;
    }

    public static boolean c() {
        if (d == null) {
            synchronized (KeyguardManager.class) {
                if (d == null) {
                    d = (KeyguardManager) zt4.f13129a.getSystemService("keyguard");
                }
            }
        }
        KeyguardManager keyguardManager = d;
        if (keyguardManager == null) {
            kg8.I("KeyguardManagerUtils", "isKeyguardLocked,not found");
            return true;
        } else if (!keyguardManager.isDeviceSecure() || !keyguardManager.isKeyguardLocked()) {
            return false;
        } else {
            return true;
        }
    }

    public static void d() {
        try {
            nie.a();
        } catch (Exception e) {
            kg8.o("KeyguardManagerUtils", "startScreenUnlockView error:", e);
        }
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("scene");
        int columnIndex2 = cursor.getColumnIndex("carried_msg");
        int columnIndex3 = cursor.getColumnIndex("crash_time");
        int columnIndex4 = cursor.getColumnIndex("backtrace");
        int columnIndex5 = cursor.getColumnIndex("strerror");
        int columnIndex6 = cursor.getColumnIndex("si_signo");
        int columnIndex7 = cursor.getColumnIndex("si_code");
        int columnIndex8 = cursor.getColumnIndex("si_errno");
        int columnIndex9 = cursor.getColumnIndex("si_band");
        int columnIndex10 = cursor.getColumnIndex("si_fd");
        int columnIndex11 = cursor.getColumnIndex("si_overrun");
        int columnIndex12 = cursor.getColumnIndex("si_pid");
        int columnIndex13 = cursor.getColumnIndex("si_uid");
        int columnIndex14 = cursor.getColumnIndex("si_tid");
        int columnIndex15 = cursor.getColumnIndex("si_status");
        while (cursor.moveToNext()) {
            SceneCrashInfo sceneCrashInfo = new SceneCrashInfo(null, null, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, null);
            sceneCrashInfo.setScene(cursor.getString(columnIndex));
            sceneCrashInfo.setCarriedMsg(cursor.getString(columnIndex2));
            sceneCrashInfo.setCrashTime(cursor.getLong(columnIndex3));
            sceneCrashInfo.setBacktrace(cursor.getString(columnIndex4));
            sceneCrashInfo.setStrerror(cursor.getString(columnIndex5));
            sceneCrashInfo.setSi_signo(cursor.getInt(columnIndex6));
            sceneCrashInfo.setSi_code(cursor.getInt(columnIndex7));
            sceneCrashInfo.setSi_errno(cursor.getInt(columnIndex8));
            sceneCrashInfo.setSi_band(cursor.getLong(columnIndex9));
            sceneCrashInfo.setSi_fd(cursor.getInt(columnIndex10));
            sceneCrashInfo.setSi_overrun(cursor.getInt(columnIndex11));
            sceneCrashInfo.setSi_pid(cursor.getInt(columnIndex12));
            sceneCrashInfo.setSi_uid(cursor.getInt(columnIndex13));
            sceneCrashInfo.setSi_tid(cursor.getInt(columnIndex14));
            sceneCrashInfo.setSi_status(cursor.getInt(columnIndex15));
            arrayList.add(sceneCrashInfo);
            columnIndex15 = columnIndex15;
            columnIndex = columnIndex;
            columnIndex14 = columnIndex14;
            columnIndex2 = columnIndex2;
        }
        yfa.a(cursor);
        return arrayList;
    }
}
