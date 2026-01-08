package com.oplus.gallery.foundation.fileaccess.extension;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n4c;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.yce;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: FileExtendedContainerExt.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a.\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"FILE_EXTENDED_CONTAINER_TAG", "", "TAG", "setDataSource", "", "Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "path", "mediaId", "", "openFileMode", "Lcom/oplus/gallery/foundation/fileaccess/extension/OpenFileMode;", "libfileaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FileExtendedContainerExtKt {
    public static final String FILE_EXTENDED_CONTAINER_TAG;
    private static final String TAG;

    /* compiled from: FileExtendedContainerExt.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OpenFileMode.values().length];
            try {
                iArr[OpenFileMode.MODE_READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean setDataSource(FileExtendedContainer fileExtendedContainer, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(fileExtendedContainer, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ);
    }

    public static /* synthetic */ boolean setDataSource$default(FileExtendedContainer fileExtendedContainer, Context context, String str, int i, OpenFileMode openFileMode, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        if ((i2 & 8) != 0) {
            openFileMode = OpenFileMode.MODE_READ;
        }
        return setDataSource(fileExtendedContainer, context, str, i, openFileMode);
    }

    public static final boolean setDataSource(FileExtendedContainer fileExtendedContainer, Context context, String str, int i, OpenFileMode openFileMode) {
        Object obj;
        ParcelFileDescriptor b;
        Intrinsics.checkNotNullParameter(fileExtendedContainer, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        int i2 = WhenMappings.$EnumSwitchMapping$0[openFileMode.ordinal()] == 1 ? 0 : 2;
        yce.a aVar = new yce.a();
        aVar.a(str);
        aVar.b = i2;
        aVar.e = i > 0 ? String.valueOf(i) : null;
        yce yce = new yce(aVar);
        try {
            Result.Companion companion = Result.Companion;
            b = ut7.j().b(context, yce);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (b != null) {
            Intrinsics.checkNotNull(b);
            boolean dataSource = fileExtendedContainer.setDataSource(b, openFileMode, true);
            kg8.o(TAG, "Set data source with file path success? " + dataSource + FilenameUtils.EXTENSION_SEPARATOR, null);
            if (!dataSource) {
                b.close();
            }
            return dataSource;
        }
        kg8.o(TAG, "Open file path failed with null value returned.", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            n4c.b(r6, new StringBuilder("Open file path failed with exception "), TAG, null);
        }
        return false;
    }
}
