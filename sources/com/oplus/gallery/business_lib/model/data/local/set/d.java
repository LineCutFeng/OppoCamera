package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kda;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClassifiedAlbum.kt */
/* loaded from: classes8.dex */
public abstract class d extends r {
    public static final /* synthetic */ int F = 0;

    /* compiled from: ClassifiedAlbum.kt */
    /* loaded from: classes8.dex */
    public static abstract class a extends r.a {
        public final String i;
        public boolean j;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, List list) {
            super(0, null, str, list);
            Intrinsics.checkNotNullParameter(list, "bucketIds");
            Intrinsics.checkNotNullParameter(str, "orderClause");
            Intrinsics.checkNotNullParameter(str2, "allBucketPath");
            Intrinsics.checkNotNullParameter(str3, "baseWhere");
            this.i = str3;
            int i = d.F;
            this.j = list.contains(Integer.valueOf(b.a(str2)));
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            boolean z = this.j;
            String str = this.i;
            if (z) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            int size = this.f13586a.size();
            if (size > 0) {
                sb.append("bucket_id IN (");
                for (int i = 0; i < size; i++) {
                    Integer num = this.f13586a.get(i);
                    Intrinsics.checkNotNull(num);
                    sb.append(num.intValue());
                    if (i < size - 1) {
                        sb.append(",");
                    }
                }
                sb.append(") AND ");
                sb.append(str);
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return sb2;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public kda f(kda kda) {
            a aVar;
            if (kda instanceof a) {
                aVar = (a) kda;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.j = this.j;
            }
            kda f = super.f(kda);
            Intrinsics.checkNotNullExpressionValue(f, "copy(...)");
            return f;
        }
    }

    /* compiled from: ClassifiedAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static int a(String str) {
            Intrinsics.checkNotNullParameter(str, "allBucketPath");
            String lowerCase = (OplusEnvironment.g() + str).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return com.oplus.gallery.standard_lib.file.utils.a.e(lowerCase);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, fue fue) {
        super(3, context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
    }

    public abstract int N0();

    @Override // com.oplus.aiunit.vision.wmc
    public boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L & -36028797018963969L;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc
    public final int i0() {
        a aVar;
        int i;
        int i2 = this.x;
        if (i2 != -1) {
            return i2;
        }
        r.a aVar2 = this.C;
        if (aVar2 instanceof a) {
            aVar = (a) aVar2;
        } else {
            aVar = null;
        }
        if (aVar != null && (i = aVar.g) != -1) {
            return i;
        }
        B0(N0());
        return this.x;
    }
}
