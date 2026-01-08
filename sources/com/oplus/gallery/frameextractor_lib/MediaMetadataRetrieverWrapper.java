package com.oplus.gallery.frameextractor_lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import android.util.Size;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.h21;
import com.oplus.aiunit.vision.tgc;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import com.oplus.tblplayer.retriever.IMediaMetadataRetriever;
import java.io.FileDescriptor;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaMetadataRetrieverWrapper.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bH\u0016J*\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0016\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001fH\u0002J\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0016J \u0010 \u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0016J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/MediaMetadataRetrieverWrapper;", "Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever;", "()V", "retriever", "Lcom/oplus/tblplayer/retriever/IMediaMetadataRetriever;", "extractMetadata", "", "keyCode", "", "getBitRate", "", "getCodecType", "getColorStandard", "getColorTransfer", "getFps", "", "getFrameAtTime", "Landroid/graphics/Bitmap;", "timeUs", "option", "getScaledFrameAtTime", "dstWidth", "dstHeight", "getVideoHeight", "getVideoResolution", "Landroid/util/Size;", "getVideoWidth", "release", "", "runWithTryCatching", "setDataSourceFun", "Lkotlin/Function0;", "setDataSource", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "fd", "Ljava/io/FileDescriptor;", "offset", SearchProtocol.QUERY_LENGTH, "filePath", "Companion", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class MediaMetadataRetrieverWrapper implements IMediaMetadataRetriever {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "MediaMetadataRetrieverWrapper";
    private IMediaMetadataRetriever retriever = new com.oplus.tblplayer.retriever.MediaMetadataRetrieverWrapper();

    /* compiled from: MediaMetadataRetrieverWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/MediaMetadataRetrieverWrapper$Companion;", "", "()V", "TAG", "", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void runWithTryCatching(Function0<Unit> function0) {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            function0.invoke();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            Log.e(TAG, "runWithTryCatching setDataSource fail " + r0.getMessage());
            release();
            this.retriever = new com.oplus.tblplayer.retriever.MediaMetadataRetrieverWrapper();
            try {
                function0.invoke();
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
            if (r3 != null) {
                Log.e(TAG, "runWithTryCatching setDataSource twice fail " + r3.getMessage());
                throw new IllegalArgumentException(r3.getMessage(), r3.getCause());
            }
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever, java.lang.AutoCloseable
    public void close() {
        IMediaMetadataRetriever.DefaultImpls.close(this);
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public String extractMetadata(int i) {
        return this.retriever.extractMetadata(i);
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public long getBitRate() {
        return e8k.k(extractMetadata(20));
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public String getCodecType() {
        String extractMetadata = extractMetadata(40);
        if (extractMetadata == null) {
            return "";
        }
        return extractMetadata;
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public int getColorStandard() {
        return e8k.j(extractMetadata(35));
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public int getColorTransfer() {
        return e8k.j(extractMetadata(36));
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public float getFps() {
        long k = e8k.k(this.retriever.extractMetadata(9));
        long k2 = e8k.k(this.retriever.extractMetadata(32));
        if (k <= 0 || k2 <= 0) {
            return 0.0f;
        }
        return tgc.z(((float) k2) / (((float) k) / ((float) 1000)), 2, RoundingMode.HALF_EVEN);
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public Bitmap getFrameAtTime(long j, int i) {
        try {
            return this.retriever.getFrameAtTime(j, i);
        } catch (Exception e) {
            Log.e(TAG, "getFrameAtTime, error=" + e);
            return null;
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public Bitmap getScaledFrameAtTime(long j, int i, int i2, int i3) {
        try {
            if (i2 == 0 || i3 == 0) {
                return this.retriever.getFrameAtTime(j, i);
            }
            return this.retriever.getScaledFrameAtTime(j, i, i2, i3);
        } catch (Exception e) {
            while (true) {
                Log.e(TAG, "getScaledFrameAtTime, error=" + e);
                return null;
            }
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public int getVideoHeight() {
        return e8k.j(extractMetadata(19));
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public Size getVideoResolution() {
        int videoWidth = getVideoWidth();
        int videoHeight = getVideoHeight();
        int j = e8k.j(extractMetadata(24));
        if (videoWidth == 0 || videoHeight == 0) {
            return null;
        }
        if (h21.a(j)) {
            return new Size(videoHeight, videoWidth);
        }
        return new Size(videoWidth, videoHeight);
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public int getVideoWidth() {
        return e8k.j(extractMetadata(18));
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public void release() {
        this.retriever.release();
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public void setDataSource(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        runWithTryCatching(new Function0<Unit>(this, str) { // from class: com.oplus.gallery.frameextractor_lib.MediaMetadataRetrieverWrapper$setDataSource$1
            final /* synthetic */ String $filePath;
            final /* synthetic */ MediaMetadataRetrieverWrapper this$0;

            {
                this.this$0 = r1;
                this.$filePath = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.retriever.setDataSource(this.$filePath);
            }
        });
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public void setDataSource(FileDescriptor fileDescriptor) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        runWithTryCatching(new Function0<Unit>(this, fileDescriptor) { // from class: com.oplus.gallery.frameextractor_lib.MediaMetadataRetrieverWrapper$setDataSource$2
            final /* synthetic */ FileDescriptor $fd;
            final /* synthetic */ MediaMetadataRetrieverWrapper this$0;

            {
                this.this$0 = r1;
                this.$fd = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.retriever.setDataSource(this.$fd);
            }
        });
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        runWithTryCatching(new Function0<Unit>(this, fileDescriptor, j, j2) { // from class: com.oplus.gallery.frameextractor_lib.MediaMetadataRetrieverWrapper$setDataSource$3
            final /* synthetic */ FileDescriptor $fd;
            final /* synthetic */ long $length;
            final /* synthetic */ long $offset;
            final /* synthetic */ MediaMetadataRetrieverWrapper this$0;

            {
                this.this$0 = r1;
                this.$fd = r2;
                this.$offset = r3;
                this.$length = r5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.retriever.setDataSource(this.$fd, this.$offset, this.$length);
            }
        });
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever
    public void setDataSource(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        runWithTryCatching(new Function0<Unit>(this, context, uri) { // from class: com.oplus.gallery.frameextractor_lib.MediaMetadataRetrieverWrapper$setDataSource$4
            final /* synthetic */ Context $context;
            final /* synthetic */ Uri $uri;
            final /* synthetic */ MediaMetadataRetrieverWrapper this$0;

            {
                this.this$0 = r1;
                this.$context = r2;
                this.$uri = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.retriever.setDataSource(this.$context, this.$uri);
            }
        });
    }
}
