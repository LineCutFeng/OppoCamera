package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.common.collect.HashBiMap;
import com.oplus.aiunit.vision.fm6;
import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.q6d;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.tnb;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e;
import com.oplus.gallery.pictureeditorpage.widget.ScannerLineView;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MosaicSheet.java */
/* loaded from: classes10.dex */
public final class q6d extends xri<com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e> {
    public MosaicEntry C;
    public MosaicEntry.Pattern D;
    public int E;
    public pzl F;
    public ula S;
    public Bitmap T;
    public MosaicEntry.Pattern X;
    public final boolean Y;
    public HashSet b0;
    public s6d r0;
    public final HashBiMap t = HashBiMap.create();
    public final com.oplus.gallery.pictureeditorpage.app.mosaic.processor.f u = new com.oplus.gallery.pictureeditorpage.app.mosaic.processor.f();
    public final a v = new a(Looper.getMainLooper());
    public final PointF w = new PointF();
    public final ArrayList x = new ArrayList();
    public final tnb<Integer> y = new tnb<>();
    public final HashSet z = new HashSet();
    public final HashSet A = new HashSet();
    public final ArrayList B = new ArrayList();
    public final g G = new g();
    public boolean H = false;
    public boolean O = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = false;
    public int U = 1;
    public int V = 1;
    public float W = 1.0f;
    public h Z = null;
    public boolean a0 = false;
    public int c0 = 0;
    public int d0 = 0;
    public String e0 = null;
    public boolean f0 = false;
    public Bitmap g0 = null;
    public boolean h0 = false;
    public fm6 i0 = null;
    public boolean j0 = false;
    public boolean k0 = false;
    public Bitmap l0 = null;
    public int m0 = 0;
    public boolean n0 = false;
    public boolean o0 = false;
    public boolean p0 = false;
    public boolean q0 = false;
    public final b s0 = new b();

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            if (message.what == 1) {
                q6d q6d = q6d.this;
                if (q6d.b0 != null || q6d.d0 > 2) {
                    q6d.Z = null;
                    q6d.g0(q6d, q6d.i0);
                    return;
                }
                q6d.v.sendEmptyMessageDelayed(1, 2000);
                q6d.d0++;
            }
        }
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public class b implements fm6.d {
        public b() {
        }

        public final void a(int i) {
            boolean z = false;
            q6d q6d = q6d.this;
            if (i != 0) {
                HashSet hashSet = q6d.b0;
                if (!(hashSet == null || hashSet.size() == 0)) {
                    ScannerLineView scannerLineView = q6d.i0.o0;
                    if (scannerLineView != null) {
                        z = scannerLineView.j;
                    }
                    if (!z) {
                        return;
                    }
                }
                q6d.i0.A0();
            } else if (q6d.Y) {
                if (q6d.b0 != null) {
                    fm6 fm6 = q6d.i0;
                    if (fm6.o0 != null) {
                        z = true;
                    }
                    if (z) {
                        if (!q6d.h0) {
                            q6d.g0(q6d, fm6);
                            return;
                        }
                        return;
                    }
                }
                q6d.h0(q6d, q6d.i0);
            }
        }

        public final void b(int i) {
            q6d q6d = q6d.this;
            if (i == 0) {
                q6d.h0(q6d, q6d.i0);
            } else {
                fm6 fm6 = q6d.i0;
                q6d.p0();
            }
            BuildersKt.launch(vnm.f11351a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new r6d(this, i));
        }
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public class c implements fm6.e {
        public c() {
        }
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public class d implements pe6.d {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.pe6.d
        public final void a() {
            Integer num;
            boolean z;
            e eVar;
            Integer num2;
            q6d q6d = q6d.this;
            if (q6d.F.b()) {
                g4j j = q6d.F.peek();
                g4j n = q6d.F.a();
                if (j == null || n == null) {
                    kg8.o("MosaicSheet", "before onUndo state is empty!", null);
                    return;
                }
                int i = n.f;
                int i2 = j.f;
                StringBuilder a2 = bl2.a("undo lastFlag=", i, " currentFlag=", i2, " mAutoMosaicStack.size=");
                ArrayList arrayList = q6d.x;
                ra3.b(arrayList, a2, "MosaicSheet", null);
                boolean z2 = false;
                tnb<Integer> tnb = q6d.y;
                if (i == -1) {
                    if (i2 != -1) {
                        tnb.a();
                        tnb.a<Integer> aVar = tnb.f10430a;
                        if (aVar == null || (aVar.f10431a == null && aVar.b == null)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (aVar == null || (aVar.f10431a == null && aVar.b == null)) {
                                z2 = true;
                            }
                            if (!z2) {
                                if (aVar != null) {
                                    num2 = aVar.f10431a;
                                } else {
                                    num2 = null;
                                }
                                eVar = (e) arrayList.get(num2.intValue());
                                q6d.e0(q6d, eVar.b);
                            } else {
                                throw new EmptyStackException();
                            }
                        } else {
                            eVar = null;
                        }
                        kg8.e("MosaicSheet", "onUndo, current is auto, entity=" + eVar, null);
                        q6d.f0(q6d, eVar);
                        return;
                    }
                    Bitmap bitmap = n.c;
                    if (bitmap != null) {
                        com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar2 = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) q6d.r;
                        eVar2.i(new y5n(q6d.g, eVar2.i, bitmap));
                        return;
                    }
                    kg8.K("MosaicSheet", "onUndo, had not valid bitmap!", null);
                } else if (i2 == -1) {
                    com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar3 = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) q6d.r;
                    eVar3.i(new y5n(q6d.g, eVar3.i, n.c));
                } else {
                    tnb.a();
                    tnb.a<Integer> aVar2 = tnb.f10430a;
                    if (aVar2 == null || (aVar2.f10431a == null && aVar2.b == null)) {
                        z2 = true;
                    }
                    if (!z2) {
                        if (aVar2 != null) {
                            num = aVar2.f10431a;
                        } else {
                            num = null;
                        }
                        int intValue = num.intValue();
                        e eVar4 = (e) arrayList.get(intValue);
                        q6d.e0(q6d, eVar4.b);
                        kg8.e("MosaicSheet", "[onUndo] auto mMosaicFlag=" + eVar4.b + " pattern=" + q6d.t.inverse().get(Integer.valueOf(eVar4.b)) + " index=" + intValue, null);
                        q6d.f0(q6d, eVar4);
                        return;
                    }
                    throw new EmptyStackException();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.pe6.d
        public final void b() {
            q6d q6d = q6d.this;
            if (q6d.F.d()) {
                g4j l = q6d.F.e();
                if (l == null || l.c == null) {
                    kg8.K("MosaicSheet", "onRedo, had not valid bitmap!", null);
                    return;
                }
                int i = l.f;
                kg8.e("MosaicSheet", "getFlag=" + i + " NORMAL_MOSAIC_FLAG=-1", null);
                if (i == -1) {
                    kg8.e("MosaicSheet", "[onRedo] manual redo", null);
                    com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) q6d.r;
                    eVar.i(new y5n(q6d.g, eVar.i, l.c));
                    return;
                }
                tnb<Integer> tnb = q6d.y;
                Integer valueOf = Integer.valueOf(i);
                synchronized (tnb) {
                    tnb.f10430a = new tnb.a<>(valueOf, tnb.f10430a);
                }
                e eVar2 = (e) q6d.x.get(i);
                q6d.e0(q6d, eVar2.b);
                kg8.e("MosaicSheet", "[onRedo] auto undo! " + eVar2.b + "  mMosaicRegions=" + eVar2.f8828a, null);
                q6d.f0(q6d, eVar2);
            }
        }
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public HashSet f8828a;
        public int b;
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public interface f {
        void a(SensitiveRegion sensitiveRegion, SensitiveRegion sensitiveRegion2);
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public int f8829a = 0;
        public int b = 0;
        public boolean c = false;
    }

    /* compiled from: MosaicSheet.java */
    /* loaded from: classes10.dex */
    public interface h {
        void a();
    }

    public q6d(boolean z, ula ula) {
        MosaicEntry.Pattern pattern = MosaicEntry.Pattern.PIXEL;
        this.D = pattern;
        this.X = pattern;
        this.Y = false;
        this.Y = z;
        this.S = ula;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d0(com.oplus.aiunit.vision.q6d r8, com.oplus.aiunit.vision.yyl r9, com.oplus.aiunit.vision.zd6.b r10, java.nio.ByteBuffer r11) {
        /*
            r8.getClass()
            r0 = 0
            if (r11 == 0) goto L_0x008b
            int r1 = r9.f()
            int r9 = r9.d()
            r2 = 0
            java.lang.String r3 = "BitmapUtils"
            if (r1 <= 0) goto L_0x0055
            if (r9 > 0) goto L_0x0016
            goto L_0x0055
        L_0x0016:
            int r4 = r1 * r9
            int r4 = r4 * 4
            byte[] r5 = new byte[r4]
            byte[] r11 = r11.array()
            int r6 = r11.length
            if (r6 == r4) goto L_0x0029
            java.lang.String r9 = "[byteBufferToBitmap], byteArray length not equal!"
            com.oplus.aiunit.vision.kg8.K(r3, r9, r0)
            goto L_0x005a
        L_0x0029:
            java.lang.String r4 = "[byteBufferToBitmap], Channel number is: 4"
            com.oplus.aiunit.vision.kg8.e(r3, r4, r0)
            r3 = r2
        L_0x002f:
            if (r3 >= r9) goto L_0x0044
            int r4 = r3 * r1
            int r4 = r4 * 4
            int r6 = r9 - r3
            int r6 = r6 + -1
            int r6 = r6 * r1
            int r6 = r6 * 4
            int r7 = r1 * 4
            java.lang.System.arraycopy(r11, r4, r5, r6, r7)
            int r3 = r3 + 1
            goto L_0x002f
        L_0x0044:
            android.graphics.Bitmap$Config r11 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r1, r9, r11)
            if (r9 != 0) goto L_0x004d
            goto L_0x005a
        L_0x004d:
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.wrap(r5)
            r9.copyPixelsFromBuffer(r11)
            goto L_0x005b
        L_0x0055:
            java.lang.String r9 = "[byteBufferToBitmap], input parameter error!"
            com.oplus.aiunit.vision.kg8.e(r3, r9, r0)
        L_0x005a:
            r9 = r0
        L_0x005b:
            if (r9 == 0) goto L_0x0092
            com.oplus.aiunit.vision.pzl r11 = r8.F
            com.google.common.collect.HashBiMap r1 = r8.t
            com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry$Pattern r3 = r8.X
            java.lang.Object r1 = r1.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r11.k(r1, r9)
            com.oplus.aiunit.vision.ula r9 = r8.S
            if (r9 == 0) goto L_0x0087
            com.oplus.aiunit.vision.fyj r9 = (com.oplus.aiunit.vision.fyj) r9
            com.oplus.stdmpp.pixelatesdk.PicPrivacyParser r9 = r9.b
            if (r9 == 0) goto L_0x007e
            r9.userFeedBack(r2)
            goto L_0x0085
        L_0x007e:
            java.lang.String r9 = "SensitiveMosaicExecutor"
            java.lang.String r11 = "[operationFeedBack] need init picture privacy parser"
            com.oplus.aiunit.vision.kg8.o(r9, r11, r0)
        L_0x0085:
            r8.S = r0
        L_0x0087:
            super.L(r10)
            goto L_0x0092
        L_0x008b:
            java.lang.String r8 = "MosaicSheet"
            java.lang.String r9 = "[onSave] output byteBuffer is empty!"
            com.oplus.aiunit.vision.kg8.e(r8, r9, r0)
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q6d.d0(com.oplus.aiunit.vision.q6d, com.oplus.aiunit.vision.yyl, com.oplus.aiunit.vision.zd6$b, java.nio.ByteBuffer):void");
    }

    public static void e0(q6d q6d, int i) {
        MosaicEntry.Pattern pattern = (MosaicEntry.Pattern) q6d.t.inverse().get(Integer.valueOf(i));
        if (pattern != q6d.X) {
            fm6 fm6 = q6d.i0;
            if (fm6.R) {
                q6d.D = pattern;
            }
            q6d.X = pattern;
            int intValue = ((Integer) fm6.U.inverse().get(pattern)).intValue();
            fm6.c0 = intValue;
            if (fm6.R) {
                fm6.b0 = pattern;
                fm6.O.L(intValue);
                fm6.o.smoothScrollToPosition(intValue);
            } else {
                fm6.d0 = intValue;
            }
            kg8.e("EditorMosaicUIController", "[onAutoMosaicPatternChanged] isAutoMosaicSelected:" + fm6.R + ", currentIndex:" + intValue + ", currentPattern:" + pattern, null);
        }
    }

    public static void f0(q6d q6d, e eVar) {
        HashSet hashSet;
        HashSet hashSet2 = q6d.A;
        hashSet2.clear();
        if (eVar == null || (hashSet = eVar.f8828a) == null) {
            q6d.d.a0(null);
        } else {
            hashSet2.addAll(hashSet);
            q6d.j0((MosaicEntry.Pattern) q6d.t.inverse().get(Integer.valueOf(eVar.b)), false);
        }
        q6d.v0();
        q6d.X();
    }

    public static void g0(q6d q6d, fm6 fm6) {
        q6d.e.j.a(0);
        q6d.v.removeMessages(1);
        if (q6d.n0 || q6d.j) {
            kg8.K("MosaicSheet", "showFailOrAutoMosaic, exiting auto mosaic", null);
            return;
        }
        HashSet hashSet = q6d.b0;
        if (hashSet == null) {
            if (q6d.c0 < 3) {
                kim.g(R$string.picture_editor_text_auto_mosaic_failed_try_tips);
            } else {
                kim.g(R$string.picture_editor_text_auto_mosaic_manual_tips);
            }
            q6d.c0++;
            q6d.h0 = false;
        } else {
            q6d.h0 = true;
            if (hashSet.isEmpty()) {
                kim.g(R$string.picture3d_editor_text_mosaic_not_detect_auto_mosaic_content);
            } else if (q6d.z.isEmpty()) {
                kim.g(R$string.picture3d_editor_text_mosaic_not_detect_privacy_content);
                View view = fm6.Q;
                if (view != null) {
                    view.setEnabled(false);
                }
                q6d.n0();
            } else {
                q6d.i0();
                q6d.n0();
                q6d.j0(q6d.D, true);
                View view2 = fm6.Q;
                if (view2 != null) {
                    view2.setSelected(true);
                }
                View view3 = fm6.Q;
                if (view3 != null) {
                    view3.setEnabled(true);
                }
                ula ula = q6d.S;
                if (ula == null) {
                    kg8.K("MosaicSheet", "trackShowAutoMosaic: mSensitiveMosaicExecutor is null", null);
                } else {
                    BuildersKt.launch(vnm.f11351a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(ula) { // from class: com.oplus.aiunit.vision.j6d
                        public final /* synthetic */ ula b;

                        {
                            this.b = r2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            CoroutineScope coroutineScope = (CoroutineScope) obj;
                            Continuation continuation = (Continuation) obj2;
                            q6d q6d2 = q6d.this;
                            q6d2.k0();
                            b7d.c("2006024003", new a7d(q6d2.e0, ((fyj) this.b).f4341a));
                            b7d.c("2006024001", new z6d(true, 1, q6d2.e0));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
        fm6.A0();
    }

    public static void h0(q6d q6d, fm6 fm6) {
        boolean z;
        q6d.Z = null;
        if (q6d.b0 != null) {
            if (q6d.i0.o0 != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (q6d.z.size() == 0) {
                    kim.g(R$string.picture3d_editor_text_mosaic_not_detect_privacy_content);
                    View view = fm6.Q;
                    if (view != null) {
                        view.setEnabled(false);
                        return;
                    }
                    return;
                }
                q6d.i0();
                q6d.j0(q6d.D, true);
                kg8.e("MosaicSheet", "[onPrivacyMosaicChecked] is add finish, no need parse sensitive region!", null);
                return;
            }
        }
        q6d.q0();
        q6d.d0 = 0;
        v6d v6d = new v6d(q6d, fm6);
        if (fm6.o0 == null) {
            fm6.o0 = new ScannerLineView(fm6.c);
        }
        fm6.x(fm6.o0, false, true);
        zd6 zd6 = fm6.p;
        RectF u = zd6.b.O.u();
        fm6.o0.setGestureAnimator(zd6.b.O);
        fm6.o0.setBounds(u);
        fm6.o0.setListener(v6d);
        fm6.o0.a(true);
    }

    public static boolean m0(Bitmap bitmap) {
        if (bitmap == null || bitmap.getHeight() <= 0 || bitmap.getWidth() <= 0 || bitmap.isRecycled()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        Bitmap bitmap;
        int i;
        sua sua;
        super.A(q8h, photoEditorView, zd6, vn6);
        r86 r86 = ((tl6) this.e).b;
        this.h = true;
        int i2 = wp4.c.f11804a;
        this.l = i2;
        vn6.g gVar = this.c.b;
        if (gVar == null || (sua = gVar.f11340a) == null) {
            bitmap = null;
        } else {
            bitmap = sua.a();
        }
        if (bitmap != null) {
            float width = ((float) bitmap.getWidth()) / ((float) bitmap.getHeight());
            com.oplus.gallery.pictureeditorpage.app.mosaic.processor.f fVar = this.u;
            fVar.getClass();
            if (width <= 0.0f) {
                width = 1.0f;
            }
            if (width < 1.0f) {
                width = ((float) 1) / width;
            }
            Lazy lazy = fVar.f15307a;
            this.l = (int) ((float) Math.sqrt((double) (((float) (((Number) lazy.getValue()).intValue() * ((Number) lazy.getValue()).intValue())) * width)));
            this.W = ((float) Math.min(Math.max(bitmap.getWidth(), bitmap.getHeight()), this.l)) / ((float) i2);
            kg8.e("MosaicSheet", "configLimitSize, mLimitLength " + this.l + " mBrushSizeScaleRatio = " + this.W, null);
        }
        MosaicEntry.Pattern pattern = MosaicEntry.Pattern.PIXEL;
        HashBiMap hashBiMap = this.t;
        hashBiMap.put(pattern, 17);
        hashBiMap.put(MosaicEntry.Pattern.BURNISHED, 18);
        hashBiMap.put(MosaicEntry.Pattern.DOT, 19);
        hashBiMap.put(MosaicEntry.Pattern.BLUR, 20);
        hashBiMap.put(MosaicEntry.Pattern.POLKA_DOT, 21);
        hashBiMap.put(MosaicEntry.Pattern.CAMOUFLAGE, 22);
        Bitmap w = w(true);
        if (w != null) {
            this.T = w;
            this.U = w.getWidth();
            this.V = this.T.getHeight();
        }
        ula ula = this.S;
        if (ula == null) {
            kg8.I("MosaicSheet", "[getSupport] mSensitiveMosaicExecutor is null");
            i = -1;
        } else {
            i = ((fyj) ula).a(this.b.v0());
        }
        if (i == 100 || (i == 102 && !bq4.b("is_need_download_auto_mosaic_model"))) {
            q0();
        }
        if (r86.v()) {
            r0();
            return;
        }
        s6d s6d = new s6d(this);
        this.r0 = s6d;
        zd6.b.O.d(s6d);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        this.n0 = true;
        this.Z = null;
        super.D();
        if (this.S != null && this.f0) {
            if (this.A.isEmpty()) {
                PicPrivacyParser picPrivacyParser = ((fyj) this.S).b;
                if (picPrivacyParser != null) {
                    picPrivacyParser.userFeedBack(true);
                } else {
                    kg8.o("SensitiveMosaicExecutor", "[operationFeedBack] need init picture privacy parser", null);
                }
            }
            this.d.a0(null);
            this.d.Y(null);
            rtl rtl = this.f;
            jci jci = rtl.b;
            synchronized (jci) {
                jci.b.clear();
            }
            na1 na1 = rtl.c.f7693a;
            synchronized (na1) {
                na1.f7504a.getQueue().clear();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void E(boolean z) {
        if (!this.i0.R) {
            kg8.d("MosaicSheet", "onCompare is not InAutoMosaicPage");
        } else if (this.g0 == null) {
            kg8.d("MosaicSheet", "onCompare tipsBitmap is null");
        } else if (z) {
            this.d.Y(new wed(this.g0));
        } else {
            this.d.Y(null);
        }
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        this.E = this.b.getResources().getInteger(R$integer.picture3d_default_size_value);
        fm6 fm6 = (fm6) this.e.h;
        this.i0 = fm6;
        fm6.V = new c();
        fm6.W = this.s0;
        fm6.y = new d();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        this.Z = null;
        super.G();
        s6d s6d = this.r0;
        if (s6d != null) {
            this.e.b.O.D(s6d);
        }
        this.e.j.a(0);
        this.v.removeMessages(1);
        if (!this.A.isEmpty()) {
            this.d.a0(null);
        }
        com.oplus.gallery.pictureeditorpage.app.mosaic.processor.b bVar = ((com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r).j;
        if (bVar != null) {
            kg8.e("AutoMosaicProcessor", "release. " + bVar.e, null);
            bVar.f = false;
            bVar.d = null;
            jci.a aVar = bVar.e;
            if (aVar != null) {
                aVar.cancel();
            }
        }
        Bitmap bitmap = this.T;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ula ula = this.S;
        if (ula != null) {
            fyj fyj = (fyj) ula;
            fyj.e = null;
            fyj.c = null;
            fyj.d = null;
        }
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final void H(re8.c cVar) {
        if (!this.p0 || !this.o0) {
            StringBuilder sb = new StringBuilder("onInitializeOnGL: mIsInitJobPosted:");
            sb.append(this.p0);
            sb.append(",mIsNeedInitializeOnGL:");
            k3c.a(sb, this.o0, "MosaicSheet", null);
        } else {
            super.H(cVar);
            this.q0 = true;
            kg8.e("MosaicSheet", "onInitializeOnGL: mIsNeedInitializeOnGL", null);
        }
        this.o0 = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void I() {
        this.q0 = false;
        super.I();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        yyl yyl;
        if (this.F.b()) {
            g gVar = this.G;
            if (gVar.f8829a > 0 || gVar.b > 0 || gVar.c) {
                BuildersKt.launch(vnm.f11351a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new n6d(this, 0));
            }
        }
        if (this.x.isEmpty()) {
            this.S = null;
            return super.L(bVar);
        } else if (this.l0 == null || this.A.isEmpty()) {
            s0();
            ula ula = this.S;
            if (ula != null) {
                PicPrivacyParser picPrivacyParser = ((fyj) ula).b;
                if (picPrivacyParser != null) {
                    picPrivacyParser.userFeedBack(true);
                } else {
                    kg8.o("SensitiveMosaicExecutor", "[operationFeedBack] need init picture privacy parser", null);
                }
                this.S = null;
            }
            return super.L(bVar);
        } else {
            MosaicEntry.Pattern pattern = this.X;
            if (pattern != null) {
                String pattern2 = pattern.getPattern();
                Intrinsics.checkNotNullParameter(pattern2, "autoMosaicPattern");
                b7d.c("2006024002", new x6d(pattern2));
            }
            g4j s0 = s0();
            yyl yyl2 = new yyl(this.l0);
            if (s0 == null || s0.f != -1) {
                yyl = new yyl(this.T);
            } else {
                yyl = new yyl(s0.c);
            }
            this.f.b(new hg1(yyl, yyl2), new na1.c(yyl2, bVar) { // from class: com.oplus.aiunit.vision.h6d
                public final /* synthetic */ yyl b;
                public final /* synthetic */ zd6.b c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.na1.c
                public final void a(Object obj) {
                    q6d.d0(q6d.this, this.b, this.c, (ByteBuffer) obj);
                }
            });
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void X() {
        boolean b2 = this.F.b();
        boolean d2 = this.F.d();
        if (b2 != this.H || d2 != this.O) {
            this.H = b2;
            this.O = d2;
            this.e.H(b2, d2);
        }
    }

    @Override // com.oplus.aiunit.vision.xri
    public final boolean a0(yyl yyl, yri yri) {
        com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r;
        pzl pzl = this.F;
        eVar.d();
        eVar.c.b(new a5d(yyl, eVar.i, pzl), yri);
        return true;
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void b0() {
        Context context;
        Context v0;
        this.r = new com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e(this.f);
        q8h q8h = this.b;
        if (q8h == null || (v0 = q8h.v0()) == null) {
            context = null;
        } else {
            context = v0.getApplicationContext();
        }
        if (context != null) {
            this.F = new pzl(context, this.c.hashCode() + "/mosaic", true);
            this.m0 = context.getResources().getDimensionPixelOffset(R$dimen.picture3d_privacy_mosaic_minimum_length_between_two_point);
            Bitmap bitmap = this.T;
            if (m0(bitmap)) {
                com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r;
                rtl rtl = this.f;
                qok qok = new qok(this, 6);
                eVar.getClass();
                eVar.j = new com.oplus.gallery.pictureeditorpage.app.mosaic.processor.b(context, bitmap, qok, rtl);
                return;
            }
            return;
        }
        kg8.o("MosaicSheet", "onForeCreate, context is null!", null);
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void c0() {
        Bitmap bitmap;
        if (this.g == null || !this.F.b()) {
            MosaicEntry mosaicEntry = new MosaicEntry();
            com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r;
            eVar.i(new u5c(this.g, eVar.i, mosaicEntry, MosaicEntry.BrushState.INIT, this.F, this.u));
            return;
        }
        kg8.e("MosaicSheet", "resumeJob", null);
        g4j j = this.F.peek();
        if (j == null || (bitmap = j.c) == null) {
            kg8.K("MosaicSheet", "resumeJob, cache peek error!", null);
            return;
        }
        com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e eVar2 = (com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r;
        eVar2.i(new y5n(this.g, eVar2.i, bitmap));
        if (j.f != -1) {
            j0(this.X, false);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        PointF pointF = this.w;
        float f8 = f2 - pointF.x;
        pointF.set(f2, f3);
        return this.d.onScroll(null, null, -f8, -(f3 - pointF.y)) | this.d.d(f2, f3, f4, f5, f6, f7, kdj);
    }

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        this.P = true;
        this.w.set(f2, f3);
        return this.d.i(f2, f3, f4, f5, f6, f7, kdj);
    }

    public final void i0() {
        HashSet hashSet = this.z;
        if (hashSet.size() > 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                SensitiveRegion sensitiveRegion = (SensitiveRegion) it.next();
                HashSet hashSet2 = this.A;
                if (!hashSet2.contains(sensitiveRegion)) {
                    hashSet2.add(sensitiveRegion);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        PointF pointF = this.w;
        float f8 = f2 - pointF.x;
        pointF.set(f2, f3);
        this.d.getClass();
        return this.d.onScroll(null, null, -f8, -(f3 - pointF.y)) | true;
    }

    public final void j0(MosaicEntry.Pattern pattern, boolean z) {
        this.f0 = true;
        if (!m0(this.T)) {
            kim.g(R$string.picture_editor_text_auto_mosaic_failed_tips);
            return;
        }
        HashSet hashSet = this.A;
        com.oplus.gallery.pictureeditorpage.app.mosaic.processor.b bVar = ((com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r).j;
        if (bVar != null) {
            Intrinsics.checkNotNullParameter(hashSet, "regions");
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            ag1 ag1 = new ag1(bVar.c, hashSet, pattern, z);
            synchronized (bVar) {
                if (bVar.f) {
                    bVar.d = ag1;
                } else {
                    bVar.f = true;
                    bVar.e = bVar.f15305a.d(ag1, bVar.g);
                }
            }
        }
    }

    public final void k0() {
        if (TextUtils.isEmpty(this.e0)) {
            this.e0 = c9h.c(this.b.v0(), this.c.f);
        }
    }

    public final void l0(HashSet hashSet, PointF pointF, f fVar) {
        Bitmap bitmap = this.T;
        if (m0(bitmap)) {
            ((com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r).l(hashSet, new t51(pointF.x * ((float) bitmap.getWidth()), pointF.y * ((float) bitmap.getHeight()), fVar) { // from class: com.oplus.aiunit.vision.m6d
                public final /* synthetic */ float b;
                public final /* synthetic */ float c;
                public final /* synthetic */ q6d.f d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.vision.t51
                public final boolean a(Path path, SensitiveRegion sensitiveRegion) {
                    q6d.f fVar2;
                    q6d q6d = q6d.this;
                    q6d.getClass();
                    RectF rectF = new RectF();
                    path.computeBounds(rectF, true);
                    Region region = new Region();
                    region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
                    boolean z = false;
                    if (!region.contains((int) this.b, (int) this.c)) {
                        return false;
                    }
                    Iterator it = q6d.A.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        fVar2 = this.d;
                        if (!hasNext) {
                            break;
                        }
                        SensitiveRegion sensitiveRegion2 = (SensitiveRegion) it.next();
                        if (sensitiveRegion.getPolygon().equals(sensitiveRegion2.getPolygon())) {
                            fVar2.a(sensitiveRegion2, null);
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        return true;
                    }
                    fVar2.a(null, sensitiveRegion);
                    return true;
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        this.Q = false;
        this.P = false;
        if (this.k0) {
            E(false);
            this.k0 = false;
            this.d.n(motionEvent);
            return true;
        }
        PointF pointF = null;
        if (!this.j0 || !this.i0.R) {
            MosaicEntry mosaicEntry = this.C;
            if (mosaicEntry != null) {
                u0(mosaicEntry, MosaicEntry.BrushState.FINISH);
                this.G.c = true;
            }
            this.C = null;
            this.R = false;
            this.d.n(motionEvent);
            return true;
        }
        this.j0 = false;
        HashSet hashSet = this.b0;
        ArrayList arrayList = this.B;
        if (hashSet == null || !this.h0) {
            kg8.A("MosaicSheet", "onUp mAllMosaicRegions is null");
            arrayList.clear();
        } else {
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            rq3 rq3 = new rq3(hashSet3, hashSet2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PointF pointF2 = (PointF) it.next();
                l0(hashSet, pointF2, rq3);
                Bitmap bitmap = this.T;
                if (!(pointF2 == null || pointF == null || !m0(bitmap))) {
                    float width = pointF.x * ((float) bitmap.getWidth());
                    float height = pointF.y * ((float) bitmap.getHeight());
                    float width2 = pointF2.x * ((float) bitmap.getWidth());
                    float height2 = pointF2.y * ((float) bitmap.getHeight());
                    PointF pointF3 = new PointF(width, height);
                    PointF pointF4 = new PointF(width2, height2);
                    zxi zxi = rgc.f9469a;
                    Intrinsics.checkNotNullParameter(pointF3, com.baidu.mapauto.auth.net.a.b);
                    Intrinsics.checkNotNullParameter(pointF4, "b");
                    float f2 = pointF3.x - pointF4.x;
                    float f3 = pointF3.y - pointF4.y;
                    if (Math.sqrt((double) ((f3 * f3) + (f2 * f2))) >= ((double) this.m0)) {
                        ((com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r).l(hashSet, new t51(pointF3, pointF4, rq3) { // from class: com.oplus.aiunit.vision.o6d
                            public final /* synthetic */ PointF b;
                            public final /* synthetic */ PointF c;
                            public final /* synthetic */ q6d.f d;

                            {
                                this.b = r2;
                                this.c = r3;
                                this.d = r4;
                            }

                            /* JADX WARN: Type inference failed for: r10v2, types: [int, boolean] */
                            /* JADX WARNING: Unknown variable types count: 1 */
                            @Override // com.oplus.aiunit.vision.t51
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public final boolean a(android.graphics.Path r13, com.oplus.stdmpp.pixelatesdk.SensitiveRegion r14) {
                                /*
                                    r12 = this;
                                    com.oplus.aiunit.vision.q6d r13 = com.oplus.aiunit.vision.q6d.this
                                    r13.getClass()
                                    double[] r0 = r14.getPolygon()
                                    android.graphics.PointF r1 = new android.graphics.PointF
                                    r2 = 0
                                    r3 = r0[r2]
                                    float r3 = (float) r3
                                    r4 = 1
                                    r5 = r0[r4]
                                    float r5 = (float) r5
                                    r1.<init>(r3, r5)
                                    android.graphics.PointF r3 = new android.graphics.PointF
                                    r5 = 2
                                    r6 = r0[r5]
                                    float r6 = (float) r6
                                    r7 = 3
                                    r7 = r0[r7]
                                    float r7 = (float) r7
                                    r3.<init>(r6, r7)
                                    android.graphics.PointF r6 = new android.graphics.PointF
                                    r7 = 4
                                    r8 = r0[r7]
                                    float r8 = (float) r8
                                    r9 = 5
                                    r9 = r0[r9]
                                    float r9 = (float) r9
                                    r6.<init>(r8, r9)
                                    android.graphics.PointF r8 = new android.graphics.PointF
                                    r9 = 6
                                    r9 = r0[r9]
                                    float r9 = (float) r9
                                    r10 = 7
                                    r10 = r0[r10]
                                    float r0 = (float) r10
                                    r8.<init>(r9, r0)
                                    android.graphics.PointF r0 = r12.b
                                    android.graphics.PointF r9 = r12.c
                                    boolean r10 = com.oplus.aiunit.vision.rgc.b(r0, r9, r1, r3)
                                    boolean r3 = com.oplus.aiunit.vision.rgc.b(r0, r9, r3, r6)
                                    if (r3 == 0) goto L_0x004d
                                    int r10 = r10 + 1
                                L_0x004d:
                                    boolean r3 = com.oplus.aiunit.vision.rgc.b(r0, r9, r8, r6)
                                    if (r3 == 0) goto L_0x0055
                                    int r10 = r10 + 1
                                L_0x0055:
                                    boolean r0 = com.oplus.aiunit.vision.rgc.b(r0, r9, r1, r8)
                                    if (r0 == 0) goto L_0x005d
                                    int r10 = r10 + 1
                                L_0x005d:
                                    if (r10 == r5) goto L_0x0061
                                    if (r10 != r7) goto L_0x008e
                                L_0x0061:
                                    java.util.HashSet r13 = r13.A
                                    java.util.Iterator r13 = r13.iterator()
                                L_0x0067:
                                    boolean r0 = r13.hasNext()
                                    com.oplus.aiunit.vision.q6d$f r1 = r12.d
                                    r3 = 0
                                    if (r0 == 0) goto L_0x0088
                                    java.lang.Object r0 = r13.next()
                                    com.oplus.stdmpp.pixelatesdk.SensitiveRegion r0 = (com.oplus.stdmpp.pixelatesdk.SensitiveRegion) r0
                                    double[] r5 = r14.getPolygon()
                                    double[] r6 = r0.getPolygon()
                                    boolean r5 = r5.equals(r6)
                                    if (r5 == 0) goto L_0x0067
                                    r1.a(r0, r3)
                                    goto L_0x0089
                                L_0x0088:
                                    r4 = r2
                                L_0x0089:
                                    if (r4 != 0) goto L_0x008e
                                    r1.a(r3, r14)
                                L_0x008e:
                                    return r2
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6d.a(android.graphics.Path, com.oplus.stdmpp.pixelatesdk.SensitiveRegion):boolean");
                            }
                        });
                    }
                }
                pointF = pointF2;
            }
            if (hashSet2.size() > 0 || hashSet3.size() > 0) {
                HashSet hashSet4 = this.A;
                hashSet4.addAll(hashSet2);
                hashSet4.removeAll(hashSet3);
                if (hashSet4.isEmpty()) {
                    p0();
                } else {
                    j0(this.D, true);
                }
            }
            v0();
        }
        this.d.n(motionEvent);
        return true;
    }

    public final void n0() {
        Bitmap bitmap = this.T;
        if (this.g0 == null && m0(bitmap)) {
            this.g0 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.g0);
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.b.v0().getColor(R$color.picture3d_mosaic_auto_mosaic_highlight_color));
            ((com.oplus.gallery.pictureeditorpage.app.mosaic.processor.e) this.r).l(this.b0, new t51(canvas, paint) { // from class: com.oplus.aiunit.vision.i6d

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Canvas f5370a;
                public final /* synthetic */ Paint b;

                {
                    this.f5370a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.t51
                public final boolean a(Path path, SensitiveRegion sensitiveRegion) {
                    this.f5370a.drawPath(path, this.b);
                    return false;
                }
            });
        }
    }

    public final void o0() {
        this.v.post(new ct(this, 10));
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        RectF rectF;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        cy8 cy8 = this.d.A;
        if (cy8 != null) {
            rectF = cy8.q();
        } else {
            rectF = null;
        }
        if (rectF == null || rectF.contains(x, y)) {
            this.B.clear();
            this.Q = true;
            return true;
        }
        kg8.e("MosaicSheet", "onDown mDrawingOutBound is out : " + rectF.toString() + " touchX:" + x + " touchY:" + y, null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        if (!this.Q) {
            mz4.c(new StringBuilder("onLongPress mIsClickedDown : "), this.Q, "MosaicSheet");
            return;
        }
        this.k0 = true;
        E(true);
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (!this.Q || this.P) {
            StringBuilder sb = new StringBuilder("onScroll mIsClickedDown : ");
            sb.append(this.Q);
            sb.append(" mIsRotateScaleEvent:");
            k3c.a(sb, this.P, "MosaicSheet", null);
            return false;
        } else if (this.i0.R) {
            boolean z = this.j0;
            ArrayList arrayList = this.B;
            if (!z) {
                this.j0 = true;
                arrayList.add(C(motionEvent.getX(), motionEvent.getY()));
            }
            arrayList.add(C(motionEvent2.getX(), motionEvent2.getY()));
            return false;
        } else if (!this.q0) {
            kg8.K("MosaicSheet", "onScroll: polar engine hasn't inited, return.", null);
            return false;
        } else {
            if (!this.R) {
                this.R = true;
                t0(MosaicEntry.BrushState.START, motionEvent);
            }
            t0(MosaicEntry.BrushState.ADD, motionEvent2);
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF rectF;
        if (!this.i0.R) {
            kg8.A("MosaicSheet", "onSingleTapConfirmed isInAutoMosaicPage is false");
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        cy8 cy8 = this.d.A;
        if (cy8 != null) {
            rectF = cy8.q();
        } else {
            rectF = null;
        }
        if (rectF != null && !rectF.contains(x, y)) {
            kg8.e("MosaicSheet", "onSingleTapConfirmed mDrawingOutBound is out : " + rectF.toString() + " touchX:" + x + " touchY:" + y, null);
            return false;
        } else if (this.b0 == null || !this.h0) {
            kg8.A("MosaicSheet", "onSingleTapConfirmed mMosaicRegions is null");
            return false;
        } else {
            l0(this.b0, C(motionEvent.getX(), motionEvent.getY()), new qum(this));
            v0();
            return false;
        }
    }

    public final void p0() {
        this.Z = null;
        kg8.e("MosaicSheet", "[onPrivacyMosaicUnchecked], need cancel auto mosaic showing", null);
        HashSet hashSet = this.A;
        if (hashSet.size() > 0) {
            HashSet hashSet2 = this.z;
            if (hashSet2.size() > 0) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    SensitiveRegion sensitiveRegion = (SensitiveRegion) it.next();
                    if (hashSet.contains(sensitiveRegion)) {
                        hashSet.remove(sensitiveRegion);
                    }
                }
            }
        }
        j0(this.D, true);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        super.q(bVar, z);
        this.F.clear();
        if (!this.A.isEmpty()) {
            this.d.a0(null);
        }
    }

    public final void q0() {
        Bitmap bitmap = this.T;
        if (m0(bitmap)) {
            ula ula = this.S;
            if (ula == null) {
                kg8.K("MosaicSheet", "mSensitiveMosaicExecutor is null", null);
                o0();
            } else if (!this.a0 && this.b0 == null) {
                this.a0 = true;
                Context applicationContext = this.b.v0().getApplicationContext();
                wj8 wj8 = new wj8(this, bitmap);
                fyj fyj = (fyj) ula;
                Intrinsics.checkNotNullParameter(applicationContext, "context");
                fyj.e = wj8;
                PicPrivacyParser.initAsync(applicationContext, (PicPrivacyParser.InitCallBack) fyj.j.getValue());
            }
        } else {
            o0();
        }
    }

    public final void r0() {
        if (!this.p0) {
            kg8.e("MosaicSheet", "onAnimationStop: startInitJob", null);
            this.v.post(new jmn(this, 3));
            this.p0 = true;
            return;
        }
        kg8.e("MosaicSheet", "onAnimationStop: ", null);
    }

    public final g4j s0() {
        g4j j = this.F.peek();
        if (j == null) {
            return null;
        }
        while (true) {
            if (j != null && j.f != -1) {
                if (!this.F.b()) {
                    kg8.e("MosaicSheet", "[resetManualMosaicState], mStack can not undo!", null);
                    break;
                }
                j = this.F.a();
            } else {
                break;
            }
        }
        return j;
    }

    public final void t0(MosaicEntry.BrushState brushState, MotionEvent motionEvent) {
        Matrix matrix;
        if (this.C == null) {
            this.C = new MosaicEntry();
            android.graphics.Matrix matrix2 = new android.graphics.Matrix();
            cy8 cy8 = this.d.A;
            if (cy8 != null) {
                matrix = cy8.c();
            } else {
                matrix = null;
            }
            mce.d(matrix2, matrix);
            this.C.getClass();
        }
        u0(this.C, brushState);
        PointF C = C(motionEvent.getX(), motionEvent.getY());
        MosaicEntry mosaicEntry = this.C;
        synchronized (mosaicEntry) {
            mosaicEntry.f15302a.add(C);
        }
        if (bi8.g0()) {
            kg8.e("MosaicSheet", "updateCurrMosaicPoints pointF " + C.toString(), null);
        }
    }

    public final void u0(MosaicEntry mosaicEntry, MosaicEntry.BrushState brushState) {
        if (mosaicEntry != null) {
            k6d k6d = new Function0(mosaicEntry, brushState) { // from class: com.oplus.aiunit.vision.k6d
                public final /* synthetic */ MosaicEntry b;
                public final /* synthetic */ MosaicEntry.BrushState c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    MosaicEntry mosaicEntry2 = this.b;
                    MosaicEntry.BrushState brushState2 = this.c;
                    q6d q6d = q6d.this;
                    e eVar = (e) q6d.r;
                    eVar.i(new u5c(q6d.g, eVar.i, mosaicEntry2, brushState2, q6d.F, q6d.u));
                    return null;
                }
            };
            com.oplus.gallery.pictureeditorpage.app.mosaic.processor.f fVar = this.u;
            fVar.getClass();
            Intrinsics.checkNotNullParameter(brushState, "state");
            Intrinsics.checkNotNullParameter(k6d, "runBlock");
            if (brushState == MosaicEntry.BrushState.ADD) {
                int i = fVar.b + 1;
                fVar.b = i;
                int i2 = fVar.e;
                if (i2 <= 0 || i % i2 != 0) {
                    k6d.invoke();
                    return;
                }
                return;
            }
            fVar.b = 0;
            k6d.invoke();
            return;
        }
        kg8.I("MosaicSheet", "updateMosaicJob, entry is null!");
    }

    public final void v0() {
        HashSet hashSet = this.z;
        if (hashSet.size() > 0) {
            fm6 fm6 = this.i0;
            boolean containsAll = this.A.containsAll(hashSet);
            View view = fm6.Q;
            if (view != null) {
                view.setSelected(containsAll);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final String x() {
        return "MosaicSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return this.F.b();
    }
}
