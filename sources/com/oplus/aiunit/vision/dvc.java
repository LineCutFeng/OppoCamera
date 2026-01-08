package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ovc;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class dvc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3438a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ovc.b d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public dvc(String str, int i, String str2, ovc.b bVar, long j, int i2) {
        this.f3438a = str;
        this.b = i;
        this.c = str2;
        this.d = bVar;
        this.e = j;
        this.f = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r4) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.f3438a);
        contentValues.put("type", Integer.valueOf(this.b));
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            contentValues.put("group_id", str);
        }
        ovc.b bVar = this.d;
        if (bVar != null) {
            contentValues.put(AppUseTimeEvent.BUNDLE_KEY_START_TIME, Long.valueOf(bVar.f8241a));
            contentValues.put(AppUseTimeEvent.BUNDLE_KEY_END_TIME, Long.valueOf(bVar.b));
        }
        contentValues.put("taken", Long.valueOf(this.e));
        contentValues.put("name_type", Integer.valueOf(this.f));
        return contentValues;
    }
}
