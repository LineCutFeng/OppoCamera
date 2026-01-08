package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes11.dex */
public final class zuc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f13144a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public zuc(String str) {
        this.f13144a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("theme", this.f13144a);
        return contentValues;
    }
}
