package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxMetadataExtractor.kt */
@SourceDebugExtension({"SMAP\nCoBoxMetadataExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxMetadataExtractor.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/CoBoxLivePhotoMetadataExtractor\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n41#2,5:223\n1#3:228\n1271#4,2:229\n1285#4,4:231\n*S KotlinDebug\n*F\n+ 1 CoBoxMetadataExtractor.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/CoBoxLivePhotoMetadataExtractor\n*L\n80#1:223,5\n131#1:229,2\n131#1:231,4\n*E\n"})
/* loaded from: classes8.dex */
public final class t24 implements kzc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10185a;

    public t24(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10185a = context;
    }

    @Override // com.oplus.aiunit.vision.kzc
    @WorkerThread
    public final void P6(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
        if (r2.equals("content") != false) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006d, code lost:
        if (r2.equals(com.oplus.dmp.sdk.BusinessConstants.AI_RECALL_RESOURCE_FILE) != false) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0074, code lost:
        if (r2.equals("") != false) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0076, code lost:
        r4 = com.oplus.aiunit.vision.gv0.d(r12, r17);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "create(...)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ef, code lost:
        if (r8.equals("content") != false) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0121, code lost:
        if (r5 != null) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x013f, code lost:
        if (r8.equals(com.oplus.dmp.sdk.BusinessConstants.AI_RECALL_RESOURCE_FILE) != false) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0141, code lost:
        r5 = r12.getContentResolver().openFileDescriptor(r17, com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ.getMode());
     */
    @Override // com.oplus.aiunit.vision.kzc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qyc g5(android.net.Uri r17, com.oplus.gallery.cobox.systemdependencies.asset.a r18) {
        /*
        // Method dump skipped, instructions count: 501
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t24.g5(android.net.Uri, com.oplus.gallery.cobox.systemdependencies.asset.a):com.oplus.aiunit.vision.qyc");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
