package com.oplus.gallery.videoeditorpage.video.business.preview;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.meicam.sdk.NvsLiveWindow;
import com.oplus.aiunit.vision.aji;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kac;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ksh;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.okn;
import com.oplus.aiunit.vision.pf6;
import com.oplus.aiunit.vision.rgj;
import com.oplus.aiunit.vision.roh;
import com.oplus.aiunit.vision.rsh;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.v2k;
import com.oplus.aiunit.vision.vo6;
import com.oplus.aiunit.vision.wo6;
import com.oplus.aiunit.vision.xo6;
import com.oplus.aiunit.vision.zr6;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamMaskRegionInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.MeicamRegionInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.EditorMaskEditRectView;
import com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditorPreviewView extends RelativeLayout implements LifecycleOwner {
    public static boolean A = rgj.c();
    public EditTextPreviewView c;
    public RectF d;
    public EditorMaskEditRectView e;
    public EditorPipEditRectView f;
    public RelativeLayout g;
    public RelativeLayout h;
    public RelativeLayout i;
    public d p;
    public ch6 q;
    public ipa r;
    public ipa s;
    public EditorControlView t;
    public String v;
    public Context w;
    public c x;
    public boolean y;
    public rsh z;

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleRegistry f15767a = new LifecycleRegistry(this);
    public float b = 0.0f;
    public int j = 5;
    public boolean k = false;
    public boolean l = false;
    public boolean m = true;
    public final PointF n = new PointF(-1.0f, -1.0f);
    public final ArrayList o = new ArrayList();
    public final PointF u = new PointF();

    /* loaded from: classes11.dex */
    public class a implements EditorPipEditRectView.a {
        public a() {
        }

        public final void a(PointF pointF) {
            StringBuilder sb = new StringBuilder("pip onTouchUp:");
            sb.append(pointF);
            sb.append(" mClipTrackIndexInfo:");
            EditorPreviewView editorPreviewView = EditorPreviewView.this;
            sb.append(editorPreviewView.v);
            kg8.e("EditorPreviewView", sb.toString(), null);
            editorPreviewView.setHorizontalReferenceLineVisibility(false);
            editorPreviewView.setVerticalReferenceLineVisibility(false);
        }
    }

    /* loaded from: classes11.dex */
    public class b implements EditorMaskEditRectView.a {
        public b() {
        }

        public final void a(float f, float f2, float f3, int i) {
            BaseVideoClipEffect baseVideoClipEffect;
            EditorPreviewView editorPreviewView = EditorPreviewView.this;
            ipa ipa = editorPreviewView.s;
            if (ipa == null) {
                baseVideoClipEffect = null;
            } else {
                baseVideoClipEffect = ipa.X0("Mask Generator");
            }
            MeicamRegionInfo b = EditorPreviewView.b(baseVideoClipEffect);
            if (b != null) {
                b.setHorizontalScaleRatio(Math.max(0.0f, f));
                b.setVerticalScaleRatio(Math.max(0.0f, f2));
                b.setRotation(b.getRotation() + f3);
                if (editorPreviewView.e.getVisibility() == 0) {
                    editorPreviewView.i(editorPreviewView.s);
                }
                if (i == 1) {
                    baseVideoClipEffect.getSatisticsMaps().put("extra_mask_adjust", "1");
                    baseVideoClipEffect.getSatisticsMaps().put("extra_mask_scale", "1");
                } else if (i == 2) {
                    baseVideoClipEffect.getSatisticsMaps().put("extra_mask_adjust", "1");
                    baseVideoClipEffect.getSatisticsMaps().put("extra_mask_scale", "1");
                } else {
                    baseVideoClipEffect.getSatisticsMaps().put("extra_mask_rorate", "1");
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c implements Runnable {
        public c(Size size) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            EditorPreviewView editorPreviewView = EditorPreviewView.this;
            if (editorPreviewView.l) {
                editorPreviewView.l = false;
                editorPreviewView.g(editorPreviewView.getWidth(), editorPreviewView.getHeight(), !editorPreviewView.k);
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface d {
    }

    /* loaded from: classes11.dex */
    public interface e {
        void L();
    }

    public EditorPreviewView(Context context) {
        super(context);
        c(context);
    }

    public static MeicamRegionInfo b(BaseVideoClipEffect baseVideoClipEffect) {
        MeicamMaskRegionInfo regionInfo;
        if (baseVideoClipEffect == null || (regionInfo = baseVideoClipEffect.getRegionInfo()) == null) {
            return null;
        }
        List<MeicamRegionInfo> regionInfoArray = regionInfo.getRegionInfoArray();
        if (regionInfoArray.size() == 0) {
            return null;
        }
        return regionInfoArray.get(0);
    }

    public final void a(BaseVideoClipEffect baseVideoClipEffect, ipa ipa, boolean z) {
        if (baseVideoClipEffect instanceof BaseStoryBoardVideoClipEffect) {
            BaseStoryBoardVideoClipEffect baseStoryBoardVideoClipEffect = (BaseStoryBoardVideoClipEffect) baseVideoClipEffect;
            MeicamTimeline t = this.q.t();
            if (ipa == null || !ipa.e0()) {
                kg8.o("EditorPreviewView", "doChangeBackground: videoClip is null or is not in main track", null);
            } else {
                baseStoryBoardVideoClipEffect.buildEffectParam(baseStoryBoardVideoClipEffect.getDirPath(), baseStoryBoardVideoClipEffect.getSourceFileName(), baseStoryBoardVideoClipEffect.getEffectStrength(), t.getWidth(), t.getHeight(), ipa.getWidth(), ipa.getHeight(), ipa.getDuration(), ipa.P(), baseStoryBoardVideoClipEffect.getSubType(), z);
            }
        }
    }

    public final void c(Context context) {
        this.w = context;
        this.f15767a.setCurrentState(Lifecycle.State.INITIALIZED);
        View inflate = LayoutInflater.from(context).inflate(R$layout.videoeditor_preview_view_layout, this);
        this.i = (RelativeLayout) inflate.findViewById(R$id.live_window);
        this.c = (EditTextPreviewView) inflate.findViewById(R$id.edit_rect_view);
        this.e = (EditorMaskEditRectView) inflate.findViewById(R$id.edit_mask_rect_view);
        this.f = (EditorPipEditRectView) inflate.findViewById(R$id.edit_pip_rect_view);
        this.g = (RelativeLayout) inflate.findViewById(R$id.pip_horizontal_reference_line);
        this.h = (RelativeLayout) inflate.findViewById(R$id.pip_vertical_reference_line);
        this.b = context.getResources().getDimension(R$dimen.videoeditor_preview_area_min_height);
        this.z = new rsh(getContext(), getLiveWindow());
        this.f.setOnEditTouchListener(new a());
        this.e.setOnEditTouchListener(new b());
    }

    public final void d() {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((e) it.next()).L();
        }
    }

    public final void e() {
        int i;
        if (this.q != null) {
            if (((zr6) this.w).g() instanceof pf6) {
                i = 6;
            } else {
                i = 0;
            }
            this.q.V(i);
            EditorMaskEditRectView editorMaskEditRectView = this.e;
            if (editorMaskEditRectView != null && editorMaskEditRectView.getVisibility() == 0) {
                j(this.s);
            }
        }
    }

    public final void f(ITimeline iTimeline) {
        if (iTimeline != null) {
            int b2 = okn.b(iTimeline.getWidth(), iTimeline.getHeight(), false);
            d3c.a(be8.a("resetRatioByTimeline,newDisplayRatio:", b2, ",mDisplayRatio"), this.j, "EditorPreviewView", null);
            if (b2 != this.j || b2 == 0) {
                this.j = b2;
                this.k = false;
                if (this.m) {
                    this.k = false;
                    this.m = false;
                }
                new Size(iTimeline.getWidth(), iTimeline.getHeight());
                g(getWidth(), getHeight(), !this.k);
                RectF value = this.z.m.getValue();
                if (value != null) {
                    h(value);
                }
            }
        }
    }

    public final void g(int i, int i2, boolean z) {
        List<? extends spa> videoTrackList;
        int i3;
        int i4;
        String[] split;
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        Point point = new Point(i, i2);
        int i5 = point.x;
        int i6 = point.y;
        if (z) {
            layoutParams.width = i5;
            layoutParams.height = i6;
            this.i.setLayoutParams(layoutParams);
            d();
            NvsLiveWindow v = this.q.v();
            if (v != null) {
                v.addOnLayoutChangeListener(new xo6(this));
            }
        } else {
            RelativeLayout relativeLayout = this.i;
            int i7 = layoutParams.width;
            int i8 = layoutParams.height;
            IntEvaluator intEvaluator = new IntEvaluator();
            ValueAnimator ofInt = ValueAnimator.ofInt(1, 100);
            ofInt.setDuration(240L);
            ofInt.addUpdateListener(new a(this, relativeLayout, intEvaluator, i7, i5, i8, i6));
            ofInt.addListener(new b(this));
            ofInt.start();
            this.k = false;
        }
        EditorPipEditRectView editorPipEditRectView = this.f;
        editorPipEditRectView.o = i5;
        editorPipEditRectView.p = i6;
        editorPipEditRectView.l = null;
        editorPipEditRectView.invalidate();
        MeicamTimeline t = this.q.t();
        if (!(t == null || (videoTrackList = t.getVideoTrackList()) == null)) {
            String str = this.v;
            if (str == null || (split = str.split("_")) == null || split.length <= 1) {
                i4 = -1;
                i3 = -1;
            } else {
                i3 = Integer.parseInt(split[0]);
                i4 = Integer.parseInt(split[1]);
            }
            PointF pointF = this.n;
            if (pointF.x == -1.0f || pointF.y == -1.0f) {
                pointF.set((float) t.getWidth(), (float) t.getHeight());
            } else {
                t.getWidth();
                t.getHeight();
                pointF.set((float) t.getWidth(), (float) t.getHeight());
            }
            for (int size = videoTrackList.size() - 1; size >= 0; size--) {
                spa spa = (spa) videoTrackList.get(size);
                if (spa != null) {
                    int i9 = -1;
                    for (int i10 = 0; i10 < spa.u2(); i10++) {
                        ipa ipa = (ipa) spa.O3(i10);
                        if (ipa != null) {
                            ipa.M();
                            ipa.R(null);
                            if (ipa.e0()) {
                                a(ipa.s0(), ipa, ipa.h());
                            }
                            i9++;
                            if (size == i3 && i4 == i9) {
                                this.r = ipa;
                                this.f.e(((float) this.f.getLiveWindowHeight()) / ((float) t.getHeight()), this.j, ipa);
                                if (this.f.getVisibility() == 0) {
                                    this.f.c(ipa);
                                }
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Set display view width:");
        sb.append(layoutParams.width);
        sb.append(" height:");
        d3c.a(sb, layoutParams.height, "EditorPreviewView", null);
    }

    public ksh getAnimController() {
        return this.z;
    }

    public EditTextPreviewView getEditTextPreviewView() {
        return this.c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f15767a;
    }

    public ViewGroup getLiveWindow() {
        return this.i;
    }

    public int getLiveWindowHeight() {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            return relativeLayout.getHeight();
        }
        return 0;
    }

    public int getLiveWindowWidth() {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            return relativeLayout.getWidth();
        }
        return 0;
    }

    public final void h(RectF rectF) {
        if (this.q != null) {
            int round = Math.round(rectF.height());
            MeicamTimeline t = this.q.t();
            if (t != null && round > 0) {
                int height = t.getHeight();
                int width = t.getWidth();
                if (height > 0 && width > 0) {
                    RectF b2 = aji.b(((float) width) / ((float) height), rectF);
                    this.d = b2;
                    b2.set(b2);
                    int round2 = Math.round(this.d.height());
                    int round3 = Math.round(this.d.width());
                    if (round2 > 0 && round3 > 0) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
                        layoutParams.height = round2;
                        layoutParams.width = round3;
                        layoutParams.topMargin = Math.round(this.d.top);
                        layoutParams.leftMargin = Math.round(this.d.left);
                        this.c.setLayoutParams(layoutParams);
                        this.c.requestLayout();
                    }
                }
            }
        }
    }

    public final void i(ipa ipa) {
        this.s = ipa;
        kac.c(this.q, ipa, null);
        if (!this.q.J()) {
            ch6 ch6 = this.q;
            ch6.a0(0, ch6.B());
        }
        j(ipa);
    }

    public final void j(ipa ipa) {
        this.s = ipa;
        if (ipa == null) {
            this.e.setMaskType(-1);
            setMaskFrameVisibility(4);
            return;
        }
        BaseVideoClipEffect X0 = ipa.X0("Mask Generator");
        if (X0 == null || X0.getEffectPlayType() == -1) {
            this.e.setMaskType(-1);
            setMaskFrameVisibility(4);
            return;
        }
        this.e.setMaskType(X0.getEffectPlayType());
        long B = this.q.B();
        if (ipa.getInPoint() > B || ipa.getOutPoint() < B) {
            setMaskFrameVisibility(4);
            return;
        }
        MeicamRegionInfo b2 = b(X0);
        if (b2 == null || b2.getType() == 0) {
            setMaskFrameVisibility(4);
            return;
        }
        int[] iArr = new int[2];
        this.q.x(iArr);
        this.e.setMaskFeatherWidth(X0.getRegionalFeatherWidth());
        switch (X0.getEffectPlayType()) {
            case 1:
                kac.a f = kac.f(this.q, b2, ipa);
                EditorMaskEditRectView editorMaskEditRectView = this.e;
                ArrayList a2 = kac.a(null, f);
                editorMaskEditRectView.h = f;
                int[] iArr2 = new int[2];
                editorMaskEditRectView.getLocationOnScreen(iArr2);
                PointF pointF = f.j;
                float f2 = (float) ((iArr[0] - iArr2[0]) - 1);
                float f3 = (float) ((iArr[1] - iArr2[1]) + 1);
                editorMaskEditRectView.i = new PointF(pointF.x + f2, pointF.y + f3);
                Path path = editorMaskEditRectView.f;
                path.reset();
                PointF pointF2 = editorMaskEditRectView.i;
                float f4 = pointF2.x;
                float f5 = pointF2.y;
                float f6 = editorMaskEditRectView.c;
                float f7 = 4.0f * f6;
                path.addCircle(f4, f5, f7, Path.Direction.CCW);
                Path path2 = editorMaskEditRectView.e;
                path2.reset();
                PointF pointF3 = (PointF) a2.get(1);
                pointF3.offset(f2, f3);
                path2.moveTo(pointF3.x, pointF3.y);
                PointF pointF4 = (PointF) a2.get(2);
                pointF4.offset(f2, f3);
                path2.lineTo(pointF4.x, pointF4.y);
                path2.close();
                float f8 = 18.0f * f6;
                float f9 = f6 * 6.5f;
                float f10 = editorMaskEditRectView.t;
                kac.a aVar = editorMaskEditRectView.h;
                float max = (f10 / Math.max(aVar.c, aVar.d)) * f8 * 2.0f;
                float f11 = f8 / 2.0f;
                editorMaskEditRectView.p.setBounds((int) (-f11), (int) (f7 + f9 + max), (int) f11, (int) (f8 + f7 + f9 + max));
                break;
            case 2:
                kac.a f12 = kac.f(this.q, b2, ipa);
                EditorMaskEditRectView editorMaskEditRectView2 = this.e;
                ArrayList d2 = kac.d(null, f12);
                editorMaskEditRectView2.h = f12;
                int[] iArr3 = new int[2];
                editorMaskEditRectView2.getLocationOnScreen(iArr3);
                PointF pointF5 = f12.j;
                float f13 = (float) ((iArr[0] - iArr3[0]) - 1);
                float f14 = (float) ((iArr[1] - iArr3[1]) + 1);
                editorMaskEditRectView2.i = new PointF(pointF5.x + f13, pointF5.y + f14);
                Path path3 = editorMaskEditRectView2.f;
                path3.reset();
                PointF pointF6 = editorMaskEditRectView2.i;
                float f15 = pointF6.x;
                float f16 = pointF6.y;
                float f17 = editorMaskEditRectView2.c;
                float f18 = 4.0f * f17;
                path3.addCircle(f15, f16, f18, Path.Direction.CCW);
                Path path4 = editorMaskEditRectView2.e;
                path4.reset();
                PointF pointF7 = (PointF) d2.get(0);
                pointF7.offset(f13, f14);
                path4.moveTo(pointF7.x, pointF7.y);
                PointF pointF8 = (PointF) d2.get(1);
                pointF8.offset(f13, f14);
                path4.lineTo(pointF8.x, pointF8.y);
                PointF pointF9 = (PointF) d2.get(2);
                pointF9.offset(f13, f14);
                path4.lineTo(pointF9.x, pointF9.y);
                PointF pointF10 = (PointF) d2.get(3);
                pointF10.offset(f13, f14);
                path4.lineTo(pointF10.x, pointF10.y);
                path4.close();
                float f19 = 18.0f * f17;
                float f20 = f17 * 6.5f;
                float max2 = Math.max(f18, f12.f / 2.0f);
                float f21 = editorMaskEditRectView2.t;
                kac.a aVar2 = editorMaskEditRectView2.h;
                float max3 = (f21 / Math.max(aVar2.c, aVar2.d)) * f19 * 2.0f;
                float f22 = f19 / 2.0f;
                editorMaskEditRectView2.p.setBounds((int) (-f22), (int) (max2 + f20 + max3), (int) f22, (int) (f19 + max2 + f20 + max3));
                break;
            case 3:
                kac.a f23 = kac.f(this.q, b2, ipa);
                EditorMaskEditRectView editorMaskEditRectView3 = this.e;
                editorMaskEditRectView3.h = f23;
                int[] iArr4 = new int[2];
                editorMaskEditRectView3.getLocationOnScreen(iArr4);
                PointF pointF11 = f23.j;
                editorMaskEditRectView3.i = new PointF(pointF11.x + ((float) ((iArr[0] - iArr4[0]) - 1)), pointF11.y + ((float) ((iArr[1] - iArr4[1]) + 1)));
                Path path5 = editorMaskEditRectView3.f;
                path5.reset();
                PointF pointF12 = editorMaskEditRectView3.i;
                float f24 = pointF12.x;
                float f25 = pointF12.y;
                float f26 = editorMaskEditRectView3.c;
                float f27 = 4.0f * f26;
                path5.addCircle(f24, f25, f27, Path.Direction.CCW);
                Path path6 = editorMaskEditRectView3.e;
                path6.reset();
                path6.lineTo(0.0f, 0.0f);
                PointF pointF13 = editorMaskEditRectView3.i;
                float f28 = pointF13.x;
                float f29 = f23.e / 2.0f;
                float f30 = pointF13.y;
                float f31 = f23.f / 2.0f;
                path6.addOval(new RectF(f28 - f29, f30 - f31, f29 + f28, f31 + f30), Path.Direction.CCW);
                Matrix matrix = new Matrix();
                float f32 = f23.g;
                PointF pointF14 = editorMaskEditRectView3.i;
                matrix.setRotate(f32, pointF14.x, pointF14.y);
                path6.transform(matrix);
                float f33 = 18.0f * f26;
                float f34 = f26 * 6.5f;
                float max4 = Math.max(f27, f23.e / 2.0f);
                float max5 = Math.max(f27, f23.f / 2.0f);
                float f35 = f33 / 2.0f;
                int i = (int) (-f35);
                float f36 = f33 + max5 + f34;
                int i2 = (int) f35;
                float f37 = max5 + f34;
                editorMaskEditRectView3.q.setBounds(i, (int) (-f36), i2, (int) (-f37));
                editorMaskEditRectView3.r.setBounds((int) (max4 + f34), i, (int) (max4 + f33 + f34), i2);
                float f38 = editorMaskEditRectView3.t;
                kac.a aVar3 = editorMaskEditRectView3.h;
                float max6 = (f38 / Math.max(aVar3.c, aVar3.d)) * f33 * 2.0f;
                editorMaskEditRectView3.p.setBounds(i, (int) (f37 + max6), i2, (int) (f36 + max6));
                break;
            case 4:
                kac.a f39 = kac.f(this.q, b2, ipa);
                this.e.a(f39, kac.e(null, f39), iArr);
                break;
            case 5:
                kac.a f40 = kac.f(this.q, b2, ipa);
                this.e.a(f40, kac.b(null, f40), iArr);
                break;
            case 6:
                kac.a f41 = kac.f(this.q, b2, ipa);
                this.e.a(f41, kac.h(null, f41), iArr);
                break;
            default:
                setMaskFrameVisibility(4);
                return;
        }
        if (this.q.J()) {
            setMaskFrameVisibility(4);
        } else {
            setMaskFrameVisibility(0);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15767a.setCurrentState(Lifecycle.State.STARTED);
        this.z.c.observe(this, new roh(this, 2));
        this.z.m.observe(this, new v2k(this, 1));
        this.z.e.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.uo6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Triple triple = (Triple) obj;
                EditorPreviewView editorPreviewView = EditorPreviewView.this;
                if (triple == null) {
                    boolean z = EditorPreviewView.A;
                } else if (editorPreviewView.q != null) {
                    float[] fArr = (float[]) triple.getFirst();
                    boolean booleanValue = ((Boolean) triple.getSecond()).booleanValue();
                    boolean booleanValue2 = ((Boolean) triple.getThird()).booleanValue();
                    if (booleanValue2) {
                        editorPreviewView.q.d0(fArr);
                    } else {
                        editorPreviewView.q.c0(fArr, booleanValue);
                    }
                    StringBuilder b2 = nx9.b("[displayMatrixChanged]: forNexFrame=", booleanValue2, " repaintNow=", booleanValue, "\n");
                    Intrinsics.checkNotNullParameter(fArr, "array");
                    b2.append(ehc.d(fArr));
                    kg8.b("EditorPreviewView", 3, b2.toString());
                }
                editorPreviewView.d();
            }
        });
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f15767a.setCurrentState(Lifecycle.State.DESTROYED);
        ch6 ch6 = this.q;
        if (ch6 != null) {
            ch6.e.remove(this.z.q);
            ch6 ch62 = this.q;
            ch62.d.remove(this.z.r);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        boolean c2 = rgj.c();
        int i5 = 0;
        if (c2 != A) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            A = c2;
            mz4.c(new StringBuilder("onLayout navigationBarVisibilityChanged sShowNavigationBar="), A, "EditorPreviewView");
            post(new vo6(this, A));
        }
        RelativeLayout relativeLayout = this.i;
        if (((float) (i4 - i2)) < this.b) {
            i5 = 4;
        }
        relativeLayout.setVisibility(i5);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Size size;
        if (!(i3 == i && i4 == i2)) {
            ch6 ch6 = this.q;
            if (ch6 != null) {
                size = ch6.z();
            } else {
                size = null;
            }
            this.l = true;
            c cVar = this.x;
            if (cVar == null) {
                this.x = new c(size);
            } else {
                cVar.getClass();
            }
            post(new wo6(this, size));
            removeCallbacks(this.x);
            postDelayed(this.x, 50);
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setAnimationListener(d dVar) {
        this.p = dVar;
    }

    public void setControlBar(EditorControlView editorControlView) {
        this.t = editorControlView;
    }

    public void setDrawFlag(int i) {
        EditTextPreviewView editTextPreviewView = this.c;
        if (editTextPreviewView != null) {
            editTextPreviewView.setDrawFlag(i);
        }
    }

    public void setDrawLineFlag(boolean z) {
        EditTextPreviewView editTextPreviewView = this.c;
        if (editTextPreviewView != null) {
            editTextPreviewView.setDrawLineFlag(z);
        }
    }

    public void setDrawRectVisible(int i) {
        EditTextPreviewView editTextPreviewView = this.c;
        if (editTextPreviewView != null) {
            editTextPreviewView.setVisibility(i);
        }
    }

    public void setEditorEngine(ch6 ch6) {
        this.q = ch6;
        EditorPipEditRectView editorPipEditRectView = this.f;
        if (editorPipEditRectView != null) {
            editorPipEditRectView.setEngine(ch6);
        }
        ch6 ch62 = this.q;
        if (ch62 != null) {
            this.z.q.w(ch62.t(), false);
            ch6 ch63 = this.q;
            ch63.e.add(this.z.q);
            this.q.a(this.z.r);
        }
    }

    public void setHorizontalReferenceLineVisibility(boolean z) {
        if (z) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
    }

    public void setMaskFrameVisibility(int i) {
        EditorMaskEditRectView editorMaskEditRectView = this.e;
        if (editorMaskEditRectView != null) {
            if (editorMaskEditRectView.getVisibility() != i) {
                this.e.setVisibility(i);
            } else {
                this.e.invalidate();
            }
        }
    }

    public void setNeedStopPlayer(boolean z) {
        this.y = z;
    }

    public void setPipDrawRectVisible(int i) {
        EditorPipEditRectView editorPipEditRectView = this.f;
        if (editorPipEditRectView != null) {
            editorPipEditRectView.setVisibility(i);
            if (i != 0) {
                EditorPipEditRectView editorPipEditRectView2 = this.f;
                editorPipEditRectView2.B = null;
                editorPipEditRectView2.l = null;
                editorPipEditRectView2.w = null;
                editorPipEditRectView2.invalidate();
                this.v = null;
            }
        }
    }

    public void setVerticalReferenceLineVisibility(boolean z) {
        if (z) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
    }

    public EditorPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    public EditorPreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context);
    }
}
