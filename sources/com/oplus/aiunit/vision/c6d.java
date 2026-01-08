package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class c6d implements IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2659a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c6d(Object obj, Object obj2) {
        this.f2659a = obj;
        this.b = obj2;
    }

    public final void a(Cursor cursor) {
        wai wai = (wai) this.f2659a;
        b65 b65 = (b65) this.b;
        Intrinsics.checkNotNullParameter(wai, "this$0");
        Intrinsics.checkNotNullParameter(b65, "$dataSource");
        if (cursor == null) {
            wai.getClass();
            Uri uri = b65.f2226a;
            GalleryFileProvider.Companion.getClass();
            if (GalleryFileProvider.a.g(uri)) {
                fue c = j45.c(uri, null);
                Intrinsics.checkNotNull(c);
                MediaObject g = j45.g(c);
                if (g instanceof qlc) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mime_type", ((qlc) g).H());
                    wai.f6060a.f6685a.put("KEY_ORIGIN_CONTENT_VALUES", contentValues);
                    return;
                }
                return;
            }
            kg8.o("QueryOriginFileTask", "parseUri unknown mSourceUri = " + que.b.a(uri.toString()), null);
            return;
        }
        long j = cursor.getLong(0);
        long j2 = (long) cursor.getInt(1);
        String string = cursor.getString(2);
        int i = cursor.getInt(3);
        String string2 = cursor.getString(4);
        double d = cursor.getDouble(5);
        double d2 = cursor.getDouble(6);
        String string3 = cursor.getString(7);
        int i2 = cursor.getInt(8);
        long j3 = cursor.getLong(9);
        long j4 = cursor.getLong(10);
        int i3 = cursor.getInt(11);
        evb evb = new evb();
        Long valueOf = Long.valueOf(j);
        ContentValues contentValues2 = evb.f3859a;
        contentValues2.put("datetaken", valueOf);
        contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(j2));
        Intrinsics.checkNotNull(string);
        evb.a(string);
        contentValues2.put("tagflags", Integer.valueOf(i));
        Intrinsics.checkNotNull(string2);
        Intrinsics.checkNotNullParameter(string2, "mimeType");
        contentValues2.put("mime_type", string2);
        contentValues2.put("latitude", Double.valueOf(d));
        contentValues2.put("longitude", Double.valueOf(d2));
        Intrinsics.checkNotNull(string3);
        Intrinsics.checkNotNullParameter(string3, "isFavor");
        contentValues2.put("is_favorite", string3);
        contentValues2.put("sync_status", Integer.valueOf(i2));
        contentValues2.put("cshot_id", Long.valueOf(j3));
        contentValues2.put("ext_tag_flags", Long.valueOf(j4));
        contentValues2.put("_file_upload_status", Integer.valueOf(i3));
        wai.f6060a.f6685a.put("KEY_ORIGIN_CONTENT_VALUES", contentValues2);
        StringBuilder sb = new StringBuilder("mSaveTimeStamp=");
        sb.append(j);
        ogc.b(sb, " ,mSourceId=", j2, " ,mSourcePath=");
        sb.append(que.b.a(string));
        sb.append(" ,mMimeType=");
        sb.append(string2);
        sb.append(" ,mSyncStatus=");
        sb.append(i2);
        sb.append(" ,mIsFavor=");
        sb.append(string3);
        sb.append(" ,mTagFlags=");
        sb.append(i);
        sb.append(" ,mCshotId=");
        sb.append(j3);
        ogc.b(sb, ", extendTagFlags:", j4, ", fileUploadStatus=");
        d3c.a(sb, i3, "QueryOriginFileTask", null);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((IOFunction) this.f2659a).lambda$compose$7((IOSupplier) this.b);
    }
}
