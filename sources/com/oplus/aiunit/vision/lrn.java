package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.Int64Ref;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public abstract class lrn implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f6891a;
    public final Uri b;

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function2<ParcelFileDescriptor, ParcelFileDescriptor, Boolean> {
        final /* synthetic */ lrn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lrn lrn) {
            super(2);
            this.this$0 = lrn;
        }

        public final Boolean invoke(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
            Object obj;
            Intrinsics.checkNotNullParameter(parcelFileDescriptor, "srcPfd");
            Intrinsics.checkNotNullParameter(parcelFileDescriptor2, "dstPfd");
            lrn lrn = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                File k = lrn.k();
                boolean z = false;
                if (k != null && lrn.X(parcelFileDescriptor, parcelFileDescriptor2, k)) {
                    lrn.m(parcelFileDescriptor, parcelFileDescriptor2);
                    if (lrn.a(lrn, parcelFileDescriptor2, k)) {
                        z = true;
                    }
                }
                obj = Result.m99constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            lrn lrn2 = this.this$0;
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.l("WatermarkFileOperation", 3, "[run] err msg = ", r6);
                lrn2.close();
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return Boolean.valueOf(((Boolean) obj).booleanValue());
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[syncOriginalFileInfo] resultFile not found.";
        }
    }

    public lrn(Uri uri, Uri uri2) {
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(uri2, "dstUri");
        this.f6891a = uri;
        this.b = uri2;
    }

    public static final boolean a(lrn lrn, ParcelFileDescriptor parcelFileDescriptor, File file) {
        th = null;
        if (!file.exists()) {
            kg8.s("WatermarkFileOperation", 3, th, jrn.INSTANCE, 4);
            return false;
        }
        if (Intrinsics.areEqual(file.getAbsolutePath(), lrn.b.getPath())) {
            kg8.c("WatermarkFileOperation", 3, krn.INSTANCE);
        } else {
            ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 805306368);
            try {
                FileDescriptor fileDescriptor = open.getFileDescriptor();
                Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                FileDescriptor fileDescriptor2 = parcelFileDescriptor.getFileDescriptor();
                Intrinsics.checkNotNullExpressionValue(fileDescriptor2, "getFileDescriptor(...)");
                c(lrn, fileDescriptor, fileDescriptor2, 0, 12);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(open, th);
                }
            }
        }
        return true;
    }

    public static void c(lrn lrn, FileDescriptor fileDescriptor, FileDescriptor fileDescriptor2, long j, int i) {
        Object obj;
        long j2;
        if ((i & 4) != 0) {
            j = 0;
        }
        lrn.getClass();
        try {
            Result.Companion companion = Result.Companion;
            j2 = Os.fstat(fileDescriptor).st_size - j;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (j2 <= 0) {
            kg8.H("WatermarkFileOperation", 3, new hrn(j2));
            return;
        }
        Os.sendfile(fileDescriptor2, fileDescriptor, new Int64Ref(j), j2);
        obj = Result.m99constructorimpl(Boolean.TRUE);
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.s("WatermarkFileOperation", 3, null, new irn(r8), 4);
            obj = Boolean.FALSE;
        }
        ((Boolean) obj).booleanValue();
    }

    public static void s(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        b.c t = com.oplus.gallery.foundation.exif.raw.b.t(parcelFileDescriptor.getFileDescriptor());
        if (t == null) {
            kg8.l("WatermarkFileOperation", 3, "[syncExifData] readExif got null, Skip.", null);
        } else {
            com.oplus.gallery.foundation.exif.raw.b.D(parcelFileDescriptor2.getFileDescriptor(), t);
        }
    }

    public final void Q(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        try {
            th = null;
            if (!fileExtendedContainer.setDataSource(parcelFileDescriptor, OpenFileMode.MODE_READ, false)) {
                kg8.s("WatermarkFileOperation", 3, th, mrn.INSTANCE, 4);
            } else if (!fileExtendedContainer.isExtendFileType()) {
                kg8.c("WatermarkFileOperation", 3, nrn.INSTANCE);
            } else {
                FileDescriptor fileDescriptor = parcelFileDescriptor2.getFileDescriptor();
                Os.lseek(fileDescriptor, 0, OsConstants.SEEK_END);
                FileDescriptor fileDescriptor2 = parcelFileDescriptor.getFileDescriptor();
                Intrinsics.checkNotNullExpressionValue(fileDescriptor2, "getFileDescriptor(...)");
                Intrinsics.checkNotNull(fileDescriptor);
                c(this, fileDescriptor2, fileDescriptor, (long) fileExtendedContainer.getOriginalDataLength(), 8);
                Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public boolean X(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, File file) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "srcPfd");
        Intrinsics.checkNotNullParameter(parcelFileDescriptor2, "dstPfd");
        Intrinsics.checkNotNullParameter(file, "resultFile");
        th = null;
        if (!file.exists()) {
            kg8.s("WatermarkFileOperation", 3, th, b.INSTANCE, 4);
            return false;
        }
        if (Intrinsics.areEqual(file.getAbsolutePath(), this.b.getPath())) {
            s(parcelFileDescriptor, parcelFileDescriptor2);
            Q(parcelFileDescriptor, parcelFileDescriptor2);
        } else {
            ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 805306368);
            try {
                Intrinsics.checkNotNull(open);
                s(parcelFileDescriptor, open);
                Q(parcelFileDescriptor, open);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(open, th);
                }
            }
        }
        return true;
    }

    public abstract File k();

    public abstract void m(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    @WorkerThread
    public final boolean n() {
        a aVar = new a(this);
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        ParcelFileDescriptor d = oc7.d(context, this.f6891a, "r", "WatermarkFileOperation");
        try {
            if (d == null) {
                kg8.s("WatermarkFileOperation", 3, th, frn.INSTANCE, 4);
            } else {
                Uri uri = this.b;
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                ParcelFileDescriptor d2 = oc7.d(context2, uri, "w", "WatermarkFileOperation");
                if (d2 == null) {
                    kg8.s("WatermarkFileOperation", 3, th, grn.INSTANCE, 4);
                    CloseableKt.closeFinally(d2, th);
                } else {
                    boolean booleanValue = aVar.invoke((a) d, d2).booleanValue();
                    CloseableKt.closeFinally(d2, th);
                    return booleanValue;
                }
            }
            return false;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                CloseableKt.closeFinally(d, th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
