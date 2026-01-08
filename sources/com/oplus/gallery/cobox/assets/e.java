package com.oplus.gallery.cobox.assets;

import android.net.Uri;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.p71;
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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: MediaAsset.kt */
/* loaded from: classes8.dex */
public final class e extends zhc {
    public static final /* synthetic */ KProperty<Object>[] m = {it1.a(e.class, "audioFrameProvider", "getAudioFrameProvider()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(e.class, "videoFrameProvider", "getVideoFrameProvider()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(e.class, "watermarkFrameProvider", "getWatermarkFrameProvider()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0)};
    public final Uri g;
    public final com.oplus.gallery.cobox.systemdependencies.asset.a h;
    public final yfb i = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.e.b
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((e) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb j = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.e.c
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((e) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb k = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.e.d
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((e) this.receiver).k(xa8, xa82);
        }
    });
    public final Lazy l;

    /* compiled from: MediaAsset.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<p71> {
        final /* synthetic */ qyc $metadata;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qyc qyc) {
            super(0);
            this.$metadata = qyc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final p71 invoke() {
            return new p71(this.$metadata);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Uri uri, qyc qyc, com.oplus.gallery.cobox.systemdependencies.asset.a aVar) {
        super(uri, qyc, aVar, MediaType.VIDEO);
        Intrinsics.checkNotNullParameter(uri, "content");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(aVar, "options");
        this.g = uri;
        this.h = aVar;
        this.l = LazyKt.lazy(new a(qyc));
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 c() {
        return (xa8) this.j.getValue(this, m[1]);
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 d() {
        return (xa8) this.k.getValue(this, m[2]);
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final Uri getContent() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final qyc getMetadata() {
        qyc metadata;
        xa8 c2 = c();
        if (c2 == null || (metadata = c2.getMetadata()) == null) {
            return this.f13004a;
        }
        return metadata;
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final com.oplus.gallery.cobox.systemdependencies.asset.a getOptions() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 h() {
        return (xa8) this.i.getValue(this, m[0]);
    }

    @Override // com.oplus.aiunit.vision.yhc
    public final b i(z71 z71) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(z71, Constants.METHOD_CALLBACK);
        boolean z2 = false;
        if (!this.h.b()) {
            Object a2 = ((p71) this.l.getValue()).f8364a.a("has-video");
            CoBoxException coBoxException = null;
            if (a2 instanceof Boolean) {
                bool = (Boolean) a2;
            } else {
                bool = null;
            }
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            if (!z) {
                return new b.a(ContentType.VIDEO);
            }
            Uri uri = this.g;
            ContentType contentType = ContentType.VIDEO;
            Object r0 = z71.invoke(this, uri, contentType).m108unboximpl();
            if (Result.m106isSuccessimpl(r0)) {
                this.j.setValue(this, m[1], (xa8) r0);
                z2 = true;
            }
            Throwable r02 = Result.m102exceptionOrNullimpl(r0);
            if (r02 != null) {
                if (r02 instanceof CoBoxException) {
                    coBoxException = (CoBoxException) r02;
                }
                if (coBoxException != null) {
                    return d.a(coBoxException, contentType);
                }
                return new b.d(contentType);
            }
        }
        Object r8 = z71.invoke(this, this.g, ContentType.WATERMARK).m108unboximpl();
        if (Result.m106isSuccessimpl(r8)) {
            this.k.setValue(this, m[2], (xa8) r8);
            z2 = true;
        }
        Result.m102exceptionOrNullimpl(r8);
        if (z2) {
            this.e = true;
            e();
        }
        return b.g.f13761a;
    }
}
