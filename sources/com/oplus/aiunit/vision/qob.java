package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetadataImpl.kt */
/* loaded from: classes8.dex */
public final class qob implements qyc {

    /* renamed from: a  reason: collision with root package name */
    public final npd f9085a;
    public final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: MediaMetadataImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"livephoto-micro-video-length", "livephoto-micro-video-offset", "livephoto-micro-video-startTimeUs", "livephoto-micro-video-endTimeUs"});
        }
    }

    public qob(npd npd) {
        Intrinsics.checkNotNullParameter(npd, "data");
        this.f9085a = npd;
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Object a(String str) {
        i0d i0d;
        i0d i0d2;
        i0d i0d3;
        i0d i0d4;
        Intrinsics.checkNotNullParameter(str, "key");
        int hashCode = str.hashCode();
        npd npd = this.f9085a;
        switch (hashCode) {
            case -2116572828:
                if (str.equals("livephoto-micro-video-endTimeUs") && (i0d = npd.h) != null) {
                    return i0d.f;
                }
                return null;
            case -1584701112:
                if (str.equals("livephoto-micro-video-length") && (i0d2 = npd.h) != null) {
                    return Long.valueOf(i0d2.c);
                }
                return null;
            case -1498117387:
                if (str.equals("livephoto-micro-video-offset") && (i0d3 = npd.h) != null) {
                    return Long.valueOf(i0d3.b);
                }
                return null;
            case -740178901:
                if (str.equals("livephoto-micro-video-startTimeUs") && (i0d4 = npd.h) != null) {
                    return i0d4.e;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Set<String> getKeys() {
        return (Set) this.b.getValue();
    }

    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter("LivePhotoMetadata", "host");
        return if3.a("LivePhotoMetadata(", CollectionsKt___CollectionsKt.joinToString$default(getKeys(), null, null, null, 0, null, new pyc(this), 31, null), ")");
    }
}
