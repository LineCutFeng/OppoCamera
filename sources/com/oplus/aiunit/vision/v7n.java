package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* compiled from: UriSource.java */
/* loaded from: classes8.dex */
public final class v7n extends ymc {
    public static final String g = StandardCharsets.UTF_8.toString();

    public v7n() {
        super("uri");
        ArrayMap<fue, Integer> arrayMap = this.c;
        arrayMap.put(d2l.b, 1);
        arrayMap.put(d2l.c, 2);
        arrayMap.put(d2l.f3098a, 3);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        String[] m = fue.m(fue.b);
        if (m.length != 0) {
            String str = m[0];
            String str2 = m[1];
            try {
                String str3 = g;
                str = URLDecoder.decode(str, str3);
                str2 = URLDecoder.decode(str2, str3);
            } catch (UnsupportedEncodingException e) {
                kg8.K("UriSource", "createMediaObject, utf-8 is not supported, path:" + fue, e);
            }
            int b = this.d.b(fue);
            Context context = this.f12615a;
            if (b == 1) {
                return new i7n(context, fue, Uri.parse(str), str2);
            }
            if (b == 2) {
                return new x7n(context, fue, Uri.parse(str), str2);
            }
            if (b == 3) {
                return new y6n(context, fue);
            }
            throw new IllegalArgumentException("bad path: " + fue);
        }
        throw new IllegalArgumentException("URI_ITEM path illegal:" + fue);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0022, code lost:
        if (r0 != null) goto L_0x0034;
     */
    @Override // com.oplus.aiunit.vision.ymc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.fue b(android.net.Uri r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getScheme()
            java.lang.String r1 = "file"
            boolean r0 = r1.equals(r0)
            java.lang.String r1 = "image/*"
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = r5.toString()
            java.lang.String r0 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r0)
            android.webkit.MimeTypeMap r2 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r0 = r2.getMimeTypeFromExtension(r0)
            if (r0 == 0) goto L_0x0025
            goto L_0x0034
        L_0x0025:
            android.content.Context r4 = r4.f12615a
            android.content.ContentResolver r4 = r4.getContentResolver()
            java.lang.String r4 = r4.getType(r5)
            if (r4 != 0) goto L_0x0033
            r0 = r1
            goto L_0x0034
        L_0x0033:
            r0 = r4
        L_0x0034:
            if (r6 == 0) goto L_0x0051
            boolean r4 = r1.equals(r6)
            if (r4 == 0) goto L_0x0042
            boolean r4 = com.oplus.aiunit.vision.t0d.j(r0)
            if (r4 != 0) goto L_0x0051
        L_0x0042:
            java.lang.String r4 = "video/*"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x0052
            boolean r4 = com.oplus.aiunit.vision.t0d.n(r0)
            if (r4 == 0) goto L_0x0052
        L_0x0051:
            r6 = r0
        L_0x0052:
            boolean r4 = com.oplus.aiunit.vision.t0d.j(r6)
            java.lang.String r0 = "UriSource"
            if (r4 == 0) goto L_0x005d
            com.oplus.aiunit.vision.fue r4 = com.oplus.aiunit.vision.d2l.b
            goto L_0x0065
        L_0x005d:
            boolean r4 = com.oplus.aiunit.vision.t0d.n(r6)
            if (r4 == 0) goto L_0x008f
            com.oplus.aiunit.vision.fue r4 = com.oplus.aiunit.vision.d2l.c
        L_0x0065:
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = com.oplus.aiunit.vision.v7n.g     // Catch: UnsupportedEncodingException -> 0x0074
            java.lang.String r5 = java.net.URLEncoder.encode(r5, r1)     // Catch: UnsupportedEncodingException -> 0x0074
            java.lang.String r6 = java.net.URLEncoder.encode(r6, r1)     // Catch: UnsupportedEncodingException -> 0x0074
            goto L_0x0086
        L_0x0074:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "findPathByUri, utf-8 is not supported, path:"
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.K(r0, r2, r1)
        L_0x0086:
            java.lang.String[] r5 = new java.lang.String[]{r5, r6}
            com.oplus.aiunit.vision.fue r4 = r4.a(r5)
            return r4
        L_0x008f:
            java.lang.String r4 = "findPathByUri, illegal type:"
            java.lang.String r4 = r4.concat(r6)
            com.oplus.aiunit.vision.kg8.d(r0, r4)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v7n.b(android.net.Uri, java.lang.String):com.oplus.aiunit.vision.fue");
    }
}
