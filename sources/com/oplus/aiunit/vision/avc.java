package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class avc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f2108a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;

    public avc(long j, int i, String str, long j2, int i2) {
        this.f2108a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.f2108a);
        contentValues.put("type", Integer.valueOf(this.b));
        contentValues.put("taken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_START_TIME, Long.valueOf(this.c));
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_END_TIME, Long.valueOf(this.d));
        contentValues.put("name_type", Integer.valueOf(this.e));
        return contentValues;
    }
}
