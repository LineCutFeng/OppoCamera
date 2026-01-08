package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: ResourceDrawableDecoder.java */
/* loaded from: classes5.dex */
public final class nxi implements hxi<Uri, Drawable> {
    public static final sie<Resources.Theme> b = new sie<>("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, sie.e);

    /* renamed from: a  reason: collision with root package name */
    public final Context f7829a;

    public nxi(Context context) {
        this.f7829a = context.getApplicationContext();
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    @Nullable
    public final /* bridge */ /* synthetic */ zwi<Drawable> a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        return c(uri, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull Uri uri, @NonNull uie uie) {
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("android.resource")) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.zwi c(@androidx.annotation.NonNull android.net.Uri r8, @androidx.annotation.NonNull com.oplus.aiunit.vision.uie r9) {
        /*
            r7 = this;
            java.lang.String r0 = r8.getAuthority()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x00cb
            android.content.Context r7 = r7.f7829a
            java.lang.String r1 = r7.getPackageName()
            boolean r1 = r0.equals(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0018
            goto L_0x0028
        L_0x0018:
            android.content.Context r1 = r7.createPackageContext(r0, r2)     // Catch: NameNotFoundException -> 0x001d
            goto L_0x0029
        L_0x001d:
            r1 = move-exception
            java.lang.String r3 = r7.getPackageName()
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x00bf
        L_0x0028:
            r1 = r7
        L_0x0029:
            java.util.List r3 = r8.getPathSegments()
            int r4 = r3.size()
            r5 = 2
            r6 = 1
            if (r4 != r5) goto L_0x006c
            java.util.List r3 = r8.getPathSegments()
            java.lang.String r4 = r8.getAuthority()
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r3.get(r6)
            java.lang.String r3 = (java.lang.String) r3
            android.content.res.Resources r5 = r1.getResources()
            int r4 = r5.getIdentifier(r3, r2, r4)
            if (r4 != 0) goto L_0x005d
            android.content.res.Resources r4 = android.content.res.Resources.getSystem()
            java.lang.String r5 = "android"
            int r4 = r4.getIdentifier(r3, r2, r5)
        L_0x005d:
            if (r4 == 0) goto L_0x0060
            goto L_0x0082
        L_0x0060:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Failed to find resource id for: "
            java.lang.String r8 = com.oplus.aiunit.vision.zxh.a(r9, r8)
            r7.<init>(r8)
            throw r7
        L_0x006c:
            int r3 = r3.size()
            java.lang.String r4 = "Unrecognized Uri format: "
            if (r3 != r6) goto L_0x00b5
            java.util.List r3 = r8.getPathSegments()
            java.lang.Object r2 = r3.get(r2)     // Catch: NumberFormatException -> 0x00aa
            java.lang.String r2 = (java.lang.String) r2     // Catch: NumberFormatException -> 0x00aa
            int r4 = java.lang.Integer.parseInt(r2)     // Catch: NumberFormatException -> 0x00aa
        L_0x0082:
            java.lang.String r8 = r7.getPackageName()
            boolean r8 = r0.equals(r8)
            r0 = 0
            if (r8 == 0) goto L_0x0096
            com.oplus.aiunit.vision.sie<android.content.res.Resources$Theme> r8 = com.oplus.aiunit.vision.nxi.b
            java.lang.Object r8 = r9.c(r8)
            android.content.res.Resources$Theme r8 = (android.content.res.Resources.Theme) r8
            goto L_0x0097
        L_0x0096:
            r8 = r0
        L_0x0097:
            if (r8 != 0) goto L_0x009e
            android.graphics.drawable.Drawable r7 = com.oplus.aiunit.vision.vv5.a(r7, r1, r4, r0)
            goto L_0x00a2
        L_0x009e:
            android.graphics.drawable.Drawable r7 = com.oplus.aiunit.vision.vv5.a(r7, r7, r4, r8)
        L_0x00a2:
            if (r7 == 0) goto L_0x00a9
            com.oplus.aiunit.vision.zkd r0 = new com.oplus.aiunit.vision.zkd
            r0.<init>(r7)
        L_0x00a9:
            return r0
        L_0x00aa:
            r7 = move-exception
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = com.oplus.aiunit.vision.zxh.a(r4, r8)
            r9.<init>(r8, r7)
            throw r9
        L_0x00b5:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = com.oplus.aiunit.vision.zxh.a(r4, r8)
            r7.<init>(r8)
            throw r7
        L_0x00bf:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Failed to obtain context or unrecognized Uri format for: "
            java.lang.String r8 = com.oplus.aiunit.vision.zxh.a(r9, r8)
            r7.<init>(r8, r1)
            throw r7
        L_0x00cb:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Package name for "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r8 = " is null or empty"
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nxi.c(android.net.Uri, com.oplus.aiunit.vision.uie):com.oplus.aiunit.vision.zwi");
    }
}
