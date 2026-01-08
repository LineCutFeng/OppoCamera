package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.util.Size;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.pel;
import com.oplus.gallery.basebiz.R$array;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: WatermarkReadUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkReadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkReadUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/utils/WatermarkReadUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1224:1\n1#2:1225\n29#3:1226\n81#4:1227\n13309#5,2:1228\n*S KotlinDebug\n*F\n+ 1 WatermarkReadUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/utils/WatermarkReadUtil\n*L\n461#1:1226\n461#1:1227\n622#1:1228,2\n*E\n"})
/* loaded from: classes10.dex */
public final class pyn {
    public static final d b = new d();
    public static final Lazy<List<String>> c = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<String[]> d = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<List<String>> e = LazyKt.lazy(c.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f8744a;

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getStringArray(R$array.not_hassel_device_prefixes_list);
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<List<? extends String>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            Object h = bq4.h("cloud_hassel_devices");
            if (h instanceof List) {
                return (List) h;
            }
            return null;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<List<? extends String>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            Object h = bq4.h("local_lumo_devices");
            if (h instanceof List) {
                return (List) h;
            }
            return null;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class d {
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class e extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.g f8745a;
        public final pel.j b;
        public final pel.g c;

        public e() {
            if (((pel) this)._resetIndex) {
                ((pel) this)._index = 0;
            }
            if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > (4 << 3)) {
                if (!isPacked()) {
                    if (((pel) this)._alignment < 4) {
                        ((pel) this)._alignment = 4;
                    }
                    int i = ((pel) this)._index % 4;
                    if (i != 0) {
                        pel.access$112(this, 4 - i);
                    }
                }
                int unused = ((pel) this)._index;
                int i2 = (32 + 7) >> 3;
                byte[] bArr = sgc.f9919a;
                pel.access$112(this, 4 >= i2 ? 4 : i2);
                ((pel) this)._wordSize = 4;
                ((pel) this)._bitsUsed = 32;
                int i3 = ((pel) this)._length;
                int i4 = ((pel) this)._index;
                ((pel) this)._length = i3 < i4 ? i4 : i3;
            } else {
                int unused2 = ((pel) this)._index;
                int unused3 = ((pel) this)._wordSize;
                int unused4 = ((pel) this)._bitsUsed;
                pel.access$312(this, 32);
                while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                    pel.access$108(this);
                    pel.access$208(this);
                    int i5 = ((pel) this)._length;
                    int i6 = ((pel) this)._index;
                    byte[] bArr2 = sgc.f9919a;
                    if (i5 < i6) {
                        i5 = i6;
                    }
                    ((pel) this)._length = i5;
                }
            }
            this.f8745a = new pel.g();
            this.b = new pel.j(180);
            this.c = new pel.g();
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class f extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.b f8746a;
        public final pel.j b;

        public f() {
            if (((pel) this)._resetIndex) {
                ((pel) this)._index = 0;
            }
            if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > (4 << 3)) {
                if (!isPacked()) {
                    if (((pel) this)._alignment < 4) {
                        ((pel) this)._alignment = 4;
                    }
                    int i = ((pel) this)._index % 4;
                    if (i != 0) {
                        pel.access$112(this, 4 - i);
                    }
                }
                int unused = ((pel) this)._index;
                int i2 = (32 + 7) >> 3;
                byte[] bArr = sgc.f9919a;
                pel.access$112(this, 4 >= i2 ? 4 : i2);
                ((pel) this)._wordSize = 4;
                ((pel) this)._bitsUsed = 32;
                int i3 = ((pel) this)._length;
                int i4 = ((pel) this)._index;
                ((pel) this)._length = i3 < i4 ? i4 : i3;
            } else {
                int unused2 = ((pel) this)._index;
                int unused3 = ((pel) this)._wordSize;
                int unused4 = ((pel) this)._bitsUsed;
                pel.access$312(this, 32);
                while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                    pel.access$108(this);
                    pel.access$208(this);
                    int i5 = ((pel) this)._length;
                    int i6 = ((pel) this)._index;
                    byte[] bArr2 = sgc.f9919a;
                    if (i5 < i6) {
                        i5 = i6;
                    }
                    ((pel) this)._length = i5;
                }
            }
            this.f8746a = new pel.b();
            this.b = new pel.j(64);
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class g extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.j f8747a;

