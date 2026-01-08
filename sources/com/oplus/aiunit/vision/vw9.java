package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.HeartRating;
import androidx.media3.common.Timeline;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import org.apache.commons.io.function.IOQuadFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vw9 implements Bundleable.Creator, Function, bkl, IOQuadFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11446a;

    public /* synthetic */ vw9(int i) {
        this.f11446a = i;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return ((SupportSQLiteDatabase) obj).getPath();
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f11446a) {
            case 0:
                return HeartRating.b(bundle);
            default:
                return Timeline.fromBundle(bundle);
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "get provider client failed.";
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return Files.createTempFile((Path) obj, (String) obj2, (String) obj3, (FileAttribute[]) obj4);
    }
}
