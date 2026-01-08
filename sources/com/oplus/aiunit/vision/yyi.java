package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.fileaccess.extension.CloneMode;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.io.File;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestoreExtensionTask.kt */
/* loaded from: classes10.dex */
public final class yyi extends jv1 {
    public final String b = "KEY_FILE_PATH";
    public final String c = "RestoreExtensionTask";

    /* compiled from: RestoreExtensionTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[RestoreExtensionTask] restore extension data";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yyi(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        Intrinsics.checkNotNullParameter("KEY_FILE_PATH", "filePath");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        String str;
        laj laj = this.f6060a;
        String str2 = (String) laj.a("key_olive_tmp_file_path", "RestoreExtensionTask");
        if (str2 != null && (str = (String) laj.a(this.b, "RestoreExtensionTask")) != null) {
            kg8.c("RestoreExtensionTask", 3, a.INSTANCE);
            File file = new File(str2);
            if (!file.exists() || !j5i.a(str)) {
                kg8.H("RestoreExtensionTask", 3, zyi.INSTANCE);
                return;
            }
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            try {
                Result.Companion companion = Result.Companion;
                fileExtendedContainer.setDataSource(str2, OpenFileMode.MODE_READ_AND_WRITE);
                fileExtendedContainer.clone(str, CloneMode.EXTENSION_ONLY);
                Object r6 = Result.m99constructorimpl(Boolean.valueOf(file.delete()));
                Throwable r0 = Result.m102exceptionOrNullimpl(r6);
                if (r0 != null) {
                    kg8.H("RestoreExtensionTask", 3, new azi(r0));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m105isFailureimpl(r6)) {
                    r6 = bool;
                }
                ((Boolean) r6).booleanValue();
                CloseableKt.closeFinally(fileExtendedContainer, null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
