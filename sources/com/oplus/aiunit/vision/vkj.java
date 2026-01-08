package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.ImageView;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchResultCoverLoader.kt */
/* loaded from: classes10.dex */
public final class vkj implements ecb<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11310a;
    public final Handler b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final WeakReference<ImageView> i;
    public final int j = m6m.d(0);
    public final Lazy k = LazyKt.lazy(new a(this));
    public final Lazy l = LazyKt.lazy(new b(this));

    /* compiled from: SearchResultCoverLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ vkj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vkj vkj) {
            super(0);
            this.this$0 = vkj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.f11310a.getResources().getDrawable(R$drawable.common_ic_card_case, null);
        }
    }

    /* compiled from: SearchResultCoverLoader.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        final /* synthetic */ vkj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vkj vkj) {
            super(0);
            this.this$0 = vkj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.f11310a.getResources().getDrawable(com.oplus.gallery.searchpage.R$drawable.search_result_icon_album_delete, null);
        }
    }

    public vkj(Context context, Handler handler, int i, int i2, int i3, int i4, int i5, int i6, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.f11310a = context;
        this.b = handler;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = new WeakReference<>(imageView);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final Bitmap e(fcb fcb) {
        Bitmap bitmap;
        qlc qlc;
        fue fue;
        co7 co7;
        boolean z;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        ImageView imageView = this.i.get();
        if (imageView != null) {
            int i = this.f;
            int i2 = this.g;
            if (i2 == 7) {
                Object value = this.k.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                bitmap = w52.n((Drawable) value, null);
            } else if (i2 == 4) {
                Object value2 = this.l.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                bitmap = w52.n((Drawable) value2, null);
            } else {
                fue fue2 = uvb.q0;
                int i3 = this.e;
                fue c = fue2.c(i3);
                fue c2 = lxb.n0.c(i3);
                fue fue3 = t1l.N0;
                int i4 = this.d;
                fue c3 = fue3.c(i4);
                Intrinsics.checkNotNull(c3);
                int i5 = 8;
                int i6 = this.h;
                if (i == 2) {
                    if (i6 == 3) {
                        fue = v1l.g;
                    } else {
                        fue = v1l.f;
                    }
                    int i7 = this.c;
                    fue c4 = fue.c(i7);
                    Intrinsics.checkNotNull(c4);
                    MediaObject g = j45.g(c4);
                    if (g instanceof co7) {
                        co7 = (co7) g;
                    } else {
                        co7 = null;
                    }
                    if (co7 == null || co7.l0() == null) {
                        c4.i();
                        ebi.a aVar = new ebi.a();
                        aVar.f6623a = 0;
                        aVar.b = 8;
                        aVar.f = (String[]) co7.y0.clone();
                        aVar.g = bic.a("_id = ", i7);
                        aVar.m = new e93();
                        Cursor cursor = (Cursor) qci.a(aVar);
                        if (cursor != null && cursor.moveToNext()) {
                            qwb j0 = qwb.j0(c4, cursor);
                            Intrinsics.checkNotNull(j0, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.person.set.FaceItem");
                            qlc = (co7) j0;
                            Intrinsics.checkNotNull(qlc);
                        }
                    }
                    qlc = co7;
                    Intrinsics.checkNotNull(qlc);
                } else if (i != 1024) {
                    if (i6 != 3) {
                        c2 = c;
                    }
                    qlc = fwb.i(c2, false, false);
                } else {
                    List<qlc> d = utc.d(i4, c3);
                    List<qlc> list = d;
                    if (list == null || list.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        qlc = d.get(0);
                    } else {
                        qlc = null;
                    }
                }
                if (qlc == null) {
                    c.i();
                    kg8.G(3, "SearchResultCoverLoader", "call, mediaItem is null");
                } else {
                    if (!Intrinsics.areEqual(co7.class.getName(), qlc.g())) {
                        i5 = this.j;
                    }
                    bitmap = new m5m(this.f11310a, qlc, i5).e(fcb);
                    if (bitmap != null) {
                        int g2 = vlc.g(qlc);
                        if (g2 % 360 != 0) {
                            bitmap = xij.c(bitmap, g2);
                        }
                    }
                }
            }
            if (bitmap != null) {
                this.b.obtainMessage(2, new x5n(imageView, bitmap, i)).sendToTarget();
            }
        }
        return null;
    }
}
