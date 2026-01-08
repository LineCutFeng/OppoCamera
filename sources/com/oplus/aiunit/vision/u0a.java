package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.heytap.baselib.database.TapDatabase;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpDnsDao.kt */
/* loaded from: classes6.dex */
public final class u0a implements h8a, s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f10600a;

    public /* synthetic */ u0a(List list) {
        this.f10600a = list;
    }

    @Override // com.oplus.aiunit.vision.h8a
    public void a(TapDatabase.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "db");
        bVar.c(this.f10600a, ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r1 = (Void) obj;
        return (ContentValues[]) this.f10600a.toArray(new ContentValues[0]);
    }
}
