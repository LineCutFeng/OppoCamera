package com.oplus.gallery.openabilitypage.watermark.operator;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.system.Int64Ref;
import android.system.Os;
import androidx.annotation.WorkerThread;
import androidx.core.provider.FontsContractCompat;
import com.android.providers.downloads.Downloads;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.oplus.aiunit.vision.aqa;
import com.oplus.aiunit.vision.brn;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.gqa;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.jz9;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.oc7;
import com.oplus.aiunit.vision.orn;
import com.oplus.aiunit.vision.t90;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.io.File;
import java.io.FileDescriptor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.parcelize.Parcelize;

/* compiled from: VideoWatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nVideoWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/VideoWatermarkOperator\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,448:1\n29#2:449\n29#2:452\n81#3:450\n81#3:453\n1#4:451\n344#5,3:454\n*S KotlinDebug\n*F\n+ 1 VideoWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/VideoWatermarkOperator\n*L\n93#1:449\n180#1:452\n93#1:450\n180#1:453\n216#1:454,3\n*E\n"})
/* loaded from: classes9.dex */
public final class VideoWatermarkOperator implements gqa {

    /* compiled from: VideoWatermarkOperator.kt */
    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/openabilitypage/watermark/operator/VideoWatermarkOperator$VideoInfo;", "Landroid/os/Parcelable;", "filePartOffset", "", "filePartLength", "(JJ)V", "getFilePartLength", "()J", "getFilePartOffset", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class VideoInfo implements Parcelable {
        public static final Parcelable.Creator<VideoInfo> CREATOR = new a();
        private final long filePartLength;
        private final long filePartOffset;

