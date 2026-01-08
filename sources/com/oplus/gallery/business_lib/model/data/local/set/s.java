package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.pr4;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoAlbum.kt */
/* loaded from: classes8.dex */
public final class s extends r {
    public static final /* synthetic */ int F = 0;

    /* compiled from: VideoAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends r.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str) {
            super(i, null, str, null);
            Intrinsics.checkNotNullParameter(str, "orderClause");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kyc
        public final List<Integer> c() {
            return CollectionsKt.mutableListOf(Integer.valueOf(pr4.b()));
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            int i = this.b;
            String str = this.c;
            Intrinsics.checkNotNullExpressionValue(str, "mOrderClause");
            kda f = super.f(new a(i, str));
            Intrinsics.checkNotNullExpressionValue(f, "copy(...)");
            return f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, fue fue, boolean z) {
        super(2, context, fue);
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(fue, "path");
        int i = this.y;
        String u = u(!z);
        Intrinsics.checkNotNullExpressionValue(u, "getDefaultOrder(...)");
        this.C = new a(i, u);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getResources().getString(R$string.model_title_mediatype_video);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return pr4.b();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "VideoAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }
}
