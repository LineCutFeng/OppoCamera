package com.oplus.gallery.videoeditorpage.video.business.music.beat;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.textview.COUITextView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.j1k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pm6;
import com.oplus.aiunit.vision.qm6;
import com.oplus.aiunit.vision.rm6;
import com.oplus.aiunit.vision.slk;
import com.oplus.aiunit.vision.t3a;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.tlk;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.InternalWaveformView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicTrackMenuBeatLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.BottomActionBar;
import com.oplus.gallery.videoeditorpage.widget.CustomHorizontalScrollView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* compiled from: EditorMusicTrackBeatUIController.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", "Lcom/oplus/gallery/videoeditorpage/widget/CustomHorizontalScrollView$a;", com.baidu.mapauto.auth.net.a.b, "b", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorMusicTrackBeatUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorMusicTrackBeatUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,453:1\n1#2:454\n46#3,3:455\n46#3,3:458\n*S KotlinDebug\n*F\n+ 1 EditorMusicTrackBeatUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatUIController\n*L\n307#1:455,3\n347#1:458,3\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorMusicTrackBeatUIController extends EditorTrackBaseUIController<Object> implements CustomHorizontalScrollView.a {
    public final Lazy A;
    public a C;
    public b E;
    public boolean F;
    public t3a H;
    public VideoeditorMusicTrackMenuBeatLayoutBinding O;
    public final Lazy z;
    public final int B = this.c.getResources().getDimensionPixelSize(R$dimen.text_size_11_43);
    public final Lazy D = LazyKt.lazy(new pm6(this));
    public boolean G = true;

    /* compiled from: EditorMusicTrackBeatUIController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void B(int i, boolean z);

        void k(long j);

        void n(long j);
    }

    /* compiled from: EditorMusicTrackBeatUIController.kt */
    /* loaded from: classes11.dex */
    public interface b {
        void p(long j);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorMusicTrackBeatUIController(Context context, EditorControlView editorControlView, du6 du6) {
        super(context, editorControlView, du6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(du6, "state");
        this.z = LazyKt.lazy(new qm6(this, context));
        this.A = LazyKt.lazy(new rm6(context));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.videoeditor_music_track_menu_beat_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void L() {
        ImageView imageView = this.n;
        if (imageView != null) {
            cz0.c(imageView, false, true);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        Resources resources;
        CustomHorizontalScrollView customHorizontalScrollView;
        ImageView imageView;
        super.O();
        View view = this.i;
        int i = R$id.edit_waveform_view;
        InternalWaveformView internalWaveformView = (InternalWaveformView) ViewBindings.findChildViewById(view, i);
        if (internalWaveformView != null) {
            i = R$id.editor_add_point;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R$id.editor_add_point_txt;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                if (appCompatTextView != null) {
                    i = R$id.editor_beat_subLinearLayout;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R$id.editor_music_beat_waveform_view;
                        CustomHorizontalScrollView customHorizontalScrollView2 = (CustomHorizontalScrollView) ViewBindings.findChildViewById(view, i);
                        if (customHorizontalScrollView2 != null) {
                            i = R$id.editor_timeline_center_line;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView != null) {
                                i = R$id.iv_beat_operation_bg;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R$id.tl_top;
                                    if (((RelativeLayout) ViewBindings.findChildViewById(view, i)) != null) {
                                        this.O = new VideoeditorMusicTrackMenuBeatLayoutBinding((ConstraintLayout) view, internalWaveformView, imageView2, appCompatTextView, linearLayout, customHorizontalScrollView2, appCompatImageView, imageView3);
                                        customHorizontalScrollView2.setOnCustomScrollViewListener(this);
                                        Context context = this.c;
                                        if (context != null && (resources = context.getResources()) != null) {
                                            COUITextView titleView = this.g.getTitleView();
                                            ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
                                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                                            layoutParams2.height = resources.getDimensionPixelSize(R$dimen.dp_32);
                                            layoutParams2.width = resources.getDimensionPixelSize(R$dimen.dp_66);
                                            titleView.setBackground((MaterialShapeDrawable) this.z.getValue());
                                            titleView.setTextColor((ColorStateList) this.A.getValue());
                                            titleView.setTextSize(0, (float) this.B);
                                            VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = this.O;
                                            if (!(videoeditorMusicTrackMenuBeatLayoutBinding == null || (imageView = videoeditorMusicTrackMenuBeatLayoutBinding.h) == null)) {
                                                imageView.setOnClickListener(new j1k(this, 1));
                                            }
                                            VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding2 = this.O;
                                            if (!(videoeditorMusicTrackMenuBeatLayoutBinding2 == null || (customHorizontalScrollView = videoeditorMusicTrackMenuBeatLayoutBinding2.f) == null)) {
                                                customHorizontalScrollView.setOnTouchListener(new View.OnTouchListener(customHorizontalScrollView) { // from class: com.oplus.aiunit.vision.mm6
                                                    public final /* synthetic */ CustomHorizontalScrollView b;

                                                    {
                                                        this.b = r2;
                                                    }

                                                    @Override // android.view.View.OnTouchListener
                                                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                                        EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = EditorMusicTrackBeatUIController.this;
                                                        Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController, "this$0");
                                                        CustomHorizontalScrollView customHorizontalScrollView3 = this.b;
                                                        Intrinsics.checkNotNullParameter(customHorizontalScrollView3, "$waveformView");
                                                        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                                                        editorMusicTrackBeatUIController.F = true;
                                                        if (motionEvent.getAction() == 0) {
                                                            customHorizontalScrollView3.fling(0);
                                                        }
                                                        return false;
                                                    }
                                                });
                                            }
                                            this.g.getTitleView().setOnClickListener(new slk(this, 2));
                                            ImageView imageView4 = this.n;
                                            if (imageView4 != null) {
                                                imageView4.setOnClickListener(new tlk(this, 3));
                                                imageView4.setEnabled(false);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        AppCompatImageView appCompatImageView;
        super.P();
        VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = this.O;
        if (videoeditorMusicTrackMenuBeatLayoutBinding != null && (appCompatImageView = videoeditorMusicTrackMenuBeatLayoutBinding.g) != null) {
            appCompatImageView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.D.getValue());
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_music_auto_beat;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean U() {
        return true;
    }

    public final void n0(int i) {
        Lazy lazy = this.z;
        if (i == 0) {
            VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = this.O;
            if (videoeditorMusicTrackMenuBeatLayoutBinding != null) {
                videoeditorMusicTrackMenuBeatLayoutBinding.c.setImageResource(R$drawable.ic_beat_add_point_svg);
                videoeditorMusicTrackMenuBeatLayoutBinding.d.setText(this.c.getString(R$string.videoeditor_add));
            }
            this.G = true;
            BottomActionBar bottomActionBar = this.g;
            if (bottomActionBar != null) {
                bottomActionBar.getTitleView().setSelected(false);
                ((MaterialShapeDrawable) lazy.getValue()).setFillColor(ColorStateList.valueOf(ContextCompat.getColor(this.c, R$color.videoeditor_color_333333)));
            }
        } else if ((i == 1 || i == 2) && this.g != null) {
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            ((MaterialShapeDrawable) lazy.getValue()).setFillColor(ColorStateList.valueOf(e0m.b(context)));
            this.g.getTitleView().setSelected(true);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.CustomHorizontalScrollView.a
    public final void o(int i, Object obj) {
        Unit unit;
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(obj, "o");
        kg8.l("EditorMusicTrackBeatUIController", 3, "[onCustomScrollChanged]: x= " + i, null);
        VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = this.O;
        if (videoeditorMusicTrackMenuBeatLayoutBinding != null) {
            InternalWaveformView internalWaveformView = videoeditorMusicTrackMenuBeatLayoutBinding.b;
            int round = Math.round(((float) internalWaveformView.getSelectBeatDiameter()) / 2.0f);
            Integer valueOf = Integer.valueOf(internalWaveformView.getWidth() - round);
            if (valueOf.intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                i2 = valueOf.intValue();
            } else {
                i2 = i;
            }
            int coerceIn = RangesKt.coerceIn(i, round, i2);
            if (coerceIn != i) {
                videoeditorMusicTrackMenuBeatLayoutBinding.f.scrollTo(coerceIn, 0);
            }
            if (ResourceUtils.e(this.c)) {
                i = (internalWaveformView.getWidth() - coerceIn) - round;
            } else {
                i = coerceIn - round;
            }
        }
        t3a t3a = this.H;
        if (t3a != null) {
            if (this.F) {
                xmm xmm = xmm.f12190a;
                long j = (long) i;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                xmm.getClass();
                long d = xmm.d(j, context);
                long inPoint = t3a.getInPoint() + d;
                q0(inPoint);
                b bVar = this.E;
                if (bVar != null) {
                    bVar.p(inPoint);
                }
                StringBuilder a2 = gq.a("[onCustomScrollChanged]: innerPostion= ", d, " , target= ");
                a2.append(inPoint);
                kg8.b("EditorMusicTrackBeatUIController", 3, a2.toString());
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("EditorMusicTrackBeatUIController", 3, "[onCustomScrollChanged]: audio clip is null", null);
        }
    }

    public final void o0(int i, ArrayList<Long> arrayList) {
        ArrayList<Long> arrayList2;
        InternalWaveformView internalWaveformView;
        n0(i);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("setBeatType,beatType=%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        kg8.b("EditorMusicTrackBeatUIController", 3, format);
        VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = this.O;
        if (!(videoeditorMusicTrackMenuBeatLayoutBinding == null || (internalWaveformView = videoeditorMusicTrackMenuBeatLayoutBinding.b) == null)) {
            internalWaveformView.C = arrayList;
            internalWaveformView.invalidate();
        }
        ImageView imageView = this.n;
        if (imageView != null) {
            t3a t3a = this.H;
            if (t3a != null) {
                arrayList2 = t3a.l0();
            } else {
                arrayList2 = null;
            }
            imageView.setEnabled(!t65.b(arrayList2));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p0(long r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.t3a r0 = r7.H
            r1 = 3
            java.lang.String r2 = "EditorMusicTrackBeatUIController"
            r3 = 0
            if (r0 == 0) goto L_0x0056
            java.lang.String r4 = "[setScrollViewScrollTo]: currentPosition ="
            com.oplus.aiunit.vision.vp1.d(r4, r8, r2, r1)
            r7.q0(r8)
            com.oplus.aiunit.vision.xmm r4 = com.oplus.aiunit.vision.xmm.f12190a
            long r5 = r0.getInPoint()
            long r8 = r8 - r5
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x001c
            goto L_0x0022
        L_0x001c:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L_0x0022:
            r4.getClass()
            long r8 = com.oplus.aiunit.vision.xmm.g(r8, r0)
            int r8 = (int) r8
            com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicTrackMenuBeatLayoutBinding r9 = r7.O
            if (r9 == 0) goto L_0x0056
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.InternalWaveformView r0 = r9.b
            int r4 = r0.getSelectBeatDiameter()
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r4 = java.lang.Math.round(r4)
            android.content.Context r7 = r7.c
            boolean r7 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.e(r7)
            if (r7 == 0) goto L_0x004b
            int r7 = r0.getWidth()
            int r7 = r7 - r8
            int r7 = r7 - r4
            goto L_0x004d
        L_0x004b:
            int r7 = r8 + r4
        L_0x004d:
            com.oplus.gallery.videoeditorpage.widget.CustomHorizontalScrollView r8 = r9.f
            r9 = 0
            r8.scrollTo(r7, r9)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L_0x0057
        L_0x0056:
            r7 = r3
        L_0x0057:
            if (r7 != 0) goto L_0x005e
            java.lang.String r7 = "setScrollViewScrollTo: audio clip is null"
            com.oplus.aiunit.vision.kg8.l(r2, r1, r7, r3)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController.p0(long):void");
    }

    public final void q0(long j) {
        boolean z;
        VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = this.O;
        if (videoeditorMusicTrackMenuBeatLayoutBinding != null) {
            videoeditorMusicTrackMenuBeatLayoutBinding.b.setCurPoint(j);
            t3a t3a = this.H;
            if (t3a != null) {
                kg8.b("EditorMusicTrackBeatUIController", 3, "initWaveform: beat=" + t3a.l0() + ' ');
                VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding2 = this.O;
                if (videoeditorMusicTrackMenuBeatLayoutBinding2 != null) {
                    videoeditorMusicTrackMenuBeatLayoutBinding2.c.setImageResource(R$drawable.ic_beat_add_point_svg);
                    videoeditorMusicTrackMenuBeatLayoutBinding2.d.setText(this.c.getString(R$string.videoeditor_add));
                }
                this.G = true;
                ArrayList<Long> l0 = t3a.l0();
                if (l0 == null) {
                    kg8.K("EditorMusicTrackBeatUIController", "getOrLog: [updateCurPoint], curUsedBeatArray is null.", null);
                    l0 = null;
                }
                if (l0 != null) {
                    Iterator<Long> it = l0.iterator();
                    while (it.hasNext()) {
                        Long next = it.next();
                        Intrinsics.checkNotNull(next);
                        if (next.longValue() <= t3a.E()) {
                            long longValue = next.longValue() + 100000;
                            long s = t3a.s() + (j - t3a.getInPoint());
                            if (next.longValue() - 100000 > s || s > longValue) {
                                z = false;
                                continue;
                            } else {
                                z = true;
                                continue;
                            }
                            if (z) {
                                videoeditorMusicTrackMenuBeatLayoutBinding.d.setText(this.c.getString(R$string.videoeditor_delete));
                                videoeditorMusicTrackMenuBeatLayoutBinding.c.setImageResource(R$drawable.ic_beat_delete_point_svg);
                                this.G = false;
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }
}
