package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.yq4;
import com.oplus.gallery.framework.abilities.caching.ResultCode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbnailCache.kt */
@SourceDebugExtension({"SMAP\nThumbnailCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailCache.kt\ncom/oplus/gallery/framework/abilities/caching/ThumbnailCache\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,249:1\n344#2,3:250\n344#2,3:253\n*S KotlinDebug\n*F\n+ 1 ThumbnailCache.kt\ncom/oplus/gallery/framework/abilities/caching/ThumbnailCache\n*L\n166#1:250,3\n167#1:253,3\n*E\n"})
/* loaded from: classes9.dex */
public final class z4m implements g5a.e {

    /* renamed from: a  reason: collision with root package name */
    public final n7a f12842a;

    /* compiled from: ThumbnailCache.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lu2 lu2) {
            super(0);
            this.$key = lu2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmap] only support disk cache, key=" + this.$key;
        }
    }

    public z4m(yq4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "configStrategy");
        this.f12842a = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0084  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.gic f(com.oplus.aiunit.vision.lu2 r12, com.oplus.aiunit.vision.zu2 r13) {
        /*
        // Method dump skipped, instructions count: 268
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z4m.f(com.oplus.aiunit.vision.lu2, com.oplus.aiunit.vision.zu2):com.oplus.aiunit.vision.gic");
    }

    @Override // com.oplus.aiunit.vision.g5a.e
    public final Bitmap a(lu2 lu2, zu2 zu2) {
        Intrinsics.checkNotNullParameter(lu2, "key");
        Intrinsics.checkNotNullParameter(zu2, "options");
        if (!e8k.b(zu2.b)) {
            kg8.P("ThumbnailCache", null, new a(lu2), 2);
            return null;
        }
        gic f = f(lu2, zu2);
        if (f == null) {
            kg8.o("ThumbnailCache", "[getBitmap] mediaCacheKey not found, key=" + lu2, null);
            return null;
        }
        Bitmap a2 = sk5.a(f);
        if (a2 == null) {
            kg8.K("ThumbnailCache", "[getBitmap] return null when get bitmap from all cache,type:" + zu2.b + " key=" + lu2, null);
        }
        return a2;
    }

    @Override // com.oplus.aiunit.vision.g5a.e
    public final bv2 b(lu2 lu2, Bitmap bitmap, zu2 zu2) {
        Intrinsics.checkNotNullParameter(lu2, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(zu2, "options");
        if (!e8k.b(zu2.b)) {
            kg8.P("ThumbnailCache", null, new c5m(lu2), 2);
            return new bv2(ResultCode.OPTION_NOT_SUPPORT, null);
        }
        gic f = f(lu2, zu2);
        if (f == null) {
            kg8.o("ThumbnailCache", "[putBitmap] mediaCacheKey not found, key=" + lu2, null);
            return new bv2(ResultCode.KEY_NOT_SUPPORT, null);
        }
        sk5.c(f, bitmap, zu2, this.f12842a);
        if (bi8.e0()) {
            kg8.c("ThumbnailCache", 3, new d5m(true, lu2));
        }
        return new bv2(ResultCode.SUCCESS, null);
    }

    @Override // com.oplus.aiunit.vision.g5a.e
    public final Boolean c(cwb cwb, zu2 zu2, ai2 ai2) {
        Intrinsics.checkNotNullParameter(cwb, "key");
        Intrinsics.checkNotNullParameter(zu2, "options");
        Intrinsics.checkNotNullParameter(ai2, "outPutBuffer");
        if (!e8k.b(zu2.b)) {
            kg8.H("ThumbnailCache", 3, new a5m(cwb));
            return Boolean.FALSE;
        }
        gic f = f(cwb, zu2);
        if (f != null) {
            return Boolean.valueOf(bl5.g(f, ai2));
        }
        kg8.s("ThumbnailCache", 3, null, new b5m(cwb), 4);
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.g5a.e
    public final Boolean d(mik mik, zu2 zu2) {
        Intrinsics.checkNotNullParameter(mik, "key");
        Intrinsics.checkNotNullParameter(zu2, "options");
        gic f = f(mik, zu2);
        if (f != null) {
            return Boolean.valueOf(bl5.c(f));
        }
        kg8.o("ThumbnailCache", "exists getMediaCacheKey is null", null);
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.g5a.e
    public final bv2 e(mik mik, byte[] bArr, zu2 zu2) {
        Intrinsics.checkNotNullParameter(mik, "key");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(zu2, "options");
        gic f = f(mik, zu2);
        if (f != null) {
            bl5.i(f, bArr);
            return new bv2(ResultCode.SUCCESS, null);
        }
        kg8.o("ThumbnailCache", "putBitmapData getMediaCacheKey is null", null);
        return new bv2(ResultCode.KEY_NOT_SUPPORT, null);
    }
}
