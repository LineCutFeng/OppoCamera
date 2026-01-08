package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapCoverLoadObserver.kt */
@SourceDebugExtension({"SMAP\nMapCoverLoadObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapCoverLoadObserver.kt\ncom/oplus/gallery/albumsetpage/map/observer/MapCoverLoadObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1855#2,2:105\n*S KotlinDebug\n*F\n+ 1 MapCoverLoadObserver.kt\ncom/oplus/gallery/albumsetpage/map/observer/MapCoverLoadObserver\n*L\n62#1:105,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c7c {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2667a = new ArrayList();
    public final b b = new b(this);

    /* compiled from: MapCoverLoadObserver.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void onDynamicBitmapLoaded(Bitmap bitmap);
    }

    /* compiled from: MapCoverLoadObserver.kt */
    /* loaded from: classes8.dex */
    public static final class b extends dn9 {
        public final /* synthetic */ c7c b;

        /* compiled from: MapCoverLoadObserver.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $selfChange;
            final /* synthetic */ Uri $uri;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, Uri uri) {
                super(0);
                this.$selfChange = z;
                this.$uri = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "mapCoverLoadObserver onChange selfChange " + this.$selfChange + ", uri " + this.$uri;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(c7c c7c) {
            super(null);
            this.b = c7c;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            Double d;
            Double d2;
            kg8.c("MapCoverLoadObserver", 3, new a(z, uri));
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("lat");
                if (queryParameter != null) {
                    Intrinsics.checkNotNull(queryParameter);
                    d = Double.valueOf(Double.parseDouble(queryParameter));
                } else {
                    d = null;
                }
                String queryParameter2 = uri.getQueryParameter("lng");
                if (queryParameter2 != null) {
                    Intrinsics.checkNotNull(queryParameter2);
                    d2 = Double.valueOf(Double.parseDouble(queryParameter2));
                } else {
                    d2 = null;
                }
                if (d == null || d2 == null) {
                    kg8.l("MapCoverLoadObserver", 3, "map load change, position incorrected, return", null);
                    return;
                }
                LatLng latLng = new LatLng(d.doubleValue(), d2.doubleValue());
                b7c.f2238a.getClass();
                Intrinsics.checkNotNullParameter(latLng, "positon");
                Bitmap bitmap = (Bitmap) b7c.b.get(latLng);
                if (bitmap != null) {
                    Iterator it = this.b.f2667a.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).onDynamicBitmapLoaded(bitmap);
                    }
                }
            }
        }
    }

    public final void a() {
        boolean z = DynamicMapCover.p;
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/dynamic_map_cover");
        Intrinsics.checkNotNull(parse);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().registerContentObserver(parse, true, this.b);
    }

    public final void b() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().unregisterContentObserver(this.b);
    }
}
