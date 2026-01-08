package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformStorage;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PickerTransformManager.kt */
@SourceDebugExtension({"SMAP\nPickerTransformManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerTransformManager.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerTransformManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,493:1\n1#2:494\n*E\n"})
/* loaded from: classes9.dex */
public final class k8h {
    public static final a k = new a();

    /* renamed from: a  reason: collision with root package name */
    public final t5o f6220a;
    public final TransformMode b;
    public final uoa f;
    public final uoa g;
    public final uoa h;
    public boolean j;
    public final ArrayList c = new ArrayList();
    public final HashMap<String, Float> d = new HashMap<>();
    public final LinkedHashMap e = new LinkedHashMap();
    public int i = 100;

    /* compiled from: PickerTransformManager.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static Pair a(long j, List list) {
            boolean z;
            Object obj;
            Unit unit;
            Uri uri;
            qlc qlc;
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap hashMap = new HashMap();
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fue fue = (fue) it.next();
                MediaObject g = j45.g(fue);
                if (g instanceof qlc) {
                    qlc = (qlc) g;
                } else {
                    qlc = null;
                }
                if (qlc != null) {
                    sb.append("\"");
                    sb.append(qlc.w());
                    sb.append("\",");
                    fue fue2 = (fue) hashMap.put(qlc.w(), fue);
                }
            }
            int i = 1;
            int i2 = 0;
            if (sb.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sb.deleteCharAt(sb.length() - 1);
            }
            try {
                Result.Companion companion = Result.Companion;
                int i3 = 2;
                String[] strArr = {GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "duration", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "datetaken", "media_type"};
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = strArr;
                aVar.g = "_data IN (" + ((Object) sb) + ')';
                aVar.m = new e93();
                Cursor cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    while (cursor3.moveToNext()) {
                        int i4 = cursor3.getInt(i2);
                        String string = cursor3.getString(i);
                        long coerceAtLeast = RangesKt.coerceAtLeast(cursor3.getLong(i3), j);
                        long j2 = cursor3.getLong(3);
                        long j3 = cursor3.getLong(4);
                        if (cursor3.getInt(5) != i) {
                            i = 0;
                        }
                        if (i != 0) {
                            uri = wnc.c(string);
                        } else {
                            uri = wnc.o(string);
                        }
                        Uri withAppendedPath = Uri.withAppendedPath(uri, String.valueOf(i4));
                        fue fue3 = (fue) hashMap.get(string);
                        if (fue3 != null) {
                            Intrinsics.checkNotNull(string);
                            Intrinsics.checkNotNull(withAppendedPath);
                            arrayList.add(new xjn(string, withAppendedPath, coerceAtLeast, j2, j3));
                            Intrinsics.checkNotNull(fue3);
                            linkedHashMap.put(string, fue3);
                        }
                        i = 1;
                        i2 = 0;
                        i3 = 2;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.l("TransformManager", 3, "getListVideoInfo from db fail:", r0);
            }
            return new Pair(arrayList, linkedHashMap);
        }
    }

    /* compiled from: PickerTransformManager.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final uoa f6221a;
        public final String b;
        public final List<fue> c;

        public b(uoa uoa, String str, List<fue> list) {
            Intrinsics.checkNotNullParameter(str, "transformTypeKey");
            Intrinsics.checkNotNullParameter(list, "picPaths");
            this.f6221a = uoa;
            this.b = str;
            this.c = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f6221a, bVar.f6221a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            uoa uoa = this.f6221a;
            if (uoa == null) {
                i = 0;
            } else {
                i = uoa.hashCode();
            }
            return this.c.hashCode() + nl.b(this.b, i * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformTaskInfo(transformChannel=");
            sb.append(this.f6221a);
            sb.append(", transformTypeKey=");
            sb.append(this.b);
            sb.append(", picPaths=");
            return irl.a(sb, this.c, ')');
        }
    }

    /* compiled from: PickerTransformManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6222a;

        static {
            int[] iArr = new int[TransformType.values().length];
            try {
                iArr[TransformType.HEIF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransformType.HDR_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransformType.OLIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6222a = iArr;
        }
    }

    public k8h(t5o t5o, TransformMode transformMode) {
        uoa uoa;
        uoa uoa2;
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        this.f6220a = t5o;
        this.b = transformMode;
        Context context = zt4.f13129a;
        uoa uoa3 = null;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        toa toa = (toa) ((GalleryApplication) context).a(toa.class);
        if (toa != null) {
            TransformType transformType = TransformType.HEIF;
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            uoa = toa.T3(transformType, context3, t5o, transformMode);
        } else {
            uoa = null;
        }
        this.f = uoa;
        if (toa != null) {
            TransformType transformType2 = TransformType.HDR_VIDEO;
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            uoa2 = toa.T3(transformType2, context4, t5o, transformMode);
        } else {
            uoa2 = null;
        }
        this.g = uoa2;
        if (toa != null) {
            TransformType transformType3 = TransformType.OLIVE;
            Context context5 = zt4.f13129a;
            if (context5 != null) {
                context2 = context5;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            uoa3 = toa.T3(transformType3, context2, t5o, transformMode);
        }
        this.h = uoa3;
    }

    public final void a(TransformType transformType) {
        uoa uoa;
        Intrinsics.checkNotNullParameter(transformType, "type");
        int i = c.f6222a[transformType.ordinal()];
        if (i == 1) {
            uoa uoa2 = this.f;
            if (uoa2 != null) {
                uoa2.c();
            }
        } else if (i == 2) {
            uoa uoa3 = this.g;
            if (uoa3 != null) {
                uoa3.c();
            }
        } else if (i == 3 && (uoa = this.h) != null) {
            uoa.c();
        }
    }

    public final void b(int i, Map<String, Uri> map, Map<String, Pair<String, String>> map2, Function2<? super Map<fue, Uri>, ? super Map<String, Pair<String, String>>, Unit> function2, Function1<? super Integer, Unit> function1) {
        Pair pair;
        qlc qlc;
        int i2;
        qlc qlc2;
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            b bVar = (b) arrayList.get(i);
            HashMap hashMap = new HashMap();
            hashMap.put(IMediaFormat.KEY_QUALITY, Integer.valueOf(this.i));
            hashMap.put("force_use_open_uri", Boolean.valueOf(this.j));
            uoa uoa = bVar.f6221a;
            if (uoa != null) {
                int i3 = c.f6222a[uoa.getType().ordinal()];
                List<fue> list = bVar.c;
                if (i3 != 1) {
                    a aVar = k;
                    if (i3 == 2) {
                        aVar.getClass();
                        pair = a.a(0, list);
                    } else if (i3 != 3) {
                        pair = new Pair(new ArrayList(), new LinkedHashMap());
                    } else {
                        aVar.getClass();
                        pair = a.a(3000, list);
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (fue fue : list) {
                        MediaObject f = fue.f();
                        String str = null;
                        if (f instanceof qlc) {
                            qlc = (qlc) f;
                        } else {
                            qlc = null;
                        }
                        if (qlc != null) {
                            i2 = qlc.K();
                        } else {
                            i2 = 0;
                        }
                        MediaObject g = j45.g(fue);
                        if (g instanceof qlc) {
                            qlc2 = (qlc) g;
                        } else {
                            qlc2 = null;
                        }
                        if (qlc2 != null) {
                            str = qlc2.w();
                        }
                        if (str != null) {
                            arrayList2.add(new mx9(str, i2));
                            linkedHashMap.put(str, fue);
                        }
                    }
                    pair = new Pair(arrayList2, linkedHashMap);
                }
                this.e.putAll((Map) pair.getSecond());
                uoa.d(hashMap);
                uoa.e((List) pair.getFirst());
                uoa.a(new d(map, this, map2, i, function2, function1, uoa));
            }
        }
    }

    /* compiled from: PickerTransformManager.kt */
    /* loaded from: classes9.dex */
    public static final class d implements opm {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Map<String, Uri> f6223a;
        public final /* synthetic */ k8h b;
        public final /* synthetic */ Map<String, Pair<String, String>> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ Function2<Map<fue, Uri>, Map<String, Pair<String, String>>, Unit> e;
        public final /* synthetic */ Function1<Integer, Unit> f;
        public final /* synthetic */ uoa g;

