package com.oplus.aiunit.vision;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ye1 implements Function, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12523a;

    public /* synthetic */ ye1(int i) {
        this.f12523a = i;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        switch (this.f12523a) {
            case 0:
                return Long.valueOf(((SupportSQLiteDatabase) obj).getMaximumSize());
            default:
                return Files.readSymbolicLink((Path) obj);
        }
    }
}
