package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.oplus.gallery.framework.datatmp.R$array;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AIGraffitiSwitchManager.kt */
/* loaded from: classes8.dex */
public final class xd {
    public static final Lazy<Set<String>> d = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f12060a = LazyKt.lazy(new d(this));
    public final Lazy b = LazyKt.lazy(c.INSTANCE);
    public final Lazy c = LazyKt.lazy(new b(this));

    /* compiled from: AIGraffitiSwitchManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        /* compiled from: AIGraffitiSwitchManager.kt */
        /* renamed from: com.oplus.aiunit.vision.xd$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0553a extends Lambda implements Function0<String> {
            public static final C0553a INSTANCE = new C0553a();

            public C0553a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "failed to get default deviceModelBlacklist, feature [AIHD] might be enabled on the forbidden device.";
            }
        }

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            Object obj;
            Lazy<Set<String>> lazy = xd.d;
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                obj = Result.m99constructorimpl(ArraysKt.toSet(qxi.i(R$array.ai_graffiti_default_device_model_blacklist, context)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.u("AIGraffitiSwitchManager", null, C0553a.INSTANCE, 2);
            }
            obj = SetsKt.emptySet();
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Set) obj;
        }
    }

    /* compiled from: AIGraffitiSwitchManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Set<? extends String>> {
        final /* synthetic */ xd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xd xdVar) {
            super(0);
            this.this$0 = xdVar;
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            xd xdVar = this.this$0;
            Lazy<Set<String>> lazy = xd.d;
            xdVar.getClass();
            Set<? extends String> set = null;
            Object c = po3.c(po3.f8587a, "module_ai_graffiti", "string_device_model_blacklist", null, 12);
            String str = c instanceof String ? (String) c : null;
            if (!(str == null || str.length() == 0)) {
                set = CollectionsKt.toSet(StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null));
            }
            return set == null ? xd.d.getValue() : set;
        }
    }

    /* compiled from: AIGraffitiSwitchManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool = null;
            Object c = po3.c(po3.f8587a, "module_ai_graffiti", "boolean_main_switch", null, 12);
            kg8.e("AIGraffitiSwitchManager", "[isCloudMainSwitchOn] aigraffitiConfigValue:" + c, null);
            if (c instanceof Boolean) {
                bool = (Boolean) c;
            }
            return Boolean.valueOf(bool != null ? bool.booleanValue() : true);
        }
    }

    /* compiled from: AIGraffitiSwitchManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ xd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(xd xdVar) {
            super(0);
            this.this$0 = xdVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((Boolean) this.this$0.b.getValue()).booleanValue() && !((Set) this.this$0.c.getValue()).contains(Build.MODEL));
        }
    }
}
