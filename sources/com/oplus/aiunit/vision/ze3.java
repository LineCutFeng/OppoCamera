package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.CloudOperationManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudConfigUtils.kt */
@SourceDebugExtension({"SMAP\nCloudConfigUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudConfigUtils.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/config/CloudConfigUtils$queryRecycleConfigInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,637:1\n1#2:638\n29#3:639\n81#4:640\n*S KotlinDebug\n*F\n+ 1 CloudConfigUtils.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/config/CloudConfigUtils$queryRecycleConfigInfo$1\n*L\n341#1:639\n341#1:640\n*E\n"})
/* loaded from: classes9.dex */
public final class ze3 implements CloudOperationManager.ICloudOperationsCallback {
    @Override // com.heytap.cloudkit.libsync.ext.CloudOperationManager.ICloudOperationsCallback
    public final void onError(String str, CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(str, "requestPath");
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        kg8.o("CloudConfigUtils", "[queryRecycleConfigInfo]  get operationData error. requestPath:" + str + "; error:" + cloudKitError, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009d A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.heytap.cloudkit.libsync.ext.CloudOperationManager.ICloudOperationsCallback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSuccess(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r3 = "responseData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "[queryRecycleConfigInfo]  responseData : "
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "CloudConfigUtils"
            r1 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r3, r1)
            boolean r3 = kotlin.text.StringsKt.isBlank(r4)
            r3 = r3 ^ 1
            java.lang.String r2 = ""
            if (r3 == 0) goto L_0x005c
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x0042
            java.lang.Class<com.oplus.aiunit.vision.mki> r3 = com.oplus.aiunit.vision.mki.class
            java.lang.Object r3 = com.oplus.aiunit.vision.ydb.c(r4, r3)     // Catch: all -> 0x0042
            com.oplus.aiunit.vision.mki r3 = (com.oplus.aiunit.vision.mki) r3     // Catch: all -> 0x0042
            if (r3 == 0) goto L_0x003c
            java.lang.String r3 = r3.a()     // Catch: all -> 0x0042
            if (r3 == 0) goto L_0x003c
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003a
            r2 = r3
            goto L_0x003d
        L_0x003a:
            r4 = move-exception
            goto L_0x0045
        L_0x003c:
            r4 = r1
        L_0x003d:
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x0042
            goto L_0x0051
        L_0x0042:
            r3 = move-exception
            r4 = r3
            r3 = r2
        L_0x0045:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
            r2 = r3
            r3 = r4
        L_0x0051:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x005c
            java.lang.String r4 = "[queryRecycleConfigInfo]  Decode json error."
            com.oplus.aiunit.vision.kg8.o(r0, r4, r3)
        L_0x005c:
            java.lang.String r3 = "[queryRecycleConfigInfo]  cache content : "
            java.lang.String r3 = r3.concat(r2)
            com.oplus.aiunit.vision.kg8.e(r0, r3, r1)
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            if (r3 == 0) goto L_0x006a
            goto L_0x0070
        L_0x006a:
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r3 = r1
        L_0x0070:
            android.content.Context r3 = r3.getApplicationContext()
            boolean r4 = r3 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r4 == 0) goto L_0x007b
            com.oplus.gallery.framework.app.GalleryApplication r3 = (com.oplus.gallery.framework.app.GalleryApplication) r3
            goto L_0x007c
        L_0x007b:
            r3 = r1
        L_0x007c:
            if (r3 == 0) goto L_0x0085
            java.lang.Class<com.oplus.aiunit.vision.yla> r4 = com.oplus.aiunit.vision.yla.class
            java.lang.AutoCloseable r3 = r3.a(r4)
            goto L_0x0086
        L_0x0085:
            r3 = r1
        L_0x0086:
            com.oplus.aiunit.vision.yla r3 = (com.oplus.aiunit.vision.yla) r3
            if (r3 == 0) goto L_0x009d
            r3.O5(r2)     // Catch: all -> 0x0096
            r3.D()     // Catch: all -> 0x0096
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0096
            kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r1)
            goto L_0x009d
        L_0x0096:
            r4 = move-exception
            throw r4     // Catch: all -> 0x0098
        L_0x0098:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r4)
            throw r0
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ze3.onSuccess(java.lang.String):void");
    }
}
