package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.ofi;
import com.oplus.aiunit.vision.zd6;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorPreviewState.java */
/* loaded from: classes10.dex */
public final class no6 extends ym6 {
    public so6 u;
    public c10 v = null;
    public boolean w = false;
    public v07 x = null;

    public no6(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("Preview", q8h, relativeLayout, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final boolean B() {
        ljk ljk = this.g;
        if (ljk == null || !ljk.z() || this.w) {
            U();
        } else {
            Q(this.e, new eje(this, 1));
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void C() {
        super.C();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean I(MotionEvent motionEvent) {
        return super.I(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void K(boolean z) {
        L(z, false, false, null);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void L(boolean z, boolean z2, boolean z3, bs6 bs6) {
        k3c.a(nx9.b("isActivityPause = ", z, " hasAnimal ", z2, " isSavedCompleted "), z3, "EditorPreviewState", null);
        if (z2) {
            q8h q8h = this.d;
            q8h.e1().g();
            try {
                this.w = true;
                so6 so6 = this.u;
                if (so6 != null) {
                    so6.u0(z);
                }
                q8h.F0().b().getClass();
                q8h.V0().e().K(0);
                q8h.V0().e().f0(EventType.SCENE_MODE_LEARNING, AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
                GLSplitMenu b = q8h.F0().b();
                b.K(0);
                b.U(EventType.SCENE_MODE_LEARNING, AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
                this.c.O(this.b.z());
                ljk ljk = this.g;
                if (ljk != null) {
                    ljk.I();
                }
            } finally {
                q8h.e1().e();
            }
        } else {
            super.K(z);
        }
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        return new so6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i) {
        String str;
        int i2 = R$id.picture3d_editor_id_sticker;
        PhotoEditorView photoEditorView = this.c;
        ViewGroup viewGroup = this.f;
        q8h q8h = this.d;
        if (i == i2) {
            l(new ks6(q8h, viewGroup, photoEditorView));
            str = "4";
        } else if (i == R$id.picture3d_editor_id_olive) {
            l(new en6(q8h, viewGroup, photoEditorView));
            str = "8";
        } else if (i == R$id.picture3d_editor_id_rotate_clip) {
            l(new fq6(q8h, viewGroup, photoEditorView));
            str = "2";
        } else if (i == R$id.picture3d_editor_id_filter) {
            l(new di6(q8h, viewGroup, photoEditorView));
            str = "3";
        } else if (i == R$id.picture3d_editor_id_adjust) {
            l(new kb6(q8h, viewGroup, photoEditorView));
            str = "16";
        } else if (i == R$id.picture3d_editor_id_ai_repair) {
            ljk ljk = this.g;
            if (ljk instanceof avh) {
                avh avh = (avh) ljk;
                y3b y3b = new y3b(this);
                PreviewPreCheckSection previewPreCheckSection = avh.u.c;
                previewPreCheckSection.getClass();
                Intrinsics.checkNotNullParameter(y3b, "listener");
                d90 d90 = previewPreCheckSection.c;
                d90.getClass();
                Intrinsics.checkNotNullParameter(y3b, "listener");
                d90.b = y3b;
                avh.b0(1);
            }
            str = TrackHelper.VALUE_SOURCE_IS_IM;
        } else if (i == R$id.picture3d_editor_id_beauty) {
            ljk ljk2 = this.g;
            if (ljk2 instanceof avh) {
                if (((avh) ljk2).a0(3).a()) {
                    kg8.e("EditorPreviewState", "BeautyPreState.PreCheck success and start change state", null);
                    photoEditorView.U(false);
                    l(new ue6(q8h, viewGroup, photoEditorView));
                } else {
                    kim.g(R$string.picture3d_editor_text_face_beauty_no_face_detected);
                }
            }
            str = TrackHelper.VALUE_SOURCE_QQ_1;
        } else if (i == R$id.picture3d_editor_id_doodle_text) {
            l(new rt6(q8h, viewGroup, photoEditorView));
            str = "7";
        } else if (i == R$id.picture3d_editor_id_doodle) {
            l(new dg6(q8h, viewGroup, photoEditorView));
            str = TrackHelper.VALUE_SOURCE_QQ_0;
        } else if (i == R$id.picture3d_editor_id_mosaic) {
            if (this.g instanceof avh) {
                kg8.e("EditorPreviewState", "onMosaicClick: ", null);
                l(new tl6(this.d, this.f, this.c, ((avh) this.g).a0(4).b(), ((avh) this.g).u.b.g));
            }
            str = TrackHelper.VALUE_SOURCE_DD;
        } else if (i == R$id.picture3d_editor_id_eliminate_pen) {
            cy8 cy8 = this.b.O;
            Size size = new Size((int) cy8.b(), (int) cy8.a());
            v07 v07 = new v07(q8h.r0());
            this.x = v07;
            v07.a(size, this.b.O.t(), new ko6(this, size));
            str = TrackHelper.VALUE_SOURCE_MESSENGER_0;
        } else if (i == R$id.picture3d_editor_id_blurring) {
            l(new ye6(q8h, viewGroup, photoEditorView));
            str = TrackHelper.VALUE_SOURCE_WHATSAPP;
        } else if (i == R$id.picture3d_editor_id_ai_filter) {
            ljk ljk3 = this.g;
            if (ljk3 instanceof avh) {
                int b0 = ((avh) ljk3).b0(2);
                if (b0 == 0) {
                    c10 c10 = new c10(q8h.r0());
                    this.v = c10;
                    lo6 lo6 = new lo6(this);
                    Intrinsics.checkNotNullParameter(lo6, Constants.METHOD_CALLBACK);
                    c10.c = lo6;
                    c10 c102 = this.v;
                    c102.getClass();
                    ofi.a aVar = new ofi.a();
                    Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
                    wn0 wn0 = new wn0(aVar);
                    Context context = c102.f2615a;
                    wn0.a(new dnh(context));
                    wn0.a(new wwh(context, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement));
                    wn0.a(new bid(c102.f2615a, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_filter, 0, null, 12));
                    wn0.a(new fkd(context));
                    wn0.a(new m3d(context));
                    wn0.a(new j1d(context, R$string.picture3d_ai_filter_mobile_dialog_title, R$string.picture3d_ai_filter_mobile_dialog_negative, R$string.picture3d_ai_filter_mobile_dialog_positive));
                    mt5 mt5 = c102.e;
                    wn0.a(new i2d(context, c102, mt5));
                    wn0.a(new t2d(context, c102, mt5));
                    wn0.c(c102.f);
                    wn0.b(c102.b);
                } else {
                    Context context2 = this.e;
                    if (b0 == 1) {
                        kim.h(context2.getString(R$string.picture3d_ai_filter_toast_pic_format_unsupport));
                    } else if (b0 == 2) {
                        kim.h(context2.getString(R$string.picture3d_ai_filter_toast_pic_size_unsupport));
                    }
                }
            }
            str = "17";
        } else if (i == R$id.picture3d_editor_id_pm_sticker) {
            l(new eo6(q8h, viewGroup, photoEditorView));
            str = "18";
        } else if (i == R$id.picture3d_editor_id_watermark) {
            l(new zw6(q8h, viewGroup, photoEditorView));
            str = "19";
        } else if (i == R$id.picture3d_editor_id_border) {
            l(new bf6(q8h, viewGroup, photoEditorView));
            str = "20";
        } else {
            sum.a("can not response this! view id = ", i, "EditorPreviewState", null);
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.jo6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    no6 no6 = no6.this;
                    String c = c9h.c(no6.e, no6.b.w);
                    if (!TextUtils.isEmpty(c)) {
                        kg8.d("EditorPreviewState", "trackPhotoLabel # sceneNameStr: " + c);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (q8h != null && (q8h.a1().d() instanceof r86) && !this.w) {
            if (q8h.V0().e().r() == 0) {
                q8h.V0().e().K(1);
            }
            if (q8h.F0().b().r() == 0) {
                q8h.F0().b().K(1);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
        PreviewWatermarkSection previewWatermarkSection;
        isn n;
        boolean z;
        nwn nwn;
        super.d(i, view);
        int id = view.getId();
        int i2 = R$id.picture3d_editor_id_rotate_clip;
        boolean z2 = true;
        PhotoEditorView photoEditorView = this.c;
        if (id == i2) {
            photoEditorView.U(true);
        } else if (!(id == R$id.picture3d_editor_id_ai_repair || id == R$id.picture3d_editor_id_beauty)) {
            photoEditorView.U(false);
        }
        if (id == R$id.picture3d_editor_id_hasselblad_watermark && (n = (previewWatermarkSection = ((avh) this.g).u.f3007a).n()) != null) {
            Unit unit = null;
            if (!n.k()) {
                qlc qlc = previewWatermarkSection.e;
                if (qlc != null) {
                    if ((qlc.Q() & 4) == 4) {
                        z2 = false;
                    }
                    if (z2) {
                        String w = qlc.w();
                        Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                        if (e65.b(w, 0, 6).n()) {
                            kim.g(R$string.picture_editor_text_watermark_super_text_limit_toast);
                        } else {
                            kim.g(R$string.picture_editor_text_watermark_hasselblad_limit_toast);
                        }
                    } else {
                        kim.g(R$string.picture_editor_text_watermark_unknown_params_limit_toast);
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kim.g(R$string.picture_editor_text_watermark_hasselblad_limit_toast);
                    return;
                }
                return;
            }
            Function2<? super Boolean, ? super Boolean, Unit> function2 = previewWatermarkSection.g;
            if (function2 != null) {
                Boolean bool = Boolean.FALSE;
                function2.invoke(bool, bool);
            }
            jsn jsn = n.e;
            if (jsn != null) {
                z = jsn.g();
            } else {
                z = false;
            }
            jsn jsn2 = n.e;
            if (jsn2 != null) {
                myn myn = previewWatermarkSection.d;
                vn6 vn6 = previewWatermarkSection.b;
                if (!z) {
                    nwn nwn2 = jsn2.b;
                    if (nwn2 != null) {
                        nwn = nwn.a(nwn2, WatermarkPattern.PATTERN_FRAME, false, false, false, null, null, null, 0, 0.0d, 0.0d, 2046);
                    } else {
                        nwn = new nwn(WatermarkPattern.PATTERN_FRAME, false, false, false, (WatermarkTextSize) null, (WatermarkPosition) null, (RectF) null, 0, 0.0d, 0.0d, 2046);
                    }
                    jsn a2 = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                    yyl yyl = vn6.b.e;
                    Bitmap m = previewWatermarkSection.m();
                    if (m != null) {
                        if (!previewWatermarkSection.p("[addWatermark]", yyl, m)) {
                            kg8.K("PreviewWatermarkSection", "[addWatermark] watermark condition is inValid", null);
                        } else {
                            myn.b(m, a2, false, new rvh(previewWatermarkSection, m, yyl));
                        }
                    }
                } else {
                    Bitmap m2 = previewWatermarkSection.m();
                    if (m2 != null && previewWatermarkSection.p("[removeWatermark]", vn6.b.e, m2)) {
                        isn n2 = previewWatermarkSection.n();
                        if (n2 == null) {
                            kg8.K("PreviewWatermarkSection", "[removeWatermark] watermarkImagePack is null.", null);
                            return;
                        }
                        Bitmap bitmap = n2.d;
                        tvh tvh = new tvh(previewWatermarkSection, n2);
                        myn.getClass();
                        Intrinsics.checkNotNullParameter(m2, "srcBitmap");
                        Intrinsics.checkNotNullParameter(jsn2, "watermarkInfo");
                        myn.c(new nyn(myn, tvh, m2, jsn2, bitmap));
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void j(zd6 zd6) {
        Class<?> cls = zd6.getClass();
        cvh cvh = ((avh) this.g).u;
        cvh.getClass();
        Intrinsics.checkNotNullParameter(cls, "nextState");
        for (BasePreviewSheetSection basePreviewSheetSection : cvh.e) {
            basePreviewSheetSection.a(cls);
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kg8.e("EditorPreviewState", "clickCancel, name = Preview, this = " + this, null);
        ljk ljk = this.g;
        if (ljk == null || !ljk.z() || this.w) {
            this.f.post(new tri(this, 8));
            U();
            return;
        }
        Q(this.e, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.io6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                no6.this.U();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void o() {
        oaj oaj = null;
        if (!bc3.a()) {
            kg8.K("EditorPreviewState", "[clickDone] Click repeat !!!", null);
            return;
        }
        Iterator it = this.b.n0.d.values().iterator();
        while (true) {
            if (it.hasNext()) {
                oaj i = ((fia) it.next()).i();
                if (i != null) {
                    oaj = i;
                    break;
                }
            } else {
                break;
            }
        }
        this.h.s0(oaj, new zd6.d());
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new avh();
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        so6 so6 = new so6(this.d, this.f, this);
        this.u = so6;
        so6.A = this;
        so6.B = new tg0(this, 6);
        return so6;
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        c10 c10 = this.v;
        if (c10 != null) {
            c10.a();
        }
        v07 v07 = this.x;
        if (v07 != null) {
            if (((Boolean) v07.b.getValue()).booleanValue()) {
                Lazy lazy = v07.c;
                ((la) lazy.getValue()).getClass();
                ab abVar = ab.g;
                if (abVar.f) {
                    abVar.f2967a = null;
                    abVar.c = null;
                    abVar.d = null;
                    abVar.f = false;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new as1(abVar, null), 3, null);
                }
                ((la) lazy.getValue()).e = null;
            }
            this.x = null;
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void u() {
        OperationType operationType;
        vn6 vn6 = this.b.G;
        ewn ewn = vn6.f11337a;
        sua sua = vn6.b.f11340a;
        if (sua instanceof isn) {
            isn isn = (isn) sua;
            tyn a2 = ewn.a();
            if (a2 == null || (operationType = a2.c) == null) {
                operationType = OperationType.WATERMARK_OPERATION_NONE;
            }
            i0o.c(1, operationType.ordinal(), isn);
        }
        so6 so6 = this.u;
        Uri uri = this.b.t;
        so6.getClass();
        BuildersKt.launch(y41.f12395a, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new oo6(so6, uri, null));
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean x() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void E(boolean z) {
    }
}
