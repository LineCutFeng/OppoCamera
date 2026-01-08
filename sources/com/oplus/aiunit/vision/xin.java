package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTrackHelper.kt */
/* loaded from: classes11.dex */
public final class xin {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12141a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: VideoTrackHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<HashMap<String, String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, String> invoke() {
            return new HashMap<>();
        }
    }

    @JvmStatic
    public static final void a() {
        ((HashMap) f12141a.getValue()).put("save_result", "success");
    }
}
