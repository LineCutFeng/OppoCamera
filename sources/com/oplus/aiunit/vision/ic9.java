package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.net.Uri;
import android.util.Size;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.eqa;
import com.oplus.aiunit.vision.sua;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoImagePack.kt */
/* loaded from: classes10.dex */
public final class ic9 extends sua {
    public jsn d;
    public Bitmap e;
    public Gainmap f;

    /* compiled from: GroupPhotoImagePack.kt */
    @SourceDebugExtension({"SMAP\nGroupPhotoImagePack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoImagePack.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoImagePack$Companion\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n29#2:192\n29#2:195\n81#3:193\n81#3:196\n1#4:194\n*S KotlinDebug\n*F\n+ 1 GroupPhotoImagePack.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoImagePack$Companion\n*L\n99#1:192\n156#1:195\n99#1:193\n156#1:196\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {

        /* compiled from: GroupPhotoImagePack.kt */
        /* renamed from: com.oplus.aiunit.vision.ic9$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0251a extends Lambda implements Function2<con, String, Unit> {
            final /* synthetic */ ic9 $this_apply;
            final /* synthetic */ Ref.ObjectRef<jsn> $watermarkInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0251a(ic9 ic9, Ref.ObjectRef<jsn> objectRef) {
                super(2);
                this.$this_apply = ic9;
                this.$watermarkInfo = objectRef;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(con con, String str) {
                invoke(con, str);
                return Unit.INSTANCE;
            }

            public final void invoke(con con, String str) {
                ic9 ic9 = this.$this_apply;
                jsn jsn = ic9.d;
                jsn jsn2 = null;
                if (jsn != null) {
                    opn opn = this.$watermarkInfo.element.e;
                    jsn2 = jsn.a(jsn, null, null, null, null, opn != null ? opn.a(opn, null, str, null, null, con, 59) : null, null, null, null, null, null, null, false, 8175);
                }
                ic9.d = jsn2;
            }
        }

        /* compiled from: GroupPhotoImagePack.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j) {
                super(0);
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[createByUri] cost time=");
                long j = this.$startTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* compiled from: GroupPhotoImagePack.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[createByUri] getMainImage is null";
            }
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, com.oplus.aiunit.vision.jsn] */
        /* JADX WARN: Type inference failed for: r4v5, types: [T, com.oplus.aiunit.vision.jsn] */
        /* JADX WARN: Type inference failed for: r7v14, types: [T, com.oplus.aiunit.vision.jsn] */
        /* JADX WARN: Type inference failed for: r4v27, types: [T, com.oplus.aiunit.vision.jsn] */
        @JvmStatic
        public static ic9 a(Uri uri, Bitmap bitmap, int i, qlc qlc) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Throwable th;
            Throwable th2;
            Throwable th3;
            eqa eqa;
            aqa aqa;
            Throwable th4;
            Bitmap bitmap2;
            GalleryApplication galleryApplication2;
            AutoCloseable autoCloseable2;
            Throwable th5;
            Bitmap.Config config;
            nwn nwn;
            nwn nwn2;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(bitmap, "preview");
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            long currentTimeMillis = System.currentTimeMillis();
            Context applicationContext = zt4.a().getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(aqa.class);
            } else {
                autoCloseable = null;
            }
            lba lba = (aqa) autoCloseable;
            if (lba != null) {
                try {
                    eqa eqa2 = lba.x(uri, OpenFileMode.MODE_READ);
                    if (eqa2 != null) {
                        try {
                            ulc ulc = new ulc(qlc.q(), qlc.G(), qlc.Q());
                            boolean areEqual = Intrinsics.areEqual(bitmap.getColorSpace(), ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = lsn.a(eqa2, ulc, lba, qlc, areEqual);
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            Bitmap a2 = eqa.a.a(eqa2, bitmap.getColorSpace(), 0.0f, 6);
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            try {
                                if (((jsn) objectRef.element).j()) {
                                    try {
                                        Size e = ((jsn) objectRef.element).e();
                                        if (e != null) {
                                            aqa = lba;
                                            eqa = eqa2;
                                            if (!((jsn) objectRef.element).k(tol.a(), tol.d(), tol.e(), tol.c(), tol.b(), bq4.e("feature_is_support_lumo_watermark", false, 6))) {
                                                objectRef.element = jsn.a((jsn) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, false, 6653);
                                                kg8.G(3, "GroupPhotoImagePack", "[createByUri] set params as null because not find style or brand style conflict. aiWatermarkMasterParams:" + ((jsn) objectRef.element).c());
                                            }
                                            objectRef2.element = jsn.a((jsn) objectRef.element, null, null, null, null, null, null, null, null, null, null, lsn.b(((jsn) objectRef.element).b(), ((jsn) objectRef.element).c(), i, e, new Size(width, height)), false, 7167);
                                            Unit unit = Unit.INSTANCE;
                                        } else {
                                            aqa = lba;
                                            eqa = eqa2;
                                        }
                                    } catch (Throwable th6) {
                                        th4 = th6;
                                        aqa = lba;
                                        eqa = eqa2;
                                        th2 = th4;
                                        throw th2;
                                    }
                                } else {
                                    aqa = lba;
                                    eqa = eqa2;
                                    try {
                                        nwn d = ((jsn) objectRef.element).d();
                                        if (d != null) {
                                            Size e2 = ((jsn) objectRef.element).e();
                                            if (e2 != null) {
                                                nwn2 = lsn.e(d, i, e2, bitmap);
                                            } else {
                                                nwn2 = null;
                                            }
                                            nwn = nwn2;
                                        } else {
                                            nwn = null;
                                        }
                                        objectRef2.element = jsn.a((jsn) objectRef.element, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                                    } catch (Throwable th7) {
                                        th3 = th7;
                                        th2 = th3;
                                        throw th2;
                                    }
                                }
                                jsn jsn = (jsn) objectRef.element;
                                if (a2 == null || (config = a2.getConfig()) == null) {
                                    bitmap2 = null;
                                } else {
                                    bitmap2 = a2.copy(config, true);
                                }
                                Bitmap c2 = lsn.c(i, bitmap, bitmap2, jsn);
                                Bitmap b2 = sua.a.b(uri, bitmap, i, (jsn) objectRef2.element, c2);
                                w52.r(c2);
                                if (bitmap != b2) {
                                    w52.r(bitmap);
                                }
                                Context applicationContext2 = zt4.a().getApplicationContext();
                                if (applicationContext2 instanceof GalleryApplication) {
                                    galleryApplication2 = (GalleryApplication) applicationContext2;
                                } else {
                                    galleryApplication2 = null;
                                }
                                if (galleryApplication2 != null) {
                                    autoCloseable2 = galleryApplication2.a(lba.class);
                                } else {
                                    autoCloseable2 = null;
                                }
                                lba = (lba) autoCloseable2;
                                if (lba != null) {
                                    try {
                                        Bitmap H4 = lba.H4(uri);
                                        try {
                                            if (H4 == null) {
                                                kg8.P("GroupPhotoImagePack", null, c.INSTANCE, 2);
                                                Unit unit2 = Unit.INSTANCE;
                                                AutoCloseableKt.closeFinally(lba, null);
                                            } else {
                                                Bitmap b3 = sua.a.b(uri, H4, 0, (jsn) objectRef.element, a2);
                                                ic9 ic9 = new ic9(b2);
                                                if (h01.c()) {
                                                    ic9.d(H4.getGainmap());
                                                }
                                                ic9.g(b3);
                                                ic9.f((jsn) objectRef.element);
                                                ic9.e(new Size(width, height));
                                                lsn.d((jsn) objectRef.element, new C0251a(ic9, objectRef));
                                                jsn c3 = ic9.c();
                                                if (c3 != null) {
                                                    c3.n();
                                                    Unit unit3 = Unit.INSTANCE;
                                                }
                                                kg8.i("GroupPhotoImagePack", new b(currentTimeMillis), 2);
                                                w52.r(a2);
                                                if (H4 != b3) {
                                                    w52.r(H4);
                                                }
                                                th = null;
                                                try {
                                                    CloseableKt.closeFinally(eqa, th);
                                                    return ic9;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    lba = lba;
                                                    try {
                                                        throw th;
                                                    } finally {
                                                        AutoCloseableKt.closeFinally(lba, th);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th5 = th9;
                                            try {
                                                throw th;
                                            } catch (Throwable th10) {
                                                try {
                                                    throw th10;
                                                } catch (Throwable th11) {
                                                    th3 = th11;
                                                    th2 = th3;
                                                    throw th2;
                                                }
                                            }
                                        }
                                    } catch (Throwable th12) {
                                        th5 = th12;
                                    }
                                }
                                lba = lba;
                                CloseableKt.closeFinally(eqa, null);
                            } catch (Throwable th13) {
                                th4 = th13;
                            }
                        } catch (Throwable th14) {
                            th3 = th14;
                        }
                    }
                    th = null;
                } catch (Throwable th15) {
                    th = th15;
                }
            }
            return new ic9(bitmap);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ic9(Bitmap bitmap) {
        super(bitmap);
        Intrinsics.checkNotNullParameter(bitmap, "previewBitmap");
        new Size(0, 0);
    }

    public static void e(Size size) {
        Intrinsics.checkNotNullParameter(size, "<set-?>");
    }

    public final Gainmap b() {
        return this.f;
    }

    public final jsn c() {
        return this.d;
    }

    public final void d(Gainmap gainmap) {
        this.f = gainmap;
    }

    public final void f(jsn jsn) {
        this.d = jsn;
    }

    public final void g(Bitmap bitmap) {
        this.e = bitmap;
    }
}