        /* compiled from: PickerTransformManager.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6224a;

            static {
                int[] iArr = new int[TransformType.values().length];
                try {
                    iArr[TransformType.HEIF.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TransformType.HDR_VIDEO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TransformType.OLIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f6224a = iArr;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super java.util.Map<com.oplus.aiunit.vision.fue, android.net.Uri>, ? super java.util.Map<java.lang.String, kotlin.Pair<java.lang.String, java.lang.String>>, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Map<String, Uri> map, k8h k8h, Map<String, Pair<String, String>> map2, int i, Function2<? super Map<fue, Uri>, ? super Map<String, Pair<String, String>>, Unit> function2, Function1<? super Integer, Unit> function1, uoa uoa) {
            this.f6223a = map;
            this.b = k8h;
            this.c = map2;
            this.d = i;
            this.e = function2;
            this.f = function1;
            this.g = uoa;
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void a(HashMap hashMap, AbstractMap abstractMap) {
            Pair<String, String> pair;
            Pair<String, String> pair2;
            Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
            Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
            Map<String, Uri> map = this.f6223a;
            map.putAll(abstractMap);
            k8h k8h = this.b;
            k8h.getClass();
            Pair<String, String> pair3 = null;
            if (hashMap.containsKey("heif_image_key")) {
                pair = (Pair) hashMap.get("heif_image_key");
            } else {
                pair = null;
            }
            if (hashMap.containsKey("hdr_video_key")) {
                pair2 = (Pair) hashMap.get("hdr_video_key");
            } else {
                pair2 = null;
            }
            if (hashMap.containsKey("olive_key")) {
                pair3 = (Pair) hashMap.get("olive_key");
            }
            Map<String, Pair<String, String>> map2 = this.c;
            if (pair != null && Intrinsics.areEqual(pair.getFirst(), "2")) {
                map2.put("heif_image_key", pair);
            }
            if (pair2 != null && !Intrinsics.areEqual(pair2.getFirst(), "1")) {
                map2.put("hdr_video_key", pair2);
            }
            if (pair3 != null && !Intrinsics.areEqual(pair3.getFirst(), "1")) {
                map2.put("olive_key", pair3);
            }
            k8h k8h2 = this.b;
            int i = this.d;
            k8h2.b(i + 1, this.f6223a, hashMap, this.e, this.f);
            if (i >= k8h.c.size() - 1) {
                LinkedHashMap linkedHashMap = k8h.e;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Uri> entry : map.entrySet()) {
                    fue fue = (fue) linkedHashMap.get(entry.getKey());
                    if (fue != null) {
                        linkedHashMap2.put(fue, entry.getValue());
                    }
                }
                this.e.invoke(linkedHashMap2, map2);
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void b(boolean z) {
            if (!z && this.b.b.getStorage() == TransformStorage.PUBLIC_DIR) {
                kg8.b("TransformManager", 3, "convert to compat format...");
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void c(OplusEnvironment.StorageType storageType) {
            Intrinsics.checkNotNullParameter(storageType, "type");
            kg8.l("TransformManager", 3, "transform. onNoStorage", null);
            this.f.invoke(12);
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onError(int i) {
            StringBuilder sb = new StringBuilder("transform. onError: type:");
            uoa uoa = this.g;
            sb.append(uoa.getType());
            sb.append(", code = ");
            sb.append(i);
            kg8.l("TransformManager", 3, sb.toString(), null);
            int i2 = a.f6224a[uoa.getType().ordinal()];
            Function1<Integer, Unit> function1 = this.f;
            if (i2 == 1) {
                kg8.l("TransformManager", 3, "onError can't covert heif, try again.", null);
                function1.invoke(10);
            } else if (i2 == 2 || i2 == 3) {
                kg8.l("TransformManager", 3, "onError can't covert hdr video or olive, try again.", null);
                function1.invoke(11);
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onStart() {
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onProgress(int i) {
        }
    }
}
