package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.cobox.codec.metadata.HDRScheme;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MediaMetaDataExt.kt */
@SourceDebugExtension({"SMAP\nMediaMetaDataExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaMetaDataExt.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/MediaMetaDataExt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,280:1\n1#2:281\n372#3,7:282\n372#3,7:289\n372#3,7:296\n372#3,7:303\n526#3:312\n511#3,6:313\n453#3:319\n403#3:320\n1855#4,2:310\n1238#4,4:321\n*S KotlinDebug\n*F\n+ 1 MediaMetaDataExt.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/MediaMetaDataExt\n*L\n182#1:282,7\n183#1:289,7\n184#1:296,7\n190#1:303,7\n254#1:312\n254#1:313,6\n254#1:319\n254#1:320\n207#1:310,2\n254#1:321,4\n*E\n"})
/* loaded from: classes8.dex */
public final class zlc {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f13047a = CollectionsKt.listOf((Object[]) new String[]{"src.local.hdr.linear.mask", Constant.KEY_PORTRAIT_BLUR_CAMERA_SRC_IMAGE, "src.image.block", "watermark", "watermark.config", Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_DEPTH, Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_CONFIG, Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_SPOTLIGHT, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_DEPTH, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_CONFIG, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_SEGMENT, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_HAIR_MASK, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_MATTER_INFO, "front.negevimg", "filter", "depth.rule.config", Constant.KEY_PORTRAIT_BLUR_CAMERA_MESH_COORD_CONFIG, Constant.KEY_PORTRAIT_BLUR_CAMERA_MESH_COORD, Constant.KEY_PORTRAIT_BLUR_CAMERA_CROP_REGION, "final.out.image.info", "image.quality.enhanced", "local.hdr.linear.mask", "local.hdr.meta.data", "local.uhdr.gainmap.data", "local.uhdr.gainmap.info", "hdr.transform.data", "video.hdr.transform.data", "basictone.info", "basictone.vig.table", "basictone.lmtlut.table", "gallery.artifact.info"});

