package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TransformManager.kt */
@SourceDebugExtension({"SMAP\nTransformManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformManager.kt\ncom/oplus/gallery/business_lib/sharetransform/TransformManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,616:1\n1#2:617\n*E\n"})
/* loaded from: classes8.dex */
public final class qqm {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f9115a;
    public final t5o b;
    public final TransformMode c;
    public final uoa g;
    public final uoa h;
    public final uoa i;
    public final ArrayList d = new ArrayList();
    public final HashMap<String, Float> e = new HashMap<>();
    public final LinkedHashMap f = new LinkedHashMap();
    public int j = 100;

    /* compiled from: TransformManager.kt */
    /* loaded from: classes8.dex */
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
                kg8.o("TransformManager", "getListVideoInfo from db fail:", r0);
            }
            return new Pair(arrayList, linkedHashMap);
        }
    }

    /* compiled from: TransformManager.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final uoa f9116a;
        public final String b;
        public final float c;
        public final List<fue> d;

        public b(uoa uoa, String str, float f, List<fue> list) {
            Intrinsics.checkNotNullParameter(str, "transformTypeKey");
            Intrinsics.checkNotNullParameter(list, "picPaths");
            this.f9116a = uoa;
            this.b = str;
            this.c = f;
            this.d = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f9116a, bVar.f9116a) && Intrinsics.areEqual(this.b, bVar.b) && Float.compare(this.c, bVar.c) == 0 && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            uoa uoa = this.f9116a;
            if (uoa == null) {
                i = 0;
            } else {
                i = uoa.hashCode();
            }
            return this.d.hashCode() + ym4.a(this.c, nl.b(this.b, i * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformTaskInfo(transformChannel=");
            sb.append(this.f9116a);
            sb.append(", transformTypeKey=");
            sb.append(this.b);
            sb.append(", progressFactor=");
            sb.append(this.c);
            sb.append(", picPaths=");
            return irl.a(sb, this.d, ')');
        }
    }

    /* compiled from: TransformManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9117a;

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
            f9117a = iArr;
        }
    }

    /* compiled from: TransformManager.kt */
    /* loaded from: classes8.dex */
    public static final class d implements opm {

        /* renamed from: a  reason: collision with root package name */
        public int f9118a;
        public final /* synthetic */ b b;
        public final /* synthetic */ qqm c;
        public final /* synthetic */ di5 d;
        public final /* synthetic */ Map<String, Uri> e;
        public final /* synthetic */ Map<String, Pair<String, String>> f;
        public final /* synthetic */ int g;
        public final /* synthetic */ Function2<Map<fue, Uri>, Map<String, Pair<String, String>>, Unit> h;
        public final /* synthetic */ boolean i;
        public final /* synthetic */ uoa j;

        /* compiled from: TransformManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9119a;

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
                f9119a = iArr;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function2<? super java.util.Map<com.oplus.aiunit.vision.fue, android.net.Uri>, ? super java.util.Map<java.lang.String, kotlin.Pair<java.lang.String, java.lang.String>>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public d(b bVar, qqm qqm, di5 di5, Map<String, Uri> map, Map<String, Pair<String, String>> map2, int i, Function2<? super Map<fue, Uri>, ? super Map<String, Pair<String, String>>, Unit> function2, boolean z, uoa uoa) {
            this.b = bVar;
            this.c = qqm;
            this.d = di5;
            this.e = map;
            this.f = map2;
            this.g = i;
            this.h = function2;
            this.i = z;
            this.j = uoa;
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void a(HashMap hashMap, AbstractMap abstractMap) {
            Pair<String, String> pair;
            Pair<String, String> pair2;
            Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
            Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
            Map<String, Uri> map = this.e;
            map.putAll(abstractMap);
            qqm qqm = this.c;
            qqm.getClass();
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
            Map<String, Pair<String, String>> map2 = this.f;
            if (pair != null && Intrinsics.areEqual(pair.getFirst(), "2")) {
                map2.put("heif_image_key", pair);
            }
            if (pair2 != null && !Intrinsics.areEqual(pair2.getFirst(), "1")) {
                map2.put("hdr_video_key", pair2);
            }
            if (pair3 != null && !Intrinsics.areEqual(pair3.getFirst(), "1")) {
                map2.put("olive_key", pair3);
            }
            qqm qqm2 = this.c;
            int i = this.g;
            qqm2.e(i + 1, this.e, hashMap, this.h, this.d, this.i);
            if (i >= qqm.d.size() - 1) {
                this.d.b();
                LinkedHashMap linkedHashMap = qqm.f;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Uri> entry : map.entrySet()) {
                    fue fue = (fue) linkedHashMap.get(entry.getKey());
                    if (fue != null) {
                        linkedHashMap2.put(fue, entry.getValue());
                    }
                }
                this.h.invoke(linkedHashMap2, map2);
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void b(boolean z) {
            qqm qqm = this.c;
            if (!z && qqm.c.getStorage() == TransformStorage.PUBLIC_DIR && !this.i) {
                kim.g(R$string.base_transforming_to_compatible_format);
            }
            di5 di5 = this.d;
            if (z) {
                di5.b();
            } else if (StringsKt__StringsJVMKt.equals(this.b.b, ((b) tmb.a(qqm.d, -1)).b, true)) {
                di5.b();
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void c(OplusEnvironment.StorageType storageType) {
            Intrinsics.checkNotNullParameter(storageType, "type");
            kg8.l("TransformManager", 3, "transform. onNoStorage", null);
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onError(int i) {
            StringBuilder sb = new StringBuilder("transform. onError: type:");
            uoa uoa = this.j;
            sb.append(uoa.getType());
            sb.append(", code = ");
            sb.append(i);
            Context context = null;
            kg8.o("TransformManager", sb.toString(), null);
            int i2 = a.f9119a[uoa.getType().ordinal()];
            if (i2 == 1) {
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                kim.d(context.getString(R$string.base_heif_convert_fail_content));
            } else if (i2 == 2 || i2 == 3) {
                kim.h(this.c.f9115a.getString(R$string.base_toast_HDR_transform_failed));
                this.d.b();
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onProgress(int i) {
            float f = ((float) i) * this.b.c;
            di5 di5 = this.d;
            di5.getClass();
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.arg1 = (int) (f + ((float) this.f9118a));
            di5.sendMessage(obtain);
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onStart() {
            b bVar = this.b;
            String str = bVar.b;
            qqm qqm = this.c;
            if (StringsKt__StringsJVMKt.equals(str, ((b) qqm.d.get(0)).b, true)) {
                this.d.c();
                return;
            }
            ArrayList arrayList = qqm.d;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (!(StringsKt__StringsJVMKt.equals(bVar.b, ((b) arrayList.get(i)).b, true))) {
                    this.f9118a += (int) (((b) arrayList.get(i)).c * ((float) 100));
                } else {
                    return;
                }
            }
        }
    }

    public qqm(Activity activity, t5o t5o, TransformMode transformMode) {
        uoa uoa;
        uoa uoa2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        this.f9115a = activity;
        this.b = t5o;
        this.c = transformMode;
        Context context = zt4.f13129a;
        uoa uoa3 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        toa toa = (toa) ((GalleryApplication) context).a(toa.class);
        if (toa != null) {
            TransformType transformType = TransformType.HEIF;
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            uoa = toa.T3(transformType, applicationContext, t5o, transformMode);
        } else {
            uoa = null;
        }
        this.g = uoa;
        if (toa != null) {
            TransformType transformType2 = TransformType.HDR_VIDEO;
            Context applicationContext2 = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            uoa2 = toa.T3(transformType2, applicationContext2, t5o, transformMode);
        } else {
            uoa2 = null;
        }
        this.h = uoa2;
        if (toa != null) {
            TransformType transformType3 = TransformType.OLIVE;
            Context applicationContext3 = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            uoa3 = toa.T3(transformType3, applicationContext3, t5o, transformMode);
        }
        this.i = uoa3;
    }

    public static Pair a(TransformType transformType, List list) {
        qlc qlc;
        int i;
        qlc qlc2;
        int i2 = c.f9117a[transformType.ordinal()];
        if (i2 == 1) {
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fue fue = (fue) it.next();
                MediaObject f = fue.f();
                String str = null;
                if (f instanceof qlc) {
                    qlc = (qlc) f;
                } else {
                    qlc = null;
                }
                if (qlc != null) {
                    i = qlc.K();
                } else {
                    i = 0;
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
                    arrayList.add(new mx9(str, i));
                    linkedHashMap.put(str, fue);
                }
            }
            return new Pair(arrayList, linkedHashMap);
        } else if (i2 == 2) {
            return a.a(0, list);
        } else {
            if (i2 != 3) {
                return new Pair(new ArrayList(), new LinkedHashMap());
            }
            return a.a(3000, list);
        }
    }

    public final float b(String str) {
        Float f;
        if (!TextUtils.isEmpty(str) && (f = this.e.get(str)) != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final void c(TransformType transformType) {
        uoa uoa;
        Intrinsics.checkNotNullParameter(transformType, "type");
        int i = c.f9117a[transformType.ordinal()];
        if (i == 1) {
            uoa uoa2 = this.g;
            if (uoa2 != null) {
                uoa2.c();
            }
        } else if (i == 2) {
            uoa uoa3 = this.h;
            if (uoa3 != null) {
                uoa3.c();
            }
        } else if (i == 3 && (uoa = this.i) != null) {
            uoa.c();
        }
    }

    public final void d(int i, Map map, boolean z, Function2 function2) {
        long j;
        long j2;
        long j3;
        int i2;
        List list;
        List list2;
        List list3;
        Intrinsics.checkNotNullParameter(function2, "transformCompleteFunc");
        if (map != null) {
            this.j = 95;
            ArrayList arrayList = this.d;
            arrayList.clear();
            HashMap hashMap = new HashMap();
            List<fue> list4 = (List) map.get("hdr_video_key");
            if (list4 == null || !(!list4.isEmpty()) || (i & 2) != 2) {
                j = 0;
            } else {
                j = 0;
                for (fue fue : list4) {
                    MediaObject f = fue.f();
                    if (f instanceof qlc) {
                        if (f instanceof co7) {
                            f = ((co7) f).l0();
                        }
                        if (f != null) {
                            j += (long) ((qlc) f).s();
                        }
                    }
                }
            }
            List list5 = (List) map.get("heif_image_key");
            if (list5 == null || !(!list5.isEmpty()) || (i & 1) != 1) {
                j2 = 0;
            } else {
                j2 = (((long) list5.size()) * 282) + 0;
            }
            List list6 = (List) map.get("olive_key");
            if (list6 == null || !(true ^ list6.isEmpty()) || (i & 4) != 4) {
                j3 = 0;
            } else {
                j3 = (((long) list6.size()) * 3000) + 0;
            }
            long j4 = j + j2 + j3;
            if (j4 == 0) {
                kg8.e("TransformManager", "totalDuration is 0, reset 1", null);
                j4 = 1;
            }
            HashMap<String, Float> hashMap2 = this.e;
            float f2 = (float) j4;
            hashMap2.put("hdr_video_key", Float.valueOf(((float) j) / f2));
            hashMap2.put("heif_image_key", Float.valueOf(((float) j2) / f2));
            hashMap2.put("olive_key", Float.valueOf(((float) j3) / f2));
            int i3 = i & 1;
            if (i3 == 1 && (list3 = (List) map.get("heif_image_key")) != null && (!list3.isEmpty())) {
                hashMap.put("heif_image_key", new Pair("1", null));
                arrayList.add(new b(this.g, "heif_image_key", b("heif_image_key"), list3));
            }
            int i4 = i & 2;
            if (i4 == 2 && (list2 = (List) map.get("hdr_video_key")) != null && (!list2.isEmpty())) {
                hashMap.put("hdr_video_key", new Pair("1", null));
                arrayList.add(new b(this.h, "hdr_video_key", b("hdr_video_key"), list2));
            }
            int i5 = i & 4;
            if (i5 == 4 && (list = (List) map.get("olive_key")) != null && (!list.isEmpty())) {
                hashMap.put("olive_key", new Pair("1", null));
                arrayList.add(new b(this.i, "olive_key", b("olive_key"), list));
            }
            if (!arrayList.isEmpty()) {
                HashMap hashMap3 = new HashMap();
                if (i3 == 1 && i4 != 2 && i5 != 4) {
                    i2 = R$string.base_transforming_to_compatible_format;
                } else if (i3 == 1 || !(i4 == 2 || i5 == 4)) {
                    i2 = R$string.base_dialog_transforming;
                } else {
                    i2 = R$string.base_transforming_to_compatible_format;
                }
                Activity activity = this.f9115a;
                h6i.a aVar = new h6i.a(activity, true);
                aVar.i(i2);
                aVar.e(false);
                aVar.l(activity.getString(17039360), new nqm(this, 0));
                di5 di5 = new di5(activity, aVar);
                this.f.clear();
                this.b.h(new ecb(hashMap3, hashMap, function2, di5, z) { // from class: com.oplus.aiunit.vision.kqm
                    public final /* synthetic */ HashMap b;
                    public final /* synthetic */ HashMap c;
                    public final /* synthetic */ Function2 d;
                    public final /* synthetic */ di5 e;
                    public final /* synthetic */ boolean f;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        this.e = r5;
                        this.f = r6;
                    }

                    @Override // com.oplus.aiunit.vision.ecb
                    public final Object e(fcb fcb) {
                        qqm qqm = qqm.this;
                        HashMap hashMap4 = this.b;
                        HashMap hashMap5 = this.c;
                        Function2<? super Map<fue, Uri>, ? super Map<String, Pair<String, String>>, Unit> function22 = this.d;
                        di5 di52 = this.e;
                        boolean z2 = this.f;
                        Intrinsics.checkNotNullParameter(qqm, "this$0");
                        Intrinsics.checkNotNullParameter(hashMap4, "$convertedMaps");
                        Intrinsics.checkNotNullParameter(hashMap5, "$convertedStatusMaps");
                        Intrinsics.checkNotNullParameter(function22, "$transformCompleteFunc");
                        Intrinsics.checkNotNullParameter(di52, "$dialogHelper");
                        Intrinsics.checkNotNullParameter(fcb, "it");
                        qqm.e(0, hashMap4, hashMap5, function22, di52, z2);
                        return null;
                    }
                });
            }
        }
    }

    public final void e(int i, Map<String, Uri> map, Map<String, Pair<String, String>> map2, Function2<? super Map<fue, Uri>, ? super Map<String, Pair<String, String>>, Unit> function2, di5 di5, boolean z) {
        ArrayList arrayList = this.d;
        if (i < arrayList.size()) {
            b bVar = (b) arrayList.get(i);
            HashMap hashMap = new HashMap();
            hashMap.put(IMediaFormat.KEY_QUALITY, Integer.valueOf(this.j));
            uoa uoa = bVar.f9116a;
            if (uoa != null) {
                Pair a2 = a(uoa.getType(), bVar.d);
                this.f.putAll((Map) a2.getSecond());
                uoa.d(hashMap);
                uoa.e((List) a2.getFirst());
                uoa.a(new d(bVar, this, di5, map, map2, i, function2, z, uoa));
            }
        }
    }
}