        public g() {
            if (((pel) this)._resetIndex) {
                ((pel) this)._index = 0;
            }
            if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > (4 << 3)) {
                if (!isPacked()) {
                    if (((pel) this)._alignment < 4) {
                        ((pel) this)._alignment = 4;
                    }
                    int i = ((pel) this)._index % 4;
                    if (i != 0) {
                        pel.access$112(this, 4 - i);
                    }
                }
                int unused = ((pel) this)._index;
                int i2 = (32 + 7) >> 3;
                byte[] bArr = sgc.f9919a;
                pel.access$112(this, 4 >= i2 ? 4 : i2);
                ((pel) this)._wordSize = 4;
                ((pel) this)._bitsUsed = 32;
                int i3 = ((pel) this)._length;
                int i4 = ((pel) this)._index;
                ((pel) this)._length = i3 < i4 ? i4 : i3;
            } else {
                int unused2 = ((pel) this)._index;
                int unused3 = ((pel) this)._wordSize;
                int unused4 = ((pel) this)._bitsUsed;
                pel.access$312(this, 32);
                while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                    pel.access$108(this);
                    pel.access$208(this);
                    int i5 = ((pel) this)._length;
                    int i6 = ((pel) this)._index;
                    byte[] bArr2 = sgc.f9919a;
                    if (i5 < i6) {
                        i5 = i6;
                    }
                    ((pel) this)._length = i5;
                }
            }
            this.f8747a = new pel.j(180);
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class h extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8748a = new pel.c();
        public final pel.b b = new pel.b();
        public final pel.j c = new pel.j(32);
        public final pel.g d = new pel.g();

        public final rpn b() {
            int i;
            if (this.f8748a.c() >= 1.1f) {
                i = this.d.c();
                sum.a("asWatermarkDevice, subWaterMarkType is : ", i, "WatermarkExtendUntil", null);
            } else {
                i = 0;
            }
            boolean c = this.b.c();
            String a2 = d3n.a(this.c);
            if (a2 == null) {
                a2 = "";
            }
            return new rpn(i, c, a2, 8);
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class i extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.j f8749a;
        public final pel.j b;

        public i() {
            if (((pel) this)._resetIndex) {
                ((pel) this)._index = 0;
            }
            if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > (4 << 3)) {
                if (!isPacked()) {
                    if (((pel) this)._alignment < 4) {
                        ((pel) this)._alignment = 4;
                    }
                    int i = ((pel) this)._index % 4;
                    if (i != 0) {
                        pel.access$112(this, 4 - i);
                    }
                }
                int unused = ((pel) this)._index;
                int i2 = (32 + 7) >> 3;
                byte[] bArr = sgc.f9919a;
                pel.access$112(this, 4 >= i2 ? 4 : i2);
                ((pel) this)._wordSize = 4;
                ((pel) this)._bitsUsed = 32;
                int i3 = ((pel) this)._length;
                int i4 = ((pel) this)._index;
                ((pel) this)._length = i3 < i4 ? i4 : i3;
            } else {
                int unused2 = ((pel) this)._index;
                int unused3 = ((pel) this)._wordSize;
                int unused4 = ((pel) this)._bitsUsed;
                pel.access$312(this, 32);
                while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                    pel.access$108(this);
                    pel.access$208(this);
                    int i5 = ((pel) this)._length;
                    int i6 = ((pel) this)._index;
                    byte[] bArr2 = sgc.f9919a;
                    if (i5 < i6) {
                        i5 = i6;
                    }
                    ((pel) this)._length = i5;
                }
            }
            this.f8749a = new pel.j(64);
            this.b = new pel.j(64);
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class j extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.j f8750a;

        public j() {
            if (((pel) this)._resetIndex) {
                ((pel) this)._index = 0;
            }
            if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > (4 << 3)) {
                if (!isPacked()) {
                    if (((pel) this)._alignment < 4) {
                        ((pel) this)._alignment = 4;
                    }
                    int i = ((pel) this)._index % 4;
                    if (i != 0) {
                        pel.access$112(this, 4 - i);
                    }
                }
                int unused = ((pel) this)._index;
                int i2 = (32 + 7) >> 3;
                byte[] bArr = sgc.f9919a;
                pel.access$112(this, 4 >= i2 ? 4 : i2);
                ((pel) this)._wordSize = 4;
                ((pel) this)._bitsUsed = 32;
                int i3 = ((pel) this)._length;
                int i4 = ((pel) this)._index;
                ((pel) this)._length = i3 < i4 ? i4 : i3;
            } else {
                int unused2 = ((pel) this)._index;
                int unused3 = ((pel) this)._wordSize;
                int unused4 = ((pel) this)._bitsUsed;
                pel.access$312(this, 32);
                while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                    pel.access$108(this);
                    pel.access$208(this);
                    int i5 = ((pel) this)._length;
                    int i6 = ((pel) this)._index;
                    byte[] bArr2 = sgc.f9919a;
                    if (i5 < i6) {
                        i5 = i6;
                    }
                    ((pel) this)._length = i5;
                }
            }
            this.f8750a = new pel.j(64);
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class k extends pel {
        public final pel.c[] h;

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8751a = new pel.c();
        public final pel.g b = new pel.g();
        public final pel.b c = new pel.b();
        public final pel.b d = new pel.b();
        public final pel.b e = new pel.b();
        public final pel.g f = new pel.g();
        public final pel.g g = new pel.g();
        public final pel.g i = new pel.g();
        public final pel.d j = new pel.d();
        public final pel.d k = new pel.d();

        public k() {
            pel.e[] array = array(new pel.c[4]);
            Intrinsics.checkNotNullExpressionValue(array, "array(...)");
            this.h = (pel.c[]) array;
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkReadUtil.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class l {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8752a;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8752a = iArr;
        }
    }

    public pyn(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f8744a = application;
    }

    public static Object a(String str, Map map) {
        if (map != null) {
            return e7c.a(map, str, "WatermarkExtendUntil");
        }
        return null;
    }

    public static Bitmap b(pyn pyn, byte[] bArr, ColorSpace colorSpace) {
        String str;
        pyn.getClass();
        if (bArr == null) {
            return null;
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, new BitmapFactory.Options());
        if (bi8.g0()) {
            StringBuilder sb = new StringBuilder("colorSpace name is:");
            if (colorSpace != null) {
                str = colorSpace.getName();
            } else {
                str = null;
            }
            zr2.e(sb, str, "WatermarkExtendUntil", null);
        }
        if (colorSpace != null) {
            w52.I(decodeByteArray, colorSpace, "CaptureColorSpace");
        }
        return decodeByteArray;
    }

    public static Size c(qlc qlc, Map map) {
        int i2;
        Integer intOrNull;
        Integer intOrNull2;
        qlc B;
        boolean z;
        int i3 = 0;
        if (!(qlc == null || (B = vlc.B(qlc)) == null)) {
            Size size = new Size(B.R(), B.y());
            if (Math.min(size.getWidth(), size.getHeight()) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                size = null;
            }
            if (size != null) {
                return size;
            }
        }
        String str = (String) a(ExifInterface.TAG_IMAGE_LENGTH, map);
        if (str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) {
            i2 = 0;
        } else {
            i2 = intOrNull2.intValue();
        }
        String str2 = (String) a(ExifInterface.TAG_IMAGE_WIDTH, map);
        if (!(str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null)) {
            i3 = intOrNull.intValue();
        }
        return new Size(i3, i2);
    }

    public static Map f() {
        return MapsKt.mapOf(TuplesKt.to(MetadataType.EXTENDED, CollectionsKt.listOf((Object[]) new String[]{"watermark.device", "watermark.params", "watermark.custominfo", "watermark.capture", "watermark.spring.festival.params", "color.space", "watermark.filter", "watermark.color", "watermark.director", "watermark.master.params"})), TuplesKt.to(MetadataType.EXIF, CollectionsKt.listOf((Object[]) new String[]{ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, "OriginDateTime", ExifInterface.TAG_FOCAL_LENGTH, "FocalLengthIn35MM", ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_EXPOSURE_TIME, "IsoSpeedRatings", "Latitude", "LatitudeRef", "Longitude", "LongitudeRef", ExifInterface.TAG_IMAGE_LENGTH, ExifInterface.TAG_IMAGE_WIDTH, ExifInterface.TAG_DATETIME})));
    }

    @WorkerThread
    public final Pair d(z3a z3a, Size size) {
        Intrinsics.checkNotNullParameter(z3a, "metadataAccessor");
        Map<String, Object> d2 = z3a.d(f());
        if (size == null) {
            size = c(null, d2);
        }
        return e(d2, null, 0, size, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v24, resolved type: android.content.Context */
    /* JADX DEBUG: Multi-variable search result rejected for r12v25, resolved type: android.content.Context */
    /* JADX DEBUG: Multi-variable search result rejected for r12v26, resolved type: android.content.Context */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v61, types: [T, com.oplus.aiunit.vision.v90] */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x034a, code lost:
        if (r0 == null) goto L_0x034e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x0445, code lost:
        if ((r12 & 1048576) == 1048576) goto L_0x0449;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:486:0x09a3, code lost:
        if (r2 == false) goto L_0x09ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:488:0x09a9, code lost:
        if (r0 != null) goto L_0x09ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:489:0x09ac, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:490:0x09ad, code lost:
        if (r1 == false) goto L_0x09b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:545:?, code lost:
        return new kotlin.Pair<>(r7, r0);
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02ff  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x033c  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0347  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0370  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0375  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0391  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0394  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x039b  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x03cc  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x03f0  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x03fe  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0426  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x042d  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x050a  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x050e  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x056e  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x0605  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0613  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x0615  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x062d  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x063b  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x0642  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x066e  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x0673  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x068b  */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x069e  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x071e  */
    /* JADX WARNING: Removed duplicated region for block: B:337:0x072d  */
    /* JADX WARNING: Removed duplicated region for block: B:340:0x0739  */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x073c  */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x073f  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0746  */
    /* JADX WARNING: Removed duplicated region for block: B:373:0x07df A[Catch: all -> 0x07f7, TryCatch #3 {all -> 0x07f7, blocks: (B:347:0x074b, B:349:0x0757, B:351:0x078b, B:352:0x078e, B:354:0x0796, B:355:0x0799, B:357:0x079d, B:359:0x07a1, B:361:0x07a7, B:362:0x07b0, B:364:0x07c4, B:368:0x07cd, B:373:0x07df, B:375:0x07e3), top: B:531:0x074b }] */
    /* JADX WARNING: Removed duplicated region for block: B:374:0x07e2  */
    /* JADX WARNING: Removed duplicated region for block: B:385:0x0808  */
    /* JADX WARNING: Removed duplicated region for block: B:417:0x087b  */
    /* JADX WARNING: Removed duplicated region for block: B:420:0x089f  */
    /* JADX WARNING: Removed duplicated region for block: B:421:0x08a2  */
    /* JADX WARNING: Removed duplicated region for block: B:424:0x08a7  */
    /* JADX WARNING: Removed duplicated region for block: B:435:0x0905  */
    /* JADX WARNING: Removed duplicated region for block: B:436:0x0908  */
    /* JADX WARNING: Removed duplicated region for block: B:438:0x090b  */
    /* JADX WARNING: Removed duplicated region for block: B:447:0x091e  */
    /* JADX WARNING: Removed duplicated region for block: B:448:0x0921  */
    /* JADX WARNING: Removed duplicated region for block: B:451:0x0926  */
    /* JADX WARNING: Removed duplicated region for block: B:452:0x0928  */
    /* JADX WARNING: Removed duplicated region for block: B:454:0x092b  */
    /* JADX WARNING: Removed duplicated region for block: B:495:0x09fd  */
    /* JADX WARNING: Removed duplicated region for block: B:531:0x074b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<com.oplus.aiunit.vision.jsn, android.graphics.Bitmap> e(java.util.Map<java.lang.String, ? extends java.lang.Object> r69, com.oplus.aiunit.vision.qlc r70, int r71, android.util.Size r72, boolean r73) {
        /*
        // Method dump skipped, instructions count: 2684
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pyn.e(java.util.Map, com.oplus.aiunit.vision.qlc, int, android.util.Size, boolean):kotlin.Pair");
    }

    public final Bitmap g(Size size, int i2, Size size2, Bitmap bitmap, boolean z) {
        boolean z2;
        if (!z) {
            return w52.C(bitmap, i2, true);
        }
        boolean z3 = false;
        if (Math.min(size.getWidth(), size.getHeight()) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            this = null;
        }
        if (this != null) {
            float max = ((float) Math.max(size2.getWidth(), size2.getHeight())) / ((float) Math.max(size.getWidth(), size.getHeight()));
            if (max == 1.0f) {
                z3 = true;
            }
            if (!z3) {
                bitmap = w52.u(bitmap, null, max, true);
            }
            return w52.C(bitmap, i2, true);
        }
        kg8.G(3, "WatermarkExtendUntil", "[updateCaptureBitmap] photoSize:" + size + ",captureBitmap will return null");
        return null;
    }
}
