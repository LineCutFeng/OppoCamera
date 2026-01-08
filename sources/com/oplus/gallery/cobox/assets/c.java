package com.oplus.gallery.cobox.assets;

import android.net.Uri;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.xa8;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.z71;
import com.oplus.aiunit.vision.zfb;
import com.oplus.aiunit.vision.zhc;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.CoBoxException;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: MediaAsset.kt */
/* loaded from: classes8.dex */
public final class c extends zhc {
    public static final /* synthetic */ KProperty<Object>[] k = {it1.a(c.class, "videoFrameProvider", "getVideoFrameProvider()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(c.class, "watermarkFrameProvider", "getWatermarkFrameProvider()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0)};
    public final Uri g;
    public final com.oplus.gallery.cobox.systemdependencies.asset.a h;
    public final yfb i = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.c.a
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((c) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb j = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.c.b
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((c) this.receiver).k(xa8, xa82);
        }
    });

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Uri uri, qyc qyc, com.oplus.gallery.cobox.systemdependencies.asset.a aVar) {
        super(uri, qyc, aVar, MediaType.IMAGE);
        Intrinsics.checkNotNullParameter(uri, "content");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(aVar, "options");
        this.g = uri;
        this.h = aVar;
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 c() {
        return (xa8) this.i.getValue(this, k[0]);
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 d() {
        return (xa8) this.j.getValue(this, k[1]);
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final Uri getContent() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final qyc getMetadata() {
        qyc metadata;
        xa8 c = c();
        if (c == null || (metadata = c.getMetadata()) == null) {
            return this.f13004a;
        }
        return metadata;
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final com.oplus.gallery.cobox.systemdependencies.asset.a getOptions() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public final b i(z71 z71) {
        CoBoxException coBoxException;
        Intrinsics.checkNotNullParameter(z71, Constants.METHOD_CALLBACK);
        Uri uri = this.g;
        ContentType contentType = ContentType.IMAGE;
        Object r5 = z71.invoke(this, uri, contentType).m108unboximpl();
        if (Result.m106isSuccessimpl(r5)) {
            KProperty<?> kProperty = k[0];
            this.i.setValue(this, kProperty, (xa8) r5);
        }
        Throwable r52 = Result.m102exceptionOrNullimpl(r5);
        if (r52 != null) {
            if (r52 instanceof CoBoxException) {
                coBoxException = (CoBoxException) r52;
            } else {
                coBoxException = null;
            }
            if (coBoxException != null) {
                return d.a(coBoxException, contentType);
            }
            return new b.d(contentType);
        }
        this.e = true;
        e();
        return b.g.f13761a;
    }
}
