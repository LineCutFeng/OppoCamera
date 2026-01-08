package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class g4h implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4415a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g4h(Object obj, int i) {
        this.f4415a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f4415a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r9 = (Void) obj;
                return (ContentValues) obj2;
            case 1:
                ContentValues contentValues = (ContentValues) obj2;
                Void r92 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$item");
                return contentValues;
            default:
                tt7 tt7 = (tt7) obj2;
                Void r93 = (Void) obj;
                Intrinsics.checkNotNullParameter(tt7, "$file");
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis / 1000;
                String f = tt7.f();
                String t = a.t(f, true);
                String m = a.m(f);
                String z = a.z(f);
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("title", z);
                contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, m);
                contentValues2.put("relative_path", t);
                contentValues2.put("datetaken", Long.valueOf(currentTimeMillis));
                contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j));
                contentValues2.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j));
                contentValues2.put("_data", tt7.f());
                contentValues2.put("bucket_id", a.c(tt7));
                contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt7));
                return contentValues2;
        }
    }
}
