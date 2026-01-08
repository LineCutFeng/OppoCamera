package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaExtractor;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.gallery.cobox.systemdependencies.asset.a;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxMetadataExtractor.kt */
/* loaded from: classes8.dex */
public final class s44 implements kzc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9755a;

    public s44(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9755a = context;
    }

    @Override // com.oplus.aiunit.vision.kzc
    @WorkerThread
    public final void P6(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
    }

    @Override // com.oplus.aiunit.vision.kzc
    public final qyc g5(Uri uri, a aVar) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(aVar, "options");
        List<String> list = zlc.f13047a;
        Context context = this.f9755a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            Result.Companion companion = Result.Companion;
            mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            zlc.f(mediaExtractor, linkedHashMap2);
            linkedHashMap = Result.m99constructorimpl(linkedHashMap2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            linkedHashMap = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(linkedHashMap);
        if (r2 != null) {
            cj.g("MediaMetaDataExt", null, new amc(r2));
        }
        mediaExtractor.release();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (Result.m105isFailureimpl(linkedHashMap)) {
            linkedHashMap = linkedHashMap3;
        }
        Map map = (Map) linkedHashMap;
        map.put("media-type", MediaType.VIDEO);
        map.put("uri", uri);
        return lzc.b(map);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
