package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurSwitchParser.kt */
/* loaded from: classes8.dex */
public final class b82 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2253a = LazyKt.lazy(new a(this));

    /* compiled from: BlurSwitchParser.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ b82 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b82 b82) {
            super(0);
            this.this$0 = b82;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            this.this$0.getClass();
            Object c = po3.c(po3.f8587a, "module_blur", "boolean_switcher_blur", null, 12);
            Boolean bool = c instanceof Boolean ? (Boolean) c : null;
            kg8.e("BlurSwitchParser", "[getBlurSwitchState] blurSwitchOpen form cloud is " + bool, null);
            return Boolean.valueOf(bool != null ? bool.booleanValue() : true);
        }
    }
}
