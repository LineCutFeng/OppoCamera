package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetBackupRestore.kt */
/* loaded from: classes11.dex */
public final class z1o extends Lambda implements Function1<String, List<ContentValues>> {
    public static final z1o INSTANCE = new z1o();

    public z1o() {
        super(1);
    }

    public final List<ContentValues> invoke(String str) {
        return vk4.b(str, "it");
    }
}
