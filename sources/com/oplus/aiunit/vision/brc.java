package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.aiunit.vision.y3l;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.MeicamEffectManager;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamCartoonStoryBoardEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MeicamVideoClip.java */
/* loaded from: classes11.dex */
public final class brc implements ipa {
    public RectF A;
    public final Random B;
    public boolean E;
    public NvsAVFileInfo F;
    public boolean c;
    public PhotoAutoRect d;
    public int g;
    public long i;
    public long j;
    public String k;
    public String l;
    public String m;
    public int o;
    public int p;
    public transient NvsVideoClip q;
    public List<PointF> t;
    public int u;
    public PointF v;
    public RectF z;
    public ArrayList<BaseVideoClipEffect> b = new ArrayList<>();
    public float e = 0.0f;
    public float f = 0.0f;
    public int h = 0;
    public int r = 0;
    public long s = 0;
    public boolean w = true;
    public final boolean x = true;
    public Float y = Float.valueOf(1.0f);
    public boolean C = false;
    public ArrayList D = new ArrayList();
    public long G = 0;
    public int H = -1;
    public int O = -1;
    public HashMap P = new HashMap();
    public sj1 Q = null;
    public y3l R = null;
    public float S = 1.0f;
    public sqm T = null;
    @Nullable
    public RectF U = null;
    public int V = 0;
    public boolean W = false;
    public float X = 0.0f;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<BaseVideoClipEffect> f2480a = new ArrayList<>();
    public nnn n = new nnn();

    public brc(String str, String str2, int i, boolean z, long j, long j2, int i2, int i3, String str3) {
        this.i = 0;
        this.j = 0;
        this.u = 0;
        Random random = new Random();
        this.B = random;
        this.E = true;
        this.k = str;
        this.E = true;
        this.l = str;
        this.i = j;
        this.j = j2;
        this.g = 0;
        this.o = i2;
        this.p = i3;
        Size i1 = i1();
        this.o = i1.getWidth();
        this.p = i1.getHeight();
        zr2.e(bl2.a("MeicamVideoClip mWidth:", i2, ", height: ", i3, ",mMediaPath:"), this.k, "MeicamVideoClip", null);
        this.m = str3;
        kg8.d("MeicamVideoClip", "getRandomImageMotionMode");
        this.u = !random.nextBoolean();
        this.l = str2;
        this.g = i;
        this.c = z;
    }

    public static void e1(RectF rectF) {
        rectF.left = f1(rectF.left);
        rectF.top = f1(rectF.top);
        rectF.right = f1(rectF.right);
        rectF.bottom = f1(rectF.bottom);
    }

