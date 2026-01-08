package com.oplus.gallery.foundation.fileaccess.extension;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.oc7;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: OliveFileExtenderContainerHelper.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bR\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001c\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bR\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J%\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/OliveFileExtenderContainerHelper;", "", "()V", "TAG", "", "commit", "", "editor", "Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$Editor;", "Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer;", "uri", "Landroid/net/Uri;", "path", "eraseExtensionData", "context", "Landroid/content/Context;", "getFilePathByUri", "getItemCursorByMediaId", "Landroid/database/Cursor;", "projection", "", "mediaId", "", "([Ljava/lang/String;J)Landroid/database/Cursor;", "refreshOliveVideoLength", "libfileaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOliveFileExtenderContainerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveFileExtenderContainerHelper.kt\ncom/oplus/gallery/foundation/fileaccess/extension/OliveFileExtenderContainerHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n288#2,2:233\n*S KotlinDebug\n*F\n+ 1 OliveFileExtenderContainerHelper.kt\ncom/oplus/gallery/foundation/fileaccess/extension/OliveFileExtenderContainerHelper\n*L\n174#1:233,2\n*E\n"})
/* loaded from: classes9.dex */
public final class OliveFileExtenderContainerHelper {
    public static final OliveFileExtenderContainerHelper INSTANCE = new OliveFileExtenderContainerHelper();
    private static final String TAG = "OliveFileExtenderHelper";

    private OliveFileExtenderContainerHelper() {
    }

    @JvmStatic
    @WorkerThread
    public static final boolean commit(FileExtendedContainer.Editor editor, String str) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(str, "path");
        if (!editor.commit()) {
            kg8.K(TAG, "updateExtensionData failed.", null);
            return false;
        }
        boolean refreshOliveVideoLength = INSTANCE.refreshOliveVideoLength(str);
        nl.f("[updateExtensionData] update olive length success: ", refreshOliveVideoLength, TAG, null);
        return refreshOliveVideoLength;
    }

    @JvmStatic
    @WorkerThread
    public static final synchronized boolean eraseExtensionData(Context context, Uri uri) {
        synchronized (OliveFileExtenderContainerHelper.class) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (!FileExtendedContainer.Companion.eraseExtensionData(context, uri)) {
                kg8.K(TAG, "eraseExtensionData failed.", null);
                return false;
            }
            OliveFileExtenderContainerHelper oliveFileExtenderContainerHelper = INSTANCE;
            String filePathByUri = oliveFileExtenderContainerHelper.getFilePathByUri(uri);
            if (filePathByUri == null) {
                return false;
            }
            boolean refreshOliveVideoLength = oliveFileExtenderContainerHelper.refreshOliveVideoLength(filePathByUri);
            kg8.e(TAG, "[eraseExtensionData] update olive length success " + refreshOliveVideoLength + FilenameUtils.EXTENSION_SEPARATOR, null);
            return refreshOliveVideoLength;
        }
    }

    private final String getFilePathByUri(Uri uri) {
        Object obj;
        Unit unit;
        long i = oc7.i(uri);
        if (i < 0) {
            kg8.K(TAG, "getFilePathByUri, uri is not media type,so cannot parseId", null);
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Cursor itemCursorByMediaId = getItemCursorByMediaId(new String[]{"_original_data"}, i);
            if (itemCursorByMediaId != null) {
                Cursor cursor = itemCursorByMediaId;
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    String string = cursor2.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    CloseableKt.closeFinally(cursor, null);
                    return string;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o(TAG, "getFilePathByUri, getItemCursor failed!!!, mediaId = " + i + ", return null", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.o(TAG, "getFilePathByUri, Exception: ", r7);
        }
        kg8.c(TAG, 3, OliveFileExtenderContainerHelper$getFilePathByUri$3.INSTANCE);
        return null;
    }

    private final Cursor getItemCursorByMediaId(String[] strArr, long j) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = "media_id = ?";
        aVar.h = new String[]{String.valueOf(j)};
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0073  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean refreshOliveVideoLength(java.lang.String r9) {
        /*
        // Method dump skipped, instructions count: 219
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.fileaccess.extension.OliveFileExtenderContainerHelper.refreshOliveVideoLength(java.lang.String):boolean");
    }

    @JvmStatic
    @WorkerThread
    public static final synchronized boolean eraseExtensionData(String str) {
        synchronized (OliveFileExtenderContainerHelper.class) {
            Intrinsics.checkNotNullParameter(str, "path");
            if (!FileExtendedContainer.Companion.eraseExtensionData(str)) {
                kg8.K(TAG, "eraseExtensionData failed.", null);
                return false;
            }
            boolean refreshOliveVideoLength = INSTANCE.refreshOliveVideoLength(str);
            kg8.e(TAG, "[eraseExtensionData] update olive length success " + refreshOliveVideoLength + FilenameUtils.EXTENSION_SEPARATOR, null);
            return refreshOliveVideoLength;
        }
    }

    @JvmStatic
    @WorkerThread
    public static final boolean commit(FileExtendedContainer.Editor editor, Uri uri) {
        OliveFileExtenderContainerHelper oliveFileExtenderContainerHelper;
        String filePathByUri;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!editor.commit() || (filePathByUri = (oliveFileExtenderContainerHelper = INSTANCE).getFilePathByUri(uri)) == null) {
            return false;
        }
        boolean refreshOliveVideoLength = oliveFileExtenderContainerHelper.refreshOliveVideoLength(filePathByUri);
        nl.f("[commit] update olive length success: ", refreshOliveVideoLength, TAG, null);
        return refreshOliveVideoLength;
    }

    @WorkerThread
    public final boolean refreshOliveVideoLength(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String filePathByUri = getFilePathByUri(uri);
        if (filePathByUri == null) {
            return false;
        }
        return refreshOliveVideoLength(filePathByUri);
    }
}
