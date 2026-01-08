package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.TrackGroup;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pr7 implements s7a, Bundleable.Creator, Function, haa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8625a;

    public /* synthetic */ pr7(int i) {
        this.f8625a = i;
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        return Boolean.valueOf(((SupportSQLiteDatabase) obj).yieldIfContendedSafely());
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.m5.invoke$lambda$0();
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        switch (this.f8625a) {
            case 0:
                Void r2 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_favorite", (Integer) 1);
                return contentValues;
            default:
                return ShortcutAlbumSetModel.e((Cursor) obj);
        }
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f8625a) {
            case 0:
                return MediaItem.LiveConfiguration.lambda$static$0(bundle);
            default:
                return TrackGroup.a(bundle);
        }
    }
}
