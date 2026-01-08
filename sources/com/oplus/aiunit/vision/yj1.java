package com.oplus.aiunit.vision;

import android.content.ContentValues;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* compiled from: BackupEntry.java */
/* loaded from: classes8.dex */
public final class yj1 implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f12571a;

    public yj1(String str) {
        this.f12571a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TypedValues.AttributesType.S_TARGET, this.f12571a);
        return contentValues;
    }
}
