package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Size;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetadataRetrieverUtils.kt */
/* loaded from: classes10.dex */
public final class emc {

    /* compiled from: MediaMetadataRetrieverUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $heightStr;
        final /* synthetic */ String $widthStr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(0);
            this.$widthStr = str;
            this.$heightStr = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getRetrieverInfoData width or height is null, width=" + this.$widthStr + ", height=" + this.$heightStr;
        }
    }

    /* compiled from: MediaMetadataRetrieverUtils.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $originalHeight;
        final /* synthetic */ int $originalWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$originalWidth = i;
            this.$originalHeight = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getRetrieverInfoData width or height is 0, width=" + this.$originalWidth + ", height=" + this.$originalHeight;
        }
    }

    /* compiled from: MediaMetadataRetrieverUtils.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $heightStr;
        final /* synthetic */ String $widthStr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2) {
            super(0);
            this.$widthStr = str;
            this.$heightStr = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getRetrieverInfoData parse width/height failed, width=" + this.$widthStr + ", height=" + this.$heightStr;
        }
    }

    @JvmStatic
    public static final String a(Uri uri, Long l, Long l2) {
        if (uri == null) {
            kg8.l("MediaMetadataRetrieverUtils", 3, "extractMetadata contentUri is null", null);
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            Result.Companion companion = Result.Companion;
            ut7 j = ut7.j();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ParcelFileDescriptor e = j.e(context, uri);
            if (e != null) {
                Intrinsics.checkNotNull(e);
                if (l == null || l2 == null) {
                    mediaMetadataRetriever.setDataSource(e.getFileDescriptor());
                } else {
                    mediaMetadataRetriever.setDataSource(e.getFileDescriptor(), l.longValue(), l2.longValue());
                }
                String extractMetadata = mediaMetadataRetriever.extractMetadata(1001);
                CloseableKt.closeFinally(e, null);
                AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                return extractMetadata;
            }
            Throwable r13 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(null));
            if (r13 != null) {
                kg8.l("MediaMetadataRetrieverUtils", 3, "getRetrieverInfoData NumberFormatException uri = " + uri, r13);
            }
            AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
            return null;
        }
    }

    @JvmStatic
    public static final Size b(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        int parseInt;
        String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        if (TextUtils.isEmpty(extractMetadata) || TextUtils.isEmpty(extractMetadata2)) {
            kg8.c("MediaMetadataRetrieverUtils", 3, new a(extractMetadata, extractMetadata2));
            return null;
        }
        int i2 = 0;
        if (extractMetadata != null) {
            try {
                parseInt = Integer.parseInt(extractMetadata);
            } catch (NumberFormatException e) {
                kg8.m("MediaMetadataRetrieverUtils", 3, e, new c(extractMetadata, extractMetadata2));
                return null;
            }
        } else {
            parseInt = 0;
        }
        if (extractMetadata2 != null) {
            i2 = Integer.parseInt(extractMetadata2);
        }
        if (!(parseInt == 0 || i2 == 0)) {
            if (i == 90 || i == 270) {
                return new Size(i2, parseInt);
            }
            return new Size(parseInt, i2);
        }
        kg8.c("MediaMetadataRetrieverUtils", 3, new b(parseInt, i2));
        return null;
    }
}
