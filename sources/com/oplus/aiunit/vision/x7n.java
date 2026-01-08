package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.dmp.sdk.BusinessConstants;

/* compiled from: UriVideo.java */
/* loaded from: classes8.dex */
public final class x7n extends cy1 {
    public static int l0(String str) {
        int length;
        char charAt;
        if (TextUtils.isEmpty(str) || (length = str.length()) == 0 || (charAt = str.charAt(0)) < '0' || charAt > '9') {
            return 0;
        }
        int i = charAt - '0';
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt2 = str.charAt(i2);
            if (charAt2 < '0' || charAt2 > '9') {
                break;
            }
            i = (i * 10) + (charAt2 - '0');
            i2 = i3;
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        return 3;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final vjc f(Context context) {
        vjc vjc = new vjc();
        if (!(this.x == 0 || this.y == 0)) {
            vjc.b(10, this.x + " * " + this.y);
        }
        if (!TextUtils.isEmpty(this.o)) {
            vjc.b(9, this.o);
        }
        Uri uri = this.W;
        if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri.getScheme())) {
            vjc.b(100, uri.getPath());
        }
        return vjc;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r1 != false) goto L_0x0023;
     */
    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h() {
        /*
            r4 = this;
            r0 = 0
            android.net.Uri r1 = r4.W
            if (r1 != 0) goto L_0x0007
            r2 = r0
            goto L_0x0011
        L_0x0007:
            java.lang.String r2 = "content"
            java.lang.String r3 = r1.getScheme()
            boolean r2 = r2.equals(r3)
        L_0x0011:
            if (r2 != 0) goto L_0x0023
            if (r1 != 0) goto L_0x0017
            r1 = r0
            goto L_0x0021
        L_0x0017:
            java.lang.String r2 = "file"
            java.lang.String r1 = r1.getScheme()
            boolean r1 = r2.equals(r1)
        L_0x0021:
            if (r1 == 0) goto L_0x0024
        L_0x0023:
            r0 = 1
        L_0x0024:
            if (r0 == 0) goto L_0x002a
            r0 = 524804(0x80204, double:2.592876E-318)
            goto L_0x002d
        L_0x002a:
            r0 = 524800(0x80200, double:2.592857E-318)
        L_0x002d:
            java.lang.String r2 = r4.o
            boolean r2 = com.oplus.aiunit.vision.kni.c(r2)
            if (r2 == 0) goto L_0x0038
            r2 = 64
            long r0 = r0 | r2
        L_0x0038:
            boolean r4 = r4.z
            if (r4 == 0) goto L_0x003f
            r2 = -513(0xfffffffffffffdff, double:NaN)
            long r0 = r0 & r2
        L_0x003f:
            if (r4 == 0) goto L_0x0044
            r2 = -5
            long r0 = r0 & r2
        L_0x0044:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x7n.h():long");
    }

    @Override // com.oplus.aiunit.vision.cy1
    public final void i0() {
        Context context = this.c;
        StringBuilder sb = new StringBuilder("processFile, uri: ");
        Uri uri = this.W;
        sb.append(uri);
        kg8.e("UriVideo", sb.toString(), null);
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            if (!TextUtils.isEmpty(extractMetadata)) {
                this.x = l0(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (!TextUtils.isEmpty(extractMetadata2)) {
                this.y = l0(extractMetadata2);
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (!TextUtils.isEmpty(extractMetadata3)) {
                this.q = l0(extractMetadata3);
            }
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(12);
            if (TextUtils.isEmpty(extractMetadata4)) {
                this.o = extractMetadata4;
            }
            kg8.e("UriVideo", "processFile, mWidth: " + this.x + " mHeight: " + this.y + " mMimeType: " + this.o, null);
            mediaMetadataRetriever.close();
        } catch (Exception e) {
            kg8.o("UriVideo", "processFile, process failed!", e);
        }
    }
}
