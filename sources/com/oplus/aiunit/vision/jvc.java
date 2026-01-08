package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.gvc;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class jvc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gvc.b f6064a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public jvc(gvc.b bVar) {
        this.f6064a = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r3) {
        ContentValues contentValues = new ContentValues();
        gvc.b bVar = this.f6064a;
        contentValues.put("_data", bVar.f4767a);
        contentValues.put("media_score", Float.valueOf(bVar.c));
        return contentValues;
    }
}
