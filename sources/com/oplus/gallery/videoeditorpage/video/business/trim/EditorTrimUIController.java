package com.oplus.gallery.videoeditorpage.video.business.trim;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.bmn;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.fy6;
import com.oplus.aiunit.vision.gw6;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.v3n;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.zdd;
import com.oplus.aiunit.vision.zr6;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class EditorTrimUIController extends EditorTrackBaseUIController<Object> {
    public c A;
    public COUITextView B;
    public COUITextView C;
    public COUITextView D;
    public COUITextView E;
    public COUITextView F;
    public COUITextView G;
    public a H;
    public b O;
    public final ArrayList<by6> P = new ArrayList<>();
    public long Q = -1;
    public boolean R = false;
    public ipa z;

    /* loaded from: classes11.dex */
    public interface a {
    }

    /* loaded from: classes11.dex */
    public interface b {
    }

    /* loaded from: classes11.dex */
    public interface c {
    }

    public EditorTrimUIController(Context context, EditorControlView editorControlView, a aVar, @Nullable igm igm) {
        super(context, editorControlView, aVar, igm);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public final void A(int i, @NonNull ScrollMode scrollMode, boolean z) {
        boolean z2;
        ClipViewWrapper o;
        ClipSelectType clipSelectType;
        super.A(i, scrollMode, z);
        this.y = fy6.b(this.e.f.B(), this.P);
        if (scrollMode == ScrollMode.SCALE || scrollMode == ScrollMode.SMOOTH) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            long c2 = xmm.c((long) i);
            igm igm = this.w;
            if (igm != null && (o = igm.o(0, c2)) != null) {
                if (o.isSelected()) {
                    clipSelectType = ClipSelectType.STRONG;
                } else {
                    clipSelectType = ClipSelectType.WEAK;
                }
                this.w.I(c2, clipSelectType, false);
                if (o.getRelativeData().i instanceof ipa) {
                    this.z = (ipa) o.getRelativeData().i;
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void B(@NonNull ClipViewWrapper clipViewWrapper, long j, long j2, boolean z) {
        long j3;
        ipa ipa;
        int i;
        Long l;
        long j4;
        long j5;
        nc3 relativeData = clipViewWrapper.getRelativeData();
        if (relativeData != null && relativeData.f()) {
            ee6 ee6 = this.e;
            if (ee6 instanceof a) {
                a aVar = (a) ee6;
                int clipInTrackIndex = clipViewWrapper.getClipInTrackIndex();
                if (aVar.f3646a == 0) {
                    kg8.l("EditorTrimState", 3, "[finishClipAdjust] in onHandActionUp: getUIController is null", null);
                } else {
                    ch6 ch6 = aVar.f;
                    MeicamTimeline t = ch6.t();
                    if (t == null) {
                        kg8.l("EditorTrimState", 3, "[finishClipAdjust] in onHandActionUp: timeline is null", null);
                    } else if (t.getVideoTrack(0) != null) {
                        MeicamTimeline t2 = ch6.t();
                        if (t2 == null || t2.getVideoTrack(0) == null) {
                            kg8.o("EditorTrimState", "getCurrentClipFromIndex: iTimeline or videoTrack is null", null);
                            ipa = null;
                        } else {
                            ipa = (ipa) t2.getVideoTrack(0).O3(clipInTrackIndex);
                        }
                        if (ipa == null) {
                            kg8.l("EditorTrimState", 3, "[finishClipAdjust] in onHandActionUp: index is error:   " + clipInTrackIndex, null);
                        } else {
                            kg8.b("EditorTrimState", 3, "[finishClipAdjust] before: position = " + ch6.B() + ", duration = " + t.getDuration() + ", videoClip = " + ipa);
                            long outPoint = ipa.getOutPoint();
                            double speed = ipa.getSpeed();
                            if (z) {
                                ipa.S(ipa.E() + j, true);
                            } else {
                                ipa.x(ipa.s() + j, true);
                            }
                            List<BaseVideoFx> videoFxs = t.getVideoFxs();
                            for (int size = videoFxs.size() - 1; size >= 0; size--) {
                                BaseVideoFx baseVideoFx = videoFxs.get(size);
                                if (baseVideoFx.getInTime() + 100000 > t.getDuration()) {
                                    t.removeVideoFx(baseVideoFx);
                                }
                            }
                            t.sortCaption();
                            List<BaseCaption> captionList = t.getCaptionList();
                            if (captionList != null && captionList.size() > 0) {
                                i = 0;
                                while (i < captionList.size()) {
                                    if (captionList.get(i).getInTime() >= outPoint) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                            i = -1;
                            if (j <= 0) {
                                if (i > -1) {
                                    t.addCaptionInAndOutTime(i, (long) (((double) Math.abs(j)) / speed));
                                }
                            } else if (i > -1) {
                                t.reduceCaptionInAndOutTime(i, (long) (((double) Math.abs(j)) / speed));
                            }
                            MeicamTimeline t3 = ch6.t();
                            if (t3 != null) {
                                if (ipa.getInPoint() != 0 || z) {
                                    j4 = xmm.c(1);
                                } else {
                                    j4 = 0;
                                }
                                if (z) {
                                    j5 = ipa.getOutPoint() - j4;
                                } else {
                                    j5 = ipa.getInPoint() + j4;
                                }
                                aVar.s0(j5, false);
                                ch6.W(t3, false);
                            }
                            aVar.w.forEach(new gw6(aVar, OperatorType.ADJUST));
                            ((EditorTrimUIController) aVar.f3646a).J(ipa);
                            aVar.r0(OperationType.VIDEO_ADJUSTMENT);
                            StringBuilder sb = new StringBuilder("[finishClipAdjust] after: position = ");
                            sb.append(ch6.B());
                            sb.append(", duration = ");
                            if (t3 != null) {
                                l = Long.valueOf(t3.getDuration());
                            } else {
                                l = null;
                            }
                            sb.append(l);
                            sb.append(", videoClip = ");
                            sb.append(ipa);
                            kg8.b("EditorTrimState", 3, sb.toString());
                        }
                    }
                }
                if (relativeData.f()) {
                    j3 = j2;
                } else {
                    j3 = -1;
                }
                this.Q = j3;
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_trim_submenu_layout_landscape;
        }
        return R$layout.videoeditor_trim_submenu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void G() {
        if (this.G.isEnabled() && (((zr6) this.c).g() instanceof a)) {
            Vibrator vibrator = (Vibrator) zt4.f13129a.getSystemService("vibrator");
            if (vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createOneShot(100, -1));
            }
            this.G.performClick();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        this.R = true;
        n0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.sub_menu_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        q0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void d0(@NonNull AppUiResponder.b bVar) {
        View view;
        super.d0(bVar);
        boolean b2 = bVar.f14055a.b();
        boolean b3 = bVar.g.b();
        boolean booleanValue = bVar.h.f14056a.booleanValue();
        if (b2 && (view = this.i) != null && view.getParent() != null && !booleanValue) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.addRule(14);
            if (kw6.t(bVar) || yfj.v(this.c)) {
                Context context = this.c;
                layoutParams.width = yfj.t(context.getResources().getDisplayMetrics().widthPixels, context);
            }
            if (!b3) {
                this.i.requestLayout();
            } else if (this.j.indexOfChild(this.i) >= 0) {
                this.j.removeView(this.i);
                View inflate = this.f.inflate(C(bVar), this.j, false);
                this.i = inflate;
                this.j.addView(inflate, layoutParams);
                n0();
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void g0(ITimeline iTimeline) {
        ee6 ee6 = this.e;
        if (ee6 instanceof a) {
            ((a) ee6).V0(iTimeline);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005f  */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h0(boolean r5) {
        /*
            r4 = this;
            super.h0(r5)
            com.coui.appcompat.textview.COUITextView r5 = r4.F
            boolean r0 = com.oplus.aiunit.vision.v3n.b
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L_0x000e
            r0 = r1
            goto L_0x000f
        L_0x000e:
            r0 = r2
        L_0x000f:
            r5.setVisibility(r0)
            com.coui.appcompat.textview.COUITextView r5 = r4.C
            boolean r0 = com.oplus.aiunit.vision.v3n.c
            if (r0 == 0) goto L_0x0019
            r2 = r1
        L_0x0019:
            r5.setVisibility(r2)
            r5 = 0
            r0 = 3
            java.lang.String r2 = "EditorBaseUIController"
            com.oplus.aiunit.vision.ee6 r3 = r4.e
            if (r3 != 0) goto L_0x002a
            java.lang.String r3 = "[getCurrentTimeline] mEditorState is null"
            com.oplus.aiunit.vision.kg8.l(r2, r0, r3, r5)
            goto L_0x0033
        L_0x002a:
            com.oplus.aiunit.vision.ch6 r3 = r3.f
            if (r3 != 0) goto L_0x0035
            java.lang.String r3 = "[getCurrentTimeline] editorEngine is null"
            com.oplus.aiunit.vision.kg8.l(r2, r0, r3, r5)
        L_0x0033:
            r2 = r5
            goto L_0x0039
        L_0x0035:
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline r2 = r3.t()
        L_0x0039:
            java.lang.String r3 = "EditorTrimUIController"
            if (r2 == 0) goto L_0x005f
            com.oplus.aiunit.vision.spa r1 = r2.getVideoTrack(r1)
            if (r1 == 0) goto L_0x0059
            boolean r5 = r1.m()
            com.oplus.aiunit.vision.igm r4 = r4.w
            if (r4 == 0) goto L_0x0064
            com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout r4 = r4.b
            r4.getClass()
            com.oplus.aiunit.vision.cnm r0 = new com.oplus.aiunit.vision.cnm
            r0.<init>(r4, r5)
            r4.post(r0)
            goto L_0x0064
        L_0x0059:
            java.lang.String r4 = "[resume] iVideoTrack is null"
            com.oplus.aiunit.vision.kg8.l(r3, r0, r4, r5)
            goto L_0x0064
        L_0x005f:
            java.lang.String r4 = "[resume] timeline is null"
            com.oplus.aiunit.vision.kg8.l(r3, r0, r4, r5)
        L_0x0064:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.trim.EditorTrimUIController.h0(boolean):void");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void k(long j) {
        boolean z;
        d6a d6a;
        igm igm = this.w;
        if (igm != null) {
            nc3 l = igm.l(0, j);
            if (!(l == null || (d6a = l.i) == null || !(d6a instanceof ipa))) {
                this.z = (ipa) d6a;
            }
            p0(j);
            boolean z2 = this.R;
            ee6 ee6 = this.e;
            if (z2) {
                Object obj = ee6.k;
                boolean z3 = true;
                if (obj == null || !(obj instanceof String) || obj != "CLIP_STRONG_STATE_FLAG") {
                    z = false;
                } else {
                    z = true;
                }
                igm igm2 = this.w;
                if (igm2 == null || l == null) {
                    z3 = false;
                }
                if (z && z3) {
                    igm2.F(l, ClipSelectType.STRONG);
                }
                this.R = false;
            }
            ArrayList<by6> arrayList = this.P;
            arrayList.add(new by6(0, ee6.f.C()));
            this.y = fy6.b(ee6.f.B(), arrayList);
            igm igm3 = this.w;
            if (igm3 != null) {
                long j2 = this.Q;
                if (j2 != -1) {
                    igm3.u(j2);
                    this.Q = -1;
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void l(@Nullable ClipViewWrapper clipViewWrapper, @NonNull ClipSelectType clipSelectType) {
        long j;
        ClipSelectType clipSelectType2;
        boolean z;
        boolean z2;
        if (clipViewWrapper == null) {
            kg8.l("EditorTrimUIController", 3, "[onClipSelect] clipViewWrapper is null", null);
            return;
        }
        nc3 relativeData = clipViewWrapper.getRelativeData();
        if (relativeData == null) {
            kg8.l("EditorTrimUIController", 3, "[onClipSelect] clip is null", null);
        } else if (this.w == null) {
            kg8.l("EditorTrimUIController", 3, "[onClipSelect] timelineViewModel is null", null);
        } else if (clipViewWrapper.getClipViewDraw() instanceof zdd) {
            ((a) this.O).c.getEditorStateManager().e(R$id.id_editor_preview_music);
        } else if (clipViewWrapper.getRelativeData().h == 4) {
            ((a) this.O).c.getEditorStateManager().e(R$id.id_editor_preview_caption);
        } else if (!relativeData.f()) {
            kg8.l("EditorTrimUIController", 3, "[onClipSelect] clip is not video", null);
        } else {
            this.z = (ipa) relativeData.i;
            ee6 ee6 = this.e;
            long B = ee6.f.B();
            long c2 = xmm.c(1);
            long j2 = relativeData.e;
            if (B < j2) {
                j = j2 + c2;
            } else {
                j = B;
            }
            if (B > relativeData.h()) {
                j = relativeData.h() - c2;
            }
            if (j != B) {
                ee6.s0(j, false);
            }
            p0(B);
            if (clipSelectType == ClipSelectType.NONE) {
                clipSelectType2 = ClipSelectType.WEAK;
            } else {
                clipSelectType2 = clipSelectType;
            }
            if (ee6.c.getEditorStateManager().d() instanceof com.oplus.gallery.videoeditorpage.video.business.cover.c) {
                if (clipSelectType == ClipSelectType.STRONG) {
                    clipSelectType = ClipSelectType.WEAK;
                }
                clipSelectType2 = clipSelectType;
            }
            if (((zr6) this.c).g() instanceof com.oplus.gallery.videoeditorpage.video.business.transition.b) {
                if (((zr6) this.c).g() instanceof com.oplus.gallery.videoeditorpage.video.business.transition.b) {
                    com.oplus.gallery.videoeditorpage.video.business.transition.b bVar = (com.oplus.gallery.videoeditorpage.video.business.transition.b) ((zr6) this.c).g();
                    boolean z3 = true;
                    if (!(bVar.D0() == 1 || this.l == null)) {
                        int i = relativeData.b;
                        if (i == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i >= bVar.D0() - 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int layoutScrollX = this.l.getLayoutScrollX();
                        long h = relativeData.h();
                        long j3 = relativeData.e;
                        int f = (int) xmm.f(((h - j3) / 2) + j3);
                        if (!z && (z2 || layoutScrollX <= f)) {
                            z3 = false;
                        }
                        o0(relativeData.b, z3);
                    }
                }
                this.w.I(relativeData.e, clipSelectType2, false);
                return;
            }
            this.w.C(relativeData.f7530a, relativeData.b, clipSelectType2);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.rae
    public final void n(int i, boolean z) {
        igm igm = this.w;
        if (igm == null) {
            kg8.l("EditorTrimUIController", 3, "[selectClip] timelineViewModel is null", null);
            return;
        }
        if (z) {
            i++;
            z = false;
        }
        nc3 k = igm.k(0, i);
        if (k != null) {
            this.w.I(k.e, ClipSelectType.WEAK, false);
            this.z = (ipa) k.i;
        }
        o0(i, z);
    }

    public final void n0() {
        int i;
        COUITextView cOUITextView = (COUITextView) this.j.findViewById(R$id.videoeditor_trim_segment);
        this.B = cOUITextView;
        cOUITextView.setOnClickListener(this);
        COUITextView cOUITextView2 = (COUITextView) this.j.findViewById(R$id.videoeditor_trim_replace);
        this.C = cOUITextView2;
        cOUITextView2.setOnClickListener(this);
        COUITextView cOUITextView3 = (COUITextView) this.j.findViewById(R$id.videoeditor_trim_delete);
        this.D = cOUITextView3;
        cOUITextView3.setOnClickListener(this);
        COUITextView cOUITextView4 = (COUITextView) this.j.findViewById(R$id.videoeditor_trim_crop);
        this.E = cOUITextView4;
        cOUITextView4.setOnClickListener(this);
        COUITextView cOUITextView5 = (COUITextView) this.j.findViewById(R$id.videoeditor_trim_speed);
        this.F = cOUITextView5;
        cOUITextView5.setOnClickListener(this);
        COUITextView cOUITextView6 = (COUITextView) this.j.findViewById(R$id.videoeditor_trim_sort);
        this.G = cOUITextView6;
        cOUITextView6.setOnClickListener(this);
        q0();
        COUITextView cOUITextView7 = this.F;
        int i2 = 0;
        if (v3n.b) {
            i = 0;
        } else {
            i = 8;
        }
        cOUITextView7.setVisibility(i);
        COUITextView cOUITextView8 = this.C;
        if (!v3n.c) {
            i2 = 8;
        }
        cOUITextView8.setVisibility(i2);
    }

    public final void o0(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        String str;
        ee6 ee6 = this.e;
        if (ee6 == null) {
            kg8.l("EditorTrimUIController", 3, "[onTransitionIconClick] mEditorState is null", null);
            return;
        }
        ch6 ch6 = ee6.f;
        if (ch6 == null) {
            kg8.l("EditorTrimUIController", 3, "[onTransitionIconClick] editorEngine is null", null);
        } else if (ch6.t() == null) {
            kg8.l("EditorTrimUIController", 3, "[onTransitionIconClick] timeline is null", null);
        } else {
            boolean z3 = false;
            spa videoTrack = ch6.t().getVideoTrack(0);
            if (videoTrack == null) {
                kg8.l("EditorTrimUIController", 3, "[onTransitionIconClick] videoTrack is null", null);
                return;
            }
            if (z) {
                i2 = i;
            } else {
                i2 = i - 1;
            }
            d6a O3 = videoTrack.O3(i2);
            if (z) {
                i3 = i + 1;
            } else {
                i3 = i;
            }
            d6a O32 = videoTrack.O3(i3);
            if (O3 == null || O3.getDuration() >= 1000000) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (O32 != null && O32.getDuration() < 1000000) {
                z3 = true;
            }
            if (z2 || z3) {
                kim.g(R$string.videoeditor_transition_video_clip_too_short);
                kg8.l("EditorTrimUIController", 3, "[onTransitionIconClick] Video too short. Transition effect cannot be added", null);
                return;
            }
            c cVar = this.A;
            if (cVar != null) {
                a aVar = (a) cVar;
                StringBuilder sb = new StringBuilder("[onTransitionClick] clipIndex ");
                sb.append(i);
                String str2 = "right";
                if (z) {
                    str = str2;
                } else {
                    str = "left";
                }
                sb.append(str);
                sb.append(" is clicked");
                kg8.b("EditorTrimState", 3, sb.toString());
                if (hel.b()) {
                    StringBuilder sb2 = new StringBuilder("[onTransitionClick] isDoubleClick, clipIndex = ");
                    sb2.append(i);
                    if (!z) {
                        str2 = "left";
                    }
                    sb2.append(str2);
                    kg8.G(3, "EditorTrimState", sb2.toString());
                } else {
                    EditorControlView editorControlView = aVar.c;
                    ee6 d = editorControlView.getEditorStateManager().d();
                    if (d instanceof com.oplus.gallery.videoeditorpage.video.business.transition.b) {
                        aVar.x = true;
                        ((com.oplus.gallery.videoeditorpage.video.business.transition.b) d).d1(i, z);
                    } else {
                        com.oplus.gallery.videoeditorpage.video.business.transition.b bVar = new com.oplus.gallery.videoeditorpage.video.business.transition.b(aVar.b, aVar.c, i, z, aVar.q);
                        aVar.x = true;
                        editorControlView.getEditorStateManager().a(bVar);
                    }
                }
            }
            igm igm = this.w;
            if (igm != null) {
                igm.H(i, z);
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public final void onBegin() {
        super.onBegin();
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0356  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x03ad  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x03f5  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x04c4  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0512  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0530  */
    /* JADX WARNING: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ef A[Catch: all -> 0x0139, TryCatch #1 {all -> 0x0139, blocks: (B:28:0x00ce, B:30:0x00df, B:35:0x00ef, B:37:0x00fb, B:39:0x0103), top: B:249:0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x018c  */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, android.view.View.OnClickListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.view.View r50) {
        /*
        // Method dump skipped, instructions count: 1763
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.trim.EditorTrimUIController.onClick(android.view.View):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x007a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p0(long r12) {
        /*
            r11 = this;
            com.oplus.aiunit.vision.ipa r0 = r11.z
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0008
            r3 = r1
            goto L_0x0009
        L_0x0008:
            r3 = r2
        L_0x0009:
            com.oplus.aiunit.vision.ee6 r4 = r11.e
            boolean r5 = r4 instanceof com.oplus.gallery.videoeditorpage.video.business.trim.a
            if (r5 == 0) goto L_0x009a
            r5 = 0
            java.lang.String r6 = "EditorTrimUIController"
            if (r0 != 0) goto L_0x001b
            r12 = 3
            java.lang.String r13 = "[isEnableSegmentFromPosition] currentClip == null"
            com.oplus.aiunit.vision.kg8.l(r6, r12, r13, r5)
            goto L_0x004c
        L_0x001b:
            long r7 = r0.getOutPoint()
            long r9 = r0.getInPoint()
            long r7 = r7 - r9
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x0035
            com.coui.appcompat.textview.COUITextView r12 = r11.B
            if (r12 == 0) goto L_0x004c
            boolean r12 = r12.isEnabled()
            if (r12 == 0) goto L_0x004c
            goto L_0x004a
        L_0x0035:
            long r7 = r0.getInPoint()
            r9 = 100000(0x186a0, double:4.94066E-319)
            long r7 = r7 + r9
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r7 > 0) goto L_0x004c
            long r12 = r12 + r9
            long r7 = r0.getOutPoint()
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r12 >= 0) goto L_0x004c
        L_0x004a:
            r12 = r1
            goto L_0x004d
        L_0x004c:
            r12 = r2
        L_0x004d:
            com.coui.appcompat.textview.COUITextView r13 = r11.B
            if (r13 == 0) goto L_0x0054
            r13.setEnabled(r12)
        L_0x0054:
            com.coui.appcompat.textview.COUITextView r12 = r11.C
            if (r12 == 0) goto L_0x005b
            r12.setEnabled(r3)
        L_0x005b:
            com.oplus.aiunit.vision.ch6 r12 = r4.f
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline r12 = r12.t()
            com.oplus.aiunit.vision.spa r12 = r12.getVideoTrack(r2)
            if (r12 != 0) goto L_0x006d
            java.lang.String r12 = "isEnabledDeleteAndSort: current track is invalid!"
            com.oplus.aiunit.vision.kg8.o(r6, r12, r5)
            goto L_0x0073
        L_0x006d:
            int r12 = r12.Q()
            if (r12 <= r1) goto L_0x0075
        L_0x0073:
            r12 = r1
            goto L_0x0076
        L_0x0075:
            r12 = r2
        L_0x0076:
            com.oplus.aiunit.vision.ipa r13 = r11.z
            if (r13 == 0) goto L_0x007d
            if (r12 == 0) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            r1 = r2
        L_0x007e:
            com.coui.appcompat.textview.COUITextView r13 = r11.D
            if (r13 == 0) goto L_0x0085
            r13.setEnabled(r1)
        L_0x0085:
            com.coui.appcompat.textview.COUITextView r13 = r11.G
            if (r13 == 0) goto L_0x008c
            r13.setEnabled(r12)
        L_0x008c:
            com.coui.appcompat.textview.COUITextView r12 = r11.E
            if (r12 == 0) goto L_0x0093
            r12.setEnabled(r3)
        L_0x0093:
            com.coui.appcompat.textview.COUITextView r11 = r11.F
            if (r11 == 0) goto L_0x009a
            r11.setEnabled(r3)
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.trim.EditorTrimUIController.p0(long):void");
    }

    public final void q0() {
        int S = S();
        COUITextView cOUITextView = this.B;
        if (cOUITextView == null || this.C == null || this.D == null || this.E == null || this.F == null) {
            kg8.l("EditorTrimUIController", 3, "[updateMenuMargin] menuLayout is null", null);
            return;
        }
        bmn.a(S, cOUITextView);
        bmn.a(S, this.C);
        bmn.a(S, this.D);
        bmn.a(S, this.E);
        bmn.a(S, this.F);
        COUITextView cOUITextView2 = this.G;
        if (cOUITextView2 != null) {
            bmn.a(S, cOUITextView2);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.rae
    public final boolean x() {
        ee6 ee6 = this.e;
        if (ee6 instanceof a) {
            a aVar = (a) ee6;
            if (aVar.f3646a != 0) {
                Context context = aVar.b;
                if (context instanceof EditorActivity) {
                    ((EditorActivity) context).t0(null);
                }
            }
        }
        igm igm = this.w;
        if (igm == null) {
            return true;
        }
        l(igm.s(0), ClipSelectType.WEAK);
        return true;
    }
}
