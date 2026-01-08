package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.gallery.cobox.systemdependencies.asset.a;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxMetadataExtractor.kt */
@SourceDebugExtension({"SMAP\nCoBoxMetadataExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxMetadataExtractor.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/CoBoxImageMetadataExtractor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
/* loaded from: classes8.dex */
public final class m24 implements kzc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7017a;

    public m24(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7017a = context;
    }

    @Override // com.oplus.aiunit.vision.kzc
    @WorkerThread
    public final void P6(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
    }

    @Override // com.oplus.aiunit.vision.kzc
    public final qyc g5(Uri uri, a aVar) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(aVar, "options");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = zlc.f13047a;
        Context context = this.f7017a;
        linkedHashMap.putAll(zlc.d(context, uri));
        linkedHashMap.putAll(zlc.c(context, uri));
        linkedHashMap.putAll(zlc.b(context, uri));
        linkedHashMap.put("media-type", MediaType.IMAGE);
        linkedHashMap.put("uri", uri);
        return lzc.b(linkedHashMap);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