        /* compiled from: VideoWatermarkOperator.kt */
        /* loaded from: classes9.dex */
        public static final class a implements Parcelable.Creator<VideoInfo> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final VideoInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new VideoInfo(parcel.readLong(), parcel.readLong());
            }

            /* Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final VideoInfo[] newArray(int i) {
                return new VideoInfo[i];
            }
        }

        public VideoInfo() {
            this(0, 0, 3, null);
        }

        public static /* synthetic */ VideoInfo copy$default(VideoInfo videoInfo, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = videoInfo.filePartOffset;
            }
            if ((i & 2) != 0) {
                j2 = videoInfo.filePartLength;
            }
            return videoInfo.copy(j, j2);
        }

        public final long component1() {
            return this.filePartOffset;
        }

        public final long component2() {
            return this.filePartLength;
        }

        public final VideoInfo copy(long j, long j2) {
            return new VideoInfo(j, j2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoInfo)) {
                return false;
            }
            VideoInfo videoInfo = (VideoInfo) obj;
            if (this.filePartOffset == videoInfo.filePartOffset && this.filePartLength == videoInfo.filePartLength) {
                return true;
            }
            return false;
        }

        public final long getFilePartLength() {
            return this.filePartLength;
        }

        public final long getFilePartOffset() {
            return this.filePartOffset;
        }

        @Override // java.lang.Object
        public int hashCode() {
            return Long.hashCode(this.filePartLength) + (Long.hashCode(this.filePartOffset) * 31);
        }

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("VideoInfo(filePartOffset=");
            sb.append(this.filePartOffset);
            sb.append(", filePartLength=");
            return mu7.a(sb, this.filePartLength, ')');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeLong(this.filePartOffset);
            parcel.writeLong(this.filePartLength);
        }

        public VideoInfo(long j, long j2) {
            this.filePartOffset = j;
            this.filePartLength = j2;
        }

        public /* synthetic */ VideoInfo(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? 0 : j2);
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[exportVideo] uri is supported";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[exportVideo] open uri fail.";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $count;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$count = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[extractClipToDst] count is invalid! count: " + this.$count;
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[extractClipToDst] error: " + this.$it;
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hasWatermark] src_uri is not Uri";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $dstUri;
        final /* synthetic */ Bundle $result;
        final /* synthetic */ Uri $srcUri;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bundle bundle, long j, Uri uri, Uri uri2) {
            super(0);
            this.$result = bundle;
            this.$startTime = j;
            this.$srcUri = uri;
            this.$dstUri = uri2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeWatermark] finish. result_code = ");
            sb.append(jz9.g(this.$result.getInt(FontsContractCompat.Columns.RESULT_CODE, -1)));
            sb.append(", cost = ");
            mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, src_uri = ");
            sb.append(this.$srcUri);
            sb.append(", dst_uri = ");
            sb.append(this.$dstUri);
            return sb.toString();
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] dst_uri is not Uri";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] src_uri cannot read";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] dst_uri cannot write";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] src_uri is not Uri";
        }
    }

    public static final void c(VideoWatermarkOperator videoWatermarkOperator, Uri uri, File file) {
        boolean z;
        videoWatermarkOperator.getClass();
        if (!oc7.g(uri)) {
            String path = uri.getPath();
            if (path == null || path.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !(StringsKt__StringsJVMKt.equals$default(uri.getPath(), file.getAbsolutePath(), false, 2, null))) {
                brn.f2488a.d(file);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @WorkerThread
    public static boolean d(Uri uri, Uri uri2, long j2, long j3) {
        Context context;
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(uri2, "dstUri");
        Throwable th = null;
        if (!oc7.f(uri)) {
            kg8.s("VideoWatermarkOperator", 3, th, a.INSTANCE, 4);
            return false;
        }
        Context context2 = zt4.f13129a;
        Context context3 = context2;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = th;
        }
        ParcelFileDescriptor d2 = oc7.d(context3, uri, "r", "VideoWatermarkOperator");
        if (d2 != null) {
            try {
                Context context4 = zt4.f13129a;
                if (context4 != null) {
                    context = context4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                ParcelFileDescriptor d3 = oc7.d(context, uri2, "rw", "VideoWatermarkOperator");
                if (d3 != null) {
                    FileDescriptor fileDescriptor = d2.getFileDescriptor();
                    Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                    FileDescriptor fileDescriptor2 = d3.getFileDescriptor();
                    Intrinsics.checkNotNullExpressionValue(fileDescriptor2, "getFileDescriptor(...)");
                    return e(fileDescriptor, fileDescriptor2, j2, j3);
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.s("VideoWatermarkOperator", 3, th, b.INSTANCE, 4);
        return false;
    }

    public static boolean e(FileDescriptor fileDescriptor, FileDescriptor fileDescriptor2, long j2, long j3) {
        Object obj;
        if (j3 == 0) {
            j3 = Os.fstat(fileDescriptor).st_size - j2;
        }
        if (j3 <= 0) {
            kg8.H("VideoWatermarkOperator", 3, new c(j3));
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            Os.sendfile(fileDescriptor2, fileDescriptor, new Int64Ref(j2), j3);
            obj = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.s("VideoWatermarkOperator", 3, null, new d(r4), 4);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.gqa
    public final Bundle a(Bundle bundle) {
        Uri uri;
        Uri uri2;
        Throwable th;
        Throwable th2;
        VideoInfo videoInfo;
        Intrinsics.checkNotNullParameter(bundle, "input");
        long currentTimeMillis = System.currentTimeMillis();
        Parcelable parcelable = bundle.getParcelable("src_uri");
        th = 0;
        if (parcelable instanceof Uri) {
            uri = (Uri) parcelable;
        } else {
            uri = th;
        }
        if (uri == null) {
            Bundle a2 = uic.a(FontsContractCompat.Columns.RESULT_CODE, 257);
            kg8.s("VideoWatermarkOperator", 3, th, j.INSTANCE, 4);
            return a2;
        }
        Parcelable parcelable2 = bundle.getParcelable("dst_uri");
        if (parcelable2 instanceof Uri) {
            uri2 = (Uri) parcelable2;
        } else {
            uri2 = th;
        }
        if (uri2 == null) {
            Bundle a3 = uic.a(FontsContractCompat.Columns.RESULT_CODE, 513);
            kg8.s("VideoWatermarkOperator", 3, th, g.INSTANCE, 4);
            return a3;
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        ParcelFileDescriptor d2 = oc7.d(context, uri, "r", "VideoWatermarkOperator");
        try {
            if (d2 == null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt(FontsContractCompat.Columns.RESULT_CODE, 258);
                kg8.s("VideoWatermarkOperator", 3, th, h.INSTANCE, 4);
                return bundle2;
            }
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            d2 = oc7.d(context2, uri2, "w", "VideoWatermarkOperator");
            try {
                if (d2 == null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(FontsContractCompat.Columns.RESULT_CODE, 514);
                    kg8.s("VideoWatermarkOperator", 3, th, i.INSTANCE, 4);
                    CloseableKt.closeFinally(d2, th);
                    return bundle3;
                }
                try {
                    Parcelable parcelable3 = bundle.getParcelable("video_info");
                    if (parcelable3 instanceof VideoInfo) {
                        videoInfo = (VideoInfo) parcelable3;
                    } else {
                        videoInfo = th;
                    }
                    try {
                        int f2 = f(uri, d2, uri2, d2, videoInfo);
                        Bundle bundle4 = new Bundle();
                        bundle4.putInt(FontsContractCompat.Columns.RESULT_CODE, f2);
                        CloseableKt.closeFinally(d2, th);
                        kg8.c("VideoWatermarkOperator", 3, new f(bundle4, currentTimeMillis, uri, uri2));
                        return bundle4;
                    } catch (Throwable th3) {
                        th2 = th3;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, android.util.Size] */
    @Override // com.oplus.aiunit.vision.gqa
    public final Bundle b(Bundle bundle) {
        Uri uri;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        RectF rectF;
        Intrinsics.checkNotNullParameter(bundle, "input");
        Parcelable parcelable = bundle.getParcelable("src_uri");
        th = 0;
        if (parcelable instanceof Uri) {
            uri = (Uri) parcelable;
        } else {
            uri = th;
        }
        if (uri == null) {
            Bundle a2 = uic.a(FontsContractCompat.Columns.RESULT_CODE, 257);
            kg8.s("VideoWatermarkOperator", 3, th, e.INSTANCE, 4);
            return a2;
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = th;
        }
        try {
            aqa aqa = (aqa) autoCloseable;
            if (aqa == null) {
                Bundle bundle2 = new Bundle();
                kg8.l("VideoWatermarkOperator", 3, "[hasWatermark] cannot get ability", th);
                bundle2.putInt(FontsContractCompat.Columns.RESULT_CODE, 769);
                return bundle2;
            }
            orn x = aqa.x(uri, OpenFileMode.MODE_READ);
            if (x == null) {
                Bundle bundle3 = new Bundle();
                kg8.l("VideoWatermarkOperator", 3, "[hasWatermark] cannot get fileOperator", th);
                bundle3.putInt(FontsContractCompat.Columns.RESULT_CODE, 769);
                CloseableKt.closeFinally(x, th);
                return bundle3;
            }
            jsn f8 = x.f8(th);
            if (!f8.i()) {
                f8 = th;
            }
            boolean z = false;
            if (f8 == null) {
                Bundle bundle4 = new Bundle();
                kg8.b("VideoWatermarkOperator", 3, "[hasWatermark] hasWatermark = false");
                bundle4.putInt(FontsContractCompat.Columns.RESULT_CODE, 0);
                bundle4.putBoolean("watermark_result", false);
                CloseableKt.closeFinally(x, th);
                return bundle4;
            }
            Bundle bundle5 = new Bundle();
            bundle5.putInt(FontsContractCompat.Columns.RESULT_CODE, 0);
            t90 t90 = f8.j;
            if (!(t90 == null || (rectF = t90.g) == null || rectF.isEmpty())) {
                z = true;
            }
            bundle5.putBoolean("watermark_result", z);
            CloseableKt.closeFinally(x, th);
            return bundle5;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.Object, kotlin.coroutines.CoroutineContext, android.util.Size] */
    public final int f(Uri uri, ParcelFileDescriptor parcelFileDescriptor, Uri uri2, ParcelFileDescriptor parcelFileDescriptor2, VideoInfo videoInfo) {
        GalleryApplication galleryApplication;
        fqa fqa;
        boolean z;
        RectF rectF;
        int intValue;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            fqa = galleryApplication.a(fqa.class);
        } else {
            fqa = th;
        }
        try {
            fqa fqa2 = fqa;
            if (fqa2 == null) {
                kg8.b("VideoWatermarkOperator", 3, "[removeAiMasterWatermark] ability is null");
                return ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8;
            }
            orn x = fqa2.x(uri, OpenFileMode.MODE_READ);
            if (x == null) {
                kg8.b("VideoWatermarkOperator", 3, "[removeAiMasterWatermark] fileOperator is null");
                CloseableKt.closeFinally(x, th);
                return ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8;
            }
            jsn f8 = x.f8(th);
            if (!f8.i() || !f8.j()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                f8 = th;
            }
            if (f8 == null) {
                kg8.b("VideoWatermarkOperator", 3, "[removeAiMasterWatermark] hasAiMasterWatermark = false");
                CloseableKt.closeFinally(x, th);
                AutoCloseableKt.closeFinally(fqa, th);
                return AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET;
            }
            t90 t90 = f8.j;
            if (!(t90 == null || (rectF = t90.g) == null)) {
                if (!(!rectF.isEmpty())) {
                    rectF = th;
                }
                if (rectF != null) {
                    CloseableKt.closeFinally(x, th);
                    AutoCloseableKt.closeFinally(fqa, th);
                    synchronized (VideoWatermarkOperator.class) {
                        Rect rect = new Rect();
                        rectF.roundOut(rect);
                        intValue = ((Number) BuildersKt__BuildersKt.runBlocking$default(th, new g(rect, videoInfo, parcelFileDescriptor, this, uri, uri2, parcelFileDescriptor2, null), 1, th)).intValue();
                    }
                    return intValue;
                }
            }
            kg8.G(3, "VideoWatermarkOperator", "[removeAiMasterWatermark] videoDisplayRect is null");
            CloseableKt.closeFinally(x, th);
            AutoCloseableKt.closeFinally(fqa, th);
            return 256;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
