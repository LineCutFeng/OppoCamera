package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.CloneMode;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: OliveMigrateExtendInfoTask.kt */
/* loaded from: classes10.dex */
public final class q0e extends jv1 {
    public final String b = "OliveMigrateExtendInfoTask";

    /* compiled from: OliveMigrateExtendInfoTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<run> open srcPath failed, return empty task list.";
        }
    }

    /* compiled from: OliveMigrateExtendInfoTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.c(new StringBuilder("<run> add cover editor.addExtensionData success="), this.$it, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: OliveMigrateExtendInfoTask.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.c(new StringBuilder("<run> add cover editor.commit success="), this.$it, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q0e(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        m1e m1e;
        boolean z;
        String str;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "OliveMigrateExtendInfoTask");
        if (context != null && (m1e = (m1e) laj.a("KEY_OLIVE_DATA", "OliveMigrateExtendInfoTask")) != null) {
            boolean z2 = !m1e.c;
            if (z2 || !m1e.d) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                str = (String) laj.a("KEY_FILE_PATH", "OliveMigrateExtendInfoTask");
                if (str == null) {
                    return;
                }
            } else {
                b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "OliveMigrateExtendInfoTask");
                if (b65 == null || (str = b65.b) == null) {
                    return;
                }
            }
            Uri uri = (Uri) laj.a("KEY_RESULT_URI", "OliveMigrateExtendInfoTask");
            if (uri != null) {
                FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
                th = 0;
                try {
                    Result.Companion companion = Result.Companion;
                    FileExtendedContainer.setDataSource$default(fileExtendedContainer, str, th, 2, th);
                    boolean clone = fileExtendedContainer.clone(context, uri, CloneMode.EXTENSION_ONLY);
                    kg8.c("OliveMigrateExtendInfoTask", 5, new r0e(clone));
                    Object r2 = Result.m99constructorimpl(Boolean.valueOf(clone));
                    Throwable r8 = Result.m102exceptionOrNullimpl(r2);
                    if (r8 != null) {
                        kg8.c("OliveMigrateExtendInfoTask", 3, new s0e(r8));
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.m105isFailureimpl(r2)) {
                        r2 = bool;
                    }
                    ((Boolean) r2).booleanValue();
                    if (z2) {
                        fileExtendedContainer = new FileExtendedContainer();
                        try {
                            if (!fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ_AND_WRITE)) {
                                kg8.s("OliveMigrateExtendInfoTask", 3, th, a.INSTANCE, 4);
                                return;
                            }
                            ByteBuffer allocate = ByteBuffer.allocate(4);
                            allocate.clear();
                            allocate.order(ByteOrder.LITTLE_ENDIAN);
                            allocate.putInt(1);
                            allocate.flip();
                            byte[] bArr = new byte[allocate.limit()];
                            allocate.get(bArr);
                            FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                            if (editor != null) {
                                boolean addExtensionData$default = FileExtendedContainer.Editor.addExtensionData$default(editor, "olive.supportRestoreOriginal", bArr, 0, 4, null);
                                kg8.c("OliveMigrateExtendInfoTask", 5, new b(addExtensionData$default));
                                if (addExtensionData$default) {
                                    kg8.c("OliveMigrateExtendInfoTask", 5, new c(editor.commit()));
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                CloseableKt.closeFinally(fileExtendedContainer, th);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
