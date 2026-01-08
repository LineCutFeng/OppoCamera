package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.tblplayer.misc.MediaInfo;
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

/* compiled from: PhotoThumbLineSwitchHelper.kt */
/* loaded from: classes8.dex */
public final class p0h {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<Set<String>> f8302a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<Set<String>> b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: PhotoThumbLineSwitchHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        /* compiled from: PhotoThumbLineSwitchHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.p0h$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0380a extends Lambda implements Function0<String> {
            public static final C0380a INSTANCE = new C0380a();

            public C0380a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "get local cpu_part_number configs data err";
            }
        }

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            Object obj;
            Lazy<Set<String>> lazy = p0h.f8302a;
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String[] stringArray = context.getResources().getStringArray(R$array.thumb_line_default_cpu_part_number_whitelist);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                obj = Result.m99constructorimpl(ArraysKt.toSet(stringArray));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.u("PhotoThumbLineSwitchHelper", null, C0380a.INSTANCE, 2);
            }
            obj = SetsKt.emptySet();
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Set) obj;
        }
    }

    /* compiled from: PhotoThumbLineSwitchHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Set<? extends String>> {
        public static final b INSTANCE = new b();

        /* compiled from: PhotoThumbLineSwitchHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "get local device_model configs data err";
            }
        }

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            Object obj;
            Lazy<Set<String>> lazy = p0h.f8302a;
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String[] stringArray = context.getResources().getStringArray(R$array.thumb_line_default_device_model_blacklist);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                obj = Result.m99constructorimpl(ArraysKt.toSet(stringArray));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.u("PhotoThumbLineSwitchHelper", null, a.INSTANCE, 2);
            }
            obj = SetsKt.emptySet();
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Set) obj;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public static Set a() {
        String str;
        String str2;
        boolean z;
        Set<String> set;
        Set<String> value = b.getValue();
        if (Intrinsics.areEqual("string_device_model_blacklist", "string_cpu_part_number_whitelist")) {
            str = "Whitelist";
        } else if (Intrinsics.areEqual("string_device_model_blacklist", "string_device_model_blacklist")) {
            str = "Blacklist";
        } else {
            str = MediaInfo.RENDERER_TYPE_UNKNOWN;
        }
        Object c = po3.c(po3.f8587a, "module_photo_thumb_line", "string_device_model_blacklist", null, 12);
        if (c instanceof String) {
            str2 = (String) c;
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.i("PhotoThumbLineSwitchHelper", new q0h(str), 2);
            return value;
        }
        try {
            Result.Companion companion = Result.Companion;
            set = Result.m99constructorimpl(CollectionsKt.toSet(StringsKt__StringsKt.split$default(str2, new String[]{","}, false, 0, 6, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            set = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(set) != null) {
            kg8.u("PhotoThumbLineSwitchHelper", null, new r0h(str), 2);
        }
        if (!Result.m105isFailureimpl(set)) {
            value = set;
        }
        return value;
    }
}
