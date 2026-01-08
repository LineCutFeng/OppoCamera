package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx7 implements IOFunction, s7a {
    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return Files.newDirectoryStream((Path) obj);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_deleted", (Integer) 1);
        return contentValues;
    }
}
