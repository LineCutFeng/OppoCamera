package com.oplus.gallery.framework.abilities.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qwb;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.mappage.MapViewFragment;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: IMapAbility.kt */
/* loaded from: classes9.dex */
public interface IMapAbility extends AutoCloseable {

    /* compiled from: IMapAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/map/IMapAbility$EntranceType;", "", "(Ljava/lang/String;I)V", "MAP_PAGE_NORMAL", "MAP_PAGE_TIMELINE", "IMAGE_DETAIL_OUTER", "IMAGE_DETAIL_INNER", "EXPLORER_MAP_ENTRANCE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class EntranceType extends Enum<EntranceType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EntranceType[] $VALUES;
        public static final EntranceType MAP_PAGE_NORMAL = new EntranceType("MAP_PAGE_NORMAL", 0);
        public static final EntranceType MAP_PAGE_TIMELINE = new EntranceType("MAP_PAGE_TIMELINE", 1);
        public static final EntranceType IMAGE_DETAIL_OUTER = new EntranceType("IMAGE_DETAIL_OUTER", 2);
        public static final EntranceType IMAGE_DETAIL_INNER = new EntranceType("IMAGE_DETAIL_INNER", 3);
        public static final EntranceType EXPLORER_MAP_ENTRANCE = new EntranceType("EXPLORER_MAP_ENTRANCE", 4);

        private static final /* synthetic */ EntranceType[] $values() {
            return new EntranceType[]{MAP_PAGE_NORMAL, MAP_PAGE_TIMELINE, IMAGE_DETAIL_OUTER, IMAGE_DETAIL_INNER, EXPLORER_MAP_ENTRANCE};
        }

        static {
            EntranceType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EntranceType(String str, int i) {
        }

        public static EnumEntries<EntranceType> getEntries() {
            return $ENTRIES;
        }

        public static EntranceType valueOf(String str) {
            return (EntranceType) Enum.valueOf(EntranceType.class, str);
        }

        public static EntranceType[] values() {
            return (EntranceType[]) $VALUES.clone();
        }
    }

    /* compiled from: IMapAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/map/IMapAbility$MarkerType;", "", "(Ljava/lang/String;I)V", "NORMAL", "SMALL", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class MarkerType extends Enum<MarkerType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MarkerType[] $VALUES;
        public static final MarkerType NORMAL = new MarkerType("NORMAL", 0);
        public static final MarkerType SMALL = new MarkerType("SMALL", 1);

        private static final /* synthetic */ MarkerType[] $values() {
            return new MarkerType[]{NORMAL, SMALL};
        }

