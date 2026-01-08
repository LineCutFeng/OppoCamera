package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.ContentValues;
import android.net.Uri;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveTargetFileDbTask.kt */
@SourceDebugExtension({"SMAP\nSaveTargetFileDbTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveTargetFileDbTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveTargetFileDbTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,279:1\n1#2:280\n29#3:281\n81#4:282\n*S KotlinDebug\n*F\n+ 1 SaveTargetFileDbTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveTargetFileDbTask\n*L\n110#1:281\n110#1:282\n*E\n"})
/* loaded from: classes10.dex */
public final class qcj extends jv1 {
    public final String b = "SaveTargetFileDbTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qcj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    public static long e(int i, long j, long j2) {
        return (j2 << i) | (j & (~(3 << i)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:123:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x02ae A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x02b8  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x02bb  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0305  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x019b  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 825
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qcj.a():void");
    }

    public final ContentValues c(long j, ContentValues contentValues, tt7 tt7) {
        evb evb = new evb();
        Long valueOf = Long.valueOf(j);
        ContentValues contentValues2 = evb.f3859a;
        contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, valueOf);
        String f = tt7.f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        evb.a(f);
        contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.t()));
        String j2 = tt7.j();
        Intrinsics.checkNotNullExpressionValue(j2, "getName(...)");
        Intrinsics.checkNotNullParameter(j2, "name");
        contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, j2);
        contentValues2.put("media_type", (Integer) 1);
        String g = a.g(tt7);
        Intrinsics.checkNotNullExpressionValue(g, "getBucketName(...)");
        Intrinsics.checkNotNullParameter(g, "bucketName");
        contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, g);
        contentValues2.put("is_pending", (Integer) 0);
        String q = a.q(tt7.f());
        Intrinsics.checkNotNullExpressionValue(q, "getLocalVolumeName(...)");
        Intrinsics.checkNotNullParameter(q, "volumeName");
        contentValues2.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, q);
        String t = a.t(tt7.f(), true);
        Intrinsics.checkNotNullExpressionValue(t, "getRelativePath(...)");
        Intrinsics.checkNotNullParameter(t, "relativePath");
        contentValues2.put("relative_path", t);
        String y = a.y(tt7);
        if (y != null) {
            Intrinsics.checkNotNullParameter(y, "title");
            contentValues2.put("title", y);
        }
        Integer c = a.c(tt7);
        if (c != null) {
            contentValues2.put("bucket_id", Integer.valueOf(c.intValue()));
        }
        ContentValues contentValues3 = (ContentValues) this.f6060a.a("KEY_ORIGIN_CONTENT_VALUES", "SaveTargetFileDbTask");
        if (contentValues3 != null) {
            Double asDouble = contentValues3.getAsDouble("latitude");
            Double asDouble2 = contentValues3.getAsDouble("longitude");
            Intrinsics.checkNotNull(asDouble);
            contentValues2.put("latitude", Double.valueOf(asDouble.doubleValue()));
            Intrinsics.checkNotNull(asDouble2);
            contentValues2.put("longitude", Double.valueOf(asDouble2.doubleValue()));
            contentValues2.put("sync_status", (Integer) 1);
        }
        contentValues.putAll(contentValues2);
        return contentValues;
    }

    public final void d(ContentValues contentValues, Uri uri, tt7 tt7) {
        long parseId = ContentUris.parseId(uri);
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new s7a(parseId, tt7, contentValues) { // from class: com.oplus.aiunit.vision.ocj
            public final /* synthetic */ long b;
            public final /* synthetic */ tt7 c;
            public final /* synthetic */ ContentValues d;

            {
                this.b = r2;
                this.c = r4;
                this.d = r5;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r5 = (Void) obj;
                qcj qcj = qcj.this;
                Intrinsics.checkNotNullParameter(qcj, "this$0");
                tt7 tt72 = this.c;
                Intrinsics.checkNotNullParameter(tt72, "$saveFile");
                long j = this.b;
                ContentValues contentValues2 = this.d;
                qcj.c(j, contentValues2, tt72);
                return contentValues2;
            }
        };
        Uri a2 = new x2b(aVar).a();
        kg8.e("SaveTargetFileDbTask", "insertLocalMedia, result uri = " + a2, null);
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
