package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.recyclebinpage.fileoperation.FileOperationType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleOperation.kt */
@SourceDebugExtension({"SMAP\nRecycleOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n215#2,2:375\n215#2,2:382\n215#2,2:384\n1855#3,2:377\n1855#3,2:380\n1#4:379\n*S KotlinDebug\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation\n*L\n57#1:375,2\n213#1:382,2\n310#1:384,2\n107#1:377,2\n161#1:380,2\n*E\n"})
/* loaded from: classes10.dex */
public final class uli {
    public static LinkedHashMap a(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wli wli = (wli) it.next();
            ((List) linkedHashMap.computeIfAbsent(wli.g, new s3h(gli.INSTANCE, 2))).add(wli);
        }
        return linkedHashMap;
    }

    public final int[] b(Context context, ArrayList arrayList) {
        naa naa;
        naa naa2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "recycleOperationEntryList");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        for (Map.Entry entry : a(arrayList).entrySet()) {
            FileOperationType fileOperationType = (FileOperationType) entry.getKey();
            List list = (List) entry.getValue();
            Intrinsics.checkNotNullParameter(fileOperationType, "operationType");
            int i = maa.f7095a[fileOperationType.ordinal()];
            if (i == 1) {
                naa2 = new fv7();
            } else if (i != 2) {
                naa = null;
                long currentTimeMillis = System.currentTimeMillis();
                hli hli = new hli(intRef, this, naa, context, intRef2);
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(hli, "onBatch");
                new lz1(list, 100, hli).a();
                kg8.c("RecycleOperation", 3, new ili(currentTimeMillis));
            } else {
                naa2 = new iv7();
            }
            naa = naa2;
            long currentTimeMillis = System.currentTimeMillis();
            hli hli = new hli(intRef, this, naa, context, intRef2);
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(hli, "onBatch");
            new lz1(list, 100, hli).a();
            kg8.c("RecycleOperation", 3, new ili(currentTimeMillis));
        }
        if (intRef.element > 0 || intRef2.element > 0) {
            u7n.b(null, 0, 0);
        }
        return new int[]{intRef2.element, arrayList.size() - intRef2.element};
    }

    public final ArrayList c(Context context, ArrayList arrayList, boolean z) {
        naa naa;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "recycleOperationEntryList");
        long currentTimeMillis = System.currentTimeMillis();
        int size = arrayList.size();
        Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList2 = new ArrayList();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        Iterator it = a(arrayList).entrySet().iterator();
        while (true) {
            naa naa2 = null;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                FileOperationType fileOperationType = (FileOperationType) entry.getKey();
                List list = (List) entry.getValue();
                Intrinsics.checkNotNullParameter(fileOperationType, "operationType");
                int i = maa.f7095a[fileOperationType.ordinal()];
                if (i == 1) {
                    naa = new fv7();
                } else if (i != 2) {
                    jli jli = new jli(naa2, context, this, arrayList2, intRef2, intRef3, intRef, z);
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(jli, "onBatch");
                    new lz1(list, 100, jli).a();
                    kom.b.b("2006010006", "2006010", new DcsSingleTrackTemplate(), false, new Function1(intRef2.element, intRef3.element) { // from class: com.oplus.aiunit.vision.emm

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ int f3760a;
                        public final /* synthetic */ int b;

                        {
                            this.f3760a = r1;
                            this.b = r2;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            SingleTrack singleTrack = (SingleTrack) obj;
                            int i2 = this.f3760a;
                            singleTrack.putProperty("media_store_delete_failed_image_count", Integer.valueOf(i2));
                            int i3 = this.b;
                            singleTrack.putProperty("media_store_delete_failed_video_count", Integer.valueOf(i3));
                            singleTrack.putProperty("media_store_delete_failed_count", Integer.valueOf(i2 + i3));
                            singleTrack.save();
                            kg8.d("TrackDeleteExceptionHelper", "onDeleteRecycleByMediaStoreFailedCount, imageCount = " + i2 + ",videoCount = " + i3);
                            return null;
                        }
                    });
                    kg8.H("RecycleOperation", 3, new kli(size, intRef, currentTimeMillis));
                    intRef3 = intRef3;
                    size = size;
                    arrayList2 = arrayList2;
                } else {
                    naa = new iv7();
                }
                naa2 = naa;
                jli jli = new jli(naa2, context, this, arrayList2, intRef2, intRef3, intRef, z);
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(jli, "onBatch");
                new lz1(list, 100, jli).a();
                kom.b.b("2006010006", "2006010", new DcsSingleTrackTemplate(), false, new Function1(intRef2.element, intRef3.element) { // from class: com.oplus.aiunit.vision.emm

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f3760a;
                    public final /* synthetic */ int b;

                    {
                        this.f3760a = r1;
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        SingleTrack singleTrack = (SingleTrack) obj;
                        int i2 = this.f3760a;
                        singleTrack.putProperty("media_store_delete_failed_image_count", Integer.valueOf(i2));
                        int i3 = this.b;
                        singleTrack.putProperty("media_store_delete_failed_video_count", Integer.valueOf(i3));
                        singleTrack.putProperty("media_store_delete_failed_count", Integer.valueOf(i2 + i3));
                        singleTrack.save();
                        kg8.d("TrackDeleteExceptionHelper", "onDeleteRecycleByMediaStoreFailedCount, imageCount = " + i2 + ",videoCount = " + i3);
                        return null;
                    }
                });
                kg8.H("RecycleOperation", 3, new kli(size, intRef, currentTimeMillis));
                intRef3 = intRef3;
                size = size;
                arrayList2 = arrayList2;
            } else {
                u7n.b(null, 0, 0);
                return arrayList2;
            }
        }
    }

    public final HashMap d(Context context, ArrayList arrayList, boolean z) {
        naa naa;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "recycleOperationEntryList");
        HashMap hashMap = new HashMap();
        long currentTimeMillis = System.currentTimeMillis();
        for (Map.Entry entry : a(arrayList).entrySet()) {
            FileOperationType fileOperationType = (FileOperationType) entry.getKey();
            List list = (List) entry.getValue();
            Intrinsics.checkNotNullParameter(fileOperationType, "operationType");
            int i = maa.f7095a[fileOperationType.ordinal()];
            if (i == 1) {
                naa = new fv7();
            } else if (i != 2) {
                naa = null;
            } else {
                naa = new iv7();
            }
            nli nli = new nli(naa, context, fileOperationType, z, hashMap, this);
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(nli, "onBatch");
            new lz1(list, 100, nli).a();
        }
        kg8.c("RecycleOperation", 3, new oli(arrayList, hashMap, currentTimeMillis));
        return hashMap;
    }
}
