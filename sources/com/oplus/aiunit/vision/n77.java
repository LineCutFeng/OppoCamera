package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: EncoderCapability.kt */
@SourceDebugExtension({"SMAP\nEncoderCapability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EncoderCapability.kt\ncom/oplus/gallery/cobox/codec/capbility/EncoderCapability\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,286:1\n1#2:287\n12504#3,2:288\n13309#3,2:290\n*S KotlinDebug\n*F\n+ 1 EncoderCapability.kt\ncom/oplus/gallery/cobox/codec/capbility/EncoderCapability\n*L\n163#1:288,2\n189#1:290,2\n*E\n"})
/* loaded from: classes8.dex */
public final class n77 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f7471a = LazyKt.lazy(d.INSTANCE);
    public static final Lazy b = LazyKt.lazy(c.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: EncoderCapability.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<List<MediaCodecInfo>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<MediaCodecInfo> invoke() {
            ArrayList arrayList = new ArrayList();
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            arrayList.addAll(ArraysKt.asList(codecInfos));
            return arrayList;
        }
    }

    /* compiled from: EncoderCapability.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<MediaCodecInfo.CodecProfileLevel> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MediaCodecInfo.CodecProfileLevel invoke() {
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = 32768;
            return codecProfileLevel;
        }
    }

    /* compiled from: EncoderCapability.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<MediaCodecInfo.CodecProfileLevel> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MediaCodecInfo.CodecProfileLevel invoke() {
            MediaCodecInfo.CodecProfileLevel codecProfileLevel;
            MediaCodecInfo.CodecProfileLevel codecProfileLevel2;
            MediaCodecInfo.CodecCapabilities b = n77.b("video/hevc");
            if (b == null) {
                cj.g("EncoderCapability", null, new s77("video/hevc"));
                return null;
            }
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = b.profileLevels;
            Intrinsics.checkNotNullExpressionValue(codecProfileLevelArr, "profileLevels");
            int length = codecProfileLevelArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    codecProfileLevel = null;
                    break;
                }
                codecProfileLevel = codecProfileLevelArr[i];
                if (codecProfileLevel.profile == 2) {
                    break;
                }
                i++;
            }
            if (codecProfileLevel != null) {
                cj.f("EncoderCapability", new o77(codecProfileLevel, "video/hevc"));
                return codecProfileLevel;
            }
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = b.profileLevels;
            Intrinsics.checkNotNullExpressionValue(codecProfileLevelArr2, "profileLevels");
            int length2 = codecProfileLevelArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    codecProfileLevel2 = null;
                    break;
                }
                codecProfileLevel2 = codecProfileLevelArr2[i2];
                if (codecProfileLevel2.profile == 1) {
                    break;
                }
                i2++;
            }
            if (codecProfileLevel2 == null) {
                cj.g("EncoderCapability", null, new p77("video/hevc"));
                return null;
            }
            int[] iArr = b.colorFormats;
            Intrinsics.checkNotNullExpressionValue(iArr, "colorFormats");
            int length3 = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    break;
                }
                int i4 = iArr[i3];
                if (i4 == 2130750114 || i4 == 54) {
                    z = true;
                    break;
                }
                i3++;
            }
            if (!z) {
                cj.g("EncoderCapability", null, new q77("video/hevc"));
                return null;
            }
            cj.f("EncoderCapability", new r77(codecProfileLevel2, "video/hevc"));
            return codecProfileLevel2;
        }
    }

    /* compiled from: EncoderCapability.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((MediaCodecInfo.CodecProfileLevel) n77.b.getValue()) != null);
        }
    }

    public static int a(int i, int i2) {
        boolean z;
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Alignment value must be a positive integer".toString());
        } else if (i2 == 1) {
            return i;
        } else {
            int i3 = i % i2;
            if (i3 == 0) {
                return i;
            }
            return i - i3;
        }
    }

    public static MediaCodecInfo.CodecCapabilities b(String str) {
        for (MediaCodecInfo mediaCodecInfo : (List) d.getValue()) {
            if (mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                for (String str2 : supportedTypes) {
                    if (StringsKt__StringsJVMKt.equals(str, str2, true)) {
                        return mediaCodecInfo.getCapabilitiesForType(str);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static String c(MediaCodecInfo.CodecProfileLevel codecProfileLevel) {
        Intrinsics.checkNotNullParameter(codecProfileLevel, "<this>");
        int i = codecProfileLevel.profile;
        String g = jz9.g(codecProfileLevel.level);
        return "CodecProfileLevel(profile=" + i + ", level=0x" + g + ")";
    }
}
