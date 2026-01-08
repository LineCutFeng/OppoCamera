package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CoBoxImageLoader.kt */
@SourceDebugExtension({"SMAP\nCoBoxImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxImageLoader.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/imageloader/CoBoxImageLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n1855#2,2:198\n*S KotlinDebug\n*F\n+ 1 CoBoxImageLoader.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/imageloader/CoBoxImageLoader\n*L\n75#1:198,2\n*E\n"})
/* loaded from: classes8.dex */
public final class l24 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6591a;
    public final CoroutineScope b;
    public final LruCache<String, Bitmap> c = new LruCache<>(30);
    public final LinkedHashMap d = new LinkedHashMap();

    public l24(Context context, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        this.f6591a = context;
        this.b = coroutineScope;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:2|(3:4|(2:6|(2:10|(7:12|49|13|16|(1:18)|19|(1:21))))(2:22|(2:24|(6:45|26|29|(1:31)|32|(1:34))))|44)|47|35|38|(1:40)|41|(1:43)|44) */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ca, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00cb, code lost:
        r0 = kotlin.Result.Companion;
        r6 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r6));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.graphics.Bitmap a(com.oplus.aiunit.vision.l24 r6, android.net.Uri r7) {
        /*
            r6.getClass()
            java.lang.String r0 = r7.getScheme()
            android.content.Context r6 = r6.f6591a
            r1 = 3
            java.lang.String r2 = "ImageLoaderWithCacheImpl"
            r3 = 0
            if (r0 == 0) goto L_0x00b7
            int r4 = r0.hashCode()
            r5 = 3143036(0x2ff57c, float:4.404332E-39)
            if (r4 == r5) goto L_0x0071
            r5 = 93121264(0x58ceaf0, float:1.3251839E-35)
            if (r4 == r5) goto L_0x001f
            goto L_0x00b7
        L_0x001f:
            java.lang.String r4 = "asset"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x00b7
            java.lang.String r7 = r7.getPath()
            if (r7 == 0) goto L_0x00ec
            java.lang.String r0 = "/"
            java.lang.String r7 = kotlin.text.StringsKt.removePrefix(r7, r0)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x004c
            android.content.res.AssetManager r6 = r6.getAssets()     // Catch: all -> 0x004c
            java.io.InputStream r6 = r6.open(r7)     // Catch: all -> 0x004c
            java.lang.String r0 = "open(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: all -> 0x004c
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeStream(r6)     // Catch: all -> 0x004c
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x004c
            goto L_0x0057
        L_0x004c:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
        L_0x0057:
            boolean r0 = kotlin.Result.m106isSuccessimpl(r6)
            if (r0 == 0) goto L_0x0061
            r0 = r6
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r3 = r0
        L_0x0061:
            java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x00ec
            com.oplus.aiunit.vision.i24 r0 = new com.oplus.aiunit.vision.i24
            r0.<init>(r6, r7)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r0)
            goto L_0x00ec
        L_0x0071:
            java.lang.String r4 = "file"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x007a
            goto L_0x00b7
        L_0x007a:
            java.lang.String r6 = r7.getPath()
            if (r6 == 0) goto L_0x00ec
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: all -> 0x0094
            java.io.File r7 = new java.io.File     // Catch: all -> 0x0094
            r7.<init>(r6)     // Catch: all -> 0x0094
            java.lang.String r7 = r7.getAbsolutePath()     // Catch: all -> 0x0094
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeFile(r7)     // Catch: all -> 0x0094
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x0094
            goto L_0x009f
        L_0x0094:
            r7 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x009f:
            boolean r0 = kotlin.Result.m106isSuccessimpl(r7)
            if (r0 == 0) goto L_0x00a8
            r3 = r7
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
        L_0x00a8:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x00ec
            com.oplus.aiunit.vision.k24 r0 = new com.oplus.aiunit.vision.k24
            r0.<init>(r7, r6)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r0)
            goto L_0x00ec
        L_0x00b7:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x00ca
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: all -> 0x00ca
            java.io.InputStream r6 = r6.openInputStream(r7)     // Catch: all -> 0x00ca
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeStream(r6)     // Catch: all -> 0x00ca
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x00ca
            goto L_0x00d5
        L_0x00ca:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
        L_0x00d5:
            boolean r0 = kotlin.Result.m106isSuccessimpl(r6)
            if (r0 == 0) goto L_0x00de
            r3 = r6
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
        L_0x00de:
            java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x00ec
            com.oplus.aiunit.vision.j24 r0 = new com.oplus.aiunit.vision.j24
            r0.<init>(r6, r7)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r0)
        L_0x00ec:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l24.a(com.oplus.aiunit.vision.l24, android.net.Uri):android.graphics.Bitmap");
    }
}
