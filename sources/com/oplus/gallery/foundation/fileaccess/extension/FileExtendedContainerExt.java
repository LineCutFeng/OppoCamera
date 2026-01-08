package com.oplus.gallery.foundation.fileaccess.extension;

import android.content.Context;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.os7;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.sgd;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: FileExtendedContainerExt.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0007J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainerExt;", "", "()V", "eraseExtensionData", "", "context", "Landroid/content/Context;", "path", "", "removedKeys", "", "getOriginDataLength", "", "mediaId", "libfileaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileExtendedContainerExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileExtendedContainerExt.kt\ncom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainerExt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1855#2,2:173\n*S KotlinDebug\n*F\n+ 1 FileExtendedContainerExt.kt\ncom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainerExt\n*L\n166#1:173,2\n*E\n"})
/* loaded from: classes9.dex */
public final class FileExtendedContainerExt {
    public static final FileExtendedContainerExt INSTANCE = new FileExtendedContainerExt();

    private FileExtendedContainerExt() {
    }

    @JvmStatic
    public static final boolean eraseExtensionData(Context context, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        try {
            boolean dataSource$default = FileExtendedContainerExtKt.setDataSource$default(fileExtendedContainer, context, str, 0, OpenFileMode.MODE_READ_AND_WRITE, 4, null);
            boolean z = false;
            th = null;
            if (!dataSource$default) {
                Unit unit = Unit.INSTANCE;
                return false;
            } else if (list == null) {
                boolean eraseExtensionData = fileExtendedContainer.eraseExtensionData();
                kg8.c("FileExtendedContainerExt", 3, new Function0<String>(eraseExtensionData) { // from class: com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt$eraseExtensionData$1$1$1
                    final /* synthetic */ boolean $success;

                    {
                        this.$success = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return lg2.c(new StringBuilder("Erase data with uri success ? "), this.$success, FilenameUtils.EXTENSION_SEPARATOR);
                    }
                });
                return eraseExtensionData;
            } else {
                FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                for (String str2 : list) {
                    if (editor != null) {
                        editor.removeExtensionData(str2);
                    }
                }
                if (editor != null) {
                    z = editor.commit();
                }
                return z;
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static /* synthetic */ boolean eraseExtensionData$default(Context context, String str, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        return eraseExtensionData(context, str, list);
    }

    @JvmStatic
    public static final int getOriginDataLength(Context context, String str, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        boolean z2 = false;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        th = null;
        if (z) {
            kg8.K("FileExtendedContainerExt", "getOriginDataLength: path is empty or null , return 0", th);
            return 0;
        }
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        try {
            sgd b = os7.b(new Function0<Boolean>(fileExtendedContainer, context, str, i) { // from class: com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt$getOriginDataLength$1$isExtendedData$1
                final /* synthetic */ Context $context;
                final /* synthetic */ FileExtendedContainer $it;
                final /* synthetic */ int $mediaId;
                final /* synthetic */ String $path;

                {
                    this.$it = r1;
                    this.$context = r2;
                    this.$path = r3;
                    this.$mediaId = r4;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(FileExtendedContainerExtKt.setDataSource(this.$it, this.$context, this.$path, this.$mediaId, OpenFileMode.MODE_READ));
                }
            }, "getOriginDataLength", bd2.c(str, 0L));
            b.c(new Function0<Unit>(str) { // from class: com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt$getOriginDataLength$1$isExtendedData$2
                final /* synthetic */ String $path;

                {
                    this.$path = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    kg8.K("FileExtendedContainerExt", "getOriginDataLength: crash file = " + que.b.a(this.$path), null);
                }
            });
            Boolean bool = (Boolean) b.a();
            if (bool != null) {
                z2 = bool.booleanValue();
            }
            if (z2) {
                return fileExtendedContainer.getOriginalDataLength();
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileExtendedContainer, th);
            kg8.e("FileExtendedContainerExt", "getOriginDataLength: read fileExtendedContainer failed , return file's length.", th);
            return (int) new File(str).length();
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static /* synthetic */ int getOriginDataLength$default(Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        return getOriginDataLength(context, str, i);
    }
}
