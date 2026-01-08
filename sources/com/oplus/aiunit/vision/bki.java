package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleBinAutoCleaner.kt */
@SourceDebugExtension({"SMAP\nRecycleBinAutoCleaner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleBinAutoCleaner.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/RecycleBinAutoCleaner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,342:1\n1855#2,2:343\n1855#2,2:345\n215#3,2:347\n*S KotlinDebug\n*F\n+ 1 RecycleBinAutoCleaner.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/RecycleBinAutoCleaner\n*L\n64#1:343,2\n95#1:345,2\n100#1:347,2\n*E\n"})
/* loaded from: classes10.dex */
public final class bki {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<b2a> f2410a = CollectionsKt.arrayListOf(new roc(), new ek5());

    /* compiled from: RecycleBinAutoCleaner.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final Object f2411a = new Object();
        public static final String[] b = {"_id", "media_type", GalleryOpenProvider.COLUMN_VOLUME_NAME};

        public static void a(ArrayList arrayList, ArrayList arrayList2, ContentResolver contentResolver) {
            if (!arrayList.isEmpty()) {
                while (arrayList.size() > 0) {
                    ArrayList<ContentProviderOperation> arrayList3 = new ArrayList<>();
                    ArrayList arrayList4 = new ArrayList();
                    if (arrayList.size() >= 100) {
                        arrayList3.addAll(arrayList.subList(0, 100));
                        arrayList4.addAll(arrayList2.subList(0, 100));
                    } else {
                        arrayList3.addAll(arrayList);
                        arrayList4.addAll(arrayList2);
                    }
                    arrayList.removeAll(arrayList3);
                    arrayList2.removeAll(arrayList4);
                    ContentProviderResult[] applyBatch = contentResolver.applyBatch("media", arrayList3);
                    Intrinsics.checkNotNullExpressionValue(applyBatch, "applyBatch(...)");
                    int length = applyBatch.length;
                }
            }
        }

        @RequiresApi(30)
        public static Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putInt("android:query-arg-match-trashed", 1);
            bundle.putString("android:query-arg-sql-selection", "media_type IN ( ?, ?) AND (is_trashed = ?) AND date_expires < ?");
            bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"1", "3", "1", String.valueOf(System.currentTimeMillis() / ((long) 1000))});
            kg8.K("DeleteMediaStoreExpiredFile", "getDeleteMediaStoreExpiredFileBundle currentTimeMillis = " + System.currentTimeMillis() + ".bundle = " + bundle, null);
            return bundle;
        }

        public static void c() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            r8j.k(context, null, "PREF_LAST_Delete_Media_Store_Expired_File_KEY", System.currentTimeMillis());
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:135:0x0368
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static void a(android.content.Context r31) {
        /*
        // Method dump skipped, instructions count: 2170
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bki.a(android.content.Context):void");
    }
}
