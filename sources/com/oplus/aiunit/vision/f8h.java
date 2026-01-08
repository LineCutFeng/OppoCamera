package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerTempFileCleaner.kt */
/* loaded from: classes9.dex */
public final class f8h {

    /* renamed from: a  reason: collision with root package name */
    public static final f8h f4037a = new f8h();

    /* compiled from: PickerTempFileCleaner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cleanupTempFiles] thumbnails directory does not exist";
        }
    }

    /* compiled from: PickerTempFileCleaner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cleanupTempFiles] cleanup completed: deleted thumbnails directory";
        }
    }

    /* compiled from: PickerTempFileCleaner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cleanupTempFiles] failed to delete thumbnails directory";
        }
    }

    /* compiled from: PickerTempFileCleaner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cleanupTempFiles] failed to cleanup temp files";
        }
    }

    public static void a(Context context) {
        Object obj;
        File file;
        File file2;
        try {
            Result.Companion companion = Result.Companion;
            if (context != null) {
                file2 = context.getCacheDir();
            } else {
                file2 = null;
            }
            file = new File(file2, "photopicker_thumbnail");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!file.exists()) {
            kg8.c("PickerTempFileCleaner", 3, a.INSTANCE);
            return;
        }
        if (FilesKt.deleteRecursively(file)) {
            kg8.x("PickerTempFileCleaner", 3, b.INSTANCE);
        } else {
            kg8.H("PickerTempFileCleaner", 3, c.INSTANCE);
        }
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.m("PickerTempFileCleaner", 3, r4, d.INSTANCE);
        }
    }
}
