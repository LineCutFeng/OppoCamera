package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: BlockCacheManagerService.kt */
@SourceDebugExtension({"SMAP\nBlockCacheManagerService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockCacheManagerService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/BlockCacheManagerService\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,174:1\n215#2,2:175\n*S KotlinDebug\n*F\n+ 1 BlockCacheManagerService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/BlockCacheManagerService\n*L\n90#1:175,2\n*E\n"})
/* loaded from: classes8.dex */
public final class j62 {
    public static final Lazy<j62> c = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f5767a;
    public final LinkedHashMap b = new LinkedHashMap();

    /* compiled from: BlockCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5768a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;
        public final int i = 1;
        public final int j;

        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
            this.f5768a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = z;
            this.j = i6 * i7;
        }

        public Bitmap.CompressFormat a(boolean z) {
            return Bitmap.CompressFormat.JPEG;
        }

        public int b(boolean z) {
            return 90;
        }

        public final String toString() {
            return String.valueOf(this.f5768a);
        }
    }

    /* compiled from: BlockCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<j62> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final j62 invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new j62(context);
        }
    }

    /* compiled from: BlockCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class c {
        public static j62 a() {
            return j62.c.getValue();
        }
    }

    /* compiled from: BlockCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class d extends a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, Pair pair, int i2, int i3, int i4) {
            super(i, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), i2, 50, i3, i4, true);
            Intrinsics.checkNotNullParameter(pair, "slotInfo");
        }

        @Override // com.oplus.aiunit.vision.j62.a
        public final Bitmap.CompressFormat a(boolean z) {
            if (z) {
                return Bitmap.CompressFormat.WEBP_LOSSLESS;
            }
            return Bitmap.CompressFormat.JPEG;
        }

        @Override // com.oplus.aiunit.vision.j62.a
        public final int b(boolean z) {
            if (z) {
                return 100;
            }
            return 90;
        }
    }

    public j62(Context context) {
        this.f5767a = context;
    }

    public final l62 a(a aVar) {
        boolean z;
        LinkedHashMap linkedHashMap = this.b;
        Object obj = linkedHashMap.get(Integer.valueOf(aVar.f5768a));
        l62 l62 = (l62) obj;
        boolean z2 = aVar.h;
        int i = aVar.f5768a;
        if (l62 != null) {
            a i2 = l62.i();
            if (i2.f5768a == i && i2.h == z2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new m62(l62, null), 3, null);
                obj = null;
            }
        }
        l62 l622 = (l62) obj;
        if (l622 != null) {
            return l622;
        }
        l62 l623 = new l62(this.f5767a, aVar, aVar.d, aVar.e, aVar.i);
        StringBuilder sb = new StringBuilder("getBlockCacheService. generate BlockCacheService, ");
        StringBuilder a2 = be8.a("BlockCacheType. index:", i, ",w:");
        a2.append(aVar.b);
        a2.append(",h:");
        a2.append(aVar.c);
        a2.append(",fSize:");
        a2.append(aVar.d);
        a2.append(",bSize:");
        a2.append(aVar.e);
        a2.append(",col:");
        a2.append(aVar.f);
        a2.append(",row:");
        a2.append(aVar.g);
        a2.append(",write:");
        a2.append(z2);
        sb.append(a2.toString());
        kg8.e("BlockCacheManagerService", sb.toString(), null);
        linkedHashMap.put(Integer.valueOf(i), l623);
        return l623;
    }
}
