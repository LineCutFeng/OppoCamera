package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* compiled from: MediaStoreUrisConvert.java */
/* loaded from: classes9.dex */
public final class xnc implements s7a<Cursor, Uri[]> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final Uri[] convert(Cursor cursor) {
        Cursor cursor2 = cursor;
        if (cursor2 == null || cursor2.getCount() <= 0) {
            return null;
        }
        Uri[] uriArr = new Uri[cursor2.getCount()];
        int i = 0;
        while (cursor2.moveToNext()) {
            uriArr[i] = MediaStore.Files.getContentUri("external", (long) cursor2.getInt(0));
            i++;
        }
        return uriArr;
    }
}
