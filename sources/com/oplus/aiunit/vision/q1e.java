package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveSaveFileDbTask.kt */
@SourceDebugExtension({"SMAP\nOliveSaveFileDbTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSaveFileDbTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/OliveSaveFileDbTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n1#2:204\n1855#3,2:205\n*S KotlinDebug\n*F\n+ 1 OliveSaveFileDbTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/OliveSaveFileDbTask\n*L\n157#1:205,2\n*E\n"})
/* loaded from: classes10.dex */
public final class q1e extends jv1 {
    public final boolean b;
    public final String c = "OliveSaveFileDbTask";

    /* compiled from: OliveSaveFileDbTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $updateResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$updateResult = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, updateResult=" + this.$updateResult;
        }
    }

    /* compiled from: OliveSaveFileDbTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, failed with targetFilePath null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q1e(laj laj, boolean z) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Uri uri;
        Long l;
        String str;
        String str2;
        Context context;
        tt7 tt7;
        boolean z;
        laj laj = this.f6060a;
        Context context2 = (Context) laj.a("KEY_CONTEXT", "OliveSaveFileDbTask");
        if (context2 != null && (uri = (Uri) laj.a("KEY_RESULT_URI", "OliveSaveFileDbTask")) != null && (l = (Long) laj.a("KEY_SAVE_TAG_FLAGS", "OliveSaveFileDbTask")) != null) {
            long longValue = l.longValue();
            String str3 = (String) laj.a("KEY_MODEL_TYPE", "OliveSaveFileDbTask");
            b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "OliveSaveFileDbTask");
            if (b65 != null && (str = b65.b) != null) {
                ContentResolver contentResolver = context2.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_pending", (Integer) 0);
                Unit unit = Unit.INSTANCE;
                contentResolver.update(uri, contentValues, null, null);
                String b2 = wnc.b(uri);
                if (b2 == null) {
                    kg8.u("OliveSaveFileDbTask", null, b.INSTANCE, 2);
                    return;
                }
                tt7 tt72 = new tt7(b2);
                ContentValues contentValues2 = (ContentValues) laj.a("KEY_TARGET_CONTENT_VALUES", "OliveSaveFileDbTask");
                if (contentValues2 != null) {
                    if (this.b) {
                        long parseId = ContentUris.parseId(uri);
                        x2b.a aVar = new x2b.a();
                        aVar.f6623a = 0;
                        aVar.b = 0;
                        context = context2;
                        str2 = str3;
                        tt7 = tt72;
                        aVar.f = new s7a(parseId, tt72, contentValues2) { // from class: com.oplus.aiunit.vision.o1e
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
                                List<Number> list;
                                Void r15 = (Void) obj;
                                q1e q1e = q1e.this;
                                Intrinsics.checkNotNullParameter(q1e, "this$0");
                                tt7 tt73 = this.c;
                                Intrinsics.checkNotNullParameter(tt73, "$saveFile");
                                ContentValues contentValues3 = this.d;
                                Intrinsics.checkNotNullParameter(contentValues3, "$targetContentValues");
                                q1e.getClass();
                                evb evb = new evb();
                                Long valueOf = Long.valueOf(this.b);
                                ContentValues contentValues4 = evb.f3859a;
                                contentValues4.put(GalleryOpenProvider.COLUMN_MEDIA_ID, valueOf);
                                String f = tt73.f();
                                Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                                evb.a(f);
                                contentValues4.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt73.t()));
                                String j = tt73.j();
                                Intrinsics.checkNotNullExpressionValue(j, "getName(...)");
                                Intrinsics.checkNotNullParameter(j, "name");
                                contentValues4.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, j);
                                contentValues4.put("media_type", (Integer) 1);
                                String g = a.g(tt73);
                                Intrinsics.checkNotNullExpressionValue(g, "getBucketName(...)");
                                Intrinsics.checkNotNullParameter(g, "bucketName");
                                contentValues4.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, g);
                                contentValues4.put("is_pending", (Integer) 0);
                                String q = a.q(tt73.f());
                                Intrinsics.checkNotNullExpressionValue(q, "getLocalVolumeName(...)");
                                Intrinsics.checkNotNullParameter(q, "volumeName");
                                contentValues4.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, q);
                                String t = a.t(tt73.f(), true);
                                Intrinsics.checkNotNullExpressionValue(t, "getRelativePath(...)");
                                Intrinsics.checkNotNullParameter(t, "relativePath");
                                contentValues4.put("relative_path", t);
                                String y = a.y(tt73);
                                if (y != null) {
                                    Intrinsics.checkNotNullParameter(y, "title");
                                    contentValues4.put("title", y);
                                }
                                Integer c = a.c(tt73);
                                if (c != null) {
                                    contentValues4.put("bucket_id", Integer.valueOf(c.intValue()));
                                }
                                ContentValues contentValues5 = (ContentValues) q1e.f6060a.a("KEY_ORIGIN_CONTENT_VALUES", "OliveSaveFileDbTask");
                                if (contentValues5 != null) {
                                    Double asDouble = contentValues5.getAsDouble("latitude");
                                    Double asDouble2 = contentValues5.getAsDouble("longitude");
                                    Long asLong = contentValues5.getAsLong("ext_tag_flags");
                                    Intrinsics.checkNotNull(asLong);
                                    long longValue2 = asLong.longValue();
                                    if (bq4.e("feature_is_support_edit_video_hdr_brighten", false, 6)) {
                                        list = CollectionsKt.listOf((Object[]) new Long[]{128L, 256L});
                                    } else {
                                        list = CollectionsKt.emptyList();
                                    }
                                    long j2 = 0;
                                    for (Number number : list) {
                                        long longValue3 = number.longValue();
                                        if (ehc.i(longValue2, longValue3)) {
                                            j2 |= longValue3;
                                        }
                                    }
                                    Intrinsics.checkNotNull(asDouble);
                                    contentValues4.put("latitude", Double.valueOf(asDouble.doubleValue()));
                                    Intrinsics.checkNotNull(asDouble2);
                                    contentValues4.put("longitude", Double.valueOf(asDouble2.doubleValue()));
                                    contentValues4.put("ext_tag_flags", Long.valueOf(j2));
                                    contentValues4.put("sync_status", (Integer) 1);
                                }
                                contentValues3.putAll(contentValues4);
                                return contentValues3;
                            }
                        };
                        kg8.e("OliveSaveFileDbTask", "insertLocalMedia, result uri = " + new x2b(aVar).a(), null);
                    } else {
                        context = context2;
                        str2 = str3;
                        tt7 = tt72;
                    }
                    ArrayMap<String, Object> arrayMap = laj.f6685a;
                    arrayMap.put("KEY_FILE_PATH", b2);
                    arrayMap.put("KEY_SAVE_FILE", tt7);
                    e01.f().p(new String[]{b2});
                    long i = oc7.i(uri);
                    if (i <= 0) {
                        kg8.o("OliveSaveFileDbTask", "updateLocalMediaStore, failed with mediaId invalid for uri " + uri, null);
                        z = false;
                    } else {
                        h6n.a aVar2 = new h6n.a();
                        aVar2.f6623a = 0;
                        aVar2.b = 0;
                        aVar2.f = new s7a(longValue, tt7) { // from class: com.oplus.aiunit.vision.p1e

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ long f8313a;
                            public final /* synthetic */ tt7 b;

                            {
                                this.f8313a = r1;
                                this.b = r3;
                            }

                            @Override // com.oplus.aiunit.vision.s7a
                            public final Object convert(Object obj) {
                                Void r4 = (Void) obj;
                                ContentValues contentValues3 = new ContentValues();
                                contentValues3.put("tagflags", Long.valueOf(this.f8313a));
                                contentValues3.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(this.b.t()));
                                return contentValues3;
                            }
                        };
                        aVar2.g = aw.a("media_id = ", i);
                        Integer a2 = new h6n(aVar2).a();
                        Intrinsics.checkNotNull(a2);
                        if (a2.intValue() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    kg8.i("OliveSaveFileDbTask", new a(z), 2);
                    e8k.l(str2, str, b2);
                    mxm.f7372a.getClass();
                    mxm.e(context);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
