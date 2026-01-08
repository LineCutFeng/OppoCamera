package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* compiled from: ResourceUriLoader.java */
/* loaded from: classes5.dex */
public final class eyi<DataT> implements w2d<Uri, DataT> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3895a;
    public final w2d<Integer, DataT> b;

    /* compiled from: ResourceUriLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x2d<Uri, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f3896a;

        public a(Context context) {
            this.f3896a = context;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, AssetFileDescriptor> d(@NonNull pcd pcd) {
            return new eyi(this.f3896a, pcd.b(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceUriLoader.java */
    /* loaded from: classes5.dex */
    public static final class b implements x2d<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f3897a;

        public b(Context context) {
            this.f3897a = context;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, InputStream> d(@NonNull pcd pcd) {
            return new eyi(this.f3897a, pcd.b(Integer.class, InputStream.class));
        }
    }

    public eyi(Context context, w2d<Integer, DataT> w2d) {
        this.f3895a = context.getApplicationContext();
        this.b = w2d;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.w2d
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.w2d.a a(@androidx.annotation.NonNull android.net.Uri r9, int r10, int r11, @androidx.annotation.NonNull com.oplus.aiunit.vision.uie r12) {
        /*
            r8 = this;
            android.net.Uri r9 = (android.net.Uri) r9
            java.util.List r0 = r9.getPathSegments()
            int r1 = r0.size()
            com.oplus.aiunit.vision.w2d<java.lang.Integer, DataT> r2 = r8.b
            r3 = 0
            r4 = 5
            r5 = 0
            java.lang.String r6 = "ResourceUriLoader"
            r7 = 1
            if (r1 != r7) goto L_0x0060
            java.lang.String r8 = "Failed to parse a valid non-0 resource id from: "
            java.util.List r0 = r9.getPathSegments()     // Catch: NumberFormatException -> 0x0047
            java.lang.Object r0 = r0.get(r3)     // Catch: NumberFormatException -> 0x0047
            java.lang.String r0 = (java.lang.String) r0     // Catch: NumberFormatException -> 0x0047
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: NumberFormatException -> 0x0047
            if (r0 != 0) goto L_0x003d
            boolean r10 = android.util.Log.isLoggable(r6, r4)     // Catch: NumberFormatException -> 0x0047
            if (r10 == 0) goto L_0x00bf
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: NumberFormatException -> 0x0047
            r10.<init>(r8)     // Catch: NumberFormatException -> 0x0047
            r10.append(r9)     // Catch: NumberFormatException -> 0x0047
            java.lang.String r8 = r10.toString()     // Catch: NumberFormatException -> 0x0047
            android.util.Log.w(r6, r8)     // Catch: NumberFormatException -> 0x0047
            goto L_0x00bf
        L_0x003d:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)     // Catch: NumberFormatException -> 0x0047
            com.oplus.aiunit.vision.w2d$a r5 = r2.a(r8, r10, r11, r12)     // Catch: NumberFormatException -> 0x0047
            goto L_0x00bf
        L_0x0047:
            r8 = move-exception
            boolean r10 = android.util.Log.isLoggable(r6, r4)
            if (r10 == 0) goto L_0x00bf
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed to parse resource id from: "
            r10.<init>(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            android.util.Log.w(r6, r9, r8)
            goto L_0x00bf
        L_0x0060:
            int r0 = r0.size()
            r1 = 2
            if (r0 != r1) goto L_0x00a8
            java.util.List r0 = r9.getPathSegments()
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            android.content.Context r8 = r8.f3895a
            android.content.res.Resources r3 = r8.getResources()
            java.lang.String r8 = r8.getPackageName()
            int r8 = r3.getIdentifier(r0, r1, r8)
            if (r8 != 0) goto L_0x009f
            boolean r8 = android.util.Log.isLoggable(r6, r4)
            if (r8 == 0) goto L_0x00bf
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Failed to find resource id for: "
            r8.<init>(r10)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.w(r6, r8)
            goto L_0x00bf
        L_0x009f:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            com.oplus.aiunit.vision.w2d$a r5 = r2.a(r8, r10, r11, r12)
            goto L_0x00bf
        L_0x00a8:
            boolean r8 = android.util.Log.isLoggable(r6, r4)
            if (r8 == 0) goto L_0x00bf
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Failed to parse resource uri: "
            r8.<init>(r10)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.w(r6, r8)
        L_0x00bf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eyi.a(java.lang.Object, int, int, com.oplus.aiunit.vision.uie):com.oplus.aiunit.vision.w2d$a");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (!"android.resource".equals(uri2.getScheme()) || !this.f3895a.getPackageName().equals(uri2.getAuthority())) {
            return false;
        }
        return true;
    }
}