        static {
            MarkerType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MarkerType(String str, int i) {
        }

        public static EnumEntries<MarkerType> getEntries() {
            return $ENTRIES;
        }

        public static MarkerType valueOf(String str) {
            return (MarkerType) Enum.valueOf(MarkerType.class, str);
        }

        public static MarkerType[] values() {
            return (MarkerType[]) $VALUES.clone();
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(LatLng latLng, Bitmap bitmap, int i);
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f14161a;
        public final View b;

        public b() {
            this(null, "");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f14161a, bVar.f14161a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f14161a.hashCode() * 31;
            View view = this.b;
            if (view == null) {
                i = 0;
            } else {
                i = view.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            return "CreateMapViewResult(mapViewId=" + this.f14161a + ", mapView=" + this.b + ')';
        }

        public b(View view, String str) {
            Intrinsics.checkNotNullParameter(str, "mapViewId");
            this.f14161a = str;
            this.b = view;
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public static final class c {
        public static /* synthetic */ void a(IMapAbility iMapAbility, String str, boolean z, MapViewFragment.j jVar, int i) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                jVar = null;
            }
            iMapAbility.z3(str, z, jVar);
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public interface d {

        /* compiled from: IMapAbility.kt */
        /* loaded from: classes9.dex */
        public static final class a {
        }

        void b(int i, String str, LatLng latLng);
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final EntranceType f14162a;
        public final String b;
        public f d;
        public k e;
        public l g;
        public h h;
        public boolean i;
        public CoroutineScope j;
        public boolean c = true;
        public boolean f = true;

        public e(EntranceType entranceType, String str) {
            this.f14162a = entranceType;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            e eVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && this.f14162a == (eVar = (e) obj).f14162a && Intrinsics.areEqual(this.b, eVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            EntranceType entranceType = this.f14162a;
            if (entranceType == null) {
                i = 0;
            } else {
                i = entranceType.hashCode();
            }
            int i3 = i * 31;
            String str = this.b;
            if (str != null) {
                i2 = str.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InitMapConfig(entranceType=");
            sb.append(this.f14162a);
            sb.append(", mapLocationAlbumPath=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public LatLng f14163a;
        public Float b;
        public qwb c;
        public String d;

        public f() {
            this(null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (Intrinsics.areEqual(this.f14163a, fVar.f14163a) && Intrinsics.areEqual((Object) this.b, (Object) fVar.b) && Intrinsics.areEqual(this.c, fVar.c) && Intrinsics.areEqual(this.d, fVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            LatLng latLng = this.f14163a;
            int i4 = 0;
            if (latLng == null) {
                i = 0;
            } else {
                i = latLng.hashCode();
            }
            int i5 = i * 31;
            Float f = this.b;
            if (f == null) {
                i2 = 0;
            } else {
                i2 = f.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            qwb qwb = this.c;
            if (qwb == null) {
                i3 = 0;
            } else {
                i3 = qwb.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            String str = this.d;
            if (str != null) {
                i4 = str.hashCode();
            }
            return i7 + i4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MapDataInfo(centerLocation=");
            sb.append(this.f14163a);
            sb.append(", defaultZoom=");
            sb.append(this.b);
            sb.append(", hintImage=");
            sb.append(this.c);
            sb.append(", singleItemPath=");
            return q15.a(sb, this.d, ')');
        }

        public f(LatLng latLng, Float f, qwb qwb, String str) {
            this.f14163a = latLng;
            this.b = f;
            this.c = qwb;
            this.d = str;
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final Float f14164a;
        public final LatLng b;
        public final Float c;
        public final Float d;

        public g(Float f, LatLng latLng, Float f2, Float f3) {
            this.f14164a = f;
            this.b = latLng;
            this.c = f2;
            this.d = f3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (Intrinsics.areEqual((Object) this.f14164a, (Object) gVar.f14164a) && Intrinsics.areEqual(this.b, gVar.b) && Intrinsics.areEqual((Object) this.c, (Object) gVar.c) && Intrinsics.areEqual((Object) this.d, (Object) gVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4 = 0;
            Float f = this.f14164a;
            if (f == null) {
                i = 0;
            } else {
                i = f.hashCode();
            }
            int i5 = i * 31;
            LatLng latLng = this.b;
            if (latLng == null) {
                i2 = 0;
            } else {
                i2 = latLng.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            Float f2 = this.c;
            if (f2 == null) {
                i3 = 0;
            } else {
                i3 = f2.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            Float f3 = this.d;
            if (f3 != null) {
                i4 = f3.hashCode();
            }
            return i7 + i4;
        }

        public final String toString() {
            return "MapStateConfig(rotate=" + this.f14164a + ", centerTarget=" + this.b + ", zoom=" + this.c + ", overlook=" + this.d + ')';
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public interface h {
        void N();

        void b1();
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public interface i {
        void a(j jVar, Bitmap bitmap, int i);
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        public Context f14165a;
        public final qwb b;
        public final MarkerType c;
        public final String d;
        public i e;

        public j(Context context, qwb qwb, MarkerType markerType, String str, PhotoDetailsTimeCardView.e eVar) {
            this.f14165a = context;
            this.b = qwb;
            this.c = markerType;
            this.d = str;
            this.e = eVar;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("id: ");
            sb.append(this.d);
            sb.append(", ");
            new StringBuilder("mediaItem: ").append(this.b.b);
            return super.toString();
        }
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public interface k {
        void a(ArrayList<fue> arrayList, Point point);
    }

    /* compiled from: IMapAbility.kt */
    /* loaded from: classes9.dex */
    public interface l {
        void a(boolean z);
    }

    void B5(j jVar);

    boolean J5();

    boolean J6(String str);

    void N5();

    void P7(j jVar);

    String S6(ViewGroup viewGroup, Bundle bundle, e eVar);

    boolean T7();

    void V0(String str, boolean z);

    void W1(String str, MapTravelTabFragment.a aVar);

    void Y5(a aVar);

    void h3(String str);

    b j2(Context context, e eVar);

    void l1(String str);

    void o1(String str);

    void p5(String str, f fVar);

    g q5(String str);

    void u4(Context context);

    boolean x6();

    void z3(String str, boolean z, d dVar);

    boolean z8();
}
