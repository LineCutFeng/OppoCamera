package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.TrackSelectionParameters;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.aiunit.vision.jle;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vr7 implements s7a, Bundleable.Creator, Function, haa, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11380a;

    public /* synthetic */ vr7(int i) {
        this.f11380a = i;
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        switch (this.f11380a) {
            case 2:
                return ((SupportSQLiteStatement) obj).simpleQueryForString();
            default:
                return Files.newBufferedReader((Path) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.q5.invoke$lambda$0();
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        switch (this.f11380a) {
            case 0:
                Void r3 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_favorite", (Integer) 1);
                contentValues.put("operation_time", Long.valueOf(System.currentTimeMillis()));
                return contentValues;
            default:
                Void r32 = (Void) obj;
                mxm mxm = mxm.f7372a;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("is_default_cover", (Integer) 0);
                contentValues2.put("is_current_cover", (Integer) 0);
                return contentValues2;
        }
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f11380a) {
            case 0:
                return MediaMetadata.fromBundle(bundle);
            default:
                return TrackSelectionParameters.fromBundle(bundle);
        }
    }
}
