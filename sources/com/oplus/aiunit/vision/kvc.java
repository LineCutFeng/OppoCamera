package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class kvc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f6485a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public kvc(String str) {
        this.f6485a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.f6485a);
        return contentValues;
    }
}
