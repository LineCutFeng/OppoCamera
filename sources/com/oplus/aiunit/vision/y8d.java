package com.oplus.aiunit.vision;

import android.content.ContentValues;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* compiled from: MoveFileHelper.java */
/* loaded from: classes8.dex */
public final class y8d implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zj1 f12451a;

    public y8d(zj1 zj1) {
        this.f12451a = zj1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r3) {
        ContentValues contentValues = new ContentValues();
        zj1 zj1 = this.f12451a;
        contentValues.put("_id", Integer.valueOf(zj1.b));
        contentValues.put("_data", zj1.d);
        contentValues.put(TypedValues.AttributesType.S_TARGET, zj1.n);
        contentValues.put("state", (Integer) 0);
        return contentValues;
    }
}
