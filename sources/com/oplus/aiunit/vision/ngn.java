package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.ContentValues;
import android.net.Uri;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;

/* compiled from: VideoMediaStoreUtils.java */
/* loaded from: classes9.dex */
public final class ngn {
    public static void a(ContentValues contentValues, Uri uri, tt7 tt7) {
        if (uri != null) {
            long parseId = ContentUris.parseId(uri);
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new s7a(parseId, contentValues, tt7) { // from class: com.oplus.aiunit.vision.mgn

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ContentValues f7181a;
                public final /* synthetic */ tt7 b;
                public final /* synthetic */ long c;

                {
                    this.f7181a = r3;
                    this.b = r4;
                    this.c = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r6 = (Void) obj;
                    tt7 tt72 = this.b;
                    String f = tt72.f();
                    ContentValues contentValues2 = this.f7181a;
                    contentValues2.put("_data", f);
                    contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(this.c));
                    contentValues2.put("media_type", (Integer) 3);
                    contentValues2.put("bucket_id", a.c(tt72));
                    contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt72));
                    contentValues2.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.q(tt72.f()));
                    contentValues2.put("is_pending", (Integer) 1);
                    return contentValues2;
                }
            };
            q15.c(aVar);
        }
    }
}
