package com.oplus.aiunit.vision;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ef1 implements Function, bkl {
    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return ((SupportSQLiteDatabase) obj).getAttachedDbs();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "get resolver failed.";
    }
}