    public static float f1(float f) {
        float f2 = 1.0f;
        if (f <= 1.0f) {
            f2 = -1.0f;
            if (f >= -1.0f) {
                return f;
            }
        }
        return f2;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void A() {
        this.H = 0;
        this.O = 0;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void A0(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect == null) {
            kg8.n("MeicamVideoClip", "appendStoryBoardFx: param is invalid");
            return;
        }
        y1(baseVideoClipEffect);
        Object attachment = baseVideoClipEffect.getAttachment(BaseVideoClipEffect.AttachmentKeys.ATTACHMENT_KEY_SUB_EFFECT);
        if (attachment != null && (attachment instanceof BaseVideoClipEffect)) {
            y1((BaseVideoClipEffect) attachment);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void B(boolean z) {
        boolean z2 = true;
        if (this.g != 1 || !z) {
            z2 = false;
        }
        this.W = z2;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void B0(BaseVideoClipEffect baseVideoClipEffect, int i, int i2) {
        long j = this.i;
        if (this.g == 1) {
            j = this.G;
        }
        if (baseVideoClipEffect instanceof BaseStoryBoardVideoClipEffect) {
            BaseStoryBoardVideoClipEffect baseStoryBoardVideoClipEffect = (BaseStoryBoardVideoClipEffect) baseVideoClipEffect;
            if (baseStoryBoardVideoClipEffect.getSubType() == 3) {
                baseVideoClipEffect.setStringValue("Description String", baseStoryBoardVideoClipEffect.getBlurDescription(reb.f(u0(), i, i2, getDuration(), j), i, i2, this.o, this.p, this.h));
                baseVideoClipEffect.setBooleanVal("No Background", true);
                return;
            }
        }
        for (int i3 = 0; i3 < baseVideoClipEffect.getSubEffectList().size(); i3++) {
            if (i3 == 1) {
                BaseVideoClipEffect baseVideoClipEffect2 = baseVideoClipEffect.getSubEffectList().get(i3);
                if (baseVideoClipEffect2 != null) {
                    baseVideoClipEffect2.setStringValue("Description String", reb.f(u0(), i, i2, getDuration(), j));
                    baseVideoClipEffect2.setBooleanVal("No Background", true);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    @NonNull
    public final Map<String, String> C0() {
        if (this.P == null) {
            this.P = new HashMap();
        }
        return this.P;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final RectF D0() {
        RectF rectF = this.A;
        if (rectF != null) {
            return rectF;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long E() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void E0(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect instanceof MeicamClipMultiEffect) {
            MeicamClipMultiEffect meicamClipMultiEffect = (MeicamClipMultiEffect) baseVideoClipEffect;
            for (Map.Entry<String, NvsVideoFx> entry : meicamClipMultiEffect.getNvsVideoFxMap().entrySet()) {
                NvsVideoFx appendRawBuiltinFx = this.q.appendRawBuiltinFx(entry.getKey());
                if (appendRawBuiltinFx == null) {
                    kg8.j(3, "MeicamVideoClip", "[rebuildAdjust] nvsVideoFx is null, adjust effect name is " + entry.getKey());
                } else {
                    meicamClipMultiEffect.setVideoFx(entry.getKey(), appendRawBuiltinFx);
                    meicamClipMultiEffect.applyData(entry.getKey());
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    @NonNull
    public final y3l F() {
        if (this.R == null) {
            this.R = y3l.a.a(1.0d, true);
        }
        return this.R;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void F0(String str, String str2, int i, long j, long j2, int i2, int i3, String str3) {
        StringBuilder sb = new StringBuilder("replaceFile, original mMediaPath:");
        ydo.a(sb, this.k, ", replace path:", str, ", srcPath:");
        kg8.e("MeicamVideoClip", o58.a(sb, str2, ", replace fileSystemPath:", str3), null);
        this.E = !TextUtils.equals(this.k, str);
        long j3 = this.i;
        this.k = str;
        this.l = str2;
        this.i = j;
        this.j = j2;
        this.g = i;
        this.c = false;
        this.o = i2;
        this.p = i3;
        Size i1 = i1();
        this.o = i1.getWidth();
        this.p = i1.getHeight();
        this.m = str3;
        if (h()) {
            Iterator it = this.D.iterator();
            while (it.hasNext()) {
                lq1 lq1 = (lq1) it.next();
                lq1.g((lq1.a() - j3) + j);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final Size G() {
        return i1();
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void G0(@Nullable RectF rectF) {
        NvsVideoFx nvsVideoFx;
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null) {
            if (rectF == null) {
                this.U = null;
                this.H = 0;
                this.O = 0;
                nvsVideoClip.setRawFilterProcessesMode(0);
                NvsVideoFx propertyVideoFx = this.q.getPropertyVideoFx();
                if (propertyVideoFx != null) {
                    propertyVideoFx.setMenuVal("Fill Mode", "AspectFit");
                }
                q1("Crop");
                return;
            }
            nvsVideoClip.setRawFilterProcessesMode(2);
            NvsVideoFx propertyVideoFx2 = this.q.getPropertyVideoFx();
            if (propertyVideoFx2 != null) {
                propertyVideoFx2.setMenuVal("Fill Mode", "Fill");
            }
            int g1 = g1("Crop");
            if (g1 == -1) {
                nvsVideoFx = this.q.appendRawBuiltinFx("Crop");
            } else {
                nvsVideoFx = this.q.getRawFxByIndex(g1);
            }
            float f = ((float) this.o) / 2.0f;
            float f2 = ((float) this.p) / 2.0f;
            RectF rectF2 = aji.f1957a;
            Intrinsics.checkNotNullParameter(rectF, "<this>");
            RectF rectF3 = new RectF(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
            if (nvsVideoFx != null) {
                nvsVideoFx.setFloatVal("Bounding Left", (double) rectF3.left);
                nvsVideoFx.setFloatVal("Bounding Top", (double) rectF3.top);
                nvsVideoFx.setFloatVal("Bounding Bottom", (double) rectF3.bottom);
                nvsVideoFx.setFloatVal("Bounding Right", (double) rectF3.right);
            } else {
                kg8.K("MeicamVideoClip", "[setCropRect]: getOrAppendRawBuiltinFx CROP is null", null);
            }
            this.U = rectF;
            int round = Math.round(Math.abs(rectF3.width()));
            int round2 = Math.round(Math.abs(rectF3.height()));
            this.H = round;
            this.O = round2;
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final long H0() {
        return this.j - this.i;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void I(BaseVideoClipEffect baseVideoClipEffect, String str, float f) {
        if (baseVideoClipEffect instanceof MeicamBackgroundStoryboard) {
            baseVideoClipEffect.setLocalFloatValue(str, f);
        } else {
            baseVideoClipEffect.setFloatValue(str, f);
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final void J(String str) {
        this.E = !TextUtils.equals(this.k, str);
        this.k = str;
        kg8.d("MeicamVideoClip", "setFilePath, filePath:" + this.k);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final int J0() {
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null) {
            return nvsVideoClip.getIndex();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void K0(NvsVideoClip nvsVideoClip) {
        NvsVideoFx propertyVideoFx;
        this.q = nvsVideoClip;
        this.s = nvsVideoClip.getInPoint();
        k(this.C);
        d0(this.Q);
        O(this.T);
        G0(this.U);
        r(this.S);
        NvsVideoClip nvsVideoClip2 = this.q;
        if (nvsVideoClip2 != null) {
            nvsVideoClip2.disableAmbiguousCrop(true);
            if (this.q.isPropertyVideoFxEnabled() && (propertyVideoFx = this.q.getPropertyVideoFx()) != null) {
                propertyVideoFx.setBooleanVal("Disable Ambiguous Crop", true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void L(String str) {
        this.l = str;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final List<PointF> L0() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.ipa
    @Nullable
    public final RectF M0() {
        if (this.q == null) {
            return null;
        }
        return this.U;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void N0() {
        this.h = 0;
        if (k1()) {
            this.q.setExtraVideoRotation(0);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void O(sqm sqm) {
        NvsVideoFx nvsVideoFx;
        if (this.q != null) {
            if (sqm == null) {
                this.T = null;
                q1("Transform 2D");
                return;
            }
            int g1 = g1("Transform 2D");
            if (g1 == -1) {
                nvsVideoFx = this.q.appendRawBuiltinFx("Transform 2D");
            } else {
                nvsVideoFx = this.q.getRawFxByIndex(g1);
            }
            if (nvsVideoFx != null) {
                nvsVideoFx.setStringVal("Custom Matrix", Arrays.toString(sqm.f10042a).replace("[", "").replace("]", ""));
            } else {
                kg8.G(3, "MeicamVideoClip", "[setTransform] getOrAppendRawBuiltinFx TRANSFORM_2D failed");
            }
            this.T = sqm;
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final String O0() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final int P() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void P0() {
        BaseVideoClipEffect X0 = X0("Transform 2D");
        if (X0 == null) {
            X0 = dh6.b().c.getVideoClipTransform("Transform 2D");
            if (X0 == null) {
                kg8.o("MeicamVideoClip", "setTransformEffectValue failed ,the effect is null", null);
            } else {
                d1(X0);
            }
        }
        if (X0 != null) {
            X0.setFloatValue("Scale X", 0.8f);
            X0.setFloatValue("Scale Y", 0.8f);
            X0.setFloatValue("Trans X", 0.0f);
            X0.setFloatValue("Trans Y", 0.0f);
            X0.setFloatValue("Rotation", 0.0f);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void Q(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect.getEffectType() == 10) {
            o1(baseVideoClipEffect);
            return;
        }
        ArrayList<BaseVideoClipEffect> arrayList = this.f2480a;
        int indexOf = arrayList.indexOf(baseVideoClipEffect);
        if (indexOf < 0) {
            kg8.d("MeicamVideoClip", "removeEffect not exist");
        } else if (indexOf >= arrayList.size()) {
            StringBuilder a2 = be8.a("removeEffect:", indexOf, " but size is ");
            a2.append(arrayList.size());
            kg8.n("MeicamVideoClip", a2.toString());
        } else {
            arrayList.get(indexOf);
            arrayList.remove(indexOf);
            NvsVideoClip nvsVideoClip = this.q;
            if (nvsVideoClip != null) {
                u4c.a("removeEffect: result = ", nvsVideoClip.removeFx(indexOf), "MeicamVideoClip", 3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void Q0(float f, boolean z) {
        if (b0()) {
            kg8.A("MeicamVideoClip", "  mWidth  " + this.o + "  mHeight  " + this.p + "  curMakeRatio  " + f);
            if (!(this.o == 0 || this.p == 0 || f == 0.0f)) {
                PhotoAutoRect photoAutoRect = this.d;
                if (photoAutoRect == null) {
                    RectF endROI = this.q.getEndROI();
                    if (endROI == null) {
                        endROI = new RectF();
                    }
                    try {
                        PhotoAutoRect.b bVar = new PhotoAutoRect.b();
                        int i = this.o;
                        int i2 = this.p;
                        bVar.f15603a = i;
                        bVar.b = i2;
                        bVar.c = f;
                        bVar.d = 0;
                        bVar.e = endROI;
                        bVar.f = true;
                        bVar.g = (float) getDuration();
                        PhotoAutoRect photoAutoRect2 = new PhotoAutoRect(bVar);
                        this.d = photoAutoRect2;
                        photoAutoRect2.f();
                    } catch (Exception e) {
                        kg8.o("MeicamVideoClip", "startTranseFromImage : PhotoAutoRect  exception " + e.toString(), null);
                        u1(false);
                    }
                } else {
                    photoAutoRect.a(f, getDuration());
                }
                v1(z);
            }
            ugi.c().a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void R(ArrayList arrayList) {
        this.t = arrayList;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long S(long j, boolean z) {
        long j2 = 0;
        if (j >= 0) {
            j2 = j;
        }
        this.j = j2;
        if (k1()) {
            this.j = this.q.changeTrimOutPoint(j, z);
        } else {
            kg8.d("MeicamVideoClip", "Call changeTrimOutPoint error: mNvsVideoClip == null:,trimOut:" + this.j + ", affectSibling " + z);
        }
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean S0() {
        return k1();
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean T() {
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void T0(BaseVideoClipEffect baseVideoClipEffect) {
        boolean z;
        int size = j1().size();
        if (size < 0 || size > j1().size()) {
            StringBuilder a2 = be8.a("insertRawEffect to ", size, " but size is ");
            a2.append(j1().size());
            kg8.o("MeicamVideoClip", a2.toString(), null);
        } else if (baseVideoClipEffect.getType() == 2) {
            l1(size, baseVideoClipEffect);
            j1().add(size, baseVideoClipEffect);
        } else if (TextUtils.equals(baseVideoClipEffect.getClassType(), MeicamClipMultiEffect.JSON_TYPE_NAME)) {
            E0(baseVideoClipEffect);
            j1().add(size, baseVideoClipEffect);
        } else if (TextUtils.equals(baseVideoClipEffect.getClassType(), MeicamClipMultiFilterEffect.JSON_TYPE_NAME)) {
            e(baseVideoClipEffect);
            j1().add(size, baseVideoClipEffect);
        } else {
            if (this.q == null) {
                z = true;
            } else {
                z = false;
            }
            if (!(baseVideoClipEffect instanceof MeicamVideoClipEffect)) {
                kg8.o("MeicamVideoClip", "insertEffect not instance of MeicamVideoClipEffect", null);
            } else {
                NvsVideoFx n1 = n1(size, baseVideoClipEffect);
                if (z || n1 != null) {
                    ((MeicamVideoClipEffect) baseVideoClipEffect).setNvsVideoFx(n1);
                    if (!baseVideoClipEffect.getName().equals("Transform 2D") && baseVideoClipEffect.getEffectType() != 0) {
                        baseVideoClipEffect.setFilterMask(true);
                    }
                    j1().add(size, baseVideoClipEffect);
                } else {
                    kg8.e("MeicamVideoClip", "insertEffect nvs is not null, but insert failed", null);
                }
            }
        }
        if ("Transform 2D".equals(baseVideoClipEffect.getName())) {
            float floatValue = baseVideoClipEffect.getFloatValue("Scale X");
            float floatValue2 = baseVideoClipEffect.getFloatValue("Scale Y");
            float floatValue3 = baseVideoClipEffect.getFloatValue("Rotation");
            float floatValue4 = baseVideoClipEffect.getFloatValue("Trans X");
            float floatValue5 = baseVideoClipEffect.getFloatValue("Trans Y");
            BaseVideoClipEffect X0 = X0("Transform 2D");
            if (X0 == null) {
                X0 = dh6.b().c.getVideoClipTransform("Transform 2D");
                if (X0 == null) {
                    kg8.o("MeicamVideoClip", "setTransformEffectValue failed ,the effect is null", null);
                } else {
                    d1(X0);
                }
            }
            if (X0 != null) {
                X0.setFloatValue("Scale X", floatValue);
                X0.setFloatValue("Scale Y", floatValue2);
                X0.setFloatValue("Trans X", floatValue4);
                X0.setFloatValue("Trans Y", floatValue5);
                X0.setFloatValue("Rotation", floatValue3);
            }
        } else if (TextUtils.equals("Mask Generator", baseVideoClipEffect.getName())) {
            baseVideoClipEffect.setFilterMask(true);
            baseVideoClipEffect.setRegional(baseVideoClipEffect.isRegional());
            baseVideoClipEffect.setIgnoreBackground(baseVideoClipEffect.getIgnoreBackground());
            baseVideoClipEffect.setInverseRegion(baseVideoClipEffect.isInverseRegion());
            baseVideoClipEffect.setRegionInfo(baseVideoClipEffect.getRegionInfo());
            baseVideoClipEffect.setRegionalFeatherWidth(baseVideoClipEffect.getRegionalFeatherWidth());
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean U() {
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final List<BaseVideoClipEffect> U0() {
        return (List) this.f2480a.clone();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final nnn V() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean V0(long j, boolean z) {
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip == null) {
            kg8.d("MeicamVideoClip", "changeTrimPointOnTrimAdjust mNvsVideoClip == null");
            return false;
        }
        if (z) {
            nvsVideoClip.changeTrimInPoint(j, true);
        } else {
            nvsVideoClip.changeTrimOutPoint(j, true);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final Size W() {
        if (this.H <= 0 || this.O <= 0) {
            return null;
        }
        return new Size(this.H, this.O);
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void W0(int i) {
        for (BaseVideoClipEffect baseVideoClipEffect : (List) Stream.concat(this.f2480a.stream(), this.b.stream()).filter(new yqc()).filter(new Predicate(i) { // from class: com.oplus.aiunit.vision.zqc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f13100a;

            {
                this.f13100a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (((BaseVideoClipEffect) obj).getEffectType() == this.f13100a) {
                    return true;
                }
                return false;
            }
        }).collect(Collectors.toList())) {
            p1(baseVideoClipEffect);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final ArrayList X() {
        ArrayList<BaseVideoClipEffect> arrayList = this.f2480a;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<BaseVideoClipEffect> it = arrayList.iterator();
        while (it.hasNext()) {
            BaseVideoClipEffect next = it.next();
            if (next != null && next.getEffectType() == 0 && next.isMainEffect()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final BaseVideoClipEffect X0(String str) {
        ArrayList<BaseVideoClipEffect> arrayList = this.f2480a;
        if (arrayList == null) {
            return null;
        }
        Iterator<BaseVideoClipEffect> it = arrayList.iterator();
        while (it.hasNext()) {
            BaseVideoClipEffect next = it.next();
            if (next != null && TextUtils.equals(next.getName(), str)) {
                return next;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void Z(long j) {
        this.G = j;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final int Z0() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final int a() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final void a1(float f, float f2) {
        boolean z;
        nnn nnn = new nnn(f, f2);
        this.n = nnn;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.C = z;
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip == null) {
            kg8.n("MeicamVideoClip", "Call setVolumeGain error: mNvsVideoClip is null.");
        } else {
            nvsVideoClip.setVolumeGain(nnn.a(), this.n.b());
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final sqm b() {
        if (this.q == null) {
            return null;
        }
        return this.T;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean b0() {
        if (this.g == 1) {
            return true;
        }
        return false;
    }

    public final void b1(PhotoAutoRect photoAutoRect, float f, long j, boolean z) {
        int i;
        int i2;
        NvsVideoClip nvsVideoClip;
        if (f != 0.0f && (i = this.o) != 0 && (i2 = this.p) != 0 && (nvsVideoClip = this.q) != null) {
            if (photoAutoRect == null) {
                try {
                    PhotoAutoRect.b bVar = new PhotoAutoRect.b();
                    bVar.f15603a = i;
                    bVar.b = i2;
                    bVar.c = f;
                    bVar.d = 0;
                    bVar.e = nvsVideoClip.getEndROI();
                    bVar.f = true;
                    bVar.g = (float) j;
                    PhotoAutoRect photoAutoRect2 = new PhotoAutoRect(bVar);
                    this.d = photoAutoRect2;
                    photoAutoRect2.f();
                } catch (Exception e) {
                    kg8.l("MeicamVideoClip", 3, "addMove, fail:" + e.getMessage(), null);
                }
            } else {
                PhotoAutoRect photoAutoRect3 = this.d;
                float f2 = (float) j;
                photoAutoRect3.n = f2 / 1000000.0f;
                photoAutoRect3.j = (f2 * 0.1f) / 1000000.0f;
                photoAutoRect3.f();
            }
            v1(z);
            ugi.c().a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final String c() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final long c0() {
        return this.G;
    }

    public final NvsVideoFx c1(MeicamVideoClipEffect meicamVideoClipEffect) {
        if (!(meicamVideoClipEffect instanceof MeicamVideoClipEffect)) {
            kg8.o("MeicamVideoClip", "appendBuiltinFx not instance of MeicamVideoClipEffect", null);
            return null;
        }
        this.f2480a.add(meicamVideoClipEffect);
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null) {
            return nvsVideoClip.appendBuiltinFx(meicamVideoClipEffect.getName());
        }
        kg8.o("MeicamVideoClip", "setStoryboardParam: NvsVideoClip is null", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean d(float f, boolean z) {
        if (!b0()) {
            return false;
        }
        PhotoAutoRect photoAutoRect = this.d;
        if (photoAutoRect == null) {
            try {
                PhotoAutoRect.b bVar = new PhotoAutoRect.b();
                int i = this.o;
                int i2 = this.p;
                bVar.f15603a = i;
                bVar.b = i2;
                bVar.c = f;
                bVar.d = 0;
                bVar.e = null;
                bVar.f = true;
                bVar.g = (float) getDuration();
                PhotoAutoRect photoAutoRect2 = new PhotoAutoRect(bVar);
                this.d = photoAutoRect2;
                photoAutoRect2.f();
            } catch (Exception e) {
                kg8.o("MeicamVideoClip", "startTranseFromImage : PhotoAutoRect  exception " + e.toString(), null);
                u1(false);
                return false;
            }
        } else if (!photoAutoRect.a(f, getDuration())) {
            u1(false);
            return false;
        }
        v1(z);
        ugi.c().a(this);
        return true;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0062, code lost:
        if (r3.equals("Image File") == false) goto L_0x004f;
     */
    @Override // com.oplus.aiunit.vision.ipa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0(@androidx.annotation.Nullable com.oplus.aiunit.vision.sj1 r7) {
        /*
            r6 = this;
            com.meicam.sdk.NvsVideoClip r0 = r6.q
            r1 = 3
            java.lang.String r2 = "MeicamVideoClip"
            if (r0 != 0) goto L_0x000d
            java.lang.String r6 = "[setBackground] mNvsVideoClip is null."
            com.oplus.aiunit.vision.kg8.j(r1, r2, r6)
            return
        L_0x000d:
            com.meicam.sdk.NvsVideoFx r0 = r0.getPropertyVideoFx()
            if (r0 != 0) goto L_0x0029
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "[setBackground] propertyFx is null. params: "
            r6.<init>(r0)
            java.lang.String r7 = r7.toString()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.j(r1, r2, r6)
            return
        L_0x0029:
            com.meicam.sdk.NvsVideoClip r1 = r6.q
            if (r1 == 0) goto L_0x00b5
            if (r7 != 0) goto L_0x0031
            goto L_0x00b5
        L_0x0031:
            boolean r1 = r1.isPropertyVideoFxEnabled()
            r2 = 1
            if (r1 != 0) goto L_0x003d
            com.meicam.sdk.NvsVideoClip r1 = r6.q
            r1.enablePropertyVideoFx(r2)
        L_0x003d:
            java.lang.String r1 = "Background Mode"
            java.lang.String r3 = r7.f9948a
            r0.setMenuVal(r1, r3)
            r3.getClass()
            int r1 = r3.hashCode()
            r4 = -1
            switch(r1) {
                case 2073735: goto L_0x0065;
                case 491138401: goto L_0x005c;
                case 1159416686: goto L_0x0051;
                default: goto L_0x004f;
            }
        L_0x004f:
            r2 = r4
            goto L_0x006f
        L_0x0051:
            java.lang.String r1 = "Color Solid"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L_0x005a
            goto L_0x004f
        L_0x005a:
            r2 = 2
            goto L_0x006f
        L_0x005c:
            java.lang.String r1 = "Image File"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L_0x006f
            goto L_0x004f
        L_0x0065:
            java.lang.String r1 = "Blur"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L_0x006e
            goto L_0x004f
        L_0x006e:
            r2 = 0
        L_0x006f:
            switch(r2) {
                case 0: goto L_0x00a4;
                case 1: goto L_0x0094;
                case 2: goto L_0x0073;
                default: goto L_0x0072;
            }
        L_0x0072:
            goto L_0x00b3
        L_0x0073:
            int r1 = r7.b
            android.graphics.Color r1 = android.graphics.Color.valueOf(r1)
            com.meicam.sdk.NvsColor r2 = new com.meicam.sdk.NvsColor
            float r3 = r1.red()
            float r4 = r1.green()
            float r5 = r1.blue()
            float r1 = r1.alpha()
            r2.<init>(r3, r4, r5, r1)
            java.lang.String r1 = "Background Color"
            r0.setColorVal(r1, r2)
            goto L_0x00b3
        L_0x0094:
            java.lang.String r1 = "Background Image"
            java.lang.String r2 = r7.c
            r0.setStringVal(r1, r2)
            float r1 = r7.d
            double r1 = (double) r1
            java.lang.String r3 = "Background Image Pan"
            r0.setFloatVal(r3, r1)
            goto L_0x00b3
        L_0x00a4:
            float r1 = r7.e
            double r1 = (double) r1
            java.lang.String r3 = "Background Blur Radius"
            r0.setFloatVal(r3, r1)
            java.lang.String r1 = "Enable Background Rotation"
            boolean r2 = r7.f
            r0.setBooleanVal(r1, r2)
        L_0x00b3:
            r6.Q = r7
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.brc.d0(com.oplus.aiunit.vision.sj1):void");
    }

    public final void d1(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect != null) {
            if (baseVideoClipEffect instanceof BaseStoryBoardVideoClipEffect) {
                A0(baseVideoClipEffect);
                return;
            } else if (TextUtils.equals(baseVideoClipEffect.getClassType(), MeicamCartoonStoryBoardEffect.JSON_TYPE_NAME) || TextUtils.equals(baseVideoClipEffect.getClassType(), MeicamBackgroundStoryboard.JSON_TYPE_NAME)) {
                A0(baseVideoClipEffect);
                return;
            } else if (TextUtils.equals(baseVideoClipEffect.getName(), "Mask Generator")) {
                m1(0, baseVideoClipEffect);
                return;
            }
        }
        m1(this.f2480a.size(), baseVideoClipEffect);
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void e(BaseVideoClipEffect baseVideoClipEffect) {
        if (this.q == null) {
            kg8.j(3, "MeicamVideoClip", "[rebuildFilter]: mNvsVideoClip is null");
        } else if (baseVideoClipEffect instanceof MeicamClipMultiFilterEffect) {
            MeicamClipMultiFilterEffect meicamClipMultiFilterEffect = (MeicamClipMultiFilterEffect) baseVideoClipEffect;
            List<String> multiFxNameList = meicamClipMultiFilterEffect.getMultiFxNameList();
            for (int i = 0; i < multiFxNameList.size(); i++) {
                String str = multiFxNameList.get(i);
                NvsVideoFx appendRawBuiltinFx = this.q.appendRawBuiltinFx(meicamClipMultiFilterEffect.getName());
                if (appendRawBuiltinFx == null) {
                    kg8.j(3, "MeicamVideoClip", "[rebuildFilter]: nvsVideoFx is null, effect is " + meicamClipMultiFilterEffect);
                } else {
                    meicamClipMultiFilterEffect.setMultiVideoFx(str, appendRawBuiltinFx);
                    meicamClipMultiFilterEffect.setMultiFilePath(str, meicamClipMultiFilterEffect.getMultiFilePath(str));
                    appendRawBuiltinFx.setFilterIntensity(meicamClipMultiFilterEffect.getStrength());
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean e0() {
        if (this.r == 0) {
            return true;
        }
        return false;
    }

    public final int g1(String str) {
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip == null) {
            return -1;
        }
        int rawFxCount = nvsVideoClip.getRawFxCount();
        for (int i = 0; i < rawFxCount; i++) {
            NvsVideoFx rawFxByIndex = this.q.getRawFxByIndex(i);
            if (rawFxByIndex != null && TextUtils.equals(rawFxByIndex.getBuiltinVideoFxName(), str)) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.ipa
    @Nullable
    public final sj1 getBackground() {
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null && nvsVideoClip.isPropertyVideoFxEnabled()) {
            return this.Q;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long getDuration() {
        if (k1()) {
            return this.q.getOutPoint() - this.q.getInPoint();
        }
        kg8.j(3, "MeicamVideoClip", "[getDuration] has not bind nvsVideoClip");
        return (long) (((double) (this.j - this.i)) / F().f12393a);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final String getFilePath() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final float getFps() {
        return this.X;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final int getHeight() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long getInPoint() {
        if (this.r != 0) {
            return this.s;
        }
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null) {
            return nvsVideoClip.getInPoint();
        }
        kg8.n("MeicamVideoClip", "getInPoint but mNvsVideoClip is null");
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long getOutPoint() {
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null) {
            return nvsVideoClip.getOutPoint();
        }
        kg8.n("MeicamVideoClip", "getOutPoint but mNvsVideoClip is null");
        return getDuration() + this.s;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final double getSpeed() {
        double d = F().f12393a;
        if (d >= 2.0d && k1() && this.q.isSoftWareDeocedUsed()) {
            this.q.setSoftWareDecoding(false);
            kg8.e("MeicamVideoClip", "getSpeed.setVideoSoftwareDecode, useSoftDecode = false, speed = " + d + ", file = " + this.q.getFilePath(), null);
        }
        return d;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final int getTrackIndex() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final int getWidth() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean h() {
        ArrayList arrayList = this.D;
        if (arrayList == null || arrayList.size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void h0(PointF pointF) {
        this.v = pointF;
    }

    public final long h1(long j) {
        if (j <= -1) {
            return -1;
        }
        if (!F().a()) {
            return (long) (F().f12393a * ((double) (j - getInPoint())));
        }
        if (k1()) {
            return this.q.GetClipPosByTimelinePosCurvesVariableSpeed(j);
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final float i0() {
        if (this.y == null) {
            this.y = Float.valueOf(1.0f);
        }
        return this.y.floatValue();
    }

    @NonNull
    public final Size i1() {
        if (this.F == null || this.E) {
            this.E = false;
            dh6 b = dh6.b();
            this.F = b.e.a(this.k);
        }
        NvsAVFileInfo nvsAVFileInfo = this.F;
        if (nvsAVFileInfo == null) {
            kg8.o("MeicamVideoClip", "getFileVideoSize avFileInfo is null", null);
            return new Size(0, 0);
        }
        NvsSize videoStreamDimension = nvsAVFileInfo.getVideoStreamDimension(0);
        StringBuilder sb = new StringBuilder("[getFileSize], videoDimension width = ");
        sb.append(videoStreamDimension.width);
        sb.append(", height = ");
        ij8.b(sb, videoStreamDimension.height, "MeicamVideoClip", 3);
        int videoStreamRotation = this.F.getVideoStreamRotation(0);
        if (videoStreamRotation == 1 || videoStreamRotation == 3) {
            return new Size(videoStreamDimension.height, videoStreamDimension.width);
        }
        return new Size(videoStreamDimension.width, videoStreamDimension.height);
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final BaseVideoClipEffect j(cv cvVar) {
        if (cvVar == null || !k1()) {
            return null;
        }
        if (!this.b.isEmpty()) {
            Iterator<BaseVideoClipEffect> it = this.b.iterator();
            while (it.hasNext()) {
                BaseVideoClipEffect next = it.next();
                if (next.getEffectType() == cvVar.k) {
                    r1(next, cvVar);
                    return next;
                }
            }
        }
        Intrinsics.checkNotNullParameter(cvVar, "<this>");
        MeicamClipMultiEffect meicamClipMultiEffect = new MeicamClipMultiEffect(cvVar.g, cvVar.j);
        meicamClipMultiEffect.setEffectType(10);
        meicamClipMultiEffect.setEffectPlayDuration(cvVar.f - cvVar.e);
        meicamClipMultiEffect.setInTime(cvVar.e);
        meicamClipMultiEffect.setOutTime(cvVar.f);
        meicamClipMultiEffect.setZhName(cvVar.g);
        meicamClipMultiEffect.setChName(cvVar.h);
        meicamClipMultiEffect.setEnName(cvVar.i);
        meicamClipMultiEffect.setTrackIndex(0);
        this.b.add(meicamClipMultiEffect);
        r1(meicamClipMultiEffect, cvVar);
        return meicamClipMultiEffect;
    }

    public final ArrayList<BaseVideoClipEffect> j1() {
        if (this.b == null) {
            this.b = new ArrayList<>();
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final void k(boolean z) {
        this.C = z;
        this.n.c(z);
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip == null) {
            kg8.n("MeicamVideoClip", "Call setMuted error: mNvsVideoClip is null.");
        } else {
            nvsVideoClip.setVolumeGain(this.n.a(), this.n.b());
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final RectF k0() {
        RectF rectF = this.z;
        if (rectF != null) {
            return rectF;
        }
        return null;
    }

    public final boolean k1() {
        if (this.q != null) {
            return true;
        }
        return false;
    }

    public final void l1(int i, BaseVideoClipEffect baseVideoClipEffect) {
        NvsVideoFx nvsVideoFx;
        boolean z;
        boolean z2 = false;
        if (!(baseVideoClipEffect instanceof CustomClipEffect)) {
            StringBuilder sb = new StringBuilder("addEffectToNvsObject, meicamTimelineEffect is null:");
            if (baseVideoClipEffect == null) {
                z2 = true;
            }
            sb.append(z2);
            kg8.n("MeicamVideoClip", sb.toString());
            return;
        }
        CustomClipEffect customClipEffect = (CustomClipEffect) baseVideoClipEffect;
        customClipEffect.setTargetVideoTrack(this);
        customClipEffect.setVideoClipType(this.g);
        if (this.q != null) {
            List<NvsCustomVideoFx.Renderer> rendererList = customClipEffect.getRendererList();
            if (rendererList != null) {
                for (NvsCustomVideoFx.Renderer renderer : rendererList) {
                    if (baseVideoClipEffect.isRawFx()) {
                        nvsVideoFx = this.q.insertRawCustomFx(renderer, i);
                    } else {
                        nvsVideoFx = this.q.insertCustomFx(renderer, i);
                    }
                    StringBuilder sb2 = new StringBuilder("insertCustomEffectToNvs, insertCustomFx result is null:");
                    if (nvsVideoFx == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mz4.c(sb2, z, "MeicamVideoClip");
                    ((CustomClipEffect) baseVideoClipEffect).addNvsVideoFx(nvsVideoFx);
                }
            }
        } else {
            kg8.n("MeicamVideoClip", "insertEffectToNvsObj mNvsVideoClip is null!");
        }
        if (!(baseVideoClipEffect.getName().equals("Transform 2D") || baseVideoClipEffect.getEffectType() == 0)) {
            baseVideoClipEffect.setFilterMask(true);
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final boolean m() {
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void m0(int i) {
        hx2.b("setImageMotionMode，imageMotionMode:", i, "MeicamVideoClip");
        this.u = i;
        if (k1()) {
            this.q.setImageMotionMode(i);
        }
    }

    public final void m1(int i, BaseVideoClipEffect baseVideoClipEffect) {
        boolean z;
        ArrayList<BaseVideoClipEffect> arrayList = this.f2480a;
        if (i < 0 || i > arrayList.size()) {
            StringBuilder a2 = be8.a("insertEffect to ", i, " but size is ");
            a2.append(arrayList.size());
            kg8.n("MeicamVideoClip", a2.toString());
            return;
        }
        if (this.q == null) {
            z = true;
        } else {
            z = false;
        }
        if (baseVideoClipEffect.getType() == 2) {
            l1(i, baseVideoClipEffect);
            arrayList.add(i, baseVideoClipEffect);
        } else if (!(baseVideoClipEffect instanceof MeicamVideoClipEffect)) {
            kg8.n("MeicamVideoClip", "insertEffect not instance of MeicamVideoClipEffect");
        } else {
            NvsVideoFx n1 = n1(i, baseVideoClipEffect);
            if (z || n1 != null) {
                ((MeicamVideoClipEffect) baseVideoClipEffect).setNvsVideoFx(n1);
                if (!baseVideoClipEffect.getName().equals("Transform 2D") && baseVideoClipEffect.getEffectType() != 0) {
                    baseVideoClipEffect.setFilterMask(true);
                }
                arrayList.add(i, baseVideoClipEffect);
                return;
            }
            kg8.d("MeicamVideoClip", "insertEffect nvs is not null, but insert failed");
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final PointF n0() {
        return this.v;
    }

    public final NvsVideoFx n1(int i, BaseVideoClipEffect baseVideoClipEffect) {
        if (this.q == null) {
            kg8.n("MeicamVideoClip", "insertEffectToNvsObj mNvsVideoClip is null!");
            return null;
        } else if (!(baseVideoClipEffect instanceof MeicamVideoClipEffect)) {
            return null;
        } else {
            MeicamVideoClipEffect meicamVideoClipEffect = (MeicamVideoClipEffect) baseVideoClipEffect;
            kg8.d("MeicamVideoClip", "insertEffectToNvsObj: getType: " + meicamVideoClipEffect.getType() + " getName: " + meicamVideoClipEffect.getName() + " index: " + i);
            int type = meicamVideoClipEffect.getType();
            if (type != 0) {
                if (type != 1) {
                    return null;
                }
                if (baseVideoClipEffect.isRawFx()) {
                    return this.q.insertRawBuiltinFx(meicamVideoClipEffect.getName(), i);
                }
                return this.q.insertBuiltinFx(meicamVideoClipEffect.getName(), i);
            } else if (baseVideoClipEffect.isRawFx()) {
                return this.q.insertRawPackagedFx(meicamVideoClipEffect.getName(), i);
            } else {
                return this.q.insertPackagedFx(meicamVideoClipEffect.getName(), i);
            }
        }
    }

    public final void o1(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect instanceof MeicamClipMultiEffect) {
            ((MeicamClipMultiEffect) baseVideoClipEffect).getNameList().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.wqc
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    String str = (String) obj;
                    brc brc = brc.this;
                    int g1 = brc.g1(str);
                    if (g1 >= 0) {
                        brc.q.removeRawFx(g1);
                        return;
                    }
                    kg8.G(3, "MeicamVideoClip", "[removeAdjustVideoFx] name not found :" + str);
                }
            });
            this.b.removeIf(new tpl(baseVideoClipEffect, 2));
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final long p(long j) {
        if (j <= -1) {
            return -1;
        }
        if (!F().a()) {
            return getInPoint() + ((long) (((double) j) / F().f12393a));
        } else if (k1()) {
            return this.q.GetTimelinePosByClipPosCurvesVariableSpeed(j);
        } else {
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void p0(float f) {
        this.X = f;
    }

    public final void p1(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect == null) {
            kg8.b("MeicamVideoClip", 3, "[removeRawEffect] videoClipEffect is null");
        } else if (baseVideoClipEffect.getEffectType() == 10) {
            o1(baseVideoClipEffect);
        } else if (baseVideoClipEffect.getEffectType() == 8) {
            if (baseVideoClipEffect instanceof MeicamClipMultiFilterEffect) {
                ((MeicamClipMultiFilterEffect) baseVideoClipEffect).getMultiFxNameList().forEach(new Consumer(baseVideoClipEffect) { // from class: com.oplus.aiunit.vision.xqc
                    public final /* synthetic */ BaseVideoClipEffect b;

                    {
                        this.b = r2;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        String str = (String) obj;
                        brc brc = brc.this;
                        brc.getClass();
                        int g1 = brc.g1(this.b.getName());
                        if (g1 >= 0) {
                            brc.q.removeRawFx(g1);
                            return;
                        }
                        kg8.G(3, "MeicamVideoClip", "[removeFilterVideoFx] name not found :" + str);
                    }
                });
            }
            this.b.removeIf(new bv8(baseVideoClipEffect, 1));
        } else {
            int indexOf = j1().indexOf(baseVideoClipEffect);
            if (indexOf < 0) {
                kg8.n("MeicamVideoClip", "removeRawEffect not exist");
            } else if (indexOf >= j1().size()) {
                StringBuilder a2 = be8.a("removeRawEffect:", indexOf, " but size is ");
                a2.append(j1().size());
                kg8.n("MeicamVideoClip", a2.toString());
            } else {
                BaseVideoClipEffect baseVideoClipEffect2 = j1().get(indexOf);
                if (baseVideoClipEffect2 instanceof MeicamClipMultiEffect) {
                    o1(baseVideoClipEffect2);
                    return;
                }
                j1().remove(indexOf);
                NvsVideoClip nvsVideoClip = this.q;
                if (nvsVideoClip != null) {
                    u4c.a("removeRawEffect: result = ", nvsVideoClip.removeRawFx(indexOf), "MeicamVideoClip", 3);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void q0(y3l y3l) {
        x1(y3l, true);
    }

    public final int q1(@NonNull String str) {
        NvsVideoClip nvsVideoClip = this.q;
        int i = 0;
        if (nvsVideoClip == null) {
            return 0;
        }
        int rawFxCount = nvsVideoClip.getRawFxCount();
        while (true) {
            rawFxCount--;
            if (rawFxCount < 0) {
                return i;
            }
            NvsVideoFx rawFxByIndex = this.q.getRawFxByIndex(rawFxCount);
            if (rawFxByIndex != null && TextUtils.equals(rawFxByIndex.getBuiltinVideoFxName(), str) && this.q.removeRawFx(rawFxCount)) {
                i++;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void r(float f) {
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip != null) {
            if (!nvsVideoClip.isPropertyVideoFxEnabled()) {
                this.q.enablePropertyVideoFx(true);
            }
            NvsVideoFx propertyVideoFx = this.q.getPropertyVideoFx();
            double d = (double) f;
            propertyVideoFx.setFloatVal("Scale X", d);
            propertyVideoFx.setFloatVal("Scale Y", d);
            this.S = f;
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final boolean r0() {
        return this.W;
    }

    public final void r1(BaseVideoClipEffect baseVideoClipEffect, cv cvVar) {
        if (baseVideoClipEffect instanceof MeicamClipMultiEffect) {
            MeicamClipMultiEffect meicamClipMultiEffect = (MeicamClipMultiEffect) baseVideoClipEffect;
            for (int i = 0; i < cvVar.c.size(); i++) {
                String str = cvVar.c.get(i);
                HashMap<String, Number> hashMap = (HashMap) cvVar.b.get(i);
                if (!meicamClipMultiEffect.isContainAlgo(str)) {
                    NvsVideoFx appendRawBuiltinFx = this.q.appendRawBuiltinFx(str);
                    if (appendRawBuiltinFx == null) {
                        kg8.l("MeicamVideoClip", 3, "[setAdjustData] nvsVideoFx is null, adjust effect name is " + str, null);
                    } else {
                        meicamClipMultiEffect.setVideoFx(str, appendRawBuiltinFx);
                    }
                }
                meicamClipMultiEffect.setAlgoData(str, hashMap, Boolean.TRUE);
                meicamClipMultiEffect.setEffectValue((Triple) cvVar.d.get(i));
            }
            meicamClipMultiEffect.setAutoSwitch(cvVar.f3001a);
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long s() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final BaseVideoClipEffect s0() {
        ArrayList<BaseVideoClipEffect> arrayList = this.f2480a;
        if (arrayList == null) {
            return null;
        }
        Iterator<BaseVideoClipEffect> it = arrayList.iterator();
        while (it.hasNext()) {
            BaseVideoClipEffect next = it.next();
            if (next != null && next.getEffectType() == 1 && next.isMainEffect()) {
                return next;
            }
        }
        return null;
    }

    public final BaseVideoClipEffect s1() {
        BaseVideoClipEffect baseVideoClipEffect = null;
        kg8.e("MeicamVideoClip", "setDefaultSourceBackground", null);
        List<BaseVideoClipEffect> U0 = U0();
        if (!tj4.b(U0)) {
            for (BaseVideoClipEffect baseVideoClipEffect2 : U0) {
                if (baseVideoClipEffect2.getEffectType() == 1) {
                    Q(baseVideoClipEffect2);
                }
            }
        }
        MeicamEffectManager meicamEffectManager = dh6.b().c;
        if (meicamEffectManager == null) {
            kg8.o("MeicamVideoClip", "setStoryboardBackground, effectManager is null", null);
        } else {
            baseVideoClipEffect = meicamEffectManager.createBackGroundStoryBoardEffect(this.o, this.p, getDuration());
            for (BaseVideoClipEffect baseVideoClipEffect3 : baseVideoClipEffect.getSubEffectList()) {
                A0(baseVideoClipEffect3);
            }
            A0(baseVideoClipEffect);
        }
        return baseVideoClipEffect;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void setTrackIndex(int i) {
        this.r = i;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final float t0(BaseVideoClipEffect baseVideoClipEffect, String str) {
        if (baseVideoClipEffect instanceof MeicamBackgroundStoryboard) {
            return ((MeicamBackgroundStoryboard) baseVideoClipEffect).getLocalFloatValue(str);
        }
        return baseVideoClipEffect.getFloatValue(str);
    }

    public final void t1() {
        int i = this.g;
        if (i == 0) {
            w1(0.0f, true);
        } else if (i == 1) {
            kg8.d("MeicamVideoClip", "getRandomImageMotionMode");
            m0(!this.B.nextBoolean());
        }
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("MeicamVideoClip: @");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" {trackIndex: ");
        sb.append(this.r);
        sb.append(", clipIndex: ");
        sb.append(J0());
        sb.append(", inPoint: ");
        sb.append(this.s);
        sb.append(", outPoint: ");
        sb.append(getOutPoint());
        sb.append(", trimIn: ");
        sb.append(this.i);
        sb.append(", trimOut: ");
        sb.append(this.j);
        sb.append(", duration: ");
        sb.append(getDuration());
        sb.append(", fileDuration: ");
        sb.append(y0());
        sb.append(", mediaPath: ");
        sb.append(this.k);
        sb.append(", srcPath: ");
        return q15.a(sb, this.l, '}');
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final List<lq1> u0() {
        if (this.D == null) {
            this.D = new ArrayList();
        }
        return this.D;
    }

    public final void u1(boolean z) {
        kg8.d("MeicamVideoClip", "setImageMotionAnimationEnabled，animationEnabled:" + z);
        this.w = z;
        if (k1()) {
            this.q.setImageMotionAnimationEnabled(this.w);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final float v() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void v0(int i) {
        this.V = i;
    }

    public final void v1(boolean z) {
        if (this.d != null) {
            nl.f("setNewMoveImage: ", z, "MeicamVideoClip", null);
            this.d.e.a();
            this.d.f.a();
            if (z) {
                m0(this.u);
                RectF a2 = this.d.e.a();
                RectF a3 = this.d.f.a();
                e1(a2);
                e1(a3);
                u1(true);
                w0(a2, a3);
                return;
            }
            u1(false);
        }
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void w0(RectF rectF, RectF rectF2) {
        if (this.z == null) {
            this.z = new RectF();
        }
        this.z.set(rectF);
        if (this.A == null) {
            this.A = new RectF();
        }
        this.A.set(rectF2);
        if (k1()) {
            this.q.setImageMotionROI(this.z, this.A);
        }
    }

    public final void w1(float f, boolean z) {
        kg8.e("MeicamVideoClip", "setPanAndScan，pan:0.0,scan:" + f, null);
        this.e = 0.0f;
        this.f = f;
        if (!k1()) {
            return;
        }
        if (!z || f != 0.0f) {
            this.q.setPanAndScan(0.0f, f);
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long x(long j, boolean z) {
        if (j < 0) {
            j = 0;
        }
        this.i = j;
        if (k1()) {
            this.i = this.q.changeTrimInPoint(this.i, z);
            this.s = this.q.getInPoint();
        } else {
            kg8.n("MeicamVideoClip", "Call changeTrimInPoint error, mNvsVideoClip == null, trimIn " + this.i + ", affectSibling " + z);
        }
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final List<BaseVideoClipEffect> x0() {
        return (List) this.b.clone();
    }

    public final void x1(y3l y3l, boolean z) {
        if (y3l != null) {
            this.R = y3l;
            if (k1() && z) {
                boolean a2 = y3l.a();
                boolean z2 = y3l.d;
                if (a2) {
                    this.q.changeCurvesVariableSpeed(y3l.b, z2);
                } else {
                    this.q.changeSpeed(y3l.f12393a, z2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long y0() {
        if (this.F == null || this.E) {
            this.E = false;
            dh6 b = dh6.b();
            this.F = b.e.a(this.k);
        }
        NvsAVFileInfo nvsAVFileInfo = this.F;
        if (nvsAVFileInfo != null) {
            return nvsAVFileInfo.getDuration();
        }
        kg8.o("MeicamVideoClip", "getFileDuration avFileInfo is null", null);
        return 0;
    }

    public final void y1(BaseVideoClipEffect baseVideoClipEffect) {
        if (baseVideoClipEffect == null || !(baseVideoClipEffect instanceof MeicamVideoClipEffect)) {
            kg8.n("MeicamVideoClip", "setStoryboardParam not instance of MeicamVideoClipEffect");
            return;
        }
        this.f2480a.add(baseVideoClipEffect);
        NvsVideoClip nvsVideoClip = this.q;
        if (nvsVideoClip == null) {
            kg8.n("MeicamVideoClip", "setStoryboardParam: NvsVideoClip is null");
            return;
        }
        NvsVideoFx appendBuiltinFx = nvsVideoClip.appendBuiltinFx(baseVideoClipEffect.getName());
        if (appendBuiltinFx == null) {
            kg8.n("MeicamVideoClip", "setStoryboardParam: nvsVideoFx is null, effect name is " + baseVideoClipEffect.getName());
            return;
        }
        String stringValue = baseVideoClipEffect.getStringValue("Description String");
        if (!TextUtils.isEmpty(stringValue)) {
            appendBuiltinFx.setStringVal("Description String", stringValue);
            Boolean booleanVal = baseVideoClipEffect.getBooleanVal("No Background");
            if (booleanVal != null) {
                appendBuiltinFx.setBooleanVal("No Background", booleanVal.booleanValue());
            }
            appendBuiltinFx.setStringVal("Resource Dir", baseVideoClipEffect.getStringValue("Resource Dir"));
        }
        String stringValue2 = baseVideoClipEffect.getStringValue("Description File");
        if (!TextUtils.isEmpty(stringValue2)) {
            appendBuiltinFx.setStringVal("Description File", stringValue2);
        }
        ((MeicamVideoClipEffect) baseVideoClipEffect).setNvsVideoFx(appendBuiltinFx);
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final float z() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final PhotoAutoRect z0() {
        return this.d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x004c A[RETURN] */
    @Override // com.oplus.aiunit.vision.ipa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.ipa clone() {
        /*
            r14 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r14)     // Catch: Exception -> 0x0017
            java.lang.Class<com.oplus.aiunit.vision.brc> r3 = com.oplus.aiunit.vision.brc.class
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0015
            com.oplus.aiunit.vision.ipa r0 = (com.oplus.aiunit.vision.ipa) r0     // Catch: Exception -> 0x0015
            r1 = r0
            goto L_0x0031
        L_0x0015:
            r0 = move-exception
            goto L_0x0019
        L_0x0017:
            r0 = move-exception
            r2 = r1
        L_0x0019:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MeicamVideoClip"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0031:
            if (r1 != 0) goto L_0x004c
            com.oplus.aiunit.vision.brc r0 = new com.oplus.aiunit.vision.brc
            java.lang.String r3 = r14.k
            java.lang.String r4 = r14.l
            int r5 = r14.g
            boolean r6 = r14.c
            long r7 = r14.i
            long r9 = r14.j
            int r11 = r14.o
            int r12 = r14.p
            java.lang.String r13 = r14.m
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r9, r11, r12, r13)
            return r0
        L_0x004c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.brc.clone():com.oplus.aiunit.vision.ipa");
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void H() {
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void K() {
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void M() {
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void j0() {
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void o0() {
    }

    @Override // com.oplus.aiunit.vision.ipa
    public final void w() {
    }
}
