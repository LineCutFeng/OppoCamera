package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.pr4;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AllPictureAlbum.kt */
/* loaded from: classes8.dex */
public final class a extends r {
    public static final /* synthetic */ int F = 0;

    /* compiled from: AllPictureAlbum.kt */
    @SourceDebugExtension({"SMAP\nAllPictureAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/local/set/AllPictureAlbum$AllPictureAlbumEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
    /* renamed from: com.oplus.gallery.business_lib.model.data.local.set.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0665a extends r.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0665a(int i, String str) {
            super(i, null, str, null);
            Intrinsics.checkNotNullParameter(str, "orderClause");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kyc
        public final List<Integer> c() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.a()));
            return arrayList;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            int i = this.b;
            String str = this.c;
            Intrinsics.checkNotNullExpressionValue(str, "mOrderClause");
            kda f = super.f(new C0665a(i, str));
            Intrinsics.checkNotNullExpressionValue(f, "copy(...)");
            return f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, Context context, fue fue, boolean z) {
        super(i, context, fue);
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(fue, "path");
        int i2 = this.y;
        String x = m65.x(!z);
        Intrinsics.checkNotNullExpressionValue(x, "getOrderClauseDateModified(...)");
        this.C = new C0665a(i2, x);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getResources().getString(R$string.model_title_recent_items);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return pr4.a();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "AllPictureAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L & -36028797018963969L;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String x = m65.x(z);
        Intrinsics.checkNotNullExpressionValue(x, "getOrderClauseDateModified(...)");
        return x;
    }
}
