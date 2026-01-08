package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.gallery.framework.abilities.ocloudsync.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataBackupErrorProcessor.kt */
@SourceDebugExtension({"SMAP\nMetadataBackupErrorProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataBackupErrorProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupErrorProcessor$batchGetMetadataByRecordId$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n1603#2,9:389\n1855#2:398\n1856#2:400\n1612#2:401\n1549#2:403\n1620#2,3:404\n1#3:399\n1#3:402\n*S KotlinDebug\n*F\n+ 1 MetadataBackupErrorProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupErrorProcessor$batchGetMetadataByRecordId$1\n*L\n179#1:389,9\n179#1:398\n179#1:400\n179#1:401\n182#1:403\n182#1:404,3\n179#1:399\n*E\n"})
/* loaded from: classes9.dex */
public final class uyc extends mz1<String> {
    public final /* synthetic */ tyc d;
    public final /* synthetic */ List<String> e;
    public final /* synthetic */ ArrayList<ykc> f;
    public final /* synthetic */ ArrayList<String> g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uyc(ArrayList arrayList, tyc tyc, List list, ArrayList arrayList2, ArrayList arrayList3) {
        super(arrayList, 100);
        this.d = tyc;
        this.e = list;
        this.f = arrayList2;
        this.g = arrayList3;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        lnl lnl;
        List<?> list2;
        Integer num;
        List<?> list3;
        ykc ykc;
        Intrinsics.checkNotNullParameter(list, "items");
        this.d.getClass();
        if (list.isEmpty()) {
            lnl = new lnl(true, 0);
        } else {
            jnl jnl = new jnl();
            a.a().getMetaDataList("albumMetadata", "albumMetadata", CloudDataType.PRIVATE, list, new z3b(jnl));
            lnl = jnl.b(180000);
        }
        mii<?> mii = lnl.f;
        if (mii != null) {
            list2 = mii.b;
        } else {
            list2 = null;
        }
        StringBuilder sb = new StringBuilder("batchGetMetadataByRecordId, processOneBatch, process=");
        nd5.a(list, sb, ",isSuccess=");
        sb.append(lnl.b);
        sb.append(",success=");
        if (list2 != null) {
            num = Integer.valueOf(list2.size());
        } else {
            num = null;
        }
        yn.c(sb, num, "MetadataBackupErrorProcessor", null);
        if (!lnl.b) {
            kg8.e("MetadataBackupErrorProcessor", "batchGetMetadataByRecordId, processOneBatch, failed", null);
            this.c = true;
            return CollectionsKt.emptyList();
        }
        mii<?> mii2 = lnl.f;
        if (!(mii2 == null || (list3 = mii2.b) == null)) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                wn wnVar = (wn) it.next();
                if (wnVar instanceof ykc) {
                    ykc = (ykc) wnVar;
                } else {
                    ykc = null;
                }
                if (ykc != null) {
                    arrayList.add(ykc);
                }
            }
            this.f.addAll(arrayList);
        }
        if (list2 != null) {
            List<?> list4 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((wn) it2.next()).getSysRecordId());
            }
            Set set = CollectionsKt___CollectionsKt.subtract(list, CollectionsKt.toSet(arrayList2));
            if (set != null) {
                this.g.addAll(set);
            }
        }
        this.e.removeAll(list);
        return CollectionsKt.emptyList();
    }
}