    /* compiled from: MediaMetaDataExt.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri, Throwable th) {
            super(0);
            this.$uri = uri;
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Uri uri = this.$uri;
            String message = this.$e.getMessage();
            return "[extract] URI:" + uri + " failed: " + message;
        }
    }

    /* compiled from: MediaMetaDataExt.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[extractMetadataFromMediaExtractor] failed";
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        if (r0.equals("content") != false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006c, code lost:
        if (r0.equals(com.oplus.dmp.sdk.BusinessConstants.AI_RECALL_RESOURCE_FILE) != false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0073, code lost:
        if (r0.equals("") != false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0075, code lost:
        r5 = r5.getContentResolver().openInputStream(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007d, code lost:
        if (r5 == null) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0098, code lost:
        throw new java.lang.IllegalArgumentException("The provider('" + r6 + "') is crashed recently");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.io.InputStream a(android.content.Context r5, android.net.Uri r6) {
        /*
            java.lang.String r0 = r6.getScheme()
            java.lang.String r1 = "'"
            if (r0 == 0) goto L_0x0099
            int r2 = r0.hashCode()
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x006f
            r4 = 3143036(0x2ff57c, float:4.404332E-39)
            if (r2 == r4) goto L_0x0066
            r4 = 93121264(0x58ceaf0, float:1.3251839E-35)
            if (r2 == r4) goto L_0x0028
            r3 = 951530617(0x38b73479, float:8.735894E-5)
            if (r2 != r3) goto L_0x0099
            java.lang.String r2 = "content"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0099
            goto L_0x0075
        L_0x0028:
            java.lang.String r2 = "asset"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0099
            java.lang.String r0 = r6.getPath()
            if (r0 == 0) goto L_0x004f
            java.lang.String r0 = kotlin.text.StringsKt.C(r0, r2, r3)
            if (r0 == 0) goto L_0x004f
            java.lang.String r2 = "/"
            java.lang.String r0 = kotlin.text.StringsKt.removePrefix(r0, r2)
            if (r0 == 0) goto L_0x004f
            android.content.res.AssetManager r5 = r5.getAssets()
            java.io.InputStream r5 = r5.open(r0)
            if (r5 == 0) goto L_0x004f
            goto L_0x007f
        L_0x004f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported path from uri: '"
            r0.<init>(r2)
            r0.append(r6)
            r0.append(r1)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        L_0x0066:
            java.lang.String r2 = "file"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0099
            goto L_0x0075
        L_0x006f:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0099
        L_0x0075:
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.io.InputStream r5 = r5.openInputStream(r6)
            if (r5 == 0) goto L_0x0080
        L_0x007f:
            return r5
        L_0x0080:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The provider('"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = "') is crashed recently"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        L_0x0099:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r6.getScheme()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported scheme '"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "' from uri: '"
            r2.append(r0)
            r2.append(r6)
            r2.append(r1)
            java.lang.String r6 = r2.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zlc.a(android.content.Context, android.net.Uri):java.io.InputStream");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0054, code lost:
        if (r2.equals("") != false) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0065 A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:3:0x0012, B:5:0x0018, B:13:0x002e, B:16:0x0037, B:18:0x003f, B:19:0x0045, B:22:0x004e, B:24:0x0056, B:26:0x0065, B:27:0x0070, B:29:0x0076, B:31:0x0082, B:34:0x008a, B:37:0x0093, B:38:0x00b5), top: B:44:0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008a A[Catch: all -> 0x00b6, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b6, blocks: (B:3:0x0012, B:5:0x0018, B:13:0x002e, B:16:0x0037, B:18:0x003f, B:19:0x0045, B:22:0x004e, B:24:0x0056, B:26:0x0065, B:27:0x0070, B:29:0x0076, B:31:0x0082, B:34:0x008a, B:37:0x0093, B:38:0x00b5), top: B:44:0x0012 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.LinkedHashMap b(android.content.Context r9, android.net.Uri r10) {
        /*
            java.lang.String r0 = "Unsupported scheme '"
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r1 = new com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer
            r1.<init>()
            java.lang.String r2 = r10.getScheme()     // Catch: all -> 0x00b6
            if (r2 == 0) goto L_0x0093
            int r3 = r2.hashCode()     // Catch: all -> 0x00b6
            r8 = 0
            if (r3 == 0) goto L_0x004e
            r4 = 3143036(0x2ff57c, float:4.404332E-39)
            if (r3 == r4) goto L_0x0045
            r4 = 93121264(0x58ceaf0, float:1.3251839E-35)
            if (r3 == r4) goto L_0x0037
            r4 = 951530617(0x38b73479, float:8.735894E-5)
            if (r3 != r4) goto L_0x0093
            java.lang.String r3 = "content"
            boolean r2 = r2.equals(r3)     // Catch: all -> 0x00b6
            if (r2 == 0) goto L_0x0093
            goto L_0x0056
        L_0x0037:
            java.lang.String r9 = "asset"
            boolean r9 = r2.equals(r9)     // Catch: all -> 0x00b6
            if (r9 == 0) goto L_0x0093
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap     // Catch: all -> 0x00b6
            r9.<init>()     // Catch: all -> 0x00b6
            goto L_0x008f
        L_0x0045:
            java.lang.String r3 = "file"
            boolean r2 = r2.equals(r3)     // Catch: all -> 0x00b6
            if (r2 == 0) goto L_0x0093
            goto L_0x0056
        L_0x004e:
            java.lang.String r3 = ""
            boolean r2 = r2.equals(r3)     // Catch: all -> 0x00b6
            if (r2 == 0) goto L_0x0093
        L_0x0056:
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r1
            r3 = r9
            r4 = r10
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer.setDataSource$default(r2, r3, r4, r5, r6, r7)     // Catch: all -> 0x00b6
            boolean r9 = r1.isExtendFileType()     // Catch: all -> 0x00b6
            if (r9 == 0) goto L_0x008a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap     // Catch: all -> 0x00b6
            r9.<init>()     // Catch: all -> 0x00b6
            java.util.List<java.lang.String> r10 = com.oplus.aiunit.vision.zlc.f13047a     // Catch: all -> 0x00b6
            java.util.Iterator r10 = r10.iterator()     // Catch: all -> 0x00b6
        L_0x0070:
            boolean r0 = r10.hasNext()     // Catch: all -> 0x00b6
            if (r0 == 0) goto L_0x0086
            java.lang.Object r0 = r10.next()     // Catch: all -> 0x00b6
            java.lang.String r0 = (java.lang.String) r0     // Catch: all -> 0x00b6
            byte[] r2 = r1.getExtensionData(r0)     // Catch: all -> 0x00b6
            if (r2 == 0) goto L_0x0070
            r9.put(r0, r2)     // Catch: all -> 0x00b6
            goto L_0x0070
        L_0x0086:
            kotlin.io.CloseableKt.closeFinally(r1, r8)
            return r9
        L_0x008a:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap     // Catch: all -> 0x00b6
            r9.<init>()     // Catch: all -> 0x00b6
        L_0x008f:
            kotlin.io.CloseableKt.closeFinally(r1, r8)
            return r9
        L_0x0093:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: all -> 0x00b6
            java.lang.String r2 = r10.getScheme()     // Catch: all -> 0x00b6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00b6
            r3.<init>(r0)     // Catch: all -> 0x00b6
            r3.append(r2)     // Catch: all -> 0x00b6
            java.lang.String r0 = "' from uri: '"
            r3.append(r0)     // Catch: all -> 0x00b6
            r3.append(r10)     // Catch: all -> 0x00b6
            java.lang.String r10 = "'"
            r3.append(r10)     // Catch: all -> 0x00b6
            java.lang.String r10 = r3.toString()     // Catch: all -> 0x00b6
            r9.<init>(r10)     // Catch: all -> 0x00b6
            throw r9     // Catch: all -> 0x00b6
        L_0x00b6:
            r9 = move-exception
            throw r9     // Catch: all -> 0x00b8
        L_0x00b8:
            r10 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zlc.b(android.content.Context, android.net.Uri):java.util.LinkedHashMap");
    }

    public static LinkedHashMap c(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InputStream a2 = a(context, uri);
        try {
            Result.Companion companion = Result.Companion;
            Object r3 = Result.m99constructorimpl(BitmapFactory.decodeStream(a2, null, options));
            if (Result.m106isSuccessimpl(r3)) {
                Bitmap bitmap = (Bitmap) r3;
                linkedHashMap.putAll(MapsKt.mutableMapOf(TuplesKt.to("width", Integer.valueOf(options.outWidth)), TuplesKt.to("height", Integer.valueOf(options.outHeight)), TuplesKt.to(ExifInterface.TAG_COLOR_SPACE, options.outColorSpace), TuplesKt.to(IMediaFormat.KEY_MIME, options.outMimeType)));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(r3);
            if (r0 != null) {
                cj.g("MediaMetaDataExt", null, new ylc(r0));
            }
            CloseableKt.closeFinally(a2, null);
            return linkedHashMap;
        }
    }

    public static Map d(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        InputStream a2 = a(context, uri);
        try {
            Result.Companion companion = Result.Companion;
            Object r0 = Result.m99constructorimpl(vd7.c(new ExifInterface(a2)));
            Throwable r1 = Result.m102exceptionOrNullimpl(r0);
            if (r1 != null) {
                cj.c("MediaMetaDataExt", r1, new a(uri, r1));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (Result.m105isFailureimpl(r0)) {
                r0 = linkedHashMap;
            }
            Map map = (Map) r0;
            CloseableKt.closeFinally(a2, null);
            return map;
        }
    }

    public static Map e(FileDescriptor fileDescriptor, long j, long j2) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            Result.Companion companion = Result.Companion;
            mediaExtractor.setDataSource(fileDescriptor, j, j2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            f(mediaExtractor, linkedHashMap2);
            linkedHashMap = Result.m99constructorimpl(linkedHashMap2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            linkedHashMap = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(linkedHashMap);
        if (r8 != null) {
            cj.g("MediaMetaDataExt", r8, b.INSTANCE);
        }
        mediaExtractor.release();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (Result.m105isFailureimpl(linkedHashMap)) {
            linkedHashMap = linkedHashMap3;
        }
        return (Map) linkedHashMap;
    }

    public static void f(MediaExtractor mediaExtractor, LinkedHashMap linkedHashMap) {
        HDRScheme hDRScheme;
        if (mediaExtractor.getTrackCount() > 0) {
            linkedHashMap.put("num-tracks", Integer.valueOf(mediaExtractor.getTrackCount()));
            Iterator<Integer> it = RangesKt.until(0, mediaExtractor.getTrackCount()).iterator();
            long j = 0;
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                mediaExtractor.selectTrack(nextInt);
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(nextInt);
                Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                j = RangesKt.coerceAtLeast(trackFormat.getLong(IMediaFormat.KEY_DURATION), j);
                Intrinsics.checkNotNullParameter(trackFormat, "data");
                LinkedHashMap c = lzc.c(new glc(trackFormat));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it2 = c.entrySet().iterator();
                while (true) {
                    boolean z = true;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (entry.getValue() == null) {
                        z = false;
                    }
                    if (z) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    Object key = entry2.getKey();
                    Object value = entry2.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
                    linkedHashMap3.put(key, value);
                }
                linkedHashMap.putAll(linkedHashMap3);
                Intrinsics.checkNotNullParameter(trackFormat, "<this>");
                if (StringsKt__StringsJVMKt.startsWith$default(flc.b(trackFormat), "audio/", false, 2, null)) {
                    linkedHashMap.put("has-audio", Boolean.TRUE);
                    Intrinsics.checkNotNullParameter(trackFormat, "<this>");
                    linkedHashMap.put(IMediaFormat.KEY_CHANNEL_COUNT, Integer.valueOf(trackFormat.getInteger(IMediaFormat.KEY_CHANNEL_COUNT, -1)));
                    Intrinsics.checkNotNullParameter(trackFormat, "<this>");
                    linkedHashMap.put("audio-bit-rate", Integer.valueOf(trackFormat.getInteger("bitrate", -1)));
                } else {
                    Intrinsics.checkNotNullParameter(trackFormat, "<this>");
                    if (StringsKt__StringsJVMKt.startsWith$default(flc.b(trackFormat), "video/", false, 2, null)) {
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap.put("has-video", bool);
                        Intrinsics.checkNotNullParameter(trackFormat, "<this>");
                        linkedHashMap.put("video-frame-count", Integer.valueOf(trackFormat.getInteger("frame-count", -1)));
                        if (Intrinsics.areEqual(flc.b(trackFormat), "video/dolby-vision")) {
                            linkedHashMap.put("has-dolby-vision-track", bool);
                            linkedHashMap.put("hdr-scheme", HDRScheme.HDR_DOLBY);
                        }
                        if (linkedHashMap.get(IMediaFormat.KEY_COLOR_STANDARD) == null) {
                            linkedHashMap.put(IMediaFormat.KEY_COLOR_STANDARD, 1);
                        }
                        if (linkedHashMap.get(IMediaFormat.KEY_COLOR_TRANSFER) == null) {
                            linkedHashMap.put(IMediaFormat.KEY_COLOR_TRANSFER, 3);
                        }
                        if (linkedHashMap.get(IMediaFormat.KEY_COLOR_RANGE) == null) {
                            linkedHashMap.put(IMediaFormat.KEY_COLOR_RANGE, 2);
                        }
                        if (linkedHashMap.get("hdr-scheme") == null) {
                            int integer = trackFormat.getInteger(IMediaFormat.KEY_COLOR_TRANSFER, 1);
                            if (integer == 6) {
                                hDRScheme = HDRScheme.HDR_PQ;
                            } else if (integer != 7) {
                                hDRScheme = HDRScheme.HDR_NONE;
                            } else {
                                hDRScheme = HDRScheme.HDR_HLG;
                            }
                            linkedHashMap.put("hdr-scheme", hDRScheme);
                        }
                    }
                }
                mediaExtractor.unselectTrack(nextInt);
            }
            linkedHashMap.put(IMediaFormat.KEY_DURATION, Long.valueOf(j));
        }
    }
}
