package com.oplus.gallery.photo_page.ui;

import android.content.Context;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kxg;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PhotoSlotOverlayScratch.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotOverlayScratch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotOverlayScratch.kt\ncom/oplus/gallery/photo_page/ui/PhotoSlotOverlayScratch\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1194#2,2:136\n1222#2,4:138\n1#3:142\n*S KotlinDebug\n*F\n+ 1 PhotoSlotOverlayScratch.kt\ncom/oplus/gallery/photo_page/ui/PhotoSlotOverlayScratch\n*L\n34#1:136,2\n34#1:138,4\n*E\n"})
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14313a;
    public final LinkedHashMap b;

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* loaded from: classes9.dex */
    public static final class a implements d<kxg> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14314a = new a();

        @Override // com.oplus.gallery.photo_page.ui.b.d
        public final void a(kxg kxg) {
            Intrinsics.checkNotNullParameter(kxg, "slotOverlay");
        }
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public interface AbstractC0835b<T extends kxg> {
        void a(kxg kxg);
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* loaded from: classes9.dex */
    public interface c<T extends kxg> {
        void a(Context context, int i, f fVar);
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* loaded from: classes9.dex */
    public interface d<T extends kxg> {
        void a(kxg kxg);
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* loaded from: classes9.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final Class<? extends kxg> f14315a;
        public final c<? super kxg> b;
        public final d<? super kxg> c;

        public e(Class<? extends kxg> cls, c<? super kxg> cVar, d<? super kxg> dVar) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            Intrinsics.checkNotNullParameter(cVar, PluginConfig.XML_ATTR_CREATOR);
            Intrinsics.checkNotNullParameter(dVar, "destroyer");
            this.f14315a = cls;
            this.b = cVar;
            this.c = dVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f14315a, eVar.f14315a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f14315a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "PhotoSlotOverlayRecord(clazz=" + this.f14315a + ", creator=" + this.b + ", destroyer=" + this.c + ')';
        }
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    @SourceDebugExtension({"SMAP\nPhotoSlotOverlayScratch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotOverlayScratch.kt\ncom/oplus/gallery/photo_page/ui/PhotoSlotOverlayScratch$obtainOverlay$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Object, Unit> {
        final /* synthetic */ AbstractC0835b<T> $callback;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC0835b<T> bVar, int i) {
            super(1);
            this.$callback = bVar;
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final void invoke(Object obj) {
            if ((obj instanceof kxg ? (kxg) obj : null) != null) {
                this.$callback.a((kxg) obj);
            }
        }
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Class<? extends T> $clazz;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Class<? extends T> cls, int i) {
            super(0);
            this.$clazz = cls;
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[obtainOverlay] unknown overlay, clazz=" + this.$clazz + ", slot=" + this.$slot;
        }
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Class<? extends T> $clazz;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Class<? extends T> cls, int i) {
            super(0);
            this.$clazz = cls;
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[obtainOverlay] can't get pageContext from sectionPage, clazz=" + this.$clazz + ", slot=" + this.$slot;
        }
    }

    /* compiled from: PhotoSlotOverlayScratch.kt */
    /* JADX WARN: Incorrect field signature: TT; */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Class<? extends T> $clazz;
        final /* synthetic */ int $slot;
        final /* synthetic */ kxg $slotOverlay;

        /* JADX WARN: Incorrect types in method signature: (Ljava/lang/Class<+TT;>;ITT;)V */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Class cls, int i, kxg kxg) {
            super(0);
            this.$clazz = cls;
            this.$slot = i;
            this.$slotOverlay = kxg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recycleOverlay] unknown overlay, clazz=" + this.$clazz + ", slot=" + this.$slot + ", slotOverlay=" + this.$slotOverlay;
        }
    }

    public b(PhotoFragment photoFragment, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(photoFragment, "sectionPage");
        Intrinsics.checkNotNullParameter(arrayList, "slotOverlayRecords");
        this.f14313a = photoFragment;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put(((e) obj).f14315a, obj);
        }
        this.b = linkedHashMap;
    }

    public final <T extends kxg> void a(Class<? extends T> cls, int i2, AbstractC0835b<T> bVar) {
        Unit unit;
        c<? super kxg> cVar;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
        Context P = this.f14313a.P();
        if (P == null) {
            kg8.u("PhotoSlotOverlayScratch", null, new h(cls, i2), 2);
            return;
        }
        e eVar = (e) this.b.get(cls);
        if (eVar == null || (cVar = eVar.b) == null) {
            unit = null;
        } else {
            cVar.a(P, i2, new f(bVar, i2));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.P("PhotoSlotOverlayScratch", null, new g(cls, i2), 2);
        }
    }

    public final <T extends kxg> void b(Class<? extends T> cls, int i2, T t) {
        Unit unit;
        d<? super kxg> dVar;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(t, "slotOverlay");
        e eVar = (e) this.b.get(cls);
        if (eVar == null || (dVar = eVar.c) == null || t == null) {
            unit = null;
        } else {
            dVar.a(t);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.P("PhotoSlotOverlayScratch", null, new i(cls, i2, t), 2);
        }
    }
}
