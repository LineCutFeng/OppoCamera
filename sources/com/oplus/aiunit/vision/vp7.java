package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.cloudsync.FaqInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaqManager.kt */
@SourceDebugExtension({"SMAP\nFaqManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaqManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/FaqManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes9.dex */
public final class vp7 {

    /* renamed from: a  reason: collision with root package name */
    public static final vp7 f11366a = new vp7();
    public static final boolean b = fo7.h("debug.gallery.faq", false);
    public static final Context c;
    public static final Lazy d;
    public static c e;
    public static final ArrayList<FaqInfo> f;

    /* compiled from: FaqManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            Context context = vp7.c;
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = context.getCacheDir();
            }
            sb.append(externalCacheDir.getAbsolutePath());
            return vdo.a(sb, tt7.c, "faq_");
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        c = context;
        d = LazyKt.lazy(a.INSTANCE);
        f = new ArrayList<>();
    }

    public static String a(int i) {
        return ((String) d.getValue()) + i;
    }

    public final synchronized ArrayList b() {
        Object readObject;
        try {
            Result.Companion companion = Result.Companion;
            readObject = new ObjectInputStream(new FileInputStream(a(1))).readObject();
            Intrinsics.checkNotNull(readObject, "null cannot be cast to non-null type java.util.ArrayList<com.oplus.gallery.business_lib.cloudsync.FaqInfo>{ kotlin.collections.TypeAliasesKt.ArrayList<com.oplus.gallery.business_lib.cloudsync.FaqInfo> }");
        } catch (Throwable th) {
            try {
                Result.Companion companion2 = Result.Companion;
                Throwable r0 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(ResultKt.createFailure(th)));
                if (r0 == null) {
                    return null;
                }
                kg8.o("FaqManager", "writeToDiskCache fail, error:", r0);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return (ArrayList) readObject;
    }
}
