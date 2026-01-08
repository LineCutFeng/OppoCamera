package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.StarRating;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class rh5 implements Bundleable.Creator, Function, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9481a;

    public /* synthetic */ rh5(int i) {
        this.f9481a = i;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return Long.valueOf(((SupportSQLiteDatabase) obj).getPageSize());
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f9481a) {
            case 0:
                return DeviceInfo.lambda$static$0(bundle);
            default:
                return StarRating.b(bundle);
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Files.getAttribute((Path) obj, (String) obj2, (LinkOption[]) obj3);
    }
}
