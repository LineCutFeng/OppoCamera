package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.tblplayer.misc.IMediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MetadataAccessor.kt */
/* loaded from: classes8.dex */
public final class syc {

    /* compiled from: MetadataAccessor.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10135a;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaType.LIVE_PHOTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10135a = iArr;
        }
    }

    public static final jhm a(qyc qyc) {
        Long l;
        long j;
        Long l2;
        long j2;
        qyc qyc2;
        long j3;
        Object a2 = qyc.a("livephoto-micro-video-startTimeUs");
        Long l3 = null;
        if (a2 instanceof Long) {
            l = (Long) a2;
        } else {
            l = null;
        }
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        Object a3 = qyc.a("livephoto-micro-video-endTimeUs");
        if (a3 instanceof Long) {
            l2 = (Long) a3;
        } else {
            l2 = null;
        }
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = 0;
        }
        if (j <= 0 || j2 <= 0 || j > j2) {
            Object a4 = qyc.a("live-video");
            if (a4 instanceof qyc) {
                qyc2 = (qyc) a4;
            } else {
                qyc2 = null;
            }
            if (qyc2 != null) {
                qyc = qyc2;
            }
            Object a5 = qyc.a(IMediaFormat.KEY_DURATION);
            if (a5 instanceof Long) {
                l3 = (Long) a5;
            }
            if (l3 != null) {
                j3 = l3.longValue();
            } else {
                j3 = 0;
            }
            jhm jhm = hhm.f5082a;
            ghm ghm = new ghm(0);
            ghm ghm2 = new ghm(j3);
            Intrinsics.checkNotNullParameter(ghm2, "end");
            return new jhm(ghm, ghm2);
        }
        jhm jhm2 = hhm.f5082a;
        ghm ghm3 = new ghm(j);
        ghm ghm4 = new ghm(j2);
        Intrinsics.checkNotNullParameter(ghm4, "end");
        return new jhm(ghm3, ghm4);
    }
}
