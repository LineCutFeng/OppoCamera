package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MateriaDownloadListener.kt */
@SourceDebugExtension({"SMAP\nMateriaDownloadListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MateriaDownloadListener.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/listener/MateriaDownloadListener\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n215#2,2:131\n215#2:133\n216#2:135\n1#3:134\n*S KotlinDebug\n*F\n+ 1 MateriaDownloadListener.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/listener/MateriaDownloadListener\n*L\n65#1:131,2\n75#1:133\n75#1:135\n*E\n"})
/* loaded from: classes9.dex */
public class zbc {

    /* renamed from: a  reason: collision with root package name */
    public final String f12920a;
    public final List<f3j> b;
    public final Lazy c = LazyKt.lazy(new c(this));

    /* compiled from: MateriaDownloadListener.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a START = new a("START", 0);
        public static final a DOWNLOADING = new a(LanUtils.US.DOWNLOADING, 1);
        public static final a FAILED = new a("FAILED", 2);
        public static final a SUCCESS = new a("SUCCESS", 3);

        private static final /* synthetic */ a[] $values() {
            return new a[]{START, DOWNLOADING, FAILED, SUCCESS};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: MateriaDownloadListener.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12921a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12921a = iArr;
        }
    }

    /* compiled from: MateriaDownloadListener.kt */
    @SourceDebugExtension({"SMAP\nMateriaDownloadListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MateriaDownloadListener.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/listener/MateriaDownloadListener$materialResults$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1855#2,2:131\n*S KotlinDebug\n*F\n+ 1 MateriaDownloadListener.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/listener/MateriaDownloadListener$materialResults$2\n*L\n40#1:131,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Map<String, Triple<? extends a, ? extends c5i, ? extends Integer>>> {
        final /* synthetic */ zbc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zbc zbc) {
            super(0);
            this.this$0 = zbc;
        }

        /* Return type fixed from 'java.util.Map<java.lang.String, kotlin.Triple<com.oplus.aiunit.vision.zbc$a, com.oplus.aiunit.vision.c5i, java.lang.Integer>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<String, Triple<? extends a, ? extends c5i, ? extends Integer>> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (f3j f3j : this.this$0.b) {
                linkedHashMap.put(f3j.d, new Triple(a.START, null, 0));
            }
            return linkedHashMap;
        }
    }

    public zbc(String str, List<f3j> list) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        Intrinsics.checkNotNullParameter(list, "entityList");
        this.f12920a = str;
        this.b = list;
    }

    public final Map<String, Triple<a, c5i, Integer>> a() {
        return (Map) this.c.getValue();
    }

    public void b(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
    }

    public final void c(String str, c5i c5i, ecc ecc) {
        int i;
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(c5i, "result");
        Intrinsics.checkNotNullParameter(ecc, Constants.METHOD_CALLBACK);
        Triple<a, c5i, Integer> triple = a().get(str);
        boolean z = false;
        if (triple != null) {
            i = triple.getThird().intValue();
        } else {
            i = 0;
        }
        if (c5i.f2652a == ProcessResultCode.SUCCESS) {
            a().put(str, new Triple<>(a.SUCCESS, c5i, Integer.valueOf(i)));
        } else {
            a().put(str, new Triple<>(a.FAILED, c5i, Integer.valueOf(i)));
        }
        c5i c5i2 = new c5i(ProcessResultCode.FAIL);
        for (Map.Entry<String, Triple<a, c5i, Integer>> entry : a().entrySet()) {
            String key = entry.getKey();
            Triple<a, c5i, Integer> value = entry.getValue();
            int i2 = b.f12921a[value.getFirst().ordinal()];
            if (i2 == 1 || i2 == 2) {
                ecc.invoke((ecc) Boolean.FALSE);
                return;
            } else if (i2 == 3) {
                c5i second = value.getSecond();
                if (second != null) {
                    c5i2 = second;
                }
                StringBuilder a2 = yxh.a("download failed, url: ", key, ", result: ");
                a2.append(value.getSecond());
                kg8.b("MateriaDownloadListener", 3, a2.toString());
                z = true;
            }
        }
        ecc.invoke((ecc) Boolean.TRUE);
        if (z) {
            b(c5i2);
        } else {
            e();
        }
    }

    public void e() {
    }

    public void d(int i) {
    }
}
