package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.co5;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpSearchSyncHelper.kt */
@SourceDebugExtension({"SMAP\nDmpSearchSyncHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpSearchSyncHelper.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/DmpSearchSyncHelper$DmpSyncHandler$getMediaIdFromLocalMedia$1$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,528:1\n37#2,2:529\n*S KotlinDebug\n*F\n+ 1 DmpSearchSyncHelper.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/DmpSearchSyncHelper$DmpSyncHandler$getMediaIdFromLocalMedia$1$1\n*L\n433#1:529,2\n*E\n"})
/* loaded from: classes9.dex */
public final class io5 extends Lambda implements Function1<List<? extends String>, List<? extends String>> {
    final /* synthetic */ HashSet<Long> $mediaIdSet;

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$size = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMediaIdFromLocalMedia size: " + this.$size;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public io5(HashSet<Long> hashSet) {
        super(1);
        this.$mediaIdSet = hashSet;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
        return invoke((List<String>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Throwable] */
    public final List<String> invoke(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "batchFile");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = co5.a.e;
        aVar.g = m65.G(list.size(), "_data");
        aVar.h = (String[]) list.toArray(new String[0]);
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            HashSet<Long> hashSet = this.$mediaIdSet;
            try {
                Cursor cursor3 = cursor2;
                int count = cursor3.getCount();
                th = 0;
                if (count > 0) {
                    kg8.c("DmpSyncHandler", 3, new a(count));
                    int columnIndex = cursor3.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    int columnIndex2 = cursor3.getColumnIndex("is_trashed");
                    int columnIndex3 = cursor3.getColumnIndex("invalid");
                    while (cursor3.moveToNext()) {
                        Long valueOf = columnIndex >= 0 ? Long.valueOf(cursor3.getLong(columnIndex)) : th;
                        Integer valueOf2 = columnIndex2 >= 0 ? Integer.valueOf(cursor3.getInt(columnIndex2)) : th;
                        Integer valueOf3 = columnIndex3 >= 0 ? Integer.valueOf(cursor3.getInt(columnIndex3)) : th;
                        if (!(valueOf == null || valueOf2 == null || valueOf2.intValue() != 0 || valueOf3 == null || valueOf3.intValue() != 0)) {
                            hashSet.add(valueOf);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return CollectionsKt.emptyList();
    }
}
