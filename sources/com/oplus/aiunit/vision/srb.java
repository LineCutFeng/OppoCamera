package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSSelectedSubsProcessManager.kt */
@SourceDebugExtension({"SMAP\nLnSSelectedSubsProcessManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSSelectedSubsProcessManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSSelectedSubsProcessManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1855#2,2:223\n1855#2,2:225\n*S KotlinDebug\n*F\n+ 1 LnSSelectedSubsProcessManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSSelectedSubsProcessManager\n*L\n55#1:223,2\n101#1:225,2\n*E\n"})
/* loaded from: classes8.dex */
public final class srb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10048a;

    /* compiled from: LnSSelectedSubsProcessManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmap] check if saved file exists fail, cause: ";
        }
    }

    /* compiled from: LnSSelectedSubsProcessManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ tt7 $targetFile;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, tt7 tt7) {
            super(0);
            this.$bitmap = bitmap;
            this.$targetFile = tt7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveBitmap] BitmapSaveUtils.saveBitmap return null with uri lock, bitmap size: ");
            mqa.a(this.$bitmap, sb, " * ");
            rpb.a(this.$bitmap, sb, ", file path: ");
            sb.append(f87.f(this.$targetFile.o()));
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            return sb.toString();
        }
    }

    /* compiled from: LnSSelectedSubsProcessManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmap] check if saved file exists fail, cause: ";
        }
    }

    /* compiled from: LnSSelectedSubsProcessManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveBitmap] BitmapSaveUtils.saveBitmap return null, bitmap size: ");
            mqa.a(this.$bitmap, sb, " * ");
            sb.append(this.$bitmap.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: LnSSelectedSubsProcessManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $isSavedFileExists;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.BooleanRef booleanRef) {
            super(0);
            this.$isSavedFileExists = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmap] isSavedFileExists: " + this.$isSavedFileExists.element;
        }
    }

    public srb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10048a = context;
    }

    @WorkerThread
    public static boolean a(Bitmap bitmap, tt7 tt7, Uri uri, boolean z) {
        Object obj;
        int i;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (z) {
            GalleryFileProvider.Companion.getClass();
            ReentrantReadWriteLock i2 = GalleryFileProvider.a.i(uri);
            ReentrantReadWriteLock.ReadLock readLock = i2.readLock();
            int i3 = 0;
            if (i2.getWriteHoldCount() == 0) {
                i = i2.getReadHoldCount();
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < i; i4++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = i2.writeLock();
            writeLock.lock();
            try {
                tt7 a2 = l52.a(bitmap, bitmap.getColorSpace(), tt7, Bitmap.CompressFormat.PNG, 100);
                if (a2 != null) {
                    Result.Companion companion = Result.Companion;
                    booleanRef.element = a2.e();
                    Throwable r9 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r9 != null) {
                        kg8.q("LnSSelectedSubsProcessManager", r9, a.INSTANCE);
                    }
                } else {
                    kg8.u("LnSSelectedSubsProcessManager", null, new b(bitmap, tt7), 2);
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                while (i3 < i) {
                    readLock.lock();
                    i3++;
                }
                writeLock.unlock();
            }
        } else {
            tt7 a3 = l52.a(bitmap, bitmap.getColorSpace(), tt7, Bitmap.CompressFormat.PNG, 100);
            if (a3 != null) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    booleanRef.element = a3.e();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r92 = Result.m102exceptionOrNullimpl(obj);
                if (r92 != null) {
                    kg8.q("LnSSelectedSubsProcessManager", r92, c.INSTANCE);
                }
            } else {
                kg8.u("LnSSelectedSubsProcessManager", null, new d(bitmap), 2);
            }
        }
        kg8.i("LnSSelectedSubsProcessManager", new e(booleanRef), 2);
        return booleanRef.element;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x0080 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlin.jvm.functions.Function4] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26, types: [kotlin.jvm.functions.Function4] */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:2|(2:4|(4:6|8|92|9))|7|8|92|9|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0080, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0130 A[Catch: all -> 0x006a, TRY_ENTER, TryCatch #2 {all -> 0x006a, blocks: (B:16:0x0060, B:64:0x0121, B:68:0x0130, B:71:0x0146), top: B:94:0x0060 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0146 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #2 {all -> 0x006a, blocks: (B:16:0x0060, B:64:0x0121, B:68:0x0130, B:71:0x0146), top: B:94:0x0060 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x017a  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(android.graphics.Bitmap r17, java.lang.String r18, java.lang.String r19, boolean r20, com.oplus.gallery.standard_lib.file.UriType r21, com.oplus.aiunit.vision.z1g.a r22, kotlin.coroutines.Continuation r23) {
        /*
        // Method dump skipped, instructions count: 454
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.srb.b(android.graphics.Bitmap, java.lang.String, java.lang.String, boolean, com.oplus.gallery.standard_lib.file.UriType, com.oplus.aiunit.vision.z1g$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
