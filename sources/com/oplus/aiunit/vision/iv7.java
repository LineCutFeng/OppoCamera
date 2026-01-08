package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.nli;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FileOperationByMediaStore.kt */
@SourceDebugExtension({"SMAP\nFileOperationByMediaStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileOperationByMediaStore.kt\ncom/oplus/gallery/recyclebinpage/fileoperation/FileOperationByMediaStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,339:1\n1855#2,2:340\n1855#2,2:355\n1855#2,2:357\n1#3:342\n526#4:343\n511#4,6:344\n215#5,2:350\n13374#6,3:352\n*S KotlinDebug\n*F\n+ 1 FileOperationByMediaStore.kt\ncom/oplus/gallery/recyclebinpage/fileoperation/FileOperationByMediaStore\n*L\n58#1:340,2\n233#1:355,2\n280#1:357,2\n137#1:343\n137#1:344,6\n139#1:350,2\n213#1:352,3\n*E\n"})
/* loaded from: classes10.dex */
public final class iv7 implements naa {

    /* compiled from: FileOperationByMediaStore.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteRecycledFile, media <= 0 , return false";
        }
    }

    /* compiled from: FileOperationByMediaStore.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<ContentProviderOperation> $operations;
        final /* synthetic */ ContentProviderResult[] $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList<ContentProviderOperation> arrayList, ContentProviderResult[] contentProviderResultArr, long j) {
            super(0);
            this.$operations = arrayList;
            this.$result = contentProviderResultArr;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("deleteRecycledFileBatch:size=");
            u4c.b(this.$operations, sb, "->");
            sb.append(this.$result.length);
            sb.append(",cost=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: FileOperationByMediaStore.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteRecycledFile, fail, " + this.$it;
        }
    }

    /* compiled from: FileOperationByMediaStore.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setOperationResult, all fail";
        }
    }

    public static void d(ContentProviderResult[] contentProviderResultArr, List list) {
        boolean z;
        boolean z2;
        if (contentProviderResultArr == null || contentProviderResultArr.length != list.size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int length = contentProviderResultArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                ContentProviderResult contentProviderResult = contentProviderResultArr[i];
                int i3 = i2 + 1;
                wli wli = (wli) list.get(i2);
                Integer num = contentProviderResult.count;
                if (num != null) {
                    Intrinsics.checkNotNull(num);
                    if (num.intValue() > 0) {
                        z2 = true;
                        wli.h = z2;
                        i++;
                        i2 = i3;
                    }
                }
                z2 = false;
                wli.h = z2;
                i++;
                i2 = i3;
            }
            return;
        }
        kg8.H("FileOperationByMediaStore", 3, d.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.naa
    public final void a(Context context, List<wli> list, Function1<? super List<wli>, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "recycleOperationEntryList");
        Intrinsics.checkNotNullParameter(function1, "onComplete");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        for (wli wli : list) {
            if (wli.d <= 0) {
                kg8.H("FileOperationByMediaStore", 3, a.INSTANCE);
            } else {
                arrayList2.add(wli);
                arrayList.add(ContentProviderOperation.newDelete(ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), (long) wli.d)).withExceptionAllowed(true).build());
            }
        }
        if (!arrayList.isEmpty()) {
            try {
                Result.Companion companion = Result.Companion;
                ContentProviderResult[] applyBatch = context.getContentResolver().applyBatch("media", arrayList);
                Intrinsics.checkNotNullExpressionValue(applyBatch, "applyBatch(...)");
                d(applyBatch, arrayList2);
                kg8.H("FileOperationByMediaStore", 3, new b(arrayList, applyBatch, currentTimeMillis));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 != null) {
                kg8.s("FileOperationByMediaStore", 3, null, new c(r10), 4);
            }
        }
        function1.invoke(list);
    }

    @Override // com.oplus.aiunit.vision.naa
    public final void b(Context context, List list, nli.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "recycleOperationEntryList");
        Intrinsics.checkNotNullParameter(aVar, "onComplete");
        if (list.isEmpty()) {
            aVar.invoke((nli.a) list);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wli wli = (wli) it.next();
            ContentValues contentValues = wli.f;
            if (contentValues != null) {
                Integer asInteger = contentValues.getAsInteger(GalleryOpenProvider.COLUMN_MEDIA_ID);
                Intrinsics.checkNotNull(asInteger);
                if (asInteger.intValue() <= 0) {
                    kg8.H("FileOperationByMediaStore", 3, lv7.INSTANCE);
                } else {
                    arrayList2.add(wli);
                    String asString = contentValues.getAsString(GalleryOpenProvider.COLUMN_VOLUME_NAME);
                    Integer asInteger2 = contentValues.getAsInteger("media_type");
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_trashed", (Integer) 0);
                    if (kr7.c(wli.i, contentValues.getAsString("_data")) && bq4.e("is_support_media_store_camera_quick_uri", false, 6)) {
                        contentValues2.put("_camera_quick_uri", "");
                    }
                    String valueOf = String.valueOf(asInteger);
                    Intrinsics.checkNotNull(asInteger2);
                    arrayList.add(ContentProviderOperation.newUpdate(wnc.k(asInteger2.intValue(), valueOf, asString)).withValues(contentValues2).withExceptionAllowed(true).build());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ContentProviderResult[] applyBatch = context.getContentResolver().applyBatch("media", arrayList);
            Intrinsics.checkNotNullExpressionValue(applyBatch, "applyBatch(...)");
            d(applyBatch, arrayList2);
            kg8.c("FileOperationByMediaStore", 3, new mv7(arrayList, applyBatch, currentTimeMillis));
        }
        aVar.invoke((nli.a) list);
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x02a2  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x01df A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01ae A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02b0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01f3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x017f A[Catch: all -> 0x0198, TryCatch #0 {all -> 0x0198, blocks: (B:32:0x0146, B:33:0x0149, B:35:0x014f, B:37:0x0163, B:39:0x0169, B:46:0x0177, B:48:0x017f, B:51:0x0185, B:54:0x018e, B:55:0x0191), top: B:112:0x0146 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0182  */
    @Override // com.oplus.aiunit.vision.naa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.content.Context r23, java.util.List r24, com.oplus.aiunit.vision.hli.a r25) {
        /*
        // Method dump skipped, instructions count: 721
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iv7.c(android.content.Context, java.util.List, com.oplus.aiunit.vision.hli$a):void");
    }
}
