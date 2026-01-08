package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageDecoderWrapper.kt */
/* loaded from: classes10.dex */
public final class ksa {

    /* renamed from: a  reason: collision with root package name */
    public final ImageDecoder.Source f6450a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final Lazy c = LazyKt.lazy(new b(this));

    /* compiled from: ImageDecoderWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: ImageDecoderWrapper.kt */
    @SourceDebugExtension({"SMAP\nImageDecoderWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoderWrapper.kt\ncom/oplus/gallery/standard_lib/codec/ImageDecoderWrapper$headerDecodedListener$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,320:1\n1#2:321\n215#3,2:322\n*S KotlinDebug\n*F\n+ 1 ImageDecoderWrapper.kt\ncom/oplus/gallery/standard_lib/codec/ImageDecoderWrapper$headerDecodedListener$2\n*L\n87#1:322,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ImageDecoder.OnHeaderDecodedListener> {
        final /* synthetic */ ksa this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ksa ksa) {
            super(0);
            this.this$0 = ksa;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$3(ksa ksa, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Intrinsics.checkNotNullParameter(ksa, "this$0");
            Intrinsics.checkNotNullParameter(imageDecoder, "decoder");
            Intrinsics.checkNotNullParameter(imageInfo, "info");
            Intrinsics.checkNotNullParameter(source, "source");
            ksa.getClass();
            for (Map.Entry entry : ksa.b.entrySet()) {
                ((ImageDecoder.OnHeaderDecodedListener) entry.getValue()).onHeaderDecoded(imageDecoder, imageInfo, source);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageDecoder.OnHeaderDecodedListener invoke() {
            return new lsa(this.this$0);
        }
    }

    static {
        new a();
    }

    public ksa(ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f6450a = source;
    }

    public final Bitmap a() {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(this.f6450a, (ImageDecoder.OnHeaderDecodedListener) this.c.getValue());
        Intrinsics.checkNotNullExpressionValue(decodeBitmap, "decodeBitmap(...)");
        return decodeBitmap;
    }
}
