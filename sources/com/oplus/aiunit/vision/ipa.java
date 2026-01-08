package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsVideoClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: IVideoClip.java */
/* loaded from: classes11.dex */
public interface ipa extends d6a {
    static BaseVideoClipEffect D(ipa ipa) {
        if (ipa == null) {
            kg8.o("IVideoClip", "getTransformEffect error, videoClip is null", null);
            return null;
        } else if (ipa.e0()) {
            return ipa.s0();
        } else {
            return ipa.X0("Transform 2D");
        }
    }

    void A();

    void A0(BaseVideoClipEffect baseVideoClipEffect);

    void B(boolean z);

    void B0(BaseVideoClipEffect baseVideoClipEffect, int i, int i2);

    Map<String, String> C0();

    RectF D0();

    void E0(BaseVideoClipEffect baseVideoClipEffect);

    @NonNull
    y3l F();

    void F0(String str, String str2, int i, long j, long j2, int i2, int i3, String str3);

    Size G();

    void G0(@Nullable RectF rectF);

    void H();

    long H0();

    void I(BaseVideoClipEffect baseVideoClipEffect, String str, float f);

    void K();

    void K0(NvsVideoClip nvsVideoClip);

    void L(String str);

    List<PointF> L0();

    void M();

    @Nullable
    RectF M0();

    void N0();

    void O(@Nullable sqm sqm);

    String O0();

    int P();

    void P0();

    void Q(BaseVideoClipEffect baseVideoClipEffect);

    void Q0(float f, boolean z);

    void R(ArrayList arrayList);

    boolean S0();

    boolean T();

    void T0(BaseVideoClipEffect baseVideoClipEffect);

    boolean U();

    List<BaseVideoClipEffect> U0();

    boolean V0(long j, boolean z);

    Size W();

    void W0(int i);

    ArrayList X();

    BaseVideoClipEffect X0(String str);

    void Z(long j);

    int Z0();

    int a();

    @Nullable
    sqm b();

    boolean b0();

    String c();

    long c0();

    ipa clone();

    boolean d(float f, boolean z);

    void d0(sj1 sj1);

    void e(BaseVideoClipEffect baseVideoClipEffect);

    boolean e0();

    sj1 getBackground();

    float getFps();

    int getHeight();

    int getWidth();

    boolean h();

    void h0(PointF pointF);

    float i0();

    BaseVideoClipEffect j(cv cvVar);

    void j0();

    RectF k0();

    void m0(int i);

    PointF n0();

    void o0();

    long p(long j);

    void p0(float f);

    void q0(y3l y3l);

    void r(float f);

    boolean r0();

    BaseVideoClipEffect s0();

    void setTrackIndex(int i);

    float t0(BaseVideoClipEffect baseVideoClipEffect, String str);

    float v();

    void v0(int i);

    void w();

    void w0(RectF rectF, RectF rectF2);

    List<BaseVideoClipEffect> x0();

    float z();

    PhotoAutoRect z0();
}
