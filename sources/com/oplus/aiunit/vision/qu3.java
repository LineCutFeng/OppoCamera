package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class qu3 extends Lambda implements Function1<HashMap<String, tt7>, Unit> {
    public static final qu3 INSTANCE = new qu3();

    public qu3() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, tt7> hashMap) {
        invoke(hashMap);
        return Unit.INSTANCE;
    }

    public final void invoke(HashMap<String, tt7> hashMap) {
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        long currentTimeMillis = System.currentTimeMillis();
        kg8.e("CloudSyncTrackHelper", "[trackNoMediaList]", null);
        ArrayList r = e01.f().r();
        if (r != null) {
            StringBuilder sb = new StringBuilder("{");
            Iterator it = r.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Intrinsics.checkNotNull(str);
                tt7 tt7 = hashMap != null ? hashMap.get(str) : null;
                String str2 = CloudSyncTrackHelper.b + str;
                sb.append("{ Dir : ");
                que que = que.b;
                sb.append(que.a(str2));
                if (tt7 != null) {
                    String g = CloudSyncTrackHelper.g(tt7.r());
                    sb.append("Nomedia Path :");
                    sb.append(que.a(tt7.f()));
                    sb.append(", Nomedia Modified : ");
                    sb.append(g);
                } else {
                    sb.append(" [NOT_EXIST] ");
                }
                sb.append("}\n");
                kg8.e("CloudSyncTrackHelper", "[appendNoMediaStatics] dir : " + str2, null);
            }
            sb.append("}");
            String sb2 = sb.toString();
            SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
            do1.b("2006014015", new vu3(sb2));
        }
        kg8.e("CloudSyncTrackHelper", "[trackNoMediaList] spend : " + (System.currentTimeMillis() - currentTimeMillis), null);
        e01.f().d();
    }
}
