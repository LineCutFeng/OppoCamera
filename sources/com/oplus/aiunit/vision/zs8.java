package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Map;

/* compiled from: GalleryScanProviderHelper.java */
/* loaded from: classes9.dex */
public final class zs8 implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f13120a;
    public final /* synthetic */ int b;

    public zs8(int i, Map.Entry entry) {
        this.f13120a = entry;
        this.b = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("quality_score", (Float) this.f13120a.getValue());
        contentValues.put("quality_version", Integer.valueOf(this.b));
        return contentValues;
    }
}
