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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: MediaAsset.kt */
/* loaded from: classes8.dex */
public final class LivePhotoAsset extends zhc {
    public static final /* synthetic */ KProperty<Object>[] q = {it1.a(LivePhotoAsset.class, "coverVideoFrameProvider", "getCoverVideoFrameProvider$libcobox_release()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(LivePhotoAsset.class, "coverWatermarkFrameProvider", "getCoverWatermarkFrameProvider$libcobox_release()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(LivePhotoAsset.class, "contentAudioFrameProvider", "getContentAudioFrameProvider$libcobox_release()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(LivePhotoAsset.class, "contentVideoFrameProvider", "getContentVideoFrameProvider$libcobox_release()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0), it1.a(LivePhotoAsset.class, "contentWatermarkFrameProvider", "getContentWatermarkFrameProvider$libcobox_release()Lcom/oplus/gallery/cobox/codec/frameprovider/FrameProviderCtrl;", 0)};
    public final Uri g;
    public final Uri h;
    public final com.oplus.gallery.cobox.systemdependencies.asset.a i;
    public final Lazy o;
    public final yfb j = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.LivePhotoAsset.e
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((LivePhotoAsset) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb k = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.LivePhotoAsset.f
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((LivePhotoAsset) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb l = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.LivePhotoAsset.b
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((LivePhotoAsset) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb m = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.LivePhotoAsset.c
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((LivePhotoAsset) this.receiver).k(xa8, xa82);
        }
    });
    public final yfb n = zfb.b(null, new Function2<xa8, xa8, Unit>(this) { // from class: com.oplus.gallery.cobox.assets.LivePhotoAsset.d
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, xa8 xa82) {
            invoke(xa8, xa82);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, xa8 xa82) {
            ((LivePhotoAsset) this.receiver).k(xa8, xa82);
        }
    });
    public ContentBlock p = ContentBlock.Cover;

    /* compiled from: MediaAsset.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/assets/LivePhotoAsset$ContentBlock;", "", "(Ljava/lang/String;I)V", "Cover", "Content", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ContentBlock extends Enum<ContentBlock> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ContentBlock[] $VALUES;
        public static final ContentBlock Cover = new ContentBlock("Cover", 0);
        public static final ContentBlock Content = new ContentBlock("Content", 1);

        private static final /* synthetic */ ContentBlock[] $values() {
            return new ContentBlock[]{Cover, Content};
        }

