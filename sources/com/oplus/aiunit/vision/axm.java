package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.travelalbum.client.TravelAlbumClient;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverSelectApi.kt */
/* loaded from: classes9.dex */
public final class axm {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2138a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public String c = "";

    /* compiled from: TravelCoverSelectApi.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<TravelAlbumClient> {
        final /* synthetic */ axm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(axm axm) {
            super(0);
            this.this$0 = axm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TravelAlbumClient invoke() {
            return new TravelAlbumClient(this.this$0.f2138a);
        }
    }

    /* compiled from: TravelCoverSelectApi.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2139a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;

        public b(int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
            this.f2139a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = f;
            this.f = f2;
            this.g = f3;
            this.h = f4;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f2139a == (bVar = (b) obj).f2139a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && Float.compare(this.e, bVar.e) == 0 && Float.compare(this.f, bVar.f) == 0 && Float.compare(this.g, bVar.g) == 0 && Float.compare(this.h, bVar.h) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.h) + ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f2139a) * 31, 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TravelAlbumFaceInfo(rectLeft=");
            sb.append(this.f2139a);
            sb.append(", rectTop=");
            sb.append(this.b);
            sb.append(", rectRight=");
            sb.append(this.c);
            sb.append(", rectBottom=");
            sb.append(this.d);
            sb.append(", eyeOpenWidth=");
            sb.append(this.e);
            sb.append(", yaw=");
            sb.append(this.f);
            sb.append(", pitch=");
            sb.append(this.g);
            sb.append(", roll=");
            return tue.b(sb, this.h, ')');
        }
    }

    public axm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2138a = context;
    }
}
