package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class bvc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f2544a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public bvc(int i, int i2, long j, long j2, String str, String str2) {
        this.f2544a = str;
        this.b = i;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.f2544a);
        contentValues.put("type", Integer.valueOf(this.b));
        contentValues.put("taken", Long.valueOf(System.currentTimeMillis()));
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            contentValues.put("group_id", str);
        }
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_START_TIME, Long.valueOf(this.d));
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_END_TIME, Long.valueOf(this.e));
        contentValues.put("name_type", Integer.valueOf(this.f));
        return contentValues;
    }
}
