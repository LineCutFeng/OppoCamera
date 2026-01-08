package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TileBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nTileBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/TileBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
/* loaded from: classes9.dex */
public final class f7m implements p4a {

    /* renamed from: a  reason: collision with root package name */
    public final x8m f4025a;
    public final rxi b;
    public final z1a c;

    public f7m(x8m x8m, rxi rxi, z1a z1a) {
        Intrinsics.checkNotNullParameter(x8m, "tileResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f4025a = x8m;
        this.b = rxi;
        this.c = z1a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    public final Bitmap a() {
        g5a g5a;
        lu2 a2 = mu2.a(this.f4025a, j93.f5809a);
        th = 0;
        if (a2 == null || (g5a = (g5a) this.c.c(g5a.class)) == null) {
            kg8.o("TileBitmapRequester", "CacheKey is null when getBitmapFromCache", th);
            return th;
        }
        try {
            g5a.f B8 = g5a.B8();
            if (B8 != null) {
                rxi rxi = this.b;
                B8.a(a2, new zu2(rxi.f9686a, null, rxi.e, 0, 0.0f, 26));
            }
            return th;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.bka
    public final pxa<Bitmap> request() {
        qi8.d("PreTile-Disk");
        try {
            a();
            qi8.g();
            return null;
        } catch (Throwable th) {
            qi8.g();
            throw th;
        }
    }
}
