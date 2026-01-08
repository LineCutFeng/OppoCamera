package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes11.dex */
public final class cvc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xtc f3005a;
    public final /* synthetic */ xtc b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public cvc(xtc xtc, xtc xtc2) {
        this.f3005a = xtc;
        this.b = xtc2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r4) {
        ContentValues contentValues = new ContentValues();
        xtc xtc = this.f3005a;
        contentValues.put("cover_path", xtc.l.mPath);
        contentValues.put("theme", xtc.j);
        contentValues.put("music", xtc.k);
        if (!TextUtils.equals(xtc.h, this.b.h)) {
            contentValues.put("name", xtc.h);
            contentValues.put("name_type", (Integer) 1);
        }
        return contentValues;
    }
}
