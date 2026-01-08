package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
@SourceDebugExtension({"SMAP\nMediaTrashedAbnormalDataProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaTrashedAbnormalDataProcessor.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/MediaTrashedAbnormalDataProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,387:1\n1549#2:388\n1620#2,3:389\n*S KotlinDebug\n*F\n+ 1 MediaTrashedAbnormalDataProcessor.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/MediaTrashedAbnormalDataProcessor\n*L\n101#1:388\n101#1:389,3\n*E\n"})
/* loaded from: classes10.dex */
public final class roc implements b2a {

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$time, new StringBuilder("getAllLocalRecycleDataCursor cost time = "));
        }
    }

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $bundle;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bundle bundle) {
            super(0);
            this.$bundle = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBundle bundle = " + this.$bundle;
        }
    }

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "enter refreshRecycledBin";
        }
    }

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$time, new StringBuilder("updateRecycleData cost time = "));
        }
    }

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateRecycleData, error: " + this.$it;
        }
    }

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ oz1[] $mediaResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(oz1[] oz1Arr) {
            super(0);
            this.$mediaResult = oz1Arr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateRecycleData: mediaResult: size = " + this.$mediaResult.length;
        }
    }

    public static Cursor b() {
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID, "_data"};
        aVar.g = "(" + m65.w("local_media") + " AND (invalid IN (0,4))) AND media_id > 0 ";
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        kg8.c("MediaTrashedAbnormalDataProcessor", 3, new a(currentTimeMillis));
        return cursor;
    }

    public static Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-match-trashed", 1);
        bundle.putString("android:query-arg-sql-selection", "media_type IN ( ?, ?) AND (is_trashed = ?) ");
        bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"1", "3", "1"});
        bundle.putInt("android:query-arg-match-pending", 1);
        kg8.c("MediaTrashedAbnormalDataProcessor", 3, new b(bundle));
        return bundle;
    }

    public static Cursor d() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID};
        aVar.g = "is_recycle_data_updated = 0 AND " + m65.A(true);
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    public static void e(Cursor cursor) {
        boolean z;
        if (cursor.getCount() >= 0) {
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                String string = cursor.getString(0);
                String a2 = tad.a(cursor.getString(1));
                ContentValues contentValues = new ContentValues();
                int columnIndex = cursor.getColumnIndex("_camera_quick_uri");
                if (columnIndex >= 0) {
                    String string2 = cursor.getString(columnIndex);
                    if (string2 == null || string2.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                    }
                }
                contentValues.put("_data", a2);
                contentValues.put("is_recycle_data_updated", (Integer) 1);
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.e.put("no-notify", "1");
                aVar.g = "( media_id  =  " + string + " ) AND  ( is_trashed  =  1 )";
                aVar.f = new s7a(contentValues) { // from class: com.oplus.aiunit.vision.moc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ ContentValues f7262a;

                    {
                        this.f7262a = r1;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj) {
                        Void r1 = (Void) obj;
                        ContentValues contentValues2 = this.f7262a;
                        Intrinsics.checkNotNullParameter(contentValues2, "$values");
                        return contentValues2;
                    }
                };
                arrayList.add(new h6n(aVar));
            }
            if (!arrayList.isEmpty()) {
                nz1.a aVar2 = new nz1.a();
                aVar2.f6623a = 0;
                aVar2.b(arrayList);
                oz1[] a3 = new nz1(aVar2).a();
                u7n.b(null, 0, 0);
                kg8.c("MediaTrashedAbnormalDataProcessor", 3, new f(a3));
            }
        }
    }

    public static void f(ArrayList arrayList) {
        Object obj;
        String[] strArr;
        if (!arrayList.isEmpty()) {
            Intrinsics.checkNotNullParameter(arrayList, "mediaList");
            Bundle bundle = new Bundle();
            String G = m65.G(arrayList.size(), "_id");
            String[] C = m65.C(arrayList);
            bundle.putInt("android:query-arg-match-trashed", 1);
            bundle.putString("android:query-arg-sql-selection", G);
            bundle.putStringArray("android:query-arg-sql-selection-args", C);
            try {
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                if (bq4.e("is_support_media_store_camera_quick_uri", false, 6)) {
                    strArr = new String[]{"_id", "_data", "_camera_quick_uri"};
                } else {
                    strArr = new String[]{"_id", "_data"};
                }
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Cursor query = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), strArr, bundle, null);
                if (query != null) {
                    Cursor cursor = query;
                    e(cursor);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                }
                kg8.c("MediaTrashedAbnormalDataProcessor", 3, new d(currentTimeMillis));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.c("MediaTrashedAbnormalDataProcessor", 3, new e(r1));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.b2a
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.c("MediaTrashedAbnormalDataProcessor", 3, c.INSTANCE);
        new Handler().postDelayed(new qf8(1, this, context), 1000);
    }
}
