package com.oplus.gallery.albumsetpage.map;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.b7c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DynamicMapCover.kt */
@SourceDebugExtension({"SMAP\nDynamicMapCover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicMapCover.kt\ncom/oplus/gallery/albumsetpage/map/DynamicMapCover$captureMapRegionListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,439:1\n1855#2,2:440\n*S KotlinDebug\n*F\n+ 1 DynamicMapCover.kt\ncom/oplus/gallery/albumsetpage/map/DynamicMapCover$captureMapRegionListener$1\n*L\n188#1:440,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b implements IMapAbility.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DynamicMapCover f13356a;

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $code;
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, DynamicMapCover dynamicMapCover, int i) {
            super(0);
            this.$bitmap = bitmap;
            this.this$0 = dynamicMapCover;
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Objects.toString(this.$bitmap);
            boolean z = this.this$0.l;
            return "snapshotState " + this.this$0.g + ", code " + this.$code;
        }
    }

    public b(DynamicMapCover dynamicMapCover) {
        this.f13356a = dynamicMapCover;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.a
    public final void a(LatLng latLng, Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(latLng, "location");
        kg8.c("DynamicMapCover", 3, new a(bitmap, this.f13356a, i));
        if (i == 1 || i == 2 || bitmap == null) {
            this.f13356a.g = DynamicMapCover.DynamicCoverState.STATE_INIT;
            ViewGroup viewGroup = this.f13356a.n;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            DynamicMapCover dynamicMapCover = this.f13356a;
            dynamicMapCover.f("onCaptureMapRegion Cancel OR Failed, code " + i);
            return;
        }
        DynamicMapCover dynamicMapCover2 = this.f13356a;
        boolean z = DynamicMapCover.p;
        if (!((Boolean) dynamicMapCover2.d.getValue()).booleanValue() || !dynamicMapCover2.l) {
            b7c.f2238a.getClass();
            Intrinsics.checkNotNullParameter(latLng, "positon");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            b7c.b.put(latLng, bitmap);
            b7c.d = latLng;
            Iterator it = dynamicMapCover2.m.iterator();
            while (it.hasNext()) {
                ((DynamicMapCover.a) it.next()).a(latLng, bitmap);
            }
            ViewGroup viewGroup2 = dynamicMapCover2.n;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            dynamicMapCover2.f("onCaptureMapRegion Suc");
            dynamicMapCover2.g = DynamicMapCover.DynamicCoverState.STATE_COVER_LOAD_SUC;
            return;
        }
        kg8.G(3, "DynamicMapCover", "onCaptureMapRegion bitmap returned when pause, discard this bitmap");
        dynamicMapCover2.g = DynamicMapCover.DynamicCoverState.STATE_INIT;
        ViewGroup viewGroup3 = dynamicMapCover2.n;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        dynamicMapCover2.f("onCaptureMapRegion pause receive bitmap, discard");
    }
}
