package com.oplus.gallery.foundation.fileaccess.extension;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.io.FilenameUtils;

/* compiled from: FileExtendedContainer.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 I2\u00020\u0001:\u0004IJKLB\u0005¢\u0006\u0002\u0010\u0002J \u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\f\u0010\u001b\u001a\b\u0018\u00010\u001cR\u00020\u0000J\u0006\u0010\u001d\u001a\u00020\u0004J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0016J\u000e\u0010!\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u0016J\b\u0010#\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010$\u001a\u00020\"J\b\u0010%\u001a\u0004\u0018\u00010\u0016J\b\u0010&\u001a\u00020\u0004H\u0002J\u0006\u0010'\u001a\u00020\u0004J)\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\"H J\u0011\u0010-\u001a\u00020\"2\u0006\u0010)\u001a\u00020\bH J\u0019\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\bH J\u0011\u00101\u001a\u00020\"2\u0006\u0010)\u001a\u00020\bH J\u001b\u00102\u001a\u0004\u0018\u00010\u001f2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001fH J\u0019\u00103\u001a\u00020\"2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001fH J\u0013\u00104\u001a\u0004\u0018\u00010\u001f2\u0006\u0010)\u001a\u00020\bH J\u0011\u00105\u001a\u00020\"2\u0006\u0010/\u001a\u00020\bH J\u0013\u00106\u001a\u0004\u0018\u00010\u001f2\u0006\u00107\u001a\u00020\bH J\u0011\u00108\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\bH J\u0011\u00109\u001a\u00020\"2\u0006\u0010)\u001a\u00020\bH J!\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"H J!\u0010>\u001a\u00020\"2\u0006\u0010)\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\"H J\u0011\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020\"H J\u0019\u0010A\u001a\u00020\"2\u0006\u0010)\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u001fH J \u0010C\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\nJ\"\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010E\u001a\u00020\u0004J\u0018\u0010C\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\t\u001a\u00020\nJ$\u0010F\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0002J\f\u0010G\u001a\u00020H*\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer;", "Ljava/io/Closeable;", "()V", "isFdOpenedInternal", "", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "nativePointer", "", "openFileMode", "Lcom/oplus/gallery/foundation/fileaccess/extension/OpenFileMode;", "parcelFileDescriptor", "Landroid/os/ParcelFileDescriptor;", "clone", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "cloneMode", "Lcom/oplus/gallery/foundation/fileaccess/extension/CloneMode;", "dstFileDescriptor", "path", "", "cloneUsingExtendedLib", "cloneUsingJavaApi", "close", "", "editor", "Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$Editor;", "eraseExtensionData", "getExtensionData", "", "itemName", "getExtensionDataOffset", "", "getOriginalData", "getOriginalDataLength", "getTag", "isAvailable", "isExtendFileType", "nativeAddExtensionData", "ptr", "nameUtf8", "data", SearchProtocol.QUERY_LENGTH, "nativeBeginWrite", "nativeCopyAllExtensionData", "srcPtr", "desPtr", "nativeEndWrite", "nativeGetExtensionData", "nativeGetExtensionDataOffset", "nativeGetOriginalData", "nativeGetOriginalDataLength", "nativeGetTag", "prt", "nativeIsExtendFileType", "nativeReleaseContainer", "nativeSetDataSource", "fd", "fdMode", "dataSourceMode", "nativeSetOriginalData", "nativeSetOriginalReservedSpace", "byteCount", "nativeSetTag", "tagNameUtf8", "setDataSource", "descriptor", "closeFdWhenCloseContainer", "setDataSourceInternal", "toFileFDMode", "Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$FileFdMode;", "Companion", "DataSourceMode", "Editor", "FileFdMode", "gallery-fileextender_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FileExtendedContainer implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final long NATIVE_NULL_POINTER;
    private static final int NATIVE_RESULT_DEFAULT;
    private static final int NATIVE_RESULT_OK;
    private static final String TAG;
    private long nativePointer;
    private ParcelFileDescriptor parcelFileDescriptor;
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private boolean isFdOpenedInternal = true;
    private OpenFileMode openFileMode = OpenFileMode.MODE_READ;

    /* compiled from: FileExtendedContainer.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$Companion;", "", "()V", "NATIVE_NULL_POINTER", "", "NATIVE_RESULT_DEFAULT", "", "NATIVE_RESULT_OK", "TAG", "", "eraseExtensionData", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "path", "gallery-fileextender_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean eraseExtensionData(String str) {
            Intrinsics.checkNotNullParameter(str, "path");
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            try {
                th = null;
                if (fileExtendedContainer.setDataSource(str, OpenFileMode.MODE_READ_AND_WRITE)) {
                    boolean eraseExtensionData = fileExtendedContainer.eraseExtensionData();
                    Log.d(FileExtendedContainer.TAG, "Erase data with path success ? " + eraseExtensionData + FilenameUtils.EXTENSION_SEPARATOR);
                    return eraseExtensionData;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileExtendedContainer, th);
                return false;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }

        private Companion() {
        }

        @JvmStatic
        public final boolean eraseExtensionData(Context context, Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            try {
                boolean dataSource = fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ_AND_WRITE);
                th = null;
                if (dataSource) {
                    boolean eraseExtensionData = fileExtendedContainer.eraseExtensionData();
                    Log.d(FileExtendedContainer.TAG, "Erase data with uri success ? " + eraseExtensionData + FilenameUtils.EXTENSION_SEPARATOR);
                    return eraseExtensionData;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileExtendedContainer, th);
                return false;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* compiled from: FileExtendedContainer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$DataSourceMode;", "", RequestParamConstant.RSP_KEY_MODE, "", "(Ljava/lang/String;II)V", "getMode", "()I", "MODE_MEMORY", "MODE_FILE", "gallery-fileextender_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public enum DataSourceMode {
        MODE_MEMORY(0),
        MODE_FILE(1);
        
        private final int mode;

        DataSourceMode(int i) {
            this.mode = i;
        }

        public final int getMode() {
            return this.mode;
        }
    }

    /* compiled from: FileExtendedContainer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$Editor;", "", "(Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer;)V", "addExtensionData", "", "itemName", "", "data", "", SearchProtocol.QUERY_LENGTH, "", "commit", "copyAllExtensionData", MapBundleKey.MapObjKey.OBJ_SRC, "Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer;", "removeExtensionData", "setOriginalData", "setTag", "tagName", "gallery-fileextender_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class Editor {
        final /* synthetic */ FileExtendedContainer this$0;

        public Editor(FileExtendedContainer fileExtendedContainer) {
            int i;
            Intrinsics.checkNotNullParameter(fileExtendedContainer, "this$0");
            this.this$0 = fileExtendedContainer;
            ReentrantReadWriteLock reentrantReadWriteLock = fileExtendedContainer.lock;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i2 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            int i3 = 0;
            while (i3 < i) {
                i3++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is not available when create editor, should call setDataSource first.");
                } else {
                    fileExtendedContainer.nativeBeginWrite(fileExtendedContainer.nativePointer);
                }
            } finally {
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }

        public static /* synthetic */ boolean addExtensionData$default(Editor editor, String str, byte[] bArr, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = bArr.length;
            }
            return editor.addExtensionData(str, bArr, i);
        }

        public static /* synthetic */ boolean setOriginalData$default(Editor editor, byte[] bArr, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = bArr.length;
            }
            return editor.setOriginalData(bArr, i);
        }

        public final boolean addExtensionData(String str, byte[] bArr, int i) {
            int i2;
            int i3;
            boolean z;
            Intrinsics.checkNotNullParameter(str, "itemName");
            Intrinsics.checkNotNullParameter(bArr, "data");
            ReentrantReadWriteLock reentrantReadWriteLock = this.this$0.lock;
            FileExtendedContainer fileExtendedContainer = this.this$0;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i4 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i2 = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i2 = 0;
            }
            int i5 = 0;
            while (i5 < i2) {
                i5++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is null when add extension data, should call setDataSource first.");
                    int i6 = 0;
                    return false;
                }
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                int nativeAddExtensionData = fileExtendedContainer.nativeAddExtensionData(fileExtendedContainer.nativePointer, bytes, new byte[0], 0);
                Log.d(FileExtendedContainer.TAG, Intrinsics.stringPlus("[addExtensionData] remove extension data result ", Integer.valueOf(nativeAddExtensionData)));
                if (nativeAddExtensionData == 0) {
                    i3 = fileExtendedContainer.nativeAddExtensionData(fileExtendedContainer.nativePointer, bytes, bArr, i);
                    Log.d(FileExtendedContainer.TAG, Intrinsics.stringPlus("[addExtensionData] add extension data result ", Integer.valueOf(i3)));
                } else {
                    i3 = -1;
                }
                if (nativeAddExtensionData == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (i4 < i2) {
                    i4++;
                    readLock.lock();
                }
                writeLock.unlock();
                return z;
            } finally {
                while (i4 < i2) {
                    i4++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }

        public final boolean commit() {
            int i;
            boolean z;
            ReentrantReadWriteLock reentrantReadWriteLock = this.this$0.lock;
            FileExtendedContainer fileExtendedContainer = this.this$0;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i2 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            int i3 = 0;
            while (i3 < i) {
                i3++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is null when commit, should call setDataSource first.");
                    int i4 = 0;
                    return false;
                }
                int nativeEndWrite = fileExtendedContainer.nativeEndWrite(fileExtendedContainer.nativePointer);
                Log.d(FileExtendedContainer.TAG, Intrinsics.stringPlus("End write result ", Integer.valueOf(nativeEndWrite)));
                if (nativeEndWrite == 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
                return z;
            } finally {
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }

        public final boolean copyAllExtensionData(FileExtendedContainer fileExtendedContainer) {
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(fileExtendedContainer, MapBundleKey.MapObjKey.OBJ_SRC);
            ReentrantReadWriteLock reentrantReadWriteLock = this.this$0.lock;
            FileExtendedContainer fileExtendedContainer2 = this.this$0;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i2 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            int i3 = 0;
            while (i3 < i) {
                i3++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer2.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is null when copy AllExtensionData, should call setDataSource first.");
                    int i4 = 0;
                    return false;
                }
                int nativeCopyAllExtensionData = fileExtendedContainer2.nativeCopyAllExtensionData(fileExtendedContainer.nativePointer, fileExtendedContainer2.nativePointer);
                Log.d(FileExtendedContainer.TAG, Intrinsics.stringPlus("CopyAllExtensionData result ", Integer.valueOf(nativeCopyAllExtensionData)));
                if (nativeCopyAllExtensionData == 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
                return z;
            } finally {
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }

        public final boolean removeExtensionData(String str) {
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(str, "itemName");
            ReentrantReadWriteLock reentrantReadWriteLock = this.this$0.lock;
            FileExtendedContainer fileExtendedContainer = this.this$0;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i2 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            int i3 = 0;
            while (i3 < i) {
                i3++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is null when add extension data, should call setDataSource first.");
                    int i4 = 0;
                    return false;
                }
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                int nativeAddExtensionData = fileExtendedContainer.nativeAddExtensionData(fileExtendedContainer.nativePointer, bytes, new byte[0], 0);
                Log.d(FileExtendedContainer.TAG, Intrinsics.stringPlus("Remove extension data result ", Integer.valueOf(nativeAddExtensionData)));
                if (nativeAddExtensionData == 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
                return z;
            } finally {
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }

        public final boolean setOriginalData(byte[] bArr, int i) {
            int i2;
            boolean z;
            Intrinsics.checkNotNullParameter(bArr, "data");
            ReentrantReadWriteLock reentrantReadWriteLock = this.this$0.lock;
            FileExtendedContainer fileExtendedContainer = this.this$0;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i3 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i2 = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i2 = 0;
            }
            int i4 = 0;
            while (i4 < i2) {
                i4++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is null when set original data, should call setDataSource first.");
                    int i5 = 0;
                    return false;
                }
                int nativeSetOriginalData = fileExtendedContainer.nativeSetOriginalData(fileExtendedContainer.nativePointer, bArr, i);
                Log.d(FileExtendedContainer.TAG, Intrinsics.stringPlus("Set original data result ", Integer.valueOf(nativeSetOriginalData)));
                if (nativeSetOriginalData == 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (i3 < i2) {
                    i3++;
                    readLock.lock();
                }
                writeLock.unlock();
                return z;
            } finally {
                while (i3 < i2) {
                    i3++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }

        public final boolean setTag(String str) {
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(str, "tagName");
            ReentrantReadWriteLock reentrantReadWriteLock = this.this$0.lock;
            FileExtendedContainer fileExtendedContainer = this.this$0;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i2 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            int i3 = 0;
            while (i3 < i) {
                i3++;
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (!fileExtendedContainer.isAvailable()) {
                    Log.e(FileExtendedContainer.TAG, "Instance is null when set tag, should call setDataSource first.");
                    int i4 = 0;
                    return false;
                }
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                int nativeSetTag = fileExtendedContainer.nativeSetTag(fileExtendedContainer.nativePointer, bytes);
                Log.d(FileExtendedContainer.TAG, "Set tag result " + nativeSetTag + ", nameBytes " + ((Object) Arrays.toString(bytes)) + ", size " + bytes.length);
                if (nativeSetTag == 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
                return z;
            } finally {
                while (i2 < i) {
                    i2++;
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }
    }

    /* compiled from: FileExtendedContainer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/FileExtendedContainer$FileFdMode;", "", RequestParamConstant.RSP_KEY_MODE, "", "(Ljava/lang/String;II)V", "getMode", "()I", "READ_ONLY", "READ_AND_WRITE", "gallery-fileextender_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public enum FileFdMode {
        READ_ONLY(0),
        READ_AND_WRITE(1);
        
        private final int mode;

        FileFdMode(int i) {
            this.mode = i;
        }

        public final int getMode() {
            return this.mode;
        }
    }

    /* compiled from: FileExtendedContainer.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OpenFileMode.values().length];
            iArr[OpenFileMode.MODE_READ.ordinal()] = 1;
            iArr[OpenFileMode.MODE_READ_AND_WRITE.ordinal()] = 2;
            iArr[OpenFileMode.MODE_READ_AND_WRITE_AND_TRUNC.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CloneMode.values().length];
            iArr2[CloneMode.WHOLE_FILE.ordinal()] = 1;
            iArr2[CloneMode.ORIGINAL_ONLY.ordinal()] = 2;
            iArr2[CloneMode.EXTENSION_ONLY.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            System.loadLibrary("gallery_fileextender");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            Log.e(TAG, Intrinsics.stringPlus("Failed to extract native libraries due to .so file ", r0));
        }
    }

    public static /* synthetic */ boolean clone$default(FileExtendedContainer fileExtendedContainer, String str, CloneMode cloneMode, int i, Object obj) {
        if ((i & 2) != 0) {
            cloneMode = CloneMode.WHOLE_FILE;
        }
        return fileExtendedContainer.clone(str, cloneMode);
    }

    /* JADX INFO: finally extract failed */
    private final boolean cloneUsingExtendedLib(ParcelFileDescriptor parcelFileDescriptor, CloneMode cloneMode) {
        Boolean bool;
        if (cloneMode != CloneMode.EXTENSION_ONLY) {
            Log.e(TAG, Intrinsics.stringPlus("Not support clone by extend file lib with mode ", cloneMode));
            return false;
        }
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        try {
            setDataSourceInternal$default(fileExtendedContainer, parcelFileDescriptor, false, OpenFileMode.MODE_READ_AND_WRITE, 2, null);
            Editor editor = fileExtendedContainer.editor();
            if (editor != null) {
                editor.copyAllExtensionData(this);
            }
            if (editor == null) {
                bool = null;
            } else {
                bool = Boolean.valueOf(editor.commit());
            }
            if (bool == null) {
                Log.d(TAG, "[cloneUsingExtendedLib] failed with editor instance is null.");
            }
            CloseableKt.closeFinally(fileExtendedContainer, null);
            return true;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    private final boolean cloneUsingJavaApi(ParcelFileDescriptor parcelFileDescriptor, CloneMode cloneMode) {
        long j;
        if (cloneMode == CloneMode.ORIGINAL_ONLY || cloneMode == CloneMode.WHOLE_FILE) {
            ParcelFileDescriptor parcelFileDescriptor2 = this.parcelFileDescriptor;
            if (parcelFileDescriptor2 == null) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor2.getFileDescriptor());
                Result.Companion companion = Result.Companion;
                FileChannel channel = fileOutputStream.getChannel();
                FileChannel channel2 = fileInputStream.getChannel();
                int i = WhenMappings.$EnumSwitchMapping$1[cloneMode.ordinal()];
                if (i == 1) {
                    j = channel2.size();
                } else if (i == 2) {
                    j = (long) nativeGetOriginalDataLength(this.nativePointer);
                    if (j < 0) {
                        Log.w(TAG, Intrinsics.stringPlus("Read original data length failed with result ", Long.valueOf(j)));
                        j = channel2.size();
                    }
                } else {
                    throw new UnsupportedOperationException();
                }
                long position = channel2.position();
                channel2.position(0L);
                long transferFrom = channel.transferFrom(channel2, 0, j);
                channel2.position(position);
                Log.d(TAG, "Successful clone file size " + transferFrom + ", total size " + j);
                th = null;
                CloseableKt.closeFinally(fileInputStream, th);
                return true;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            Log.e(TAG, Intrinsics.stringPlus("Not support clone by java api with mode ", cloneMode));
            return false;
        }
    }

    @JvmStatic
    public static final boolean eraseExtensionData(Context context, Uri uri) {
        return Companion.eraseExtensionData(context, uri);
    }

    public final boolean isAvailable() {
        if (this.nativePointer != 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final native int nativeAddExtensionData(long j, byte[] bArr, byte[] bArr2, int i);

    /* access modifiers changed from: private */
    public final native int nativeBeginWrite(long j);

    /* access modifiers changed from: private */
    public final native int nativeCopyAllExtensionData(long j, long j2);

    /* access modifiers changed from: private */
    public final native int nativeEndWrite(long j);

    private final native byte[] nativeGetExtensionData(long j, byte[] bArr);

    private final native int nativeGetExtensionDataOffset(long j, byte[] bArr);

    private final native byte[] nativeGetOriginalData(long j);

    private final native int nativeGetOriginalDataLength(long j);

    private final native byte[] nativeGetTag(long j);

    private final native boolean nativeIsExtendFileType(long j);

    private final native int nativeReleaseContainer(long j);

    private final native long nativeSetDataSource(int i, int i2, int i3);

    /* access modifiers changed from: private */
    public final native int nativeSetOriginalData(long j, byte[] bArr, int i);

    private final native int nativeSetOriginalReservedSpace(int i);

    /* access modifiers changed from: private */
    public final native int nativeSetTag(long j, byte[] bArr);

    public static /* synthetic */ boolean setDataSource$default(FileExtendedContainer fileExtendedContainer, String str, OpenFileMode openFileMode, int i, Object obj) {
        if ((i & 2) != 0) {
            openFileMode = OpenFileMode.MODE_READ;
        }
        return fileExtendedContainer.setDataSource(str, openFileMode);
    }

    /* JADX INFO: finally extract failed */
    private final boolean setDataSourceInternal(ParcelFileDescriptor parcelFileDescriptor, boolean z, OpenFileMode openFileMode) {
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            if (isAvailable()) {
                Log.e(TAG, "Container is in use now, should not call setDataSource.");
                readLock.unlock();
                return false;
            }
            this.nativePointer = nativeSetDataSource(parcelFileDescriptor.getFd(), toFileFDMode(openFileMode).getMode(), DataSourceMode.MODE_FILE.getMode());
            this.parcelFileDescriptor = parcelFileDescriptor;
            this.isFdOpenedInternal = z;
            this.openFileMode = openFileMode;
            readLock.unlock();
            return true;
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public static /* synthetic */ boolean setDataSourceInternal$default(FileExtendedContainer fileExtendedContainer, ParcelFileDescriptor parcelFileDescriptor, boolean z, OpenFileMode openFileMode, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            openFileMode = OpenFileMode.MODE_READ;
        }
        return fileExtendedContainer.setDataSourceInternal(parcelFileDescriptor, z, openFileMode);
    }

    private final FileFdMode toFileFDMode(OpenFileMode openFileMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[openFileMode.ordinal()];
        if (i == 1) {
            return FileFdMode.READ_ONLY;
        }
        if (i == 2) {
            return FileFdMode.READ_AND_WRITE;
        }
        if (i == 3) {
            return FileFdMode.READ_AND_WRITE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean clone(String str, CloneMode cloneMode) {
        int i;
        Object obj;
        ParcelFileDescriptor open;
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(cloneMode, "cloneMode");
        File file = new File(str);
        int i2 = WhenMappings.$EnumSwitchMapping$1[cloneMode.ordinal()];
        if (i2 == 1 || i2 == 2) {
            i = 1006632960;
        } else if (i2 == 3) {
            i = 939524096;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        try {
            Result.Companion companion = Result.Companion;
            open = ParcelFileDescriptor.open(file, i);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (open == null) {
            obj = Result.m99constructorimpl(Integer.valueOf(Log.e(TAG, "Open file path returns null when clone file.")));
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 == null) {
                return false;
            }
            Log.e(TAG, Intrinsics.stringPlus("Open file path failed when clone file with exception ", r4.getMessage()));
            return false;
        }
        boolean clone = clone(open, cloneMode);
        Log.d(TAG, "Clone file with path and mode " + cloneMode + " success? " + clone);
        CloseableKt.closeFinally(open, null);
        return clone;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i;
        ParcelFileDescriptor parcelFileDescriptor;
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        int i3 = 0;
        while (i3 < i) {
            i3++;
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            nativeReleaseContainer(this.nativePointer);
            this.nativePointer = 0;
            if (this.isFdOpenedInternal && (parcelFileDescriptor = this.parcelFileDescriptor) != null) {
                parcelFileDescriptor.close();
            }
            Log.d(TAG, "Close file extend container instance success.");
        } finally {
            while (i2 < i) {
                i2++;
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    public final Editor editor() {
        if (this.openFileMode != OpenFileMode.MODE_READ) {
            return new Editor(this);
        }
        Log.e(TAG, "[Editor], current openFileMode is READ_ONLY, should setDataSource with MODE_READ_AND_WRITE");
        return null;
    }

    public final byte[] getExtensionData(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "itemName");
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Log.w(TAG, "Extension name is empty, just return empty content.");
                return null;
            } else if (!isAvailable()) {
                Log.e(TAG, "Instance is closed when get extension data, should call setDataSource first.");
                return null;
            } else {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                return nativeGetExtensionData(this.nativePointer, bytes);
            }
        } finally {
            readLock.unlock();
        }
    }

    public final int getExtensionDataOffset(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "itemName");
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Log.w(TAG, "Extension name is empty");
                return -1;
            } else if (!isAvailable()) {
                Log.e(TAG, "Instance is closed when get extension data offset, should call setDataSource first.");
                return -1;
            } else {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                return nativeGetExtensionDataOffset(this.nativePointer, bytes);
            }
        } finally {
            readLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final byte[] getOriginalData() {
        boolean z;
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            if (!isAvailable()) {
                Log.e(TAG, "Instance is closed when get original data, should call setDataSource first.");
                readLock.unlock();
                return null;
            }
            byte[] nativeGetOriginalData = nativeGetOriginalData(this.nativePointer);
            if (nativeGetOriginalData != null) {
                z = true;
            } else {
                z = false;
            }
            Log.d(TAG, Intrinsics.stringPlus("Get original data success? ", Boolean.valueOf(z)));
            readLock.unlock();
            return nativeGetOriginalData;
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final int getOriginalDataLength() {
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            if (!isAvailable()) {
                Log.e(TAG, "Instance is closed when get original data, should call setDataSource first.");
                readLock.unlock();
                return -1;
            }
            int nativeGetOriginalDataLength = nativeGetOriginalDataLength(this.nativePointer);
            readLock.unlock();
            return nativeGetOriginalDataLength;
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final String getTag() {
        String str;
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            String str2 = null;
            if (!isAvailable()) {
                Log.e(TAG, "Instance is closed when get tag, should call setDataSource first.");
                return null;
            }
            byte[] nativeGetTag = nativeGetTag(this.nativePointer);
            if (nativeGetTag == null) {
                str = null;
            } else {
                str = new String(nativeGetTag, Charsets.UTF_8);
            }
            if (str == null) {
                Log.w(TAG, "Tag array is null.");
            } else {
                str2 = str;
            }
            return str2;
        } finally {
            readLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean isExtendFileType() {
        ReentrantReadWriteLock.ReadLock readLock = this.lock.readLock();
        readLock.lock();
        try {
            if (!isAvailable()) {
                Log.e(TAG, "Instance is closed when check file type, should call setDataSource first.");
                readLock.unlock();
                return false;
            }
            boolean nativeIsExtendFileType = nativeIsExtendFileType(this.nativePointer);
            readLock.unlock();
            return nativeIsExtendFileType;
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final boolean setDataSource(String str, OpenFileMode openFileMode) {
        int i;
        Object obj;
        ParcelFileDescriptor open;
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        int i2 = WhenMappings.$EnumSwitchMapping$0[openFileMode.ordinal()];
        if (i2 == 1) {
            i = 268435456;
        } else if (i2 == 2) {
            i = 805306368;
        } else if (i2 == 3) {
            i = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        try {
            Result.Companion companion = Result.Companion;
            open = ParcelFileDescriptor.open(new File(str), i);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (open == null) {
            obj = Result.m99constructorimpl(Integer.valueOf(Log.e(TAG, "Open file path failed with null value returned.")));
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 == null) {
                return false;
            }
            Log.e(TAG, Intrinsics.stringPlus("Open file path failed with exception ", r10.getMessage()));
            return false;
        }
        boolean dataSourceInternal$default = setDataSourceInternal$default(this, open, false, openFileMode, 2, null);
        Log.e(TAG, "Set data source with file path success? " + dataSourceInternal$default + FilenameUtils.EXTENSION_SEPARATOR);
        if (!dataSourceInternal$default) {
            open.close();
        }
        return dataSourceInternal$default;
    }

    public static /* synthetic */ boolean clone$default(FileExtendedContainer fileExtendedContainer, Context context, Uri uri, CloneMode cloneMode, int i, Object obj) {
        if ((i & 4) != 0) {
            cloneMode = CloneMode.WHOLE_FILE;
        }
        return fileExtendedContainer.clone(context, uri, cloneMode);
    }

    @JvmStatic
    public static final boolean eraseExtensionData(String str) {
        return Companion.eraseExtensionData(str);
    }

    public static /* synthetic */ boolean setDataSource$default(FileExtendedContainer fileExtendedContainer, Context context, Uri uri, OpenFileMode openFileMode, int i, Object obj) {
        if ((i & 4) != 0) {
            openFileMode = OpenFileMode.MODE_READ;
        }
        return fileExtendedContainer.setDataSource(context, uri, openFileMode);
    }

    public static /* synthetic */ boolean clone$default(FileExtendedContainer fileExtendedContainer, ParcelFileDescriptor parcelFileDescriptor, CloneMode cloneMode, int i, Object obj) {
        if ((i & 2) != 0) {
            cloneMode = CloneMode.WHOLE_FILE;
        }
        return fileExtendedContainer.clone(parcelFileDescriptor, cloneMode);
    }

    public static /* synthetic */ boolean setDataSource$default(FileExtendedContainer fileExtendedContainer, ParcelFileDescriptor parcelFileDescriptor, OpenFileMode openFileMode, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            openFileMode = OpenFileMode.MODE_READ;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return fileExtendedContainer.setDataSource(parcelFileDescriptor, openFileMode, z);
    }

    public final boolean eraseExtensionData() {
        if (!isExtendFileType()) {
            return true;
        }
        int originalDataLength = getOriginalDataLength();
        if (originalDataLength <= 0) {
            Log.e(TAG, Intrinsics.stringPlus("Original data length is invalid with value ", Integer.valueOf(originalDataLength)));
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.parcelFileDescriptor;
        if (parcelFileDescriptor != null) {
            try {
                Result.Companion companion = Result.Companion;
                long j = Os.fstat(parcelFileDescriptor.getFileDescriptor()).st_size;
                long j2 = (long) originalDataLength;
                int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                if (i < 0) {
                    Log.e(TAG, "File total length " + j + " smaller than original data length " + originalDataLength);
                    return false;
                }
                if (i > 0) {
                    Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                    Os.ftruncate(parcelFileDescriptor.getFileDescriptor(), j2);
                }
                return true;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r10 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r0 = Result.m102exceptionOrNullimpl(r10);
                if (r0 != null) {
                    Log.e(TAG, Intrinsics.stringPlus("Failed to erase extension data with exception ", r0.getMessage()));
                }
                Result.m98boximpl(r10);
            }
        }
        return false;
    }

    public final boolean setDataSource(Context context, Uri uri, OpenFileMode openFileMode) {
        Object obj;
        ParcelFileDescriptor openFileDescriptor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        try {
            Result.Companion companion = Result.Companion;
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, openFileMode.getMode());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (openFileDescriptor == null) {
            obj = Result.m99constructorimpl(Integer.valueOf(Log.e(TAG, Intrinsics.stringPlus("Open file uri failed with null value returned. ", uri))));
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 == null) {
                return false;
            }
            Log.e(TAG, Intrinsics.stringPlus("Open file uri failed with exception ", r9.getMessage()));
            return false;
        }
        boolean dataSourceInternal$default = setDataSourceInternal$default(this, openFileDescriptor, false, openFileMode, 2, null);
        Log.e(TAG, "Set data source with uri success? " + dataSourceInternal$default + FilenameUtils.EXTENSION_SEPARATOR);
        if (!dataSourceInternal$default) {
            openFileDescriptor.close();
        }
        return dataSourceInternal$default;
    }

    public final boolean clone(Context context, Uri uri, CloneMode cloneMode) {
        String str;
        Object obj;
        ParcelFileDescriptor openFileDescriptor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cloneMode, "cloneMode");
        int i = WhenMappings.$EnumSwitchMapping$1[cloneMode.ordinal()];
        if (i == 1 || i == 2) {
            str = OpenFileMode.MODE_READ_AND_WRITE_AND_TRUNC.getMode();
        } else if (i == 3) {
            str = OpenFileMode.MODE_READ_AND_WRITE.getMode();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        try {
            Result.Companion companion = Result.Companion;
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (openFileDescriptor == null) {
            obj = Result.m99constructorimpl(Integer.valueOf(Log.e(TAG, "Open file path failed when clone file with null value.")));
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 == null) {
                return false;
            }
            Log.e(TAG, Intrinsics.stringPlus("Failed to open file uri when clone with exception ", r4.getMessage()));
            return false;
        }
        boolean clone = clone(openFileDescriptor, cloneMode);
        Log.d(TAG, "Clone file with uri and mode " + cloneMode + " success? " + clone);
        CloseableKt.closeFinally(openFileDescriptor, null);
        return clone;
    }

    public final boolean setDataSource(ParcelFileDescriptor parcelFileDescriptor, OpenFileMode openFileMode, boolean z) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "descriptor");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        return setDataSourceInternal(parcelFileDescriptor, z, openFileMode);
    }

    private final boolean clone(ParcelFileDescriptor parcelFileDescriptor, CloneMode cloneMode) {
        int i = WhenMappings.$EnumSwitchMapping$1[cloneMode.ordinal()];
        if (i == 1 || i == 2) {
            return cloneUsingJavaApi(parcelFileDescriptor, cloneMode);
        }
        if (i == 3) {
            return cloneUsingExtendedLib(parcelFileDescriptor, cloneMode);
        }
        throw new NoWhenBranchMatchedException();
    }
}
