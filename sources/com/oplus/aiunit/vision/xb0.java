package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xb0 implements s7a, Bundleable.Creator, Function, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12036a;

    public /* synthetic */ xb0(int i) {
        this.f12036a = i;
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        switch (this.f12036a) {
            case 2:
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).yieldIfContendedSafely());
            default:
                return Files.lines((Path) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("attribute", Integer.valueOf(this.f12036a));
        return contentValues;
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f12036a) {
            case 0:
                return MediaItem.fromBundle(bundle);
            default:
                return Timeline.Period.fromBundle(bundle);
        }
    }
}
