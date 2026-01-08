package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mcf;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCloudSyncViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoCloudSyncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCloudSyncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/cloudsync/PhotoCloudSyncViewModel$AutoDownloadHelper$cancelAutoDownload$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,356:1\n215#2,2:357\n*S KotlinDebug\n*F\n+ 1 PhotoCloudSyncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/cloudsync/PhotoCloudSyncViewModel$AutoDownloadHelper$cancelAutoDownload$1\n*L\n344#1:357,2\n*E\n"})
/* loaded from: classes7.dex */
public final class kcf extends Lambda implements Function0<Unit> {
    final /* synthetic */ mcf.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kcf(mcf.a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        mcf.a aVar = this.this$0;
        for (Map.Entry<fue, Integer> entry : aVar.d.entrySet()) {
            kg8.e("PhotoCloudSyncViewModel.AutoDownloadHelper", "[cancelAutoDownload]: " + entry.getKey(), null);
            aVar.b.c1(entry.getValue().intValue());
        }
        this.this$0.d.clear();
    }
}
