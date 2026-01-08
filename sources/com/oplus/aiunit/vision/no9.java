package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrConverter.kt */
/* loaded from: classes9.dex */
public final class no9 {

    /* renamed from: a  reason: collision with root package name */
    public static final no9 f7682a = new no9();

    /* compiled from: HdrConverter.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7683a;

        static {
            int[] iArr = new int[IAvSink.HdrFrameType.values().length];
            try {
                iArr[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7683a = iArr;
        }
    }

    public final <T> Map<String, Object> a(IAvSink.HdrFrameType hdrFrameType, T t) {
        sba sba;
        Intrinsics.checkNotNullParameter(hdrFrameType, "hdrFrameType");
        int i = a.f7683a[hdrFrameType.ordinal()];
        if (i == 1) {
            sba = t0m.c;
            Intrinsics.checkNotNull(sba, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.dataconver.IHdrInfoConverter<T of com.oplus.gallery.framework.editingability.dataconver.HdrConverter.convert>");
        } else if (i == 2) {
            sba = ita.b;
            Intrinsics.checkNotNull(sba, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.dataconver.IHdrInfoConverter<T of com.oplus.gallery.framework.editingability.dataconver.HdrConverter.convert>");
        } else {
            throw new IllegalArgumentException("Unsupported HDR Frame Type");
        }
        return sba.convert(t);
    }
}
