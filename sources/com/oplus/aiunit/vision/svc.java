package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.videoeditor.requestconverter.utils.TextUtil;

/* compiled from: MemoriesUtils.java */
/* loaded from: classes8.dex */
public final class svc {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f10098a = fo7.h("debug.gallery.memories.force", false);

    public static synchronized void a() {
        boolean z;
        synchronized (svc.class) {
            Context context = zt4.f13129a;
            LongBgTaskQuotaManager.a(context, "MemoriesUtils.syncMemories");
            long currentTimeMillis = System.currentTimeMillis();
            p0d p0d = p0d.c;
            p0d.getClass();
            boolean z2 = false;
            long j = context.getSharedPreferences("pref_migrate", 0).getLong("pref_db_migrate_time", 0);
            long e = r8j.e(context, null, "pref_last_memories_sync_time_key", 0);
            if (p0d.f8301a == 5) {
                z = true;
            } else {
                z = false;
            }
            if (z && currentTimeMillis - j >= TextUtil.ONE_DAY && currentTimeMillis - e >= TextUtil.ONE_DAY) {
                z2 = true;
            }
            if (z2) {
                kg8.e("MemoriesUtils", "syncMemories", null);
                gvc.D();
                gvc.E();
                r8j.k(context, null, "pref_last_memories_sync_time_key", System.currentTimeMillis());
            }
            LongBgTaskQuotaManager.d(context, "MemoriesUtils.syncMemories");
        }
    }
}
