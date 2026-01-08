package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.atlas.statistic.bean.EventCategory;
import com.oplus.aiunit.vision.glm;
import java.util.HashMap;
import java.util.Map;

/* compiled from: StatisticWrapper.java */
/* loaded from: classes11.dex */
public final class e8l implements ana {
    @Override // com.oplus.aiunit.vision.ana
    public final void a(Context context, HashMap hashMap) {
        w41.f11547a = 20151;
        glm.d.a aVar = new glm.d.a((String) hashMap.get("country_code"));
        aVar.b = false;
        glm.l((Application) context.getApplicationContext(), new glm.d(aVar));
        glm.d(20151).k(new glm.c(new glm.c.a("1333", "lRYdIqQQ3hsTqXHa5tq6tFYB6o6UaTkf")));
    }

    @Override // com.oplus.aiunit.vision.ana
    public final void b(Context context, String str, Map<String, String> map) {
        glm.d(20151).m(EventCategory.STATISTICS_CATEGORY_ID_BUSINESS, str, map);
    }
}
