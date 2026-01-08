package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.hqa;
import com.oplus.aiunit.vision.pel;
import com.oplus.aiunit.vision.t90;
import com.oplus.gallery.foundation.codec.CompressQuality;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkFileOperator.kt */
@SourceDebugExtension({"SMAP\nWatermarkFileOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileOperator.kt\ncom/oplus/gallery/framework/abilities/watermark/WatermarkFileOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1085:1\n1#2:1086\n*E\n"})
/* loaded from: classes9.dex */
public final class orn implements eqa {

    /* renamed from: a  reason: collision with root package name */
    public FileExtendedContainer f8190a;
    public ParcelFileDescriptor b;
    public Context c;
    public Uri d;
    public String e;

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8191a = new pel.c();
        public final pel.g b = new pel.g();
        public final pel.j c = new pel.j(180);
        public final pel.g d = new pel.g();

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8192a = new pel.c();
        public final pel.b b = new pel.b();
        public final pel.j c = new pel.j(64);

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8193a = new pel.c();
        public final pel.j b = new pel.j(180);

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8194a = new pel.c();
        public final pel.b b = new pel.b();
        public final pel.j c = new pel.j(32);
        public final pel.g d = new pel.g();

        public final rpn b() {
            int i;
            if (this.f8194a.c() >= 1.1f) {
                i = this.d.c();
                sum.a("asWatermarkDevice, subWaterMarkType is : ", i, "WatermarkFileOperator", null);
            } else {
                i = 0;
            }
            String a2 = d3n.a(this.c);
            if (a2 != null) {
                return new rpn(i, this.b.c(), a2, 8);
            }
            kg8.e("WatermarkFileOperator", "asWatermarkDevice, WatermarkDevice is null", null);
            return null;
        }

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8195a = new pel.c();
        public final pel.j b = new pel.j(64);
        public final pel.j c = new pel.j(64);

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends pel {

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8196a = new pel.c();
        public final pel.j b = new pel.j(64);

        @Override // com.oplus.aiunit.vision.pel
        public final ByteOrder byteOrder() {
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
            return byteOrder;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends pel {
        public final pel.c[] h;

        /* renamed from: a  reason: collision with root package name */
        public final pel.c f8197a = new pel.c();
        public final pel.g b = new pel.g();
        public final pel.b c = new pel.b();
        public final pel.b d = new pel.b();
        public final pel.b e = new pel.b();
        public final pel.g f = new pel.g();
        public final pel.g g = new pel.g();
        public final pel.g i = new pel.g();
        public final pel.d j = new pel.d();
        public final pel.d k = new pel.d();

        public g() {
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

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isCommitSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z) {
            super(0);
            this.$isCommitSuccess = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearWatermarkExtData] commit success = " + this.$isCommitSuccess;
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearWatermarkExtData], editor is null.";
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]";
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ FileExtendedContainer $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(FileExtendedContainer fileExtendedContainer) {
            super(0);
            this.$this_apply = fileExtendedContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "open, extender.tag = " + this.$this_apply.getTag();
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ FileExtendedContainer $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(FileExtendedContainer fileExtendedContainer) {
            super(0);
            this.$this_apply = fileExtendedContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "open, extender.tag = " + this.$this_apply.getTag();
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveCaptureBitmapAndInfo] cost time = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: WatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ jsn $watermarkInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(jsn jsn) {
            super(0);
            this.$watermarkInfo = jsn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveWatermarkInfoWithEditor] aiWatermarkFileExtendInfo:");
            jsn jsn = this.$watermarkInfo;
            sb.append(jsn != null ? jsn.j : null);
            return sb.toString();
        }
    }

