package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.oplus.gallery.foundation.codec.CodecMediaType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MediaCodecDetector.kt */
@SourceDebugExtension({"SMAP\nMediaCodecDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaCodecDetector.kt\ncom/oplus/gallery/foundation/codec/MediaCodecDetector\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n12474#2,2:236\n13309#2:240\n13309#2:241\n13310#2:244\n13310#2:245\n13309#2,2:246\n1855#3,2:238\n1855#3,2:242\n*S KotlinDebug\n*F\n+ 1 MediaCodecDetector.kt\ncom/oplus/gallery/foundation/codec/MediaCodecDetector\n*L\n70#1:236,2\n139#1:240\n143#1:241\n143#1:244\n139#1:245\n165#1:246,2\n94#1:238,2\n144#1:242,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hic {

    /* renamed from: a  reason: collision with root package name */
    public static final hic f5087a = new hic();
    public static final Lazy b = LazyKt.lazy(d.INSTANCE);

    /* compiled from: MediaCodecDetector.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final List<String> f5088a = CollectionsKt.listOf("c2.mtk.hevc.encoder");
    }

    /* compiled from: MediaCodecDetector.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final List<String> f5089a = CollectionsKt.listOf((Object[]) new String[]{"c2.qti.hevc.encoder", "OMX.qcom.video.encoder.hevc"});
    }

    /* compiled from: MediaCodecDetector.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5090a;

        static {
            int[] iArr = new int[CodecMediaType.values().length];
            try {
                iArr[CodecMediaType.HLG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5090a = iArr;
        }
    }

    /* compiled from: MediaCodecDetector.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<List<? extends MediaCodecInfo>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<android.media.MediaCodecInfo>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends MediaCodecInfo> invoke() {
            List<? extends MediaCodecInfo> list;
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            if (codecInfos != null && (list = ArraysKt.toList(codecInfos)) != null) {
                return list;
            }
            throw new IllegalStateException("codecInfos is null, maybe mediacodec server is not started");
        }
    }

    public static boolean a(int i) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter("video/hevc", "mimeType");
        try {
            Result.Companion companion = Result.Companion;
            MediaCodecInfo.CodecCapabilities b2 = b();
            boolean z2 = false;
            if (b2 != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = b2.profileLevels;
                Intrinsics.checkNotNullExpressionValue(codecProfileLevelArr, "profileLevels");
                int length = codecProfileLevelArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (codecProfileLevelArr[i2].profile == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                    i2++;
                }
            } else {
                kg8.s("MediaCodecDetector", 3, null, new iic("video/hevc"), 4);
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.m("MediaCodecDetector", 3, r2, jic.INSTANCE);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static MediaCodecInfo.CodecCapabilities b() {
        for (MediaCodecInfo mediaCodecInfo : (List) b.getValue()) {
            if (mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                for (String str : supportedTypes) {
                    if (StringsKt__StringsJVMKt.equals("video/hevc", str, true)) {
                        return mediaCodecInfo.getCapabilitiesForType("video/hevc");
                    }
                }
                continue;
            }
        }
        return null;
    }
}
