package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.oplus.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PopoutFetcher.kt */
@SourceDebugExtension({"SMAP\nPopoutFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopoutFetcher.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/PopoutAlgoAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,966:1\n1#2:967\n29#3:968\n29#3:969\n1549#4:970\n1620#4,3:971\n1549#4:974\n1620#4,2:975\n1549#4:977\n1620#4,3:978\n1622#4:981\n1360#4:982\n1446#4,2:983\n1549#4:985\n1620#4,3:986\n1448#4,3:989\n1549#4:992\n1620#4,3:993\n*S KotlinDebug\n*F\n+ 1 PopoutFetcher.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/PopoutAlgoAdapter\n*L\n873#1:968\n881#1:969\n910#1:970\n910#1:971,3\n918#1:974\n918#1:975,2\n919#1:977\n919#1:978,3\n918#1:981\n930#1:982\n930#1:983,2\n931#1:985\n931#1:986,3\n930#1:989,3\n942#1:992\n942#1:993,3\n*E\n"})
/* loaded from: classes8.dex */
public final class uhh {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10816a;
    public final Function3<TemporaryFileCategory, String, String, File> b;

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[generateOutputUri] create output file failed.";
        }
    }

    public uhh(Application application, Function3 function3) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function3, "onCreateTemporaryFile");
        this.f10816a = application;
        this.b = function3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0058, code lost:
        if (r6 != null) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c7, code lost:
        if (r1 == null) goto L_0x00c9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.nua a(com.oplus.aiunit.breakframe.data.ImageRspData r12, java.lang.String r13) {
        /*
            com.oplus.aiunit.vision.nua r0 = new com.oplus.aiunit.vision.nua
            android.net.Uri r13 = android.net.Uri.parse(r13)
            java.util.List r1 = r12.getBrokenDims()
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x005a
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x0056
            int r6 = r1.size()
            r7 = 4
            if (r6 < r7) goto L_0x0021
            r6 = r5
            goto L_0x0022
        L_0x0021:
            r6 = r4
        L_0x0022:
            if (r6 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r1 = 0
        L_0x0026:
            if (r1 == 0) goto L_0x0056
            android.graphics.Rect r6 = new android.graphics.Rect
            java.lang.Object r7 = r1.get(r4)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r8 = r1.get(r5)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r9 = r1.get(r3)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r1 = r1.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r6.<init>(r7, r8, r9, r1)
            goto L_0x0058
        L_0x0056:
            android.graphics.Rect r6 = com.oplus.aiunit.vision.k67.f6174a
        L_0x0058:
            if (r6 != 0) goto L_0x005c
        L_0x005a:
            android.graphics.Rect r6 = com.oplus.aiunit.vision.k67.f6174a
        L_0x005c:
            java.util.List r12 = r12.getStrokeCoordinates()
            if (r12 == 0) goto L_0x00c9
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r12 = r12.iterator()
        L_0x006d:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto L_0x00c7
            java.lang.Object r7 = r12.next()
            java.util.List r7 = (java.util.List) r7
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = kotlin.collections.CollectionsKt.h(r7)
            r8.<init>(r9)
            java.util.Iterator r7 = r7.iterator()
        L_0x0088:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x00c3
            java.lang.Object r9 = r7.next()
            java.util.List r9 = (java.util.List) r9
            int r10 = r9.size()
            if (r10 == r3) goto L_0x00a6
            com.oplus.aiunit.vision.ohh r12 = com.oplus.aiunit.vision.ohh.INSTANCE
            java.lang.String r1 = "PopoutFetcher"
            com.oplus.aiunit.vision.kg8.H(r1, r2, r12)
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x00c7
        L_0x00a6:
            android.graphics.Point r10 = new android.graphics.Point
            java.lang.Object r11 = r9.get(r4)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Object r9 = r9.get(r5)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r10.<init>(r11, r9)
            r8.add(r10)
            goto L_0x0088
        L_0x00c3:
            kotlin.collections.CollectionsKt.a(r1, r8)
            goto L_0x006d
        L_0x00c7:
            if (r1 != 0) goto L_0x00cd
        L_0x00c9:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L_0x00cd:
            r0.<init>(r13, r6, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uhh.a(com.oplus.aiunit.breakframe.data.ImageRspData, java.lang.String):com.oplus.aiunit.vision.nua");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x004e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x004e */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.util.List */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004e, code lost:
        if (r3 == 0) goto L_0x0050;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.kgn b(com.oplus.aiunit.breakframe.data.VideoRspData r7) {
        /*
            com.oplus.aiunit.vision.kgn r0 = new com.oplus.aiunit.vision.kgn
            java.util.Map r1 = r7.getExtension()
            r2 = 0
            if (r1 == 0) goto L_0x0050
            java.lang.String r3 = "videoTimestamps"
            java.lang.Object r1 = r1.get(r3)
            boolean r3 = r1 instanceof java.util.List
            if (r3 == 0) goto L_0x0017
            java.util.List r1 = (java.util.List) r1
            goto L_0x0018
        L_0x0017:
            r1 = r2
        L_0x0018:
            if (r1 == 0) goto L_0x004a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = kotlin.collections.CollectionsKt.h(r1)
            r3.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L_0x0029:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x004e
            java.lang.Object r4 = r1.next()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = 1000000(0xf4240, float:1.401298E-39)
            float r5 = (float) r5
            float r4 = r4 * r5
            long r4 = (long) r4
            com.oplus.aiunit.vision.jhm r6 = com.oplus.aiunit.vision.hhm.f5082a
            com.oplus.aiunit.vision.ghm r6 = new com.oplus.aiunit.vision.ghm
            r6.<init>(r4)
            r3.add(r6)
            goto L_0x0029
        L_0x004a:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L_0x004e:
            if (r3 != 0) goto L_0x0054
        L_0x0050:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0054:
            java.util.Map r1 = r7.getExtension()
            r4 = 0
            if (r1 == 0) goto L_0x0071
            java.lang.String r5 = "videoFps"
            java.lang.Object r1 = r1.get(r5)
            boolean r5 = r1 instanceof java.lang.Number
            if (r5 == 0) goto L_0x0069
            java.lang.Number r1 = (java.lang.Number) r1
            goto L_0x006a
        L_0x0069:
            r1 = r2
        L_0x006a:
            if (r1 == 0) goto L_0x0071
            int r1 = r1.intValue()
            goto L_0x0072
        L_0x0071:
            r1 = r4
        L_0x0072:
            java.util.Map r5 = r7.getExtension()
            if (r5 == 0) goto L_0x008e
            java.lang.String r6 = "videoBitRate"
            java.lang.Object r5 = r5.get(r6)
            boolean r6 = r5 instanceof java.lang.Number
            if (r6 == 0) goto L_0x0086
            java.lang.Number r5 = (java.lang.Number) r5
            goto L_0x0087
        L_0x0086:
            r5 = r2
        L_0x0087:
            if (r5 == 0) goto L_0x008e
            int r5 = r5.intValue()
            goto L_0x008f
        L_0x008e:
            r5 = r4
        L_0x008f:
            java.util.Map r7 = r7.getExtension()
            if (r7 == 0) goto L_0x00c6
            java.lang.String r6 = "videoShape"
            java.lang.Object r7 = r7.get(r6)
            boolean r6 = r7 instanceof java.util.List
            if (r6 == 0) goto L_0x00a3
            r2 = r7
            java.util.List r2 = (java.util.List) r2
        L_0x00a3:
            if (r2 == 0) goto L_0x00c0
            android.util.Size r7 = new android.util.Size
            java.lang.Object r4 = r2.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r6 = 1
            java.lang.Object r2 = r2.get(r6)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r7.<init>(r4, r2)
            goto L_0x00cb
        L_0x00c0:
            android.util.Size r7 = new android.util.Size
            r7.<init>(r4, r4)
            goto L_0x00cb
        L_0x00c6:
            android.util.Size r7 = new android.util.Size
            r7.<init>(r4, r4)
        L_0x00cb:
            r0.<init>(r3, r1, r5, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uhh.b(com.oplus.aiunit.breakframe.data.VideoRspData):com.oplus.aiunit.vision.kgn");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x0073 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x00e2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x00e2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r12v3. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r1v8. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e2, code lost:
        if (r1 == 0) goto L_0x00e4;
     */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.lgn c(com.oplus.aiunit.breakframe.data.VideoRspData r12, java.lang.String r13) {
        /*
            com.oplus.aiunit.vision.lgn r0 = new com.oplus.aiunit.vision.lgn
            android.net.Uri r13 = android.net.Uri.parse(r13)
            java.util.List r1 = r12.getBrokenDims()
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x006f
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = kotlin.collections.CollectionsKt.h(r1)
            r6.<init>(r7)
            java.util.Iterator r1 = r1.iterator()
        L_0x001f:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x0073
            java.lang.Object r7 = r1.next()
            java.util.List r7 = (java.util.List) r7
            int r8 = r7.size()
            r9 = 4
            if (r8 < r9) goto L_0x0034
            r8 = r5
            goto L_0x0035
        L_0x0034:
            r8 = r4
        L_0x0035:
            if (r8 == 0) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r7 = 0
        L_0x0039:
            if (r7 == 0) goto L_0x0069
            android.graphics.Rect r8 = new android.graphics.Rect
            java.lang.Object r9 = r7.get(r4)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r10 = r7.get(r5)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            java.lang.Object r11 = r7.get(r3)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Object r7 = r7.get(r2)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r8.<init>(r9, r10, r11, r7)
            goto L_0x006b
        L_0x0069:
            android.graphics.Rect r8 = com.oplus.aiunit.vision.k67.f6174a
        L_0x006b:
            r6.add(r8)
            goto L_0x001f
        L_0x006f:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0073:
            java.util.List r12 = r12.getStrokeCoordinates()
            if (r12 == 0) goto L_0x00e4
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r1 = new java.util.ArrayList
            int r7 = kotlin.collections.CollectionsKt.h(r12)
            r1.<init>(r7)
            java.util.Iterator r12 = r12.iterator()
        L_0x0088:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto L_0x00e2
            java.lang.Object r7 = r12.next()
            java.util.List r7 = (java.util.List) r7
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = kotlin.collections.CollectionsKt.h(r7)
            r8.<init>(r9)
            java.util.Iterator r7 = r7.iterator()
        L_0x00a3:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x00de
            java.lang.Object r9 = r7.next()
            java.util.List r9 = (java.util.List) r9
            int r10 = r9.size()
            if (r10 == r3) goto L_0x00c1
            com.oplus.aiunit.vision.phh r12 = com.oplus.aiunit.vision.phh.INSTANCE
            java.lang.String r1 = "PopoutFetcher"
            com.oplus.aiunit.vision.kg8.H(r1, r2, r12)
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x00e2
        L_0x00c1:
            android.graphics.Point r10 = new android.graphics.Point
            java.lang.Object r11 = r9.get(r4)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Object r9 = r9.get(r5)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r10.<init>(r11, r9)
            r8.add(r10)
            goto L_0x00a3
        L_0x00de:
            r1.add(r8)
            goto L_0x0088
        L_0x00e2:
            if (r1 != 0) goto L_0x00e8
        L_0x00e4:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L_0x00e8:
            r0.<init>(r13, r6, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uhh.c(com.oplus.aiunit.breakframe.data.VideoRspData, java.lang.String):com.oplus.aiunit.vision.lgn");
    }

    public final Uri d(String str, String str2) {
        Object obj;
        File invoke = this.b.invoke(TemporaryFileCategory.Popout, str, str2);
        Uri uri = null;
        if (invoke == null) {
            kg8.H("PopoutAlgoInputAdapter", 3, a.INSTANCE);
            return null;
        }
        Intrinsics.checkNotNullParameter(invoke, "<this>");
        Context context = this.f10816a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(GalleryFileProvider.GALLERY_AUTHORITY, "authority");
        Intrinsics.checkNotNullParameter("com.oplus.aiunit", BRPluginConfig.TARGET_PACKAGE);
        try {
            Result.Companion companion = Result.Companion;
            Uri uriForFile = FileProvider.getUriForFile(context, GalleryFileProvider.GALLERY_AUTHORITY, invoke);
            context.grantUriPermission("com.oplus.aiunit", uriForFile, 3);
            obj = Result.m99constructorimpl(uriForFile);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(obj)) {
            uri = obj;
        }
        return uri;
    }
}
