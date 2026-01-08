package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudCacheHelper.kt */
@SourceDebugExtension({"SMAP\nCloudCacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudCacheHelper.kt\ncom/oplus/gallery/framework/abilities/basecloudability/utils/CloudCacheHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n3792#2:179\n4307#2,2:180\n3792#2:184\n4307#2,2:185\n1855#3,2:182\n1855#3,2:187\n*S KotlinDebug\n*F\n+ 1 CloudCacheHelper.kt\ncom/oplus/gallery/framework/abilities/basecloudability/utils/CloudCacheHelper\n*L\n35#1:179\n35#1:180,2\n93#1:184\n93#1:185,2\n37#1:182,2\n95#1:187,2\n*E\n"})
/* loaded from: classes9.dex */
public final class vd3 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f11196a = new a();

    /* compiled from: CloudCacheHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static String a() {
            String absolutePath;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (!(externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null)) {
                StringBuilder b = zm7.b(absolutePath, "/cloud/thumb");
                b.append(tt7.c);
                String sb = b.toString();
                if (sb != null) {
                    return sb;
                }
            }
            kg8.K("CloudCacheHelper", "getCacheDir, storage is not available, return null", null);
            return null;
        }

        public static String b(String str, DownloadSpec downloadSpec) {
            Intrinsics.checkNotNullParameter(str, "cloudGlobalId");
            Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
            String a2 = a();
            if (a2 == null) {
                return null;
            }
            return a2 + str + '_' + downloadSpec.getThumbSize();
        }
    }
}
