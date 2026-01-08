package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: YuvBitmapRequester.kt */
@RequiresApi(34)
@SourceDebugExtension({"SMAP\nYuvBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YuvBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/drawable/YuvBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
/* loaded from: classes9.dex */
public final class o9o implements bka<pxa<Bitmap>> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7953a;
    public final swb b;
    public final z1a c;
    public final g5a d;
    public final k5a e;
    public final Lazy f = LazyKt.lazy(new n9o(this));

    /* compiled from: YuvBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Gainmap> {
        final /* synthetic */ up9 $hdrDrawable;
        final /* synthetic */ Bitmap $this_prepareGainmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(up9 up9, Bitmap bitmap) {
            super(0);
            this.$hdrDrawable = up9;
            this.$this_prepareGainmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Gainmap invoke() {
            return vp9.a(this.$hdrDrawable, this.$this_prepareGainmap);
        }
    }

    /* compiled from: YuvBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<up9> {
        final /* synthetic */ o9o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(o9o o9o) {
            super(0);
            this.this$0 = o9o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final up9 invoke() {
            o9o o9o = this.this$0;
            pxa<Drawable> a2 = new bq9(o9o.f7953a, o9o.b, new rxi(0, 0, 0, null, null, null, 63)).request();
            Drawable drawable = a2 != null ? a2.f8733a : null;
            if (drawable instanceof up9) {
                return (up9) drawable;
            }
            return null;
        }
    }

    public o9o(Context context, swb swb, z1a z1a, g5a g5a, cy2 cy2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "resourceKey");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f7953a = context;
        this.b = swb;
        this.c = z1a;
        this.d = g5a;
        this.e = cy2;
    }

    public final void a(Bitmap bitmap) {
        IHdrMetadataPack iHdrMetadataPack;
        if (h01.c()) {
            Gainmap gainmap = null;
            if (!((Boolean) this.f.getValue()).booleanValue()) {
                bitmap.setGainmap(null);
            } else if (!a42.i(bitmap)) {
                up9 up9 = (up9) qi8.b("Decode Gainmap", new b(this));
                if (up9 != null) {
                    iHdrMetadataPack = up9.getMetadata();
                } else {
                    iHdrMetadataPack = null;
                }
                if (iHdrMetadataPack instanceof LHdrMetadataPack) {
                    gainmap = (Gainmap) qi8.b("Convert LHDR to UHDR", new a(up9, bitmap));
                } else if (up9 != null) {
                    gainmap = up9.b();
                }
                bitmap.setGainmap(gainmap);
            }
        }
    }
}
