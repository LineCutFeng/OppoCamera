package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncTrackHelper.kt */
@SourceDebugExtension({"SMAP\nCloudSyncTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncTrackHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper$convertPathListToMediaCount$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1527:1\n37#2,2:1528\n*S KotlinDebug\n*F\n+ 1 CloudSyncTrackHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper$convertPathListToMediaCount$1\n*L\n616#1:1528,2\n*E\n"})
/* loaded from: classes9.dex */
public final class iu3 extends mz1<String> {
    public final /* synthetic */ Ref.IntRef d;
    public final /* synthetic */ Ref.IntRef e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iu3(List<String> list, Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(list, 999);
        this.d = intRef;
        this.e = intRef2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 2;
        aVar.f = m65.k();
        aVar.g = "(local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2) AND " + m65.G(list.size(), "_data");
        aVar.h = (String[]) list.toArray(new String[0]);
        aVar.i = "media_type";
        aVar.m = new iw4();
        int[] iArr = (int[]) aVar.b().a();
        if (iArr != null) {
            this.d.element += iArr[1];
            this.e.element += iArr[2];
        }
        return CollectionsKt.emptyList();
    }
}
