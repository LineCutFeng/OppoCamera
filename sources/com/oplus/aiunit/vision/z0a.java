package com.oplus.aiunit.vision;

import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpDnsDao.kt */
/* loaded from: classes6.dex */
public final class z0a implements h8a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f12787a;
    public final /* synthetic */ List b;
    public final /* synthetic */ String c;

    public z0a(String str, String str2, ArrayList arrayList) {
        this.f12787a = str;
        this.b = arrayList;
        this.c = str2;
    }

    @Override // com.oplus.aiunit.vision.h8a
    public final void a(TapDatabase.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "db");
        bVar.a(ServerHostInfo.class, "presetHost = '" + this.f12787a + '\'');
        List<? extends Object> list = this.b;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ServerHostInfo serverHostInfo = (ServerHostInfo) it.next();
            String str = this.c;
            if (str == null) {
                str = "";
            }
            serverHostInfo.setCarrier(str);
        }
        bVar.c(list, ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
    }
}
