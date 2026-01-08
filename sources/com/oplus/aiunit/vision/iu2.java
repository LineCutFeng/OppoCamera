package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.caching.module.FileResultCode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheFileOperator.kt */
@SourceDebugExtension({"SMAP\nCacheFileOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheFileOperator.kt\ncom/oplus/gallery/framework/abilities/caching/module/CacheFileOperator\n+ 2 CacheFileOperator.kt\ncom/oplus/gallery/framework/abilities/caching/module/CacheFileOperator$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,194:1\n148#2:195\n149#2,18:197\n148#2:215\n149#2,18:217\n148#2:235\n149#2,18:237\n148#2:255\n149#2,18:257\n148#2:277\n149#2,18:279\n148#2:297\n149#2,18:299\n1#3:196\n1#3:216\n1#3:236\n1#3:256\n1#3:278\n1#3:298\n13309#4,2:275\n*S KotlinDebug\n*F\n+ 1 CacheFileOperator.kt\ncom/oplus/gallery/framework/abilities/caching/module/CacheFileOperator\n*L\n48#1:195\n48#1:197,18\n59#1:215\n59#1:217,18\n78#1:235\n78#1:237,18\n98#1:255\n98#1:257,18\n123#1:277\n123#1:279,18\n135#1:297\n135#1:299,18\n48#1:196\n59#1:216\n78#1:236\n98#1:256\n123#1:278\n135#1:298\n122#1:275,2\n*E\n"})
/* loaded from: classes9.dex */
public final class iu2 {
    public static dw7 a(File file) {
        dw7 dw7;
        FileResultCode fileResultCode;
        boolean z;
        Intrinsics.checkNotNullParameter(file, MapBundleKey.MapObjKey.OBJ_DIR);
        dw7 c = c(file);
        if (c.b != FileResultCode.OK) {
            return c;
        }
        if (file.isFile()) {
            return b(file);
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return new dw7(null, null, null, 15);
        }
        for (File file2 : listFiles) {
            Intrinsics.checkNotNull(file2);
            a(file2);
        }
        try {
            Result.Companion companion = Result.Companion;
            dw7 = Result.m99constructorimpl(new dw7(Boolean.valueOf(file.delete()), null, null, 14));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            dw7 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(dw7);
        if (r0 != null) {
            if (r0 instanceof IllegalArgumentException) {
                fileResultCode = FileResultCode.ILLEGAL_ARGUMENT_EXCEPTION;
            } else if (r0 instanceof SecurityException) {
                fileResultCode = FileResultCode.SECURITY_ERROR;
            } else {
                if (r0 instanceof FileNotFoundException) {
                    z = true;
                } else {
                    z = r0 instanceof NoSuchFileException;
                }
                if (z) {
                    fileResultCode = FileResultCode.FILE_NOT_FOUND;
                } else if (r0 instanceof IOException) {
                    fileResultCode = FileResultCode.IO_ERROR;
                } else if (r0 instanceof OutOfMemoryError) {
                    fileResultCode = FileResultCode.OUT_OF_MEMORY;
                } else {
                    fileResultCode = FileResultCode.EXCEPTION;
                }
            }
            dw7 = new dw7(null, fileResultCode, r0, 5);
        }
        return (dw7) dw7;
    }

    public static dw7 b(File file) {
        dw7 dw7;
        FileResultCode fileResultCode;
        boolean z;
        Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            dw7 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!file.exists()) {
            return new dw7(Boolean.FALSE, FileResultCode.FILE_NOT_EXISTS, null, 12);
        }
        if (file.isDirectory()) {
            return new dw7(Boolean.FALSE, FileResultCode.FILE_IS_DIR, null, 12);
        }
        dw7 = Result.m99constructorimpl(new dw7(Boolean.valueOf(file.delete()), null, null, 14));
        Throwable r1 = Result.m102exceptionOrNullimpl(dw7);
        if (r1 != null) {
            if (r1 instanceof IllegalArgumentException) {
                fileResultCode = FileResultCode.ILLEGAL_ARGUMENT_EXCEPTION;
            } else if (r1 instanceof SecurityException) {
                fileResultCode = FileResultCode.SECURITY_ERROR;
            } else {
                if (r1 instanceof FileNotFoundException) {
                    z = true;
                } else {
                    z = r1 instanceof NoSuchFileException;
                }
                if (z) {
                    fileResultCode = FileResultCode.FILE_NOT_FOUND;
                } else if (r1 instanceof IOException) {
                    fileResultCode = FileResultCode.IO_ERROR;
                } else if (r1 instanceof OutOfMemoryError) {
                    fileResultCode = FileResultCode.OUT_OF_MEMORY;
                } else {
                    fileResultCode = FileResultCode.EXCEPTION;
                }
            }
            dw7 = new dw7(null, fileResultCode, r1, 5);
        }
        return (dw7) dw7;
    }

    public static dw7 c(File file) {
        dw7 dw7;
        FileResultCode fileResultCode;
        boolean z;
        Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        try {
            Result.Companion companion = Result.Companion;
            dw7 = Result.m99constructorimpl(new dw7(Boolean.valueOf(file.exists()), null, null, 14));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            dw7 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(dw7);
        if (r1 != null) {
            if (r1 instanceof IllegalArgumentException) {
                fileResultCode = FileResultCode.ILLEGAL_ARGUMENT_EXCEPTION;
            } else if (r1 instanceof SecurityException) {
                fileResultCode = FileResultCode.SECURITY_ERROR;
            } else {
                if (r1 instanceof FileNotFoundException) {
                    z = true;
                } else {
                    z = r1 instanceof NoSuchFileException;
                }
                if (z) {
                    fileResultCode = FileResultCode.FILE_NOT_FOUND;
                } else if (r1 instanceof IOException) {
                    fileResultCode = FileResultCode.IO_ERROR;
                } else if (r1 instanceof OutOfMemoryError) {
                    fileResultCode = FileResultCode.OUT_OF_MEMORY;
                } else {
                    fileResultCode = FileResultCode.EXCEPTION;
                }
            }
            dw7 = new dw7(null, fileResultCode, r1, 5);
        }
        return (dw7) dw7;
    }
}
