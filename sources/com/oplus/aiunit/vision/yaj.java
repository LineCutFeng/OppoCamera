package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.cbj;
import java.nio.file.Path;
import org.apache.commons.io.filefilter.SizeFileFilter;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yaj implements cbj.a, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12472a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yaj(Object obj, Object obj2) {
        this.f12472a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.cbj.a
    public final void a(Cursor cursor) {
        cbj cbj = (cbj) this.f12472a;
        cbj.getClass();
        cbj.h = cursor.getLong(0);
        cbj.i = cursor.getInt(1);
        cbj.j = cursor.getString(2);
        double d = cursor.getDouble(5);
        double[] dArr = cbj.k;
        dArr[0] = d;
        dArr[1] = cursor.getDouble(6);
        ((ContentValues) this.b).put("datetaken", Long.valueOf(cbj.h));
        cbj.l = cursor.getInt(3);
        StringBuilder sb = new StringBuilder("insertContent, source id = ");
        sb.append(cbj.i);
        sb.append(", path = ");
        zr2.e(sb, cbj.j, "SaveFileTask", null);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return SizeFileFilter.a((SizeFileFilter) this.f12472a, (Path) this.b);
    }
}
