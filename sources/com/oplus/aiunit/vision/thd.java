package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.gallery.framework.abilities.download.networkrequest.CacheType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NetworkCache.kt */
@SourceDebugExtension({"SMAP\nNetworkCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkCache.kt\ncom/oplus/gallery/framework/abilities/download/networkrequest/NetworkCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
/* loaded from: classes9.dex */
public final class thd {

    /* compiled from: NetworkCache.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10356a;

        static {
            int[] iArr = new int[CacheType.values().length];
            try {
                iArr[CacheType.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f10356a = iArr;
        }
    }

    public static void a(Context context, du2 du2, pyi pyi, TypeToken typeToken) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(du2, "cacheConfig");
        CacheType cacheType = du2.c;
        if (cacheType == null) {
            i = -1;
        } else {
            i = a.f10356a[cacheType.ordinal()];
        }
        if (i != 1) {
            kg8.o("NetworkCache", "put, not support cache type!", null);
        } else if (typeToken != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = du2.b;
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(typeToken, "typeToken");
            String h = ydb.h(pyi);
            Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
            r8j.l(context, "network_cache", str, h);
            kg8.e("JsonCache", "put, key=" + str, null);
        }
    }
}
