package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UriVideoBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nUriVideoBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriVideoBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/UriVideoBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
/* loaded from: classes9.dex */
public final class y7n extends c7n implements p4a {
    public final k5a l;

    /* compiled from: UriVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @VisibleForTesting(otherwise = 2)
        public static int a(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            if (!TextUtils.isEmpty(str) && str.length() != 0) {
                char charAt = str.charAt(0);
                if (Intrinsics.compare((int) charAt, 48) >= 0 && Intrinsics.compare((int) charAt, 57) <= 0) {
                    int i = charAt - '0';
                    int i2 = 1;
                    while (i2 < str.length()) {
                        int i3 = i2 + 1;
                        char charAt2 = str.charAt(i2);
                        if (Intrinsics.compare((int) charAt2, 48) < 0 || Intrinsics.compare((int) charAt2, 57) > 0) {
                            break;
                        }
                        i = (i * 10) + (charAt2 - '0');
                        i2 = i3;
                    }
                    return i;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7n(s7n s7n, rxi rxi, k5a k5a) {
        super(s7n.b, rxi, s7n.c, s7n.f9791a);
        Intrinsics.checkNotNullParameter(s7n, "originalResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        this.l = k5a;
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final dsa b(fcb fcb, int i) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        ParcelFileDescriptor parcelFileDescriptor = this.i;
        if (parcelFileDescriptor == null) {
            Bitmap.Config config = w85.f11599a;
            bitmap = null;
        } else {
            bitmap = w85.l(w85.d(parcelFileDescriptor, false));
        }
        if (bitmap != null) {
            return new dsa(bitmap, null);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final void h() {
        boolean z;
        boolean z2;
        boolean z3;
        cy1 cy1 = this.e;
        if (cy1.V) {
            Context context = this.f2675a;
            Intrinsics.checkNotNullParameter(context, "context");
            Uri uri = this.c;
            Intrinsics.checkNotNullParameter(uri, "uri");
            kg8.e("UriVideoRequest", "processFile uri: " + uri, null);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(context, uri);
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    boolean z4 = true;
                    if (extractMetadata != null) {
                        Intrinsics.checkNotNull(extractMetadata);
                        if (extractMetadata.length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            cy1.x = a.a(extractMetadata);
                        }
                    }
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    if (extractMetadata2 != null) {
                        Intrinsics.checkNotNull(extractMetadata2);
                        if (extractMetadata2.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            cy1.y = a.a(extractMetadata2);
                        }
                    }
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                    if (extractMetadata3 != null) {
                        Intrinsics.checkNotNull(extractMetadata3);
                        if (extractMetadata3.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            cy1.c0(a.a(extractMetadata3));
                        }
                    }
                    String extractMetadata4 = mediaMetadataRetriever.extractMetadata(12);
                    if (extractMetadata4 != null) {
                        Intrinsics.checkNotNull(extractMetadata4);
                        if (extractMetadata4.length() <= 0) {
                            z4 = false;
                        }
                        if (z4) {
                            Intrinsics.checkNotNullParameter(extractMetadata4, "<set-?>");
                            this.d = extractMetadata4;
                        }
                    }
                    kg8.e("UriVideoRequest", "processFile width=" + cy1.R() + ", height=" + cy1.y() + ",rotation=" + cy1.q + " contentType=" + this.d, null);
                } catch (Exception e) {
                    kg8.o("UriVideoRequest", "processFile, process failed!", e);
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final int i() {
        return m6m.e(this.f);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.bka
    public final pxa<Bitmap> request() {
        Bitmap bitmap;
        dsa c = c(new lyi(this.l));
        if (c == null || (bitmap = c.f) == null) {
            return null;
        }
        return new pxa<>(bitmap, false);
    }
}