        static {
            ContentBlock[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ContentBlock(String str, int i) {
        }

        public static EnumEntries<ContentBlock> getEntries() {
            return $ENTRIES;
        }

        public static ContentBlock valueOf(String str) {
            return (ContentBlock) Enum.valueOf(ContentBlock.class, str);
        }

        public static ContentBlock[] values() {
            return (ContentBlock[]) $VALUES.clone();
        }
    }

    /* compiled from: MediaAsset.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13757a;

        static {
            int[] iArr = new int[ContentBlock.values().length];
            try {
                iArr[ContentBlock.Cover.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentBlock.Content.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13757a = iArr;
        }
    }

    /* compiled from: MediaAsset.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<p71> {
        final /* synthetic */ qyc $metadata;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(qyc qyc) {
            super(0);
            this.$metadata = qyc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final p71 invoke() {
            Object a2 = this.$metadata.a("live-video");
            qyc qyc = a2 instanceof qyc ? (qyc) a2 : null;
            if (qyc == null) {
                qyc = qyc.a.f9213a;
            }
            return new p71(qyc);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LivePhotoAsset(Uri uri, Uri uri2, qyc qyc, com.oplus.gallery.cobox.systemdependencies.asset.a aVar) {
        super(uri, qyc, aVar, MediaType.LIVE_PHOTO);
        Intrinsics.checkNotNullParameter(uri, "content");
        Intrinsics.checkNotNullParameter(uri2, "cover");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(aVar, "options");
        this.g = uri;
        this.h = uri2;
        this.i = aVar;
        this.o = LazyKt.lazy(new g(qyc));
    }

    public static xa8 n(ContentBlock contentBlock, xa8 xa8, xa8 xa82) {
        int i = a.f13757a[contentBlock.ordinal()];
        if (i == 1) {
            return xa8;
        }
        if (i == 2) {
            return xa82;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 c() {
        return n(this.p, m(), l());
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 d() {
        ContentBlock contentBlock = this.p;
        KProperty<?>[] kPropertyArr = q;
        return n(contentBlock, (xa8) this.k.getValue(this, kPropertyArr[1]), (xa8) this.n.getValue(this, kPropertyArr[4]));
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final Uri getContent() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final qyc getMetadata() {
        qyc metadata;
        xa8 m = m();
        if (m == null || (metadata = m.getMetadata()) == null) {
            return this.f13004a;
        }
        return metadata;
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final com.oplus.gallery.cobox.systemdependencies.asset.a getOptions() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final xa8 h() {
        return n(this.p, null, (xa8) this.l.getValue(this, q[2]));
    }

    @Override // com.oplus.aiunit.vision.yhc
    public final b i(z71 z71) {
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(z71, Constants.METHOD_CALLBACK);
        Uri uri = this.h;
        ContentType contentType = ContentType.IMAGE;
        Object r0 = z71.invoke(this, uri, contentType).m108unboximpl();
        boolean z2 = false;
        if (Result.m106isSuccessimpl(r0)) {
            this.j.setValue(this, q[0], (xa8) r0);
            z = true;
        } else {
            z = false;
        }
        Throwable r02 = Result.m102exceptionOrNullimpl(r0);
        CoBoxException coBoxException = null;
        if (r02 != null) {
            if (r02 instanceof CoBoxException) {
                coBoxException = (CoBoxException) r02;
            }
            if (coBoxException != null) {
                return d.a(coBoxException, contentType);
            }
            return new b.d(contentType);
        }
        if (!this.i.b()) {
            Object a2 = ((p71) this.o.getValue()).f8364a.a("has-video");
            if (a2 instanceof Boolean) {
                bool = (Boolean) a2;
            } else {
                bool = null;
            }
            if (bool != null) {
                z2 = bool.booleanValue();
            }
            if (!z2) {
                return new b.a(ContentType.VIDEO);
            }
            Uri uri2 = this.g;
            ContentType contentType2 = ContentType.VIDEO;
            Object r03 = z71.invoke(this, uri2, contentType2).m108unboximpl();
            if (Result.m106isSuccessimpl(r03)) {
                this.m.setValue(this, q[3], (xa8) r03);
                z = true;
            }
            Throwable r04 = Result.m102exceptionOrNullimpl(r03);
            if (r04 != null) {
                if (r04 instanceof CoBoxException) {
                    coBoxException = (CoBoxException) r04;
                }
                if (coBoxException != null) {
                    return d.a(coBoxException, contentType2);
                }
                return new b.d(contentType2);
            }
        }
        Object r8 = z71.invoke(this, this.g, ContentType.WATERMARK).m108unboximpl();
        if (Result.m106isSuccessimpl(r8)) {
            xa8 xa8 = (xa8) r8;
            KProperty<?>[] kPropertyArr = q;
            this.k.setValue(this, kPropertyArr[1], xa8);
            this.n.setValue(this, kPropertyArr[4], xa8);
            z = true;
        }
        Result.m102exceptionOrNullimpl(r8);
        if (z) {
            this.e = true;
            e();
        }
        return b.g.f13761a;
    }

    @Override // com.oplus.aiunit.vision.zhc, com.oplus.aiunit.vision.yhc
    public final boolean isReady() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (!this.e) {
            return false;
        }
        xa8 h = h();
        if (h == null || h.isReady()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return false;
        }
        xa8 m = m();
        if (m == null || m.isReady()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return false;
        }
        xa8 l = l();
        if (l == null || l.isReady()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            return false;
        }
        KProperty<?>[] kPropertyArr = q;
        xa8 xa8 = (xa8) this.k.getValue(this, kPropertyArr[1]);
        if (xa8 == null || xa8.isReady()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z4) {
            return false;
        }
        xa8 xa82 = (xa8) this.n.getValue(this, kPropertyArr[4]);
        if (xa82 == null || xa82.isReady()) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            return true;
        }
        return false;
    }

    public final xa8 l() {
        return (xa8) this.m.getValue(this, q[3]);
    }

    public final xa8 m() {
        return (xa8) this.j.getValue(this, q[0]);
    }
}
