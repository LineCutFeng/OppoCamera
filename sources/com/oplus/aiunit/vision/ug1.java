package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.exif.R$array;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvAssetMetadata.kt */
@SourceDebugExtension({"SMAP\nAvAssetMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvAssetMetadata.kt\ncom/oplus/gallery/framework/editingability/codec/metadata/AvAssetMetadata\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1#2:258\n1855#3,2:259\n1855#3,2:261\n1855#3,2:263\n*S KotlinDebug\n*F\n+ 1 AvAssetMetadata.kt\ncom/oplus/gallery/framework/editingability/codec/metadata/AvAssetMetadata\n*L\n151#1:259,2\n197#1:261,2\n211#1:263,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ug1 implements z3a {
    public final Application b;
    public final Uri c;
    public final String d;
    public z3a i;
    public final Lazy e = LazyKt.lazy(new f(this));
    public final Lazy f = LazyKt.lazy(new g(this));
    public final Lazy g = LazyKt.lazy(new i(this));
    public final Lazy h = LazyKt.lazy(new h(this));
    public long j = -1;
    public final LinkedHashMap k = new LinkedHashMap();
    public final LinkedHashMap l = new LinkedHashMap();

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $dataKey;
        final /* synthetic */ MetadataType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MetadataType metadataType, String str) {
            super(0);
            this.$type = metadataType;
            this.$dataKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getMetadata, not support ");
            sb.append(this.$type);
            sb.append('#');
            return vdo.a(sb, this.$dataKey, " yet");
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ MetadataType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MetadataType metadataType) {
            super(0);
            this.$type = metadataType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMetadata, not support type: " + this.$type + " yet";
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $dataKey;
        final /* synthetic */ MetadataType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MetadataType metadataType, String str) {
            super(0);
            this.$type = metadataType;
            this.$dataKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMetadataStruct, Currently only EXTENDED acquisition is supported. type = " + this.$type + ", dataKey = " + this.$dataKey;
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $dataKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$dataKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMetadataStruct error, Please configure parsing information in EXTEND_KEY_OBJ. dataKey = " + this.$dataKey;
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $dataKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.$dataKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMetadataStruct error, No data returned for dataKey = " + this.$dataKey;
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<ata> {
        final /* synthetic */ ug1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ug1 ug1) {
            super(0);
            this.this$0 = ug1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ata invoke() {
            ug1 ug1 = this.this$0;
            return new ata(ug1.b, ug1.c, ug1.d);
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<dta> {
        final /* synthetic */ ug1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ug1 ug1) {
            super(0);
            this.this$0 = ug1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dta invoke() {
            ug1 ug1 = this.this$0;
            return new dta(ug1.b, ug1.c);
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<hie> {
        final /* synthetic */ ug1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ug1 ug1) {
            super(0);
            this.this$0 = ug1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hie invoke() {
            ug1 ug1 = this.this$0;
            return new hie(ug1.b, ug1.c);
        }
    }

    /* compiled from: AvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<v2n> {
        final /* synthetic */ ug1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ug1 ug1) {
            super(0);
            this.this$0 = ug1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final v2n invoke() {
            ug1 ug1 = this.this$0;
            return new v2n(ug1.b, ug1.c);
        }
    }

    public ug1(Application application, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.b = application;
        this.c = uri;
        this.d = str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d0  */
    @Override // com.oplus.aiunit.vision.z3a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.foundation.codec.extend.ExtendStruct<?> a(com.oplus.gallery.framework.abilities.editing.asset.MetadataType r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "dataKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.gallery.framework.abilities.editing.asset.MetadataType r0 = com.oplus.gallery.framework.abilities.editing.asset.MetadataType.EXTENDED
            r1 = 0
            if (r7 == r0) goto L_0x001d
            com.oplus.aiunit.vision.kg8 r6 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r0 = "Codec#AvAssetMetadata"
            com.oplus.aiunit.vision.ug1$c r2 = new com.oplus.aiunit.vision.ug1$c
            r2.<init>(r7, r8)
            com.oplus.aiunit.vision.f96.b(r6, r0, r2)
            return r1
        L_0x001d:
            java.util.LinkedHashMap r0 = r6.l
            java.lang.Object r0 = r0.get(r8)
            com.oplus.gallery.foundation.codec.extend.ExtendStruct r0 = (com.oplus.gallery.foundation.codec.extend.ExtendStruct) r0
            if (r0 != 0) goto L_0x00d5
            java.util.Map<java.lang.String, java.lang.Class<? extends com.oplus.gallery.foundation.codec.extend.ExtendStruct<? extends java.lang.Object>>> r0 = com.oplus.aiunit.vision.dm7.f3331a
            java.lang.Object r0 = r0.get(r8)
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 != 0) goto L_0x003f
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r2 = "Codec#AvAssetMetadata"
            com.oplus.aiunit.vision.ug1$d r3 = new com.oplus.aiunit.vision.ug1$d
            r3.<init>(r8)
            com.oplus.aiunit.vision.f96.b(r0, r2, r3)
            goto L_0x00b3
        L_0x003f:
            com.oplus.aiunit.vision.dta r2 = r6.f()
            monitor-enter(r2)
            java.lang.String r3 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)     // Catch: all -> 0x00d2
            java.lang.String r3 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)     // Catch: all -> 0x00d2
            java.util.LinkedHashMap r3 = r2.e     // Catch: all -> 0x00d2
            java.lang.Object r3 = r3.get(r8)     // Catch: all -> 0x00d2
            com.oplus.gallery.foundation.codec.extend.ExtendStruct r3 = (com.oplus.gallery.foundation.codec.extend.ExtendStruct) r3     // Catch: all -> 0x00d2
            if (r3 != 0) goto L_0x00a4
            java.util.LinkedHashMap r3 = r2.d     // Catch: all -> 0x00d2
            java.lang.Object r3 = r3.get(r8)     // Catch: all -> 0x00d2
            if (r3 == 0) goto L_0x006e
            byte[] r3 = (byte[]) r3     // Catch: all -> 0x00d2
            com.oplus.gallery.foundation.codec.extend.ExtendStruct r3 = com.oplus.aiunit.vision.dta.a(r3, r0)     // Catch: all -> 0x00d2
            if (r3 == 0) goto L_0x006e
            java.util.LinkedHashMap r4 = r2.e     // Catch: all -> 0x00d2
            r4.put(r8, r3)     // Catch: all -> 0x00d2
            goto L_0x006f
        L_0x006e:
            r3 = r1
        L_0x006f:
            if (r3 != 0) goto L_0x00a4
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r3 = r2.c()     // Catch: all -> 0x00d2
            byte[] r4 = r3.getExtensionData(r8)     // Catch: all -> 0x0096
            if (r4 == 0) goto L_0x0098
            java.util.LinkedHashMap r5 = r2.d     // Catch: all -> 0x0096
            java.lang.Object r5 = r5.get(r8)     // Catch: all -> 0x0096
            if (r5 != 0) goto L_0x008a
            java.util.LinkedHashMap r5 = r2.d     // Catch: all -> 0x0096
            r5.put(r8, r4)     // Catch: all -> 0x0096
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0096
        L_0x008a:
            com.oplus.gallery.foundation.codec.extend.ExtendStruct r0 = com.oplus.aiunit.vision.dta.a(r4, r0)     // Catch: all -> 0x0096
            if (r0 == 0) goto L_0x0098
            java.util.LinkedHashMap r4 = r2.e     // Catch: all -> 0x0096
            r4.put(r8, r0)     // Catch: all -> 0x0096
            goto L_0x0099
        L_0x0096:
            r6 = move-exception
            goto L_0x009e
        L_0x0098:
            r0 = r1
        L_0x0099:
            kotlin.io.CloseableKt.closeFinally(r3, r1)     // Catch: all -> 0x00d2
            r3 = r0
            goto L_0x00a4
        L_0x009e:
            throw r6     // Catch: all -> 0x009f
        L_0x009f:
            r7 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r6)     // Catch: all -> 0x00d2
            throw r7     // Catch: all -> 0x00d2
        L_0x00a4:
            monitor-exit(r2)
            if (r3 != 0) goto L_0x00b4
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r2 = "Codec#AvAssetMetadata"
            com.oplus.aiunit.vision.ug1$e r3 = new com.oplus.aiunit.vision.ug1$e
            r3.<init>(r8)
            com.oplus.aiunit.vision.f96.f(r0, r2, r3)
        L_0x00b3:
            r3 = r1
        L_0x00b4:
            if (r3 != 0) goto L_0x00d0
            com.oplus.aiunit.vision.z3a r6 = r6.i
            com.oplus.aiunit.vision.z3a$a r0 = com.oplus.aiunit.vision.z3a.f12827a
            r0.getClass()
            java.util.Set r0 = com.oplus.aiunit.vision.z3a.a.a()
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto L_0x00c8
            goto L_0x00c9
        L_0x00c8:
            r6 = r1
        L_0x00c9:
            if (r6 == 0) goto L_0x00d6
            com.oplus.gallery.foundation.codec.extend.ExtendStruct r1 = r6.a(r7, r8)
            goto L_0x00d6
        L_0x00d0:
            r1 = r3
            goto L_0x00d6
        L_0x00d2:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
        L_0x00d5:
            r1 = r0
        L_0x00d6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ug1.a(com.oplus.gallery.framework.abilities.editing.asset.MetadataType, java.lang.String):com.oplus.gallery.foundation.codec.extend.ExtendStruct");
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final void b() {
        Unit unit;
        Bitmap bitmap;
        Unit unit2;
        Bitmap bitmap2;
        ata ata = (ata) this.e.getValue();
        synchronized (ata) {
            ata.e = false;
            ata.d = null;
        }
        dta f2 = f();
        synchronized (f2) {
            f2.c = false;
            f2.d.clear();
            f2.e.clear();
        }
        v2n v2n = (v2n) this.g.getValue();
        synchronized (v2n) {
            Set<Map.Entry<String, Pair<Bitmap, UltraHdrInfo>>> entrySet = v2n.c.entrySet();
            Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Result.Companion companion = Result.Companion;
                Pair pair = (Pair) entry.getValue();
                if (pair == null || (bitmap2 = (Bitmap) pair.getFirst()) == null) {
                    unit2 = null;
                } else {
                    bitmap2.recycle();
                    unit2 = Unit.INSTANCE;
                }
                Throwable r3 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(unit2));
                if (r3 != null) {
                    f96.b(kg8.f6299a, "Codec#UHdrImageExtendedDataReader", new u2n(r3));
                }
            }
            v2n.c.clear();
        }
        hie hie = (hie) this.h.getValue();
        synchronized (hie) {
            Set<Map.Entry<String, Pair<Bitmap, UltraHdrInfo>>> entrySet2 = hie.c.entrySet();
            Intrinsics.checkNotNullExpressionValue(entrySet2, "<get-entries>(...)");
            Iterator<T> it2 = entrySet2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                Result.Companion companion2 = Result.Companion;
                Pair pair2 = (Pair) entry2.getValue();
                if (pair2 == null || (bitmap = (Bitmap) pair2.getFirst()) == null) {
                    unit = null;
                } else {
                    bitmap.recycle();
                    unit = Unit.INSTANCE;
                }
                Throwable r32 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(unit));
                if (r32 != null) {
                    f96.b(kg8.f6299a, "Codec#OplusUhdrExtendedDataReader", new gie(r32));
                }
            }
            hie.c.clear();
        }
        this.k.clear();
        this.l.clear();
        z3a z3a = this.i;
        if (z3a != null) {
            z3a.b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ae  */
    @Override // com.oplus.aiunit.vision.z3a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(com.oplus.gallery.framework.abilities.editing.asset.MetadataType r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "dataKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.oplus.gallery.framework.abilities.editing.asset.MetadataType r0 = com.oplus.gallery.framework.abilities.editing.asset.MetadataType.DATABASE
            java.util.LinkedHashMap r1 = r5.k
            r2 = 0
            if (r6 != r0) goto L_0x0018
            java.lang.Object r0 = r1.get(r7)
            goto L_0x00c9
        L_0x0018:
            com.oplus.gallery.framework.abilities.editing.asset.MetadataType r0 = com.oplus.gallery.framework.abilities.editing.asset.MetadataType.EXIF
            if (r6 != r0) goto L_0x0044
            java.lang.String r0 = "Orientation"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            kotlin.Lazy r3 = r5.e
            if (r0 == 0) goto L_0x0038
            java.lang.Object r0 = r1.get(r7)
            if (r0 != 0) goto L_0x00c9
            java.lang.Object r0 = r3.getValue()
            com.oplus.aiunit.vision.ata r0 = (com.oplus.aiunit.vision.ata) r0
            java.lang.String r0 = r0.a(r7)
            goto L_0x00c9
        L_0x0038:
            java.lang.Object r0 = r3.getValue()
            com.oplus.aiunit.vision.ata r0 = (com.oplus.aiunit.vision.ata) r0
            java.lang.String r0 = r0.a(r7)
            goto L_0x00c9
        L_0x0044:
            com.oplus.gallery.framework.abilities.editing.asset.MetadataType r0 = com.oplus.gallery.framework.abilities.editing.asset.MetadataType.EXTENDED
            if (r6 != r0) goto L_0x00bc
            int r0 = r7.hashCode()
            r3 = -78072133(0xfffffffffb58b6bb, float:-1.1252423E36)
            if (r0 == r3) goto L_0x00a0
            r3 = 491539162(0x1d4c4ada, float:2.7037873E-21)
            if (r0 == r3) goto L_0x008c
            r3 = 2059776168(0x7ac5b0a8, float:5.1323275E35)
            if (r0 == r3) goto L_0x005c
            goto L_0x00a8
        L_0x005c:
            java.lang.String r0 = "ultra.hdr.info"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x00a8
            long r0 = r5.g()
            r3 = 536870912(0x20000000, double:2.65249474E-315)
            boolean r0 = com.oplus.aiunit.vision.ehc.i(r0, r3)
            if (r0 == 0) goto L_0x007f
            kotlin.Lazy r0 = r5.h
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.hie r0 = (com.oplus.aiunit.vision.hie) r0
            kotlin.Pair r0 = r0.a(r7)
            goto L_0x00c9
        L_0x007f:
            kotlin.Lazy r0 = r5.g
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.v2n r0 = (com.oplus.aiunit.vision.v2n) r0
            java.lang.Object r0 = r0.a(r7)
            goto L_0x00c9
        L_0x008c:
            java.lang.String r0 = "ImageQualityEnhanced"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L_0x0095
            goto L_0x00a8
        L_0x0095:
            com.oplus.aiunit.vision.dta r0 = r5.f()
            java.lang.String r1 = "image.quality.enhanced"
            java.lang.Object r0 = r0.b(r1)
            goto L_0x00c9
        L_0x00a0:
            java.lang.String r0 = "color.space"
            boolean r3 = r7.equals(r0)
            if (r3 != 0) goto L_0x00b7
        L_0x00a8:
            java.lang.Object r0 = r1.get(r7)
            if (r0 != 0) goto L_0x00c9
            com.oplus.aiunit.vision.dta r0 = r5.f()
            java.lang.Object r0 = r0.b(r7)
            goto L_0x00c9
        L_0x00b7:
            java.lang.Object r0 = r1.get(r0)
            goto L_0x00c9
        L_0x00bc:
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.ug1$a r1 = new com.oplus.aiunit.vision.ug1$a
            r1.<init>(r6, r7)
            java.lang.String r3 = "Codec#AvAssetMetadata"
            com.oplus.aiunit.vision.f96.b(r0, r3, r1)
            r0 = r2
        L_0x00c9:
            if (r0 != 0) goto L_0x00e5
            com.oplus.aiunit.vision.z3a r5 = r5.i
            com.oplus.aiunit.vision.z3a$a r0 = com.oplus.aiunit.vision.z3a.f12827a
            r0.getClass()
            java.util.Set r0 = com.oplus.aiunit.vision.z3a.a.a()
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L_0x00dd
            goto L_0x00de
        L_0x00dd:
            r5 = r2
        L_0x00de:
            if (r5 == 0) goto L_0x00e6
            java.lang.Object r2 = r5.c(r6, r7)
            goto L_0x00e6
        L_0x00e5:
            r2 = r0
        L_0x00e6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ug1.c(com.oplus.gallery.framework.abilities.editing.asset.MetadataType, java.lang.String):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final Map<String, Object> d(Map<MetadataType, ? extends List<String>> map) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Object obj;
        Intrinsics.checkNotNullParameter(map, "dataKeys");
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (MetadataType metadataType : map.keySet()) {
            if (metadataType == MetadataType.EXIF) {
                List<String> list = (List) map.get(metadataType);
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : list) {
                        Object obj2 = this.k.get(str);
                        if (obj2 != null) {
                            linkedHashMap3.put(str, obj2);
                        } else {
                            arrayList.add(str);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ata ata = (ata) this.e.getValue();
                        synchronized (ata) {
                            Intrinsics.checkNotNullParameter(arrayList, "keys");
                            linkedHashMap = new LinkedHashMap();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String str2 = (String) it.next();
                                linkedHashMap.put(str2, ata.a(str2));
                            }
                        }
                        linkedHashMap3.putAll(linkedHashMap);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            } else if (metadataType == MetadataType.EXTENDED) {
                List<String> list2 = (List) map.get(metadataType);
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str3 : list2) {
                        if (Intrinsics.areEqual("ultra.hdr.info", str3)) {
                            if (ehc.i(g(), 536870912)) {
                                obj = ((hie) this.h.getValue()).a("ultra.hdr.info");
                            } else {
                                obj = ((v2n) this.g.getValue()).a("ultra.hdr.info");
                            }
                            linkedHashMap3.put("ultra.hdr.info", obj);
                        } else if (this.k.get(str3) != null) {
                            linkedHashMap3.put(str3, this.k.get(str3));
                        } else if (Intrinsics.areEqual("ImageQualityEnhanced", str3)) {
                            linkedHashMap3.put(str3, f().b("image.quality.enhanced"));
                        } else {
                            arrayList2.add(str3);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        dta f2 = f();
                        synchronized (f2) {
                            Intrinsics.checkNotNullParameter(arrayList2, "keys");
                            linkedHashMap2 = new LinkedHashMap();
                            FileExtendedContainer c2 = f2.c();
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                String str4 = (String) it2.next();
                                Object obj3 = f2.d.get(str4);
                                if (obj3 == null) {
                                    obj3 = c2.getExtensionData(str4);
                                    f2.d.put(str4, obj3);
                                }
                                linkedHashMap2.put(str4, obj3);
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(c2, null);
                        }
                        linkedHashMap3.putAll(linkedHashMap2);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            } else {
                f96.b(kg8.f6299a, "Codec#AvAssetMetadata", new b(metadataType));
            }
        }
        if (!linkedHashMap3.isEmpty()) {
            return linkedHashMap3;
        }
        z3a z3a = this.i;
        if (z3a != null) {
            return z3a.d(map);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final void e(MetadataType metadataType, String str, Object obj) {
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "dataKey");
        Intrinsics.checkNotNullParameter(obj, "value");
        this.k.put(str, obj);
    }

    public final dta f() {
        return (dta) this.f.getValue();
    }

    public final long g() {
        long j = this.j;
        if (j != -1) {
            return j;
        }
        String a2 = ((ata) this.e.getValue()).a(ExifInterface.TAG_USER_COMMENT);
        if (!(a2 instanceof String)) {
            a2 = null;
        }
        String[] stringArray = this.b.getResources().getStringArray(R$array.base_tagflags_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        long c2 = ae7.c(a2, stringArray);
        if (c2 != -1) {
            this.j = c2;
        }
        return this.j;
    }
}
