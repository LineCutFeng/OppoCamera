package com.oplus.aiunit.vision;

import com.heytap.baselib.database.TapDatabase;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpDnsDao.kt */
/* loaded from: classes6.dex */
public final class v0a implements h8a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w0a f11054a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public v0a(w0a w0a, String str, String str2) {
        this.f11054a = w0a;
        this.b = str;
        this.c = str2;
    }

    @Override // com.oplus.aiunit.vision.h8a
    public final void a(TapDatabase.b bVar) {
        String str;
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(bVar, "db");
        String str2 = this.b;
        if (str2 != null) {
            str = str2;
        } else {
            str = "";
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = this.c;
        if (z) {
            i = bVar.a(DomainUnitEntity.class, "host = '" + str3 + '\'');
        } else {
            i = bVar.a(DomainUnitEntity.class, "host='" + str3 + "' and aug='" + str2 + '\'');
        }
        j0c j0c = this.f11054a.d;
        if (j0c != null) {
            j0c.b(j0c, "HttpDnsDao", "updateDnUnitSet del " + str3 + ": " + i, null, 12);
        }
    }
}
