package com.oplus.gallery.albumsetpage.travel.utils;

import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapMaskFilesHelper.kt */
@SourceDebugExtension({"SMAP\nMapMaskFilesHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapMaskFilesHelper.kt\ncom/oplus/gallery/albumsetpage/travel/utils/MapMaskFilesHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1#2:195\n1855#3,2:196\n*S KotlinDebug\n*F\n+ 1 MapMaskFilesHelper.kt\ncom/oplus/gallery/albumsetpage/travel/utils/MapMaskFilesHelper\n*L\n186#1:196,2\n*E\n"})
/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f13450a = new d();

    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r2 == null) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.io.File a(android.content.Context r7, com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper.ScreenState r8) {
        /*
            java.io.File r0 = new java.io.File
            java.io.File r1 = r7.getFilesDir()
            java.lang.String r2 = "mapMask"
            r0.<init>(r1, r2)
            java.lang.String r1 = "unknown"
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0057
            java.util.Locale r2 = java.util.Locale.getDefault()     // Catch: all -> 0x0057
            java.lang.String r2 = r2.getCountry()     // Catch: all -> 0x0057
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L_0x002f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: all -> 0x0057
            int r6 = r2.length()     // Catch: all -> 0x0057
            if (r6 <= 0) goto L_0x0028
            r6 = r3
            goto L_0x0029
        L_0x0028:
            r6 = r4
        L_0x0029:
            if (r6 == 0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r2 = r5
        L_0x002d:
            if (r2 != 0) goto L_0x0052
        L_0x002f:
            android.content.res.Resources r7 = r7.getResources()     // Catch: all -> 0x0057
            android.content.res.Configuration r7 = r7.getConfiguration()     // Catch: all -> 0x0057
            java.util.Locale r7 = r7.locale     // Catch: all -> 0x0057
            java.lang.String r7 = r7.getCountry()     // Catch: all -> 0x0057
            if (r7 == 0) goto L_0x004d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: all -> 0x0057
            int r2 = r7.length()     // Catch: all -> 0x0057
            if (r2 <= 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r3 = r4
        L_0x004a:
            if (r3 == 0) goto L_0x004d
            r5 = r7
        L_0x004d:
            if (r5 != 0) goto L_0x0051
            r2 = r1
            goto L_0x0052
        L_0x0051:
            r2 = r5
        L_0x0052:
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0057
            goto L_0x0062
        L_0x0057:
            r7 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x0062:
            boolean r2 = kotlin.Result.m105isFailureimpl(r7)
            if (r2 == 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r1 = r7
        L_0x006a:
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "mapMask_"
            r7.<init>(r2)
            java.lang.String r8 = r8.getKey()
            r7.append(r8)
            r8 = 95
            r7.append(r8)
            r7.append(r1)
            java.lang.String r8 = ".png"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.io.File r8 = new java.io.File
            r8.<init>(r0, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.travel.utils.d.a(android.content.Context, com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper$ScreenState):java.io.File");
    }
}
