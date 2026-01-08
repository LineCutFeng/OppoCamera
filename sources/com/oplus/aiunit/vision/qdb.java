package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.gson.JsonBitmapAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.gson.JsonRectAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: JsonHelper.kt */
/* loaded from: classes10.dex */
public final class qdb {

    /* renamed from: a  reason: collision with root package name */
    public static final qdb f8932a = new qdb();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: JsonHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " [fromJson] onFailure, " + this.$it;
        }
    }

    /* compiled from: JsonHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Gson> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new GsonBuilder().registerTypeAdapter(Bitmap.class, new JsonBitmapAdapter()).registerTypeAdapter(Rect.class, new JsonRectAdapter()).serializeNulls().create();
        }
    }

    /* compiled from: JsonHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " [toJson] onFailure, " + this.$it;
        }
    }

    public static Object a(String str, Class cls) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "jsonString");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(((Gson) b.getValue()).fromJson(str, (Class<Object>) cls));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("JsonHelper", 3, null, new a(r5), 4);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    public static String b(Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(obj, "bean");
        try {
            Result.Companion companion = Result.Companion;
            obj2 = Result.m99constructorimpl(((Gson) b.getValue()).toJson(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
        if (r0 != null) {
            kg8.s("JsonHelper", 3, null, new c(r0), 4);
        }
        if (Result.m105isFailureimpl(obj2)) {
            obj2 = null;
        }
        return (String) obj2;
    }
}