    @Override // com.oplus.aiunit.vision.eqa
    public final void F8() {
        FileExtendedContainer fileExtendedContainer = this.f8190a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "WatermarkFileOperator", "[clearWatermarkExtData], fileExtendedContainer is null.");
            return;
        }
        FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
        if (editor == null) {
            kg8.H("WatermarkFileOperator", 3, i.INSTANCE);
            return;
        }
        editor.removeExtensionData("watermark.params");
        editor.removeExtensionData("watermark.master.params");
        kg8.c("WatermarkFileOperator", 3, new h(editor.commit()));
    }

    @Override // com.oplus.aiunit.vision.eqa
    public final t90 G3() {
        FileExtendedContainer fileExtendedContainer = this.f8190a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "WatermarkFileOperator", "[getAiMasterWatermarkExtInfo], fileExtendedContainer is null.");
            return null;
        }
        byte[] extensionData = fileExtendedContainer.getExtensionData("watermark.master.params");
        if (extensionData == null) {
            return null;
        }
        ByteBuffer order = ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN);
        t90.a aVar = t90.h;
        Intrinsics.checkNotNull(order);
        aVar.getClass();
        return t90.a.a(order);
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x0263  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x02b2  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0320  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q(com.oplus.aiunit.vision.jsn r17, com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer.Editor r18) {
        /*
        // Method dump skipped, instructions count: 950
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.orn.Q(com.oplus.aiunit.vision.jsn, com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer$Editor):void");
    }

    public final v90 a(jsn jsn) {
        t90 t90;
        szn e2;
        com.oplus.gallery.framework.abilities.watermarkmaster.d dVar;
        Pair a2;
        String str;
        String b2;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        if (!jsn.f() || (t90 = jsn.j) == null || (e2 = WatermarkStyleDataProcessor.e(t90.b)) == null) {
            return null;
        }
        Context context = this.c;
        if (context != null) {
            dVar = new com.oplus.gallery.framework.abilities.watermarkmaster.d(context);
        } else {
            dVar = null;
        }
        if (dVar == null || (a2 = hqa.a.a(dVar, e2, false, 6)) == null) {
            return null;
        }
        WatermarkStyleDataProcessor.f((WatermarkMasterStyle) a2.getFirst(), (iqa) a2.getSecond(), ((iqa) a2.getSecond()).edit(), t90);
        WatermarkStyleDataProcessor.b((iqa) a2.getSecond(), t90, false);
        iqa iqa = (iqa) a2.getSecond();
        if (iqa != null) {
            iqa.h(jsn);
        }
        opn opn = jsn.e;
        if (!(opn == null || (str = opn.b) == null || (b2 = atn.b(str)) == null)) {
            WatermarkStyleDataProcessor.a((iqa) a2.getSecond(), b2);
        }
        return new v90(t90.b, ((WatermarkMasterStyle) a2.getFirst()).toJsonObject(), (WatermarkMasterStyle) a2.getFirst(), (RectF) null, t90.f, (RectF) null, 81);
    }

    public final void c(Context context, Uri uri, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        this.d = uri;
        this.c = context;
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        fileExtendedContainer.setDataSource(context, uri, openFileMode);
        kg8.i("WatermarkFileOperator", new k(fileExtendedContainer), 2);
        this.f8190a = fileExtendedContainer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kg8.i("WatermarkFileOperator", j.INSTANCE, 2);
        FileExtendedContainer fileExtendedContainer = this.f8190a;
        if (fileExtendedContainer != null) {
            fileExtendedContainer.close();
        }
        this.f8190a = null;
        ParcelFileDescriptor parcelFileDescriptor = this.b;
        if (parcelFileDescriptor != null) {
            parcelFileDescriptor.close();
        }
        this.b = null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x00b6 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v59, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r6v66, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r6v67, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.oplus.gallery.foundation.exif.raw.b$c, T, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01ae, code lost:
        if (r0 == null) goto L_0x01b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001f, code lost:
        if (r0 == null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0035, code lost:
        if (r0 == null) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0085, code lost:
        if (r0 == null) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0122, code lost:
        if (r0 == null) goto L_0x0124;
     */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x027e  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02c0  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x02d3  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x02d6  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0314  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x031b  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x034e  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0355  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0388  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x0392  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0397  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x03f3  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x03fa  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x053d  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x0542  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x0571  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x0578  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:332:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0178  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.eqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.jsn f8(android.util.Size r30) {
        /*
        // Method dump skipped, instructions count: 1508
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.orn.f8(android.util.Size):com.oplus.aiunit.vision.jsn");
    }

    public final void k(Context context, String str, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        this.c = context;
        this.e = str;
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        fileExtendedContainer.setDataSource(str, openFileMode);
        kg8.i("WatermarkFileOperator", new l(fileExtendedContainer), 2);
        this.f8190a = fileExtendedContainer;
    }

    public final boolean m(t90 t90) {
        FileExtendedContainer.Editor editor;
        FileExtendedContainer fileExtendedContainer = this.f8190a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "WatermarkFileOperator", "[saveAiMasterWatermarkExtInfo], fileExtendedContainer is null.");
            return false;
        }
        if (fileExtendedContainer != null) {
            editor = fileExtendedContainer.editor();
        } else {
            editor = null;
        }
        if (editor == null) {
            kg8.G(3, "WatermarkFileOperator", "[saveAiMasterWatermarkExtInfo], editor is null.");
            return false;
        }
        if (t90 != null) {
            byte[] array = u90.a(t90).array();
            Intrinsics.checkNotNullExpressionValue(array, "array(...)");
            FileExtendedContainer.Editor.addExtensionData$default(editor, "watermark.master.params", array, 0, 4, null);
        } else {
            editor.removeExtensionData("watermark.master.params");
        }
        return editor.commit();
    }

    public final boolean n(Bitmap bitmap, jsn jsn) {
        FileExtendedContainer.Editor editor;
        boolean z;
        long j2;
        FileExtendedContainer.Editor editor2;
        FileExtendedContainer.Editor editor3;
        t90 t90;
        List<q90> list;
        q90 q90;
        long currentTimeMillis = System.currentTimeMillis();
        FileExtendedContainer fileExtendedContainer = this.f8190a;
        int i2 = 0;
        if (fileExtendedContainer == null || (editor = fileExtendedContainer.editor()) == null) {
            return false;
        }
        if (jsn == null || !jsn.j()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (bitmap == null || jsn == null || (t90 = jsn.j) == null || (list = t90.e) == null || (q90 = list.get(0)) == null || q90.c == null) {
                editor3 = editor;
                j2 = currentTimeMillis;
            } else {
                q90 q902 = null;
                t90 a2 = t90.a(t90, null, null, 127);
                a2.d = 1;
                List<q90> list2 = a2.e;
                if (list2 != null) {
                    q902 = list2.get(0);
                }
                if (q902 != null) {
                    q902.g = k77.b(bitmap, CompressQuality.HIGH_QUALITY);
                }
                if (q902 != null) {
                    byte[] bArr = q902.g;
                    if (bArr != null) {
                        i2 = bArr.length;
                    }
                    q902.f = i2;
                }
                editor3 = editor;
                j2 = currentTimeMillis;
                jsn.a(jsn, null, null, null, null, null, null, null, null, null, a2, null, false, 7679);
            }
            editor2 = editor3;
        } else {
            editor2 = editor;
            j2 = currentTimeMillis;
            s(bitmap, editor2);
        }
        Q(jsn, editor2);
        editor2.setTag(FileExtendedContainerExtKt.FILE_EXTENDED_CONTAINER_TAG);
        boolean commit = editor2.commit();
        kg8.i("WatermarkFileOperator", new m(j2), 2);
        return commit;
    }

    @Override // com.oplus.aiunit.vision.eqa
    public final Bitmap r4(ColorSpace colorSpace, float f2, jsn jsn) {
        boolean z;
        byte[] bArr;
        String str;
        List<q90> list;
        q90 q90;
        boolean z2 = true;
        if (jsn == null || !jsn.j()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            t90 t90 = jsn.j;
            if (!(t90 == null || (list = t90.e) == null || (q90 = list.get(0)) == null)) {
                bArr = q90.g;
            }
            bArr = null;
        } else {
            FileExtendedContainer fileExtendedContainer = this.f8190a;
            if (fileExtendedContainer != null) {
                bArr = fileExtendedContainer.getExtensionData("watermark.capture");
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (f2 != 1.0f) {
            z2 = false;
        }
        if (!z2) {
            options.inSampleSize = (int) ((float) Math.ceil((double) f2));
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (bi8.g0()) {
            StringBuilder sb = new StringBuilder("colorSpace name is:");
            if (colorSpace != null) {
                str = colorSpace.getName();
            } else {
                str = null;
            }
            zr2.e(sb, str, "WatermarkFileOperator", null);
        }
        if (colorSpace != null) {
            w52.I(decodeByteArray, colorSpace, "CaptureColorSpace");
        }
        return decodeByteArray;
    }

    public final void s(Bitmap bitmap, FileExtendedContainer.Editor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        if (bitmap != null) {
            FileExtendedContainer.Editor.addExtensionData$default(editor, "watermark.capture", k77.b(bitmap, CompressQuality.HIGH_QUALITY), 0, 4, null);
        } else {
            editor.removeExtensionData("watermark.capture");
        }
    }
}
