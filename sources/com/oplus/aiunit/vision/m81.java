package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.oplus.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: AssetsPrebuildUriExt.kt */
@SourceDebugExtension({"SMAP\nAssetsPrebuildUriExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsPrebuildUriExt.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildUriExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
/* loaded from: classes8.dex */
public final class m81 {
    public static final Uri a(Application application, File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(GalleryFileProvider.GALLERY_AUTHORITY, "authority");
        Uri uriForFile = FileProvider.getUriForFile(application, GalleryFileProvider.GALLERY_AUTHORITY, file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    public static final File b(String str) {
        boolean z;
        Uri parse;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = null;
        }
        if (str == null || (parse = Uri.parse(str)) == null) {
            return null;
        }
        return c(parse);
    }

    public static final File c(Uri uri) {
        String encodedPath;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!oc7.f(uri) || (encodedPath = uri.getEncodedPath()) == null) {
            return null;
        }
        String substring = encodedPath.substring(StringsKt__StringsKt.indexOf$default(encodedPath, (char) IOUtils.DIR_SEPARATOR_UNIX, 1, false, 4, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String decode = Uri.decode(substring);
        Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
        File file = new File(decode);
        if (!file.exists()) {
            return null;
        }
        return file;
    }

    public static final File d(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String path = uri.getPath();
        if (path == null || !oc7.g(uri)) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        return file;
    }

    public static final boolean e(Context context, Uri uri) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.aiunit", BRPluginConfig.TARGET_PACKAGE);
        try {
            Result.Companion companion = Result.Companion;
            context.grantUriPermission("com.oplus.aiunit", uri, 1);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            return false;
        }
        return true;
    }
}
