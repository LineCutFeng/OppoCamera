package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetAdapter;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedGroupViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class w5h extends Lambda implements Function0<PickedAlbumSetAdapter> {
    final /* synthetic */ Context $context;
    final /* synthetic */ x5h this$0;

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<j4h, Drawable> {
        public a(Object obj) {
            super(1, obj, x5h.class, "getEmptyDrawable", "getEmptyDrawable(Lcom/oplus/gallery/albumsetpage/picked/PickedBindingData;)Landroid/graphics/drawable/Drawable;", 0);
        }

        public final Drawable invoke(j4h j4h) {
            Intrinsics.checkNotNullParameter(j4h, "p0");
            x5h x5h = (x5h) this.receiver;
            x5h.getClass();
            PickedAlbumSetType pickedAlbumSetType = j4h.b;
            if (pickedAlbumSetType != null) {
                return x5h.j.F(pickedAlbumSetType);
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w5h(Context context, x5h x5h) {
        super(0);
        this.$context = context;
        this.this$0 = x5h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final PickedAlbumSetAdapter invoke() {
        return new PickedAlbumSetAdapter(this.$context, this.this$0.p, new a(this.this$0));
    }
}
