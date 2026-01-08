package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Gainmap;
import android.graphics.drawable.Drawable;
import android.util.ArrayMap;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.addon.graphics.a;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrImageDrawable.kt */
@SourceDebugExtension({"SMAP\nHdrImageDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrImageDrawable.kt\ncom/oplus/gallery/standard_lib/codec/drawable/HdrImageDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
/* loaded from: classes10.dex */
public final class up9 extends Drawable implements rba, gna {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f10921a;
    public final IHdrMetadataPack b;
    public final String c = "HdrImageDrawable";

    public up9(Bitmap bitmap, IHdrMetadataPack iHdrMetadataPack) {
        Intrinsics.checkNotNullParameter(bitmap, "grayImage");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        this.f10921a = bitmap;
        this.b = iHdrMetadataPack;
    }

    public final HdrImageType a() {
        return this.b.getHdrType();
    }

    @TargetApi(34)
    public final Gainmap b() {
        UHdrMetadataPack uHdrMetadataPack;
        UltraHdrInfo metadata;
        IHdrMetadataPack iHdrMetadataPack = this.b;
        if (iHdrMetadataPack instanceof UHdrMetadataPack) {
            uHdrMetadataPack = (UHdrMetadataPack) iHdrMetadataPack;
        } else {
            uHdrMetadataPack = null;
        }
        if (uHdrMetadataPack == null || (metadata = uHdrMetadataPack.getMetadata()) == null) {
            return null;
        }
        return a.d(this.f10921a, metadata);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(up9.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.codec.drawable.HdrImageDrawable");
        up9 up9 = (up9) obj;
        if (!Intrinsics.areEqual(this.f10921a, up9.f10921a)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.b, up9.b)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final Bitmap f() {
        return this.f10921a;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final IHdrMetadataPack getMetadata() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.c;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return this.b.hashCode() + (this.f10921a.hashCode() * 31);
    }

    @Override // java.lang.Object
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        sb.append('(');
        ArrayMap arrayMap = new ArrayMap();
        Intrinsics.checkNotNullParameter(arrayMap, "map");
        arrayMap.put("grayImage", this.f10921a);
        arrayMap.put(TtmlNode.TAG_METADATA, this.b);
        return q15.a(sb, CollectionsKt___CollectionsKt.joinToString$default(arrayMap.entrySet(), null, null, null, 0, null, null, 63, null), ')');
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
