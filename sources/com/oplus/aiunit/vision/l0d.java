package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.CloneMode;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MigrateFileDataUtil.kt */
/* loaded from: classes6.dex */
public final class l0d {
    @JvmStatic
    public static final void a(String str) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(str, "path");
        try {
            Result.Companion companion = Result.Companion;
            tt7 tt7 = new tt7(str, j21.b());
            if (!tt7.e()) {
                obj2 = Boolean.valueOf(tt7.b());
            } else {
                kg8.b("MigrateFileDataUtil", 3, "createNoMediaFile, create nomedia success");
                obj2 = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.l("MigrateFileDataUtil", 3, "createNoMediaFile, create nomedia fail", r4);
        }
    }

    @JvmStatic
    public static final void b(String str, String str2, nm9 nm9) {
        Intrinsics.checkNotNullParameter(str, "oldPath");
        Intrinsics.checkNotNullParameter(str2, "newPath");
        b.c u = b.u(str);
        if (u == null) {
            kg8.l("MigrateFileDataUtil", 3, "migrateExifData exifEntry is null.", null);
            return;
        }
        nm9.invoke(u);
        b.C(u, str2);
    }

    @JvmStatic
    public static final void c(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "oldPath");
        Intrinsics.checkNotNullParameter(str2, "newPath");
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        try {
            Result.Companion companion = Result.Companion;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            FileExtendedContainerExtKt.setDataSource(fileExtendedContainer, context, str, -1, OpenFileMode.MODE_READ);
            kg8.w("MigrateFileDataUtil", 3, "migrateExtensionData clone files result: " + fileExtendedContainer.clone(str2, CloneMode.EXTENSION_ONLY));
            Throwable r8 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
            if (r8 != null) {
                kg8.l("MigrateFileDataUtil", 3, "migrateExtensionData, exp: ", r8);
            }
            CloseableKt.closeFinally(fileExtendedContainer, null);
        }
    }
}
