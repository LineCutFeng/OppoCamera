package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.gallery.standard_lib.codec.ImageCode;
import java.io.FileDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapImageDecoder.kt */
/* loaded from: classes10.dex */
public final class k42 implements dca {

    /* compiled from: BitmapImageDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "decode by fileDescriptor bitmap is null";
        }
    }

    /* compiled from: BitmapImageDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$time, new StringBuilder("decode by FileDescriptor cost time = "));
        }
    }

    @Override // com.oplus.aiunit.vision.dca
    public final String a() {
        return "BitmapImageDecoder";
    }

    @Override // com.oplus.aiunit.vision.dca
    public final dsa b(FileDescriptor fileDescriptor, BitmapFactory.Options options) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        if (options != null && options.inJustDecodeBounds) {
            return new dsa(ImageCode.FAILED_JUST_BOUNDS);
        }
        if (decodeFileDescriptor == null) {
            kg8.s("BitmapImageDecoder", 3, null, a.INSTANCE, 4);
            return new dsa(ImageCode.FAILED);
        }
        if (bi8.e0()) {
            kg8.c("BitmapImageDecoder", 3, new b(currentTimeMillis));
        }
        mk4.a(decodeFileDescriptor);
        return new dsa(decodeFileDescriptor, null);
    }
}
