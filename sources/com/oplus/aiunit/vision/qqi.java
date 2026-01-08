package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qqi implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9113a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;

    public /* synthetic */ qqi(long j, int i, String str, String str2) {
        this.f9113a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Void r4 = (Void) obj;
        String str = this.b;
        Intrinsics.checkNotNullParameter(str, "$folderPath");
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_id", Integer.valueOf(this.f9113a));
        contentValues.put("folder_path", str);
        contentValues.put("custom_name", this.c);
        contentValues.put("rename_time", Long.valueOf(this.d));
        return contentValues;
    }
}
