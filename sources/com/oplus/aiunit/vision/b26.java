package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoObserver.kt */
/* loaded from: classes10.dex */
public final class b26 extends Lambda implements Function0<String> {
    final /* synthetic */ ContentValues $newCV;
    final /* synthetic */ StringBuilder $stringBuilder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b26(ContentValues contentValues, StringBuilder sb) {
        super(0);
        this.$newCV = contentValues;
        this.$stringBuilder = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "printDetailsAndDiff, data=" + a.m(this.$newCV.getAsString("_data")) + ", " + ((Object) this.$stringBuilder);
    }
}
