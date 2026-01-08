package com.oplus.aiunit.vision;

import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbInfoMethodDefinition.kt */
/* loaded from: classes10.dex */
public final class c1m {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2621a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ThumbInfoMethodDefinition.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            boolean z = bi8.f2380a;
            int i = VideoUtils.VIDEO_RESOLUTION_1440;
            if (z) {
                i = fo7.j("debug.gallery.thumb.config.thumbSize", VideoUtils.VIDEO_RESOLUTION_1440);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: ThumbInfoMethodDefinition.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = 1;
            if (bi8.f2380a) {
                i = fo7.j("debug.gallery.thumb.config.version", 1);
            }
            return Integer.valueOf(i);
        }
    }

    public static int a() {
        return ((Number) f2621a.getValue()).intValue();
    }
}
