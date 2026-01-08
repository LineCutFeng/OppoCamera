package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.VideoSize;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.aiunit.vision.jle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class wch implements Bundleable.Creator, Function, haa, bkl, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11651a;

    public /* synthetic */ wch(int i) {
        this.f11651a = i;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return Long.valueOf(((SupportSQLiteStatement) obj).simpleQueryForLong());
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.x5.invoke$lambda$0();
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f11651a) {
            case 0:
                return PlaybackParameters.lambda$static$0(bundle);
            default:
                return VideoSize.lambda$static$0(bundle);
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "context is empty.";
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Files.readAttributes((Path) obj, (Class) obj2, (LinkOption[]) obj3);
    }
}
