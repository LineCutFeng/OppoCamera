package com.oplus.gallery.pictureeditorpage;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.Toast;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.a4o;
import com.oplus.aiunit.vision.ad2;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.b4o;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.c95;
import com.oplus.aiunit.vision.cy1;
import com.oplus.aiunit.vision.dsa;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.g42;
import com.oplus.aiunit.vision.g52;
import com.oplus.aiunit.vision.gcb;
import com.oplus.aiunit.vision.hnc;
import com.oplus.aiunit.vision.i7n;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jz4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.ly4;
import com.oplus.aiunit.vision.m52;
import com.oplus.aiunit.vision.m5m;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.o8b;
import com.oplus.aiunit.vision.os7;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.p7n;
import com.oplus.aiunit.vision.pad;
import com.oplus.aiunit.vision.pf5;
import com.oplus.aiunit.vision.py4;
import com.oplus.aiunit.vision.qad;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qja;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.r8m;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.s52;
import com.oplus.aiunit.vision.sgd;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.vzl;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.w85;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.z3b;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.gl.widget.GLRootView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.CropImageFragment;
import com.oplus.tblplayer.misc.MediaInfo;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.FilenameUtils;

/* compiled from: CropImageFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/CropImageFragment;", "Lcom/oplus/gallery/pictureeditorpage/BasePictureFragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCropImageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CropImageFragment.kt\ncom/oplus/gallery/pictureeditorpage/CropImageFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n1#2:1149\n*E\n"})
/* loaded from: classes10.dex */
public final class CropImageFragment extends BasePictureFragment {
    public static final /* synthetic */ int r0 = 0;
    public jz4 c0;
    public View d0;
    public mtb e0;
    public int f0;
    public Bitmap h0;
    public qlc i0;
    public Bitmap j0;
    public qja k0;
    public boolean l0;
    public Deferred<? extends qja> m0;
    public Deferred<Bitmap> n0;
    public Deferred<Bitmap> o0;
    public Deferred<? extends Intent> p0;
    public boolean q0;
    public final Lazy Z = LazyKt.lazy(new e(this));
    public final Lazy a0 = LazyKt.lazy(new f(this));
    public final tt7 b0 = new tt7(OplusEnvironment.h().b, "download");
    public boolean g0 = true;

    /* compiled from: CropImageFragment.kt */
    /* loaded from: classes10.dex */
    public final class a implements r0m.b<qja> {

        /* renamed from: a  reason: collision with root package name */
        public final qlc f15242a;
        public final /* synthetic */ CropImageFragment b;

        public a(CropImageFragment cropImageFragment, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            this.b = cropImageFragment;
            this.f15242a = qlc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final qja a(r0m.c cVar) {
            Context context;
            qlc qlc = this.f15242a;
            if (qlc instanceof uvb) {
                uvb uvb = (uvb) qlc;
                String str = uvb.j;
                Intrinsics.checkNotNullExpressionValue(str, "getFilePath(...)");
                g52 f = c95.f(str);
                if (f == null) {
                    return null;
                }
                ad2 ad2 = new ad2(uvb.j, Long.valueOf(uvb.m));
                Intrinsics.checkNotNullParameter(ad2, "tombstone");
                f.d = ad2;
                return f;
            }
            boolean z = qlc instanceof i7n;
            gcb gcb = gcb.f4527a;
            if (z) {
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                iwh c2 = this.b.c2();
                i7n i7n = (i7n) qlc;
                fue fue = i7n.b;
                Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                Uri uri = i7n.W;
                Intrinsics.checkNotNullExpressionValue(uri, "getContentUri(...)");
                rxi rxi = new rxi(5, 0, 0, null, null, null, 62);
                i7n.l0();
                String str2 = i7n.o;
                Intrinsics.checkNotNullExpressionValue(str2, "getMimeType(...)");
                return new p7n(context, c2, fue, uri, rxi, str2, (cy1) qlc).e(gcb);
            } else if (qlc instanceof pad) {
                return new qad((pad) qlc).e(gcb);
            } else {
                return null;
            }
        }
    }

    /* compiled from: CropImageFragment.kt */
    /* loaded from: classes10.dex */
    public final class b implements r0m.b<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final qlc f15243a;
        public final /* synthetic */ CropImageFragment b;

        public b(CropImageFragment cropImageFragment, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            this.b = cropImageFragment;
            this.f15243a = qlc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Bitmap a(r0m.c cVar) {
            Context context = this.b.getContext();
            if (context == null) {
                return null;
            }
            return new m5m(context, this.f15243a, new rxi(5, 0, 0, null, null, null, 62)).e(gcb.f4527a);
        }
    }

    /* compiled from: CropImageFragment.kt */
    @SourceDebugExtension({"SMAP\nCropImageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CropImageFragment.kt\ncom/oplus/gallery/pictureeditorpage/CropImageFragment$SaveOutput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n1#2:1149\n*E\n"})
    /* loaded from: classes10.dex */
    public final class c implements r0m.b<Intent> {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f15244a;
        public final /* synthetic */ CropImageFragment b;

