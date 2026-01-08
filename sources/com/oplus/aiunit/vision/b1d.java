package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import com.oplus.aiunit.vision.r9g;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MixRetrieverCapturing.kt */
/* loaded from: classes9.dex */
public final class b1d implements o5a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2182a;
    public final Uri b;
    public final Handler c;
    public final MediaMetadataRetriever d;
    public qrc e;

    public b1d(Context context, Uri uri, Handler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f2182a = context;
        this.b = uri;
        this.c = handler;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(context, uri);
        this.d = mediaMetadataRetriever;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
        qrc qrc = this.e;
        if (qrc != null) {
            qrc.close();
        }
    }

    @Override // com.oplus.aiunit.vision.o5a
    public final void m8(long j, r9g.a aVar) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(aVar, "onCaptured");
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap frameAtTime = this.d.getFrameAtTime(j, 3);
        Handler handler = this.c;
        if (frameAtTime != null) {
            xn.c(currentTimeMillis, new StringBuilder("capture with MediaMeteDataRetriever, cost time:"), "MixRetrieverCapturing", null);
            if (handler != null) {
                handler.post(new uyb(1, aVar, frameAtTime));
            } else {
                aVar.invoke((r9g.a) frameAtTime);
            }
        } else {
            qrc qrc = new qrc(DecoderType.SOFT);
            kg8.K("MixRetrieverCapturing", "capture with MediaMeteDataRetriever fail, try with MeicamVideoThumbnailDecoder", null);
            this.e = qrc;
            qrc.setDataSource(this.f2182a, this.b);
            dsa c = qrc.c(-1, j);
            if (c == null || (bitmap = c.f) == null) {
                kg8.P("MixRetrieverCapturing", null, new a1d(currentTimeMillis), 2);
                aVar.invoke((r9g.a) null);
                return;
            }
            kg8.i("MixRetrieverCapturing", new z0d(currentTimeMillis), 2);
            if (handler != null) {
                handler.post(new yz4(1, aVar, bitmap));
            } else {
                aVar.invoke((r9g.a) bitmap);
            }
        }
    }
}
