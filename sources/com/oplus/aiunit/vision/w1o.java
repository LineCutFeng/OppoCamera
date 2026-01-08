package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetAlbumExt.kt */
/* loaded from: classes11.dex */
public final class w1o {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11526a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: WidgetAlbumExt.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Map<Integer, ? extends xp4>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.xp4>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends xp4> invoke() {
            return MapsKt.mapOf(TuplesKt.to(1, xp4.RECOMMENDED), TuplesKt.to(2, xp4.CUSTOM));
        }
    }
}