        /* compiled from: CropImageFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<dsa> {
            final /* synthetic */ qja $it;
            final /* synthetic */ BitmapFactory.Options $options;
            final /* synthetic */ Rect $rect;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qja qja, Rect rect, BitmapFactory.Options options) {
                super(0);
                this.$it = qja;
                this.$rect = rect;
                this.$options = options;
            }

            @Override // kotlin.jvm.functions.Function0
            public final dsa invoke() {
                return this.$it.e(this.$rect, this.$options, false);
            }
        }

        /* compiled from: CropImageFragment.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ BitmapFactory.Options $options;
            final /* synthetic */ Rect $rect;
            final /* synthetic */ CropImageFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(CropImageFragment cropImageFragment, Rect rect, BitmapFactory.Options options) {
                super(0);
                this.this$0 = cropImageFragment;
                this.$rect = rect;
                this.$options = options;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                StringBuilder sb = new StringBuilder("getCroppedImage: crash file = ");
                que que = que.b;
                qlc qlc = this.this$0.i0;
                xr4.c(que, qlc != null ? qlc.w() : null, sb, " , rect = ");
                sb.append(this.$rect);
                sb.append(" , options = ");
                sb.append(g42.a(this.$options));
                kg8.G(3, "CropImageFragment", sb.toString());
            }
        }

        public c(CropImageFragment cropImageFragment, RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "cropRect");
            this.b = cropImageFragment;
            this.f15244a = rectF;
        }

        public static void d(Canvas canvas, int i, int i2, int i3) {
            kg8.E("CropImageFragment", "rotateCanvas");
            canvas.translate(((float) i) / 2.0f, ((float) i2) / 2.0f);
            canvas.rotate((float) i3);
            if (((i3 / 90) & 1) == 0) {
                canvas.translate(-((float) (i >> 1)), -((float) (i2 >> 1)));
            } else {
                canvas.translate(-((float) (i2 >> 1)), -((float) (i >> 1)));
            }
        }

        public static void e(Rect rect, int i, int i2, int i3) {
            kg8.E("CropImageFragment", "rotateRectangle");
            if (i3 != 0 && i3 != 360) {
                int width = rect.width();
                int height = rect.height();
                if (i3 == 90) {
                    int i4 = rect.left;
                    rect.top = i4;
                    int i5 = i2 - rect.bottom;
                    rect.left = i5;
                    rect.right = i5 + height;
                    rect.bottom = i4 + width;
                } else if (i3 == 180) {
                    int i6 = i - rect.right;
                    rect.left = i6;
                    int i7 = i2 - rect.bottom;
                    rect.top = i7;
                    rect.right = i6 + width;
                    rect.bottom = i7 + height;
                } else if (i3 == 270) {
                    int i8 = rect.top;
                    rect.left = i8;
                    int i9 = i - rect.right;
                    rect.top = i9;
                    rect.right = i8 + height;
                    rect.bottom = i9 + width;
                } else {
                    throw new AssertionError();
                }
            }
        }

        public static boolean f(r0m.c cVar, Bitmap bitmap, Bitmap.CompressFormat compressFormat, OutputStream outputStream) {
            boolean z;
            kg8.E("CropImageFragment", "saveBitmapToOutputStream");
            cVar.a(new z3b(new o8b(outputStream)));
            try {
                if (bitmap.compress(compressFormat, 90, outputStream)) {
                    if (!cVar.isCancelled()) {
                        z = true;
                        return z;
                    }
                }
                z = false;
                return z;
            } finally {
                cVar.a(null);
                yfa.a(outputStream);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b6, code lost:
            if (r0 != false) goto L_0x00b9;
         */
        /* JADX WARNING: Removed duplicated region for block: B:105:0x03c2  */
        /* JADX WARNING: Removed duplicated region for block: B:85:0x029d  */
        /* JADX WARNING: Removed duplicated region for block: B:86:0x02a0  */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x02e2  */
        @Override // com.oplus.aiunit.vision.r0m.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.content.Intent a(com.oplus.aiunit.vision.r0m.c r31) {
            /*
            // Method dump skipped, instructions count: 977
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.CropImageFragment.c.a(com.oplus.aiunit.vision.r0m$c):java.lang.Object");
        }

        public final dsa b(Rect rect) {
            float f;
            dsa dsa;
            String str;
            Long l;
            Object a2;
            Unit unit;
            CropImageFragment cropImageFragment;
            qja qja;
            String str2;
            dsa dsa2;
            kg8.b("CropImageFragment", 3, "getCroppedImage: request crop image rect = " + rect);
            int width = rect.width();
            int height = rect.height();
            CropImageFragment cropImageFragment2 = this.b;
            int i = CropImageFragment.r0;
            int d = p7b.d(width, cropImageFragment2.O2(), "outputX");
            int d2 = p7b.d(height, this.b.O2(), "outputY");
            kg8.b("CropImageFragment", 3, "getCroppedImage: request output mSize = " + d + '*' + d2);
            if (width > d) {
                width = d;
            }
            if (height > d2) {
                height = d2;
            }
            if (width * height > 5000000) {
                float f2 = (float) width;
                float f3 = (float) height;
                float sqrt = (float) Math.sqrt((double) ((5000000.0f / f2) / f3));
                width = MathKt.roundToInt(f2 * sqrt);
                height = MathKt.roundToInt(sqrt * f3);
            }
            int i2 = 0;
            Rect rect2 = new Rect(0, 0, width, height);
            float f4 = 1.0f;
            if (p7b.b("scale", true, this.b.O2())) {
                float width2 = ((float) width) / ((float) rect.width());
                f = ((float) height) / ((float) rect.height());
                if (!p7b.b("scaleUpIfNeeded", false, this.b.O2())) {
                    if (width2 > 1.0f) {
                        width2 = 1.0f;
                    }
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                }
                f4 = width2;
            } else {
                f = 1.0f;
            }
            int roundToInt = MathKt.roundToInt(((float) rect.width()) * f4);
            int roundToInt2 = MathKt.roundToInt(((float) rect.height()) * f);
            rect2.set(MathKt.roundToInt(((float) (width - roundToInt)) / 2.0f), MathKt.roundToInt(((float) (height - roundToInt2)) / 2.0f), MathKt.roundToInt(((float) (roundToInt + width)) / 2.0f), MathKt.roundToInt(((float) (roundToInt2 + height)) / 2.0f));
            StringBuilder sb = new StringBuilder("getCroppedImage: dest.rect = ");
            sb.append(rect2);
            sb.append(", mUseRegionDecoder = ");
            al2.b(sb, this.b.l0, "CropImageFragment", 3);
            CropImageFragment cropImageFragment3 = this.b;
            Bitmap bitmap = cropImageFragment3.h0;
            Long l2 = null;
            if (bitmap != null) {
                Bitmap j = w52.j(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(j, "createBitmapWithErrorCatchRetry(...)");
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace != null && !Intrinsics.areEqual(colorSpace.getName(), MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    j.setColorSpace(colorSpace);
                }
                new Canvas(j).drawBitmap(bitmap, rect, rect2, (Paint) null);
                return new dsa(j, null);
            }
            if (cropImageFragment3.l0) {
                qlc qlc = cropImageFragment3.i0;
                if (qlc != null) {
                    i2 = qlc.K();
                }
                jz4 jz4 = this.b.c0;
                if (jz4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                    jz4 = null;
                }
                int i3 = jz4.n;
                jz4 jz42 = this.b.c0;
                if (jz42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                    jz42 = null;
                }
                int i4 = 360 - i2;
                e(rect, i3, jz42.o, i4);
                e(rect2, width, height, i4);
                BitmapFactory.Options options = new BitmapFactory.Options();
                int c = w85.c(Math.max(f4, f));
                options.inSampleSize = c;
                rect.left = tgc.l(Integer.valueOf(rect.left), 2);
                rect.top = tgc.l(Integer.valueOf(rect.top), 2);
                if (rect.width() / c == rect2.width() && rect.height() / c == rect2.height() && width == rect2.width() && height == rect2.height() && i2 == 0 && (qja = (cropImageFragment = this.b).k0) != null) {
                    synchronized (qja) {
                        String a3 = qja.a();
                        qlc qlc2 = cropImageFragment.i0;
                        if (qlc2 != null) {
                            str2 = qlc2.w();
                        } else {
                            str2 = null;
                        }
                        qlc qlc3 = cropImageFragment.i0;
                        if (qlc3 != null) {
                            l2 = Long.valueOf(qlc3.p());
                        }
                        sgd b2 = os7.b(new a(qja, rect, options), a3, bd2.c(str2, l2));
                        b2.c(new b(cropImageFragment, rect, options));
                        dsa2 = (dsa) b2.a();
                    }
                    return dsa2;
                }
                Bitmap j2 = w52.j(width, height, Bitmap.Config.ARGB_8888);
                if (j2 != null) {
                    CropImageFragment cropImageFragment4 = this.b;
                    Canvas canvas = new Canvas(j2);
                    d(canvas, width, height, i2);
                    qja qja2 = cropImageFragment4.k0;
                    if (qja2 != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inSampleSize = c;
                        canvas.translate((float) rect2.left, (float) rect2.top);
                        float f5 = (float) c;
                        canvas.scale((((float) rect2.width()) * f5) / ((float) rect.width()), (f5 * ((float) rect2.height())) / ((float) rect.height()));
                        Paint paint = new Paint(2);
                        kg8.E("CropImageFragment", "drawInTiles, width:" + rect2.width() + ",height:" + rect2.height() + ",rect.width:" + rect.width() + ",rect.height:" + rect.height() + ",sample:" + c);
                        CropImageFragment cropImageFragment5 = this.b;
                        synchronized (qja2) {
                            try {
                                String a4 = qja2.a();
                                qlc qlc4 = cropImageFragment5.i0;
                                if (qlc4 != null) {
                                    str = qlc4.w();
                                } else {
                                    str = null;
                                }
                                qlc qlc5 = cropImageFragment5.i0;
                                if (qlc5 != null) {
                                    l = Long.valueOf(qlc5.p());
                                } else {
                                    l = null;
                                }
                                sgd b3 = os7.b(new a(qja2, rect, options2), a4, bd2.c(str, l));
                                b3.c(new b(cropImageFragment5, rect, options2));
                                a2 = b3.a();
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                        dsa dsa3 = (dsa) a2;
                        if (dsa3 != null) {
                            kg8.b("CropImageFragment", 3, "drawInTiles, bitmap:" + dsa3.f() + '*' + dsa3.e());
                            Bitmap bitmap2 = dsa3.f;
                            if (bitmap2 != null) {
                                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
                            }
                            dsa3.h();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            kg8.G(3, "CropImageFragment", "drawInTiles, bitmap is null!");
                        }
                    }
                } else {
                    j2 = null;
                }
                if (j2 == null) {
                    return null;
                }
                dsa = new dsa(j2, null);
            } else {
                qlc qlc6 = cropImageFragment3.i0;
                if (qlc6 != null) {
                    i2 = qlc6.K();
                }
                jz4 jz43 = this.b.c0;
                if (jz43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                    jz43 = null;
                }
                int i5 = jz43.n;
                jz4 jz44 = this.b.c0;
                if (jz44 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                    jz44 = null;
                }
                int i6 = 360 - i2;
                e(rect, i5, jz44.o, i6);
                e(rect2, width, height, i6);
                Bitmap j3 = w52.j(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(j3, "createBitmapWithErrorCatchRetry(...)");
                Bitmap bitmap3 = this.b.j0;
                if (bitmap3 != null) {
                    ColorSpace colorSpace2 = bitmap3.getColorSpace();
                    if (colorSpace2 != null && !Intrinsics.areEqual(colorSpace2.getName(), MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                        j3.setColorSpace(colorSpace2);
                    }
                    Canvas canvas2 = new Canvas(j3);
                    d(canvas2, width, height, i2);
                    canvas2.drawBitmap(bitmap3, rect, rect2, new Paint(2));
                }
                dsa = new dsa(j3, null);
            }
            return dsa;
        }

        public final String c() {
            String str;
            ContentResolver contentResolver;
            kg8.E("CropImageFragment", "getFileExtension");
            int i = CropImageFragment.r0;
            CropImageFragment cropImageFragment = this.b;
            String g = p7b.g(cropImageFragment.O2(), "outputFormat");
            if (g == null) {
                Uri uri = (Uri) cropImageFragment.a0.getValue();
                if (uri != null) {
                    Context context = cropImageFragment.getContext();
                    if (context == null || (contentResolver = context.getContentResolver()) == null) {
                        str = null;
                    } else {
                        str = contentResolver.getType(uri);
                    }
                    if (str != null && ((StringsKt__StringsKt.contains$default(str, NveEffectUtil.FILTER_PNG_SUFFIX, false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(str, "gif", false, 2, (Object) null)))) {
                        g = NveEffectUtil.FILTER_PNG_SUFFIX;
                    }
                }
                g = "jpg";
            }
            kg8.b("CropImageFragment", 3, "[getFileExtension] outputFormat: ".concat(g));
            String lowerCase = g.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, NveEffectUtil.FILTER_PNG_SUFFIX) || Intrinsics.areEqual(lowerCase, "gif")) {
                return NveEffectUtil.FILTER_PNG_SUFFIX;
            }
            return "jpg";
        }

        public final tt7 g(r0m.c cVar, Bitmap bitmap, tt7 tt7, String str) {
            Bitmap.CompressFormat compressFormat;
            kg8.E("CropImageFragment", "saveMedia");
            String c = c();
            tt7 tt72 = null;
            for (int i = 1; i < 1000; i++) {
                tt72 = new tt7(tt7.b, str + Soundex.SILENT_MARKER + i + FilenameUtils.EXTENSION_SEPARATOR + c);
                try {
                    if (tt72.b()) {
                        break;
                    }
                } catch (IOException unused) {
                    return null;
                }
            }
            Intrinsics.checkNotNull(tt72);
            if (!tt72.e() || !tt72.q()) {
                throw new RuntimeException(lda.b("cannot create file: ", str));
            }
            File file = tt72.b;
            if (!file.setReadable(true, false)) {
                kg8.l("CropImageFragment", 3, "saveMedia fail to setReadable", null);
            }
            if (!file.setWritable(true, false)) {
                kg8.l("CropImageFragment", 3, "saveMedia fail to setWritable", null);
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                kg8.E("CropImageFragment", "convertExtensionToCompressFormat");
                if (Intrinsics.areEqual(c, NveEffectUtil.FILTER_PNG_SUFFIX)) {
                    compressFormat = Bitmap.CompressFormat.PNG;
                } else {
                    compressFormat = Bitmap.CompressFormat.JPEG;
                }
                boolean f = f(cVar, bitmap, compressFormat, fileOutputStream);
                yfa.a(fileOutputStream);
                if (!f) {
                    kg8.b("CropImageFragment", 3, "saveMedia: candidate.delete success = " + tt72.d());
                    return null;
                } else if (!cVar.isCancelled() || tt72.d()) {
                    return tt72;
                } else {
                    kg8.G(3, "CropImageFragment", "fail to save image, delete file failed!");
                    return null;
                }
            } catch (IOException unused2) {
                if (!tt72.d()) {
                    kg8.G(3, "CropImageFragment", "fail to save image, delete file failed!");
                }
                return null;
            }
        }
    }

    /* compiled from: CropImageFragment.kt */
    @SourceDebugExtension({"SMAP\nCropImageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CropImageFragment.kt\ncom/oplus/gallery/pictureeditorpage/CropImageFragment$ThumbNailJob\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n1#2:1149\n*E\n"})
    /* loaded from: classes10.dex */
    public final class d implements r0m.b<Bitmap> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Bitmap a(r0m.c cVar) {
            String str;
            qlc qlc;
            String str2;
            CropImageFragment cropImageFragment = CropImageFragment.this;
            Context context = cropImageFragment.getContext();
            if (context == null) {
                kg8.G(3, "CropImageFragment", "ThumbNailJob run, context is null return null");
                return null;
            }
            if (cropImageFragment.i0 == null) {
                kg8.E("CropImageFragment", "initMediaItemByIntentData");
                if (cropImageFragment.i0 == null) {
                    Uri c = p7b.c(cropImageFragment.O2());
                    if (c == null) {
                        kg8.G(3, "CropImageFragment", "initMediaItemByIntentData, uri is null!");
                    } else {
                        Intent O2 = cropImageFragment.O2();
                        if (O2 != null) {
                            str = O2.getType();
                        } else {
                            str = null;
                        }
                        fue c2 = j45.c(c, str);
                        if (Intrinsics.areEqual("com.android.providers.media.documents", c.getAuthority())) {
                            String documentId = DocumentsContract.getDocumentId(c);
                            Intrinsics.checkNotNull(documentId);
                            List list = StringsKt__StringsKt.split$default(documentId, new String[]{EventType.EventAssociationExtra.JOINT}, false, 0, 6, (Object) null);
                            String str3 = (String) list.get(0);
                            if (Intrinsics.areEqual("image", str3)) {
                                try {
                                    Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong((String) list.get(1)));
                                    Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
                                    Intent O22 = cropImageFragment.O2();
                                    if (O22 != null) {
                                        str2 = O22.getType();
                                    } else {
                                        str2 = null;
                                    }
                                    c2 = j45.c(withAppendedId, str2);
                                } catch (NumberFormatException e) {
                                    kg8.J("pictureeditorpage", "CropImageFragment", 3, "initMediaItemByIntentData invalid string of numbers", e);
                                }
                            }
                            kg8.G(3, "CropImageFragment", "initMediaItemByIntentData get path:" + c2 + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + str3);
                        }
                        if (c2 == null) {
                            kg8.G(3, "CropImageFragment", "initMediaItemByIntentData, cannot get path for: " + c + ", or no data given");
                        } else {
                            MediaObject g = j45.g(c2);
                            if (g instanceof qlc) {
                                qlc = (qlc) g;
                            } else {
                                qlc = null;
                            }
                            if (qlc instanceof uvb) {
                                if (((uvb) qlc).j == null) {
                                    qlc = fwb.i(c2, false, false);
                                }
                                if (qlc == null || qlc.w() == null) {
                                    Context context2 = cropImageFragment.getContext();
                                    if (context2 != null) {
                                        Context applicationContext = context2.getApplicationContext();
                                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                        qlc = hnc.a(applicationContext, qlc, c, c2);
                                    } else {
                                        qlc = null;
                                    }
                                }
                            } else if (qlc instanceof i7n) {
                                ((i7n) qlc).b.i();
                                MediaObject g2 = j45.g(c2);
                                Intrinsics.checkNotNull(g2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                                qlc = (qlc) g2;
                            }
                            cropImageFragment.i0 = qlc;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            qlc qlc2 = cropImageFragment.i0;
            if (qlc2 != null) {
                return new m5m(context, qlc2, new rxi(m6m.b(), 0, 0, null, null, null, 62)).e(gcb.f4527a);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(cropImageFragment), tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new c(null), 2, null);
            kg8.b("CropImageFragment", 3, "ThumbNailJob run, mediaItem is null return null");
            return null;
        }
    }

    /* compiled from: CropImageFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<a> {
        final /* synthetic */ CropImageFragment this$0;

        /* compiled from: CropImageFragment.kt */
        @SuppressLint({"HandlerLeak"})
        /* loaded from: classes10.dex */
        public static final class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CropImageFragment f15246a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CropImageFragment cropImageFragment, Looper looper) {
                super(looper);
                this.f15246a = cropImageFragment;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                qja qja;
                Bitmap bitmap;
                Intent intent;
                Object obj;
                Bitmap bitmap2;
                Intrinsics.checkNotNullParameter(message, "message");
                int i = message.what;
                boolean z = false;
                jz4 jz4 = null;
                Unit unit = null;
                jz4 jz42 = null;
                if (i == 1) {
                    CropImageFragment cropImageFragment = this.f15246a;
                    Object obj2 = message.obj;
                    if (obj2 instanceof qja) {
                        qja = (qja) obj2;
                    } else {
                        qja = null;
                    }
                    int i2 = CropImageFragment.r0;
                    cropImageFragment.getClass();
                    kg8.E("CropImageFragment", "onFullImageJobListener");
                    if (qja == null) {
                        cropImageFragment.Q2();
                        return;
                    }
                    cropImageFragment.k0 = qja;
                    cropImageFragment.l0 = true;
                    cropImageFragment.f0 = 1;
                    if (cropImageFragment.j0 != null) {
                        qlc qlc = cropImageFragment.i0;
                        if (qlc != null) {
                            if (qlc.O(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                                z = true;
                            }
                            jz4 jz43 = cropImageFragment.c0;
                            if (jz43 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cropView");
                                jz43 = null;
                            }
                            jz43.P(new r8m(cropImageFragment.j0, qja, !z), qlc.K());
                        }
                        if (cropImageFragment.g0) {
                            jz4 jz44 = cropImageFragment.c0;
                            if (jz44 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cropView");
                            } else {
                                jz4 = jz44;
                            }
                            jz4.M(cropImageFragment.j0);
                        }
                    }
                } else if (i == 2) {
                    CropImageFragment cropImageFragment2 = this.f15246a;
                    Object obj3 = message.obj;
                    if (obj3 instanceof Bitmap) {
                        bitmap = (Bitmap) obj3;
                    } else {
                        bitmap = null;
                    }
                    int i3 = CropImageFragment.r0;
                    cropImageFragment2.getClass();
                    kg8.E("CropImageFragment", "onOriginalBitmapListener");
                    cropImageFragment2.l0 = false;
                    cropImageFragment2.f0 = 1;
                    Bitmap bitmap3 = cropImageFragment2.j0;
                    if (bitmap3 == null) {
                        bitmap3 = null;
                    }
                    if (bitmap != null) {
                        cropImageFragment2.j0 = bitmap;
                    }
                    qlc qlc2 = cropImageFragment2.i0;
                    if (qlc2 != null) {
                        jz4 jz45 = cropImageFragment2.c0;
                        if (jz45 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cropView");
                            jz45 = null;
                        }
                        jz45.P(new s52(cropImageFragment2.j0, 512), qlc2.K());
                    }
                    if (cropImageFragment2.g0) {
                        jz4 jz46 = cropImageFragment2.c0;
                        if (jz46 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cropView");
                        } else {
                            jz42 = jz46;
                        }
                        jz42.M(bitmap3);
                    }
                } else if (i == 3) {
                    CropImageFragment cropImageFragment3 = this.f15246a;
                    Object obj4 = message.obj;
                    if (obj4 instanceof Intent) {
                        intent = (Intent) obj4;
                    } else {
                        intent = null;
                    }
                    int i4 = CropImageFragment.r0;
                    mtb mtb = cropImageFragment3.e0;
                    if (mtb != null) {
                        mtb.b();
                    }
                    try {
                        Result.Companion companion = Result.Companion;
                        BaseActivity r0 = cropImageFragment3.r0();
                        r0.setResult(-1, intent);
                        r0.finish();
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r11 = Result.m102exceptionOrNullimpl(obj);
                    if (r11 != null) {
                        kg8.s("CropImageFragment", 3, null, new py4(r11), 4);
                        cropImageFragment3.P2().sendEmptyMessage(4);
                    }
                } else if (i == 4) {
                    CropImageFragment cropImageFragment4 = this.f15246a;
                    int i5 = CropImageFragment.r0;
                    mtb mtb2 = cropImageFragment4.e0;
                    if (mtb2 != null) {
                        mtb2.b();
                    }
                    kim.c(R$string.picture3d_save_error);
                    BaseActivity r02 = this.f15246a.r0();
                    r02.setResult(0);
                    r02.finish();
                } else if (i == 11) {
                    CropImageFragment cropImageFragment5 = this.f15246a;
                    Object obj5 = message.obj;
                    if (obj5 instanceof Bitmap) {
                        bitmap2 = (Bitmap) obj5;
                    } else {
                        bitmap2 = null;
                    }
                    int i6 = CropImageFragment.r0;
                    kg8.E("CropImageFragment", "onThumbNailJobListener, doFaceDetection:" + cropImageFragment5.g0);
                    if (bitmap2 == null) {
                        Toast toast = kim.f6341a;
                        if (toast != null) {
                            toast.cancel();
                            kim.f6341a = null;
                        }
                        kim.g(R$string.picture3d_fail_to_load_image);
                        cropImageFragment5.r0().finish();
                        return;
                    }
                    cropImageFragment5.j0 = bitmap2;
                    r8m r8m = new r8m();
                    int width = bitmap2.getWidth();
                    int height = bitmap2.getHeight();
                    boolean z2 = !cropImageFragment5.q0;
                    synchronized (r8m) {
                        r8m.h(new m52(new dsa(bitmap2, null), z2), true);
                        r8m.d = width;
                        r8m.e = height;
                        r8m.c = null;
                        r8m.f = 0;
                    }
                    qlc qlc3 = cropImageFragment5.i0;
                    if (qlc3 != null) {
                        jz4 jz47 = cropImageFragment5.c0;
                        if (jz47 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cropView");
                            jz47 = null;
                        }
                        jz47.P(r8m, qlc3.K());
                    }
                    jz4 jz48 = cropImageFragment5.c0;
                    if (jz48 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropView");
                        jz48 = null;
                    }
                    jz4.e eVar = jz48.y;
                    eVar.M();
                    eVar.K(0);
                    kg8.E("CropImageFragment", "loadFullImage");
                    qlc qlc4 = cropImageFragment5.i0;
                    if (!(qlc4 == null || (qlc4.h() & 64) == 0)) {
                        z = true;
                    }
                    if (z) {
                        qlc qlc5 = cropImageFragment5.i0;
                        if (qlc5 != null) {
                            cropImageFragment5.m0 = ew4.a(LifecycleOwnerKt.getLifecycleScope(cropImageFragment5), tfj.b(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new a(cropImageFragment5, qlc5), new ly4(cropImageFragment5));
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            kg8.b("CropImageFragment", 3, "loadThumbNail, mediaItem is null");
                            return;
                        }
                        return;
                    }
                    cropImageFragment5.Q2();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(CropImageFragment cropImageFragment) {
            super(0);
            this.this$0 = cropImageFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, Looper.getMainLooper());
        }
    }

    /* compiled from: CropImageFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Uri> {
        final /* synthetic */ CropImageFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(CropImageFragment cropImageFragment) {
            super(0);
            this.this$0 = cropImageFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Uri invoke() {
            CropImageFragment cropImageFragment = this.this$0;
            int i = CropImageFragment.r0;
            return (Uri) p7b.f(cropImageFragment.O2(), "output");
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment
    public final void H2() {
        boolean z;
        jz4 jz4 = null;
        boolean z2 = true;
        if (this.f0 == 0) {
            kg8.E("CropImageFragment", "initData");
            BaseActivity r02 = r0();
            this.g0 = !p7b.b("noFaceDetection", false, r02.getIntent());
            Bitmap bitmap = (Bitmap) p7b.f(r02.getIntent(), "data");
            this.h0 = bitmap;
            if (bitmap != null) {
                jz4 jz42 = this.c0;
                if (jz42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                    jz42 = null;
                }
                jz42.P(new s52(this.h0, 320), 0);
                if (this.g0) {
                    jz4 jz43 = this.c0;
                    if (jz43 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropView");
                        jz43 = null;
                    }
                    jz43.M(this.h0);
                } else {
                    jz4 jz44 = this.c0;
                    if (jz44 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropView");
                        jz44 = null;
                    }
                    jz4.e eVar = jz44.y;
                    eVar.M();
                    eVar.K(0);
                }
                this.f0 = 1;
            } else {
                mtb mtb = this.e0;
                if (mtb != null) {
                    mtb.b();
                }
                kg8.E("CropImageFragment", "loadThumbNail");
                this.o0 = ew4.a(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new d(), new vd8() { // from class: com.oplus.aiunit.vision.ny4
                    @Override // com.oplus.aiunit.vision.vd8
                    public final void c(qd8 qd8) {
                        int i = CropImageFragment.r0;
                        CropImageFragment cropImageFragment = CropImageFragment.this;
                        Intrinsics.checkNotNullParameter(cropImageFragment, "this$0");
                        cropImageFragment.o0 = null;
                        Bitmap bitmap2 = (Bitmap) qd8.get();
                        if (!qd8.isCancelled()) {
                            cropImageFragment.P2().sendMessage(cropImageFragment.P2().obtainMessage(11, bitmap2));
                        } else if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                });
                qlc qlc = this.i0;
                if (qlc == null || qlc.O(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) != PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    z = false;
                } else {
                    z = true;
                }
                this.q0 = z;
            }
        }
        if (this.f0 == 2) {
            mtb mtb2 = this.e0;
            if (mtb2 == null || mtb2.f()) {
                z2 = false;
            }
            if (z2) {
                R2();
            }
        }
        GLRootView gLRootView = this.C;
        if (gLRootView != null) {
            gLRootView.g();
            try {
                jz4 jz45 = this.c0;
                if (jz45 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                } else {
                    jz4 = jz45;
                }
                jz4.O();
            } finally {
                gLRootView.e();
            }
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment
    public final void I2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        J2().K(1);
        K2().K(1);
        EditorBottomActionBar editorBottomActionBar = (EditorBottomActionBar) view.findViewById(R$id.crop_bottom_action_bar);
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setCancelContentDescription(getString(com.oplus.gallery.basebiz.R$string.base_close));
            editorBottomActionBar.setDoneContentDescription(getString(com.oplus.gallery.basebiz.R$string.base_done));
            editorBottomActionBar.setActionBarTextColor(editorBottomActionBar.getResources().getColorStateList(vzl.a(), null));
            editorBottomActionBar.setOnActionItemClickListener(new pf5(this));
        }
        View findViewById = view.findViewById(R$id.crop_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.d0 = findViewById;
        jz4 jz4 = new jz4(this);
        this.c0 = jz4;
        GLRootView gLRootView = this.C;
        if (gLRootView != null) {
            gLRootView.setContentPane(jz4);
        }
        kg8.E("CropImageFragment", "setCropParameters");
        BaseActivity r02 = r0();
        boolean b2 = p7b.b("selectAll", false, r02.getIntent());
        kg8.w("CropImageFragment", 3, "setCropParameters,selectAll:" + b2);
        if (b2) {
            jz4 jz42 = this.c0;
            if (jz42 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cropView");
                jz42 = null;
            }
            jz42.u = true;
            if (!(-1 == jz42.n || -1 == jz42.o)) {
                jz4.e eVar = jz42.y;
                eVar.M();
                eVar.K(0);
                jz42.m.g(eVar.m);
            }
            jz42.t();
        } else {
            int d2 = p7b.d(0, r02.getIntent(), "aspectX");
            int d3 = p7b.d(0, r02.getIntent(), "aspectY");
            if (d2 > 0 && d3 > 0) {
                jz4 jz43 = this.c0;
                if (jz43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                    jz43 = null;
                }
                jz43.v = ((float) d2) / ((float) d3);
                if (!(-1 == jz43.n || -1 == jz43.o)) {
                    jz4.e eVar2 = jz43.y;
                    eVar2.M();
                    eVar2.K(0);
                    jz43.m.g(eVar2.m);
                }
                jz43.t();
            }
        }
        BaseActivity r03 = r0();
        r03.J();
        Intrinsics.checkNotNullParameter(r03, "<this>");
        qi8.d("WindowInsetsUtils.setImmersiveSystemUi");
        Window window = r03.getWindow();
        qi8.b("setStatusBarColor", new a4o(window, 0));
        qi8.b("setNavigationBarColor", new b4o(window, 0));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(false);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 512 | 256 | 4096);
        qi8.g();
        BaseActivity r04 = r0();
        if (r04 != null) {
            COUIDarkModeUtil.isNightMode(r04);
            Window window2 = r04.getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
            Intrinsics.checkNotNullParameter(window2, "window");
            qi8.d("WindowInsetsUtils.setDarkWindowInsets");
            kg8.e("WindowInsetsUtils", "setDarkWindowInsets, isDark = false, immediately = true", null);
            WindowInsetsController windowInsetsController = window2.getDecorView().getWindowInsetsController();
            if (windowInsetsController != null) {
                windowInsetsController.setSystemBarsAppearance(0, 8);
            }
            qi8.g();
        }
        yim.b(this, true, 0, null, null, 30);
    }

    public final Intent O2() {
        return r0().getIntent();
    }

    public final e.a P2() {
        return (e.a) this.Z.getValue();
    }

    public final void Q2() {
        Unit unit;
        kg8.E("CropImageFragment", "loadOriginalBitmap");
        qlc qlc = this.i0;
        if (qlc != null) {
            this.n0 = ew4.a(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new b(this, qlc), new vd8() { // from class: com.oplus.aiunit.vision.my4
                @Override // com.oplus.aiunit.vision.vd8
                public final void c(qd8 qd8) {
                    int i = CropImageFragment.r0;
                    CropImageFragment cropImageFragment = CropImageFragment.this;
                    Intrinsics.checkNotNullParameter(cropImageFragment, "this$0");
                    cropImageFragment.n0 = null;
                    Bitmap bitmap = (Bitmap) qd8.get();
                    if (!qd8.isCancelled()) {
                        cropImageFragment.P2().sendMessage(cropImageFragment.P2().obtainMessage(2, bitmap));
                    } else if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.b("CropImageFragment", 3, "loadThumbNail, mediaItem is null");
        }
    }

    public final void R2() {
        mtb mtb;
        mtb mtb2;
        mtb mtb3 = this.e0;
        boolean z = false;
        if (mtb3 == null) {
            Context context = getContext();
            if (context != null) {
                mtb.a aVar = new mtb.a(context, false);
                aVar.k(R$string.picture_saving_image);
                aVar.e(false);
                mtb2 = (mtb) aVar.a();
                mtb2.k();
            } else {
                mtb2 = null;
            }
            this.e0 = mtb2;
            return;
        }
        if (!mtb3.f()) {
            z = true;
        }
        if (z && (mtb = this.e0) != null) {
            mtb.k();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        View view = this.d0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropLayout");
            view = null;
        }
        Insets d2 = qol.d(windowInsetsCompat, true);
        view.setPadding(d2.left, view.getPaddingTop(), d2.right, d2.bottom);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.picture3d_image_crop;
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putInt("state", this.f0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: com.oplus.gallery.photoeditor.gl.widget.GLRootView */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Deferred<? extends qja> deferred = this.m0;
        jz4 jz4 = null;
        if (deferred != null && !deferred.isCompleted()) {
            Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            this.m0 = null;
        }
        Deferred<Bitmap> deferred2 = this.n0;
        if (deferred2 != null && !deferred2.isCompleted()) {
            Job.DefaultImpls.cancel$default((Job) deferred2, (CancellationException) null, 1, (Object) null);
            this.n0 = null;
        }
        Deferred<Bitmap> deferred3 = this.o0;
        if (deferred3 != null && !deferred3.isCompleted()) {
            Job.DefaultImpls.cancel$default((Job) deferred3, (CancellationException) null, 1, (Object) null);
            this.o0 = null;
        }
        mtb mtb = this.e0;
        if (mtb != null) {
            mtb.b();
        }
        try {
            Result.Companion companion = Result.Companion;
            GLRootView gLRootView = this.C;
            if (gLRootView != 0) {
                gLRootView.g();
                jz4 jz42 = this.c0;
                if (jz42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                } else {
                    jz4 = jz42;
                }
                jz4.N();
                gLRootView.e();
                jz4 = gLRootView;
            }
            Result.m99constructorimpl(jz4);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        r0().finish();
        return false;
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment
    public final void N2() {
    }
}
