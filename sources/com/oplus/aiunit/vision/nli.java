package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.recyclebinpage.fileoperation.FileOperationType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleOperation.kt */
@SourceDebugExtension({"SMAP\nRecycleOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$restoreRecycledFiles$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n1855#2,2:375\n1855#2,2:377\n1#3:379\n*S KotlinDebug\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$restoreRecycledFiles$1$1\n*L\n223#1:375,2\n230#1:377,2\n*E\n"})
/* loaded from: classes10.dex */
public final class nli extends Lambda implements Function1<List<? extends wli>, List<? extends wli>> {
    final /* synthetic */ Context $context;
    final /* synthetic */ naa $fileOperator;
    final /* synthetic */ boolean $isRetryRestore;
    final /* synthetic */ FileOperationType $operationType;
    final /* synthetic */ HashMap<String, Long> $resultMap;
    final /* synthetic */ uli this$0;

    /* compiled from: RecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<? extends wli>, Unit> {
        final /* synthetic */ ArrayList<wli> $resultList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<wli> arrayList) {
            super(1);
            this.$resultList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends wli> list) {
            invoke((List<wli>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<wli> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.$resultList.addAll(list);
        }
    }

    /* compiled from: RecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ oz1[] $mediaResult;
        final /* synthetic */ ArrayList<l55<?>> $operations;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList<l55<?>> arrayList, oz1[] oz1Arr) {
            super(0);
            this.$operations = arrayList;
            this.$mediaResult = oz1Arr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("restoreRecycledFiles:count=");
            u4c.b(this.$operations, sb, "->");
            sb.append(this.$mediaResult.length);
            return sb.toString();
        }
    }

    /* compiled from: RecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreRecycledFiles:retryRestore";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nli(naa naa, Context context, FileOperationType fileOperationType, boolean z, HashMap<String, Long> hashMap, uli uli) {
        super(1);
        this.$fileOperator = naa;
        this.$context = context;
        this.$operationType = fileOperationType;
        this.$isRetryRestore = z;
        this.$resultMap = hashMap;
        this.this$0 = uli;
    }

    public static final void invoke$lambda$9$lambda$8$lambda$7(ArrayList arrayList, wli wli, ArrayList arrayList2, String str, Uri uri) {
        Intrinsics.checkNotNullParameter(arrayList, "$operations");
        Intrinsics.checkNotNullParameter(wli, "$it");
        Intrinsics.checkNotNullParameter(arrayList2, "$restoreFailList");
        long i = oc7.i(uri);
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(i));
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.g = "_id = " + wli.c;
        aVar.f = new mli(contentValues, 0);
        arrayList.add(new h6n(aVar));
        String str2 = wli.f11752a;
        String str3 = wli.b;
        int i2 = wli.c;
        int i3 = (int) i;
        int i4 = wli.e;
        ContentValues contentValues2 = wli.f;
        if (contentValues2 != null) {
            contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(i));
            Unit unit = Unit.INSTANCE;
        } else {
            contentValues2 = null;
        }
        arrayList2.add(new wli(str2, str3, i2, i3, i4, contentValues2, FileOperationType.MEDIASTORE, wli.i));
    }

    public static final ContentValues invoke$lambda$9$lambda$8$lambda$7$lambda$4(ContentValues contentValues, Void r1) {
        Intrinsics.checkNotNullParameter(contentValues, "$cvs");
        return contentValues;
    }

    public final List<wli> invoke(List<wli> list) {
        ContentValues contentValues;
        ArrayList a2 = k90.a(list, "batchList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        naa naa = this.$fileOperator;
        if (naa != null) {
            naa.b(this.$context, list, new a(arrayList2));
        } else {
            for (wli wli : list) {
                wli.h = true;
            }
            arrayList2.addAll(list);
        }
        ArrayList arrayList3 = new ArrayList();
        HashMap<String, Long> hashMap = this.$resultMap;
        Context context = this.$context;
        for (wli wli2 : list) {
            if (wli2.h) {
                ContentValues contentValues2 = wli2.f;
                if (contentValues2 == null) {
                    kg8.G(3, "RecycleMediaEntry", "buildRestoreContentValues, recycledCv is null, return empty");
                    contentValues = new ContentValues();
                } else {
                    contentValues = new ContentValues();
                    String asString = contentValues2.getAsString("_original_data");
                    ali.c("_data", asString, contentValues);
                    ali.c("relative_path", com.oplus.gallery.standard_lib.file.utils.a.t(asString, true), contentValues);
                    ali.c(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.m(asString), contentValues);
                    ali.c(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.h(asString), contentValues);
                    Integer d = com.oplus.gallery.standard_lib.file.utils.a.d(asString);
                    if (d != null) {
                        ali.b("bucket_id", d.intValue(), contentValues);
                    }
                    ali.c("is_trashed", String.valueOf(0), contentValues);
                    ali.c("operation_time", String.valueOf(System.currentTimeMillis()), contentValues);
                    ali.b("date_recycled", 0, contentValues);
                    Integer asInteger = contentValues2.getAsInteger("invalid");
                    if (asInteger != null) {
                        ali.b("invalid", asInteger.intValue(), contentValues);
                    }
                }
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = "_id = " + wli2.c;
                aVar.f = new ojb(1, contentValues);
                a2.add(new h6n(aVar));
                String str = wli2.b;
                if (str != null) {
                    hashMap.put(str, Long.valueOf((long) wli2.d));
                    arrayList.add(str);
                }
            } else {
                String str2 = wli2.f11752a;
                if (str2 != null && j5i.a(str2)) {
                    MediaStoreScannerHelper.h(context, str2, true, new yc9(1, a2, wli2, arrayList3));
                }
            }
        }
        if (!a2.isEmpty()) {
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b(a2);
            kg8.c("RecycleOperation", 3, new b(a2, new nz1(aVar2).a()));
            if (this.$operationType == FileOperationType.FUSE) {
                MediaStoreScannerHelper.e(this.$context, arrayList, false, null);
            }
        }
        if (!this.$isRetryRestore && (!arrayList3.isEmpty())) {
            kg8.c("RecycleOperation", 3, c.INSTANCE);
            this.$resultMap.putAll(this.this$0.d(this.$context, arrayList3, true));
        }
        return CollectionsKt.emptyList();
    }

    public static final ContentValues invoke$lambda$9$lambda$2(ContentValues contentValues, Void r1) {
        return contentValues;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends wli> invoke(List<? extends wli> list) {
        return invoke((List<wli>) list);
    }
}
