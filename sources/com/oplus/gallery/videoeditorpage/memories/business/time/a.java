package com.oplus.gallery.videoeditorpage.memories.business.time;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ae6;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cu6;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kpa;
import com.oplus.aiunit.vision.ml6;
import com.oplus.aiunit.vision.mu8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.yge;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.business.time.TimeSetPickerView;
import com.oplus.gallery.videoeditorpage.memories.business.time.a;
import com.oplus.gallery.videoeditorpage.memories.ui.BottomActionBar;

/* compiled from: EditorTimeSetUIController.java */
/* loaded from: classes11.dex */
public final class a extends ml6 {
    public static final int d0 = R$layout.videoeditor_memories_frame_timeset_layout_landscape;
    public static final int e0 = R$layout.videoeditor_memories_frame_timeset_layout;
    public TimeSetPickerView Z;
    public View a0;
    public boolean b0;
    public final C1028a c0 = new C1028a();

    /* compiled from: EditorTimeSetUIController.java */
    /* renamed from: com.oplus.gallery.videoeditorpage.memories.business.time.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public class C1028a implements TimeSetPickerView.b {
        public C1028a() {
        }
    }

    public a(Context context, ControlBarView controlBarView, ae6 ae6) {
        super(context, controlBarView, ae6);
    }

    @Override // com.oplus.aiunit.vision.ml6, com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        if (l(bVar)) {
            return d0;
        }
        return e0;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int b() {
        return R$layout.videoeditor_memories_editor_sub_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int d() {
        return R$layout.videoeditor_memories_editor_timeset_menu_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int g() {
        return R$string.videoeditor_text_preview_editor_timeset;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void h(boolean z) {
        super.h(true);
        this.b0 = false;
    }

    @Override // com.oplus.aiunit.vision.ml6, com.oplus.aiunit.vision.te6
    public final void j(boolean z) {
        super.j(z);
        this.b0 = false;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final boolean l(AppUiResponder.b bVar) {
        if (ogj.q(bVar.b.f14056a.intValue()) <= 540) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void p() {
        k();
        this.b0 = true;
        BottomActionBar bottomActionBar = this.q;
        if (bottomActionBar == null) {
            bottomActionBar = null;
        }
        if (bottomActionBar != null) {
            bottomActionBar.setActionImageDoneEnable(false);
        }
        TimeSetPickerView timeSetPickerView = (TimeSetPickerView) this.e.findViewById(R$id.timeset_picker);
        this.Z = timeSetPickerView;
        timeSetPickerView.setOnDataChangeListener(this.c0);
        TimeSetPickerView timeSetPickerView2 = this.Z;
        ae6 ae6 = this.g;
        kpa kpa = ae6.c;
        pqc pqc = ((mu8) kpa).f7335a.c;
        long minTotalTime = pqc.c.getMinTotalTime();
        pqc.d.getClass();
        long j = minTotalTime / 1000;
        db1.a("getThemeMinTotalTime time = ", j, "MeicamThemeHelper", null);
        int Y0 = (int) ((mu8) kpa).Y0();
        timeSetPickerView2.getClass();
        int i = ((int) j) / 1000;
        int max = Math.max(i, 6);
        timeSetPickerView2.f = max;
        timeSetPickerView2.f = Math.min(90, max);
        int t0 = ((int) ((mu8) ae6.c).t0()) / 1000;
        int min = Math.min(t0, 90);
        timeSetPickerView2.g = min;
        timeSetPickerView2.g = Math.max(timeSetPickerView2.f, min);
        StringBuilder a2 = bl2.a("setTotalTime maxTime = ", t0, ", minTime = ", i, ", mMinTotalTime = ");
        a2.append(timeSetPickerView2.f);
        a2.append(", mMaxTotalTime = ");
        kg8.e("TimeSetPickerView", yge.a(a2, timeSetPickerView2.g, ", curTime = ", Y0), null);
        timeSetPickerView2.d.setMaxValue(timeSetPickerView2.g / 60);
        int i2 = timeSetPickerView2.g;
        if (i2 < 60) {
            timeSetPickerView2.e.setMaxValue(i2);
        }
        timeSetPickerView2.b(Y0 / 1000);
        this.a0 = this.e.findViewById(R$id.videoeditor_hightlight_background);
        super.p();
    }

    @Override // com.oplus.aiunit.vision.ml6
    public final void s(int i, @NonNull ViewGroup viewGroup, @NonNull AppUiResponder.b bVar, @NonNull BaseActivity baseActivity) {
        t(viewGroup, bVar, baseActivity, false);
    }

    @Override // com.oplus.aiunit.vision.ml6
    public final void v(int i, ViewGroup viewGroup, AppUiResponder.b bVar, BaseActivity baseActivity) {
        View timeSeekBar = ((ControlBarView) this.i).getTimeSeekBar();
        if (timeSeekBar != null) {
            timeSeekBar.post(new Runnable(baseActivity, bVar, timeSeekBar) { // from class: com.oplus.aiunit.vision.bu6
                public final /* synthetic */ BaseActivity b;
                public final /* synthetic */ AppUiResponder.b c;
                public final /* synthetic */ View d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = a.this;
                    aVar.getClass();
                    BaseActivity baseActivity2 = this.b;
                    if (baseActivity2.isFinishing() || baseActivity2.isDestroyed()) {
                        kg8.e("EditorTimeSetUIController", "adaptTimeSeekBarContainer, UI controller has been destroyed, cancel perform post runnable", null);
                        return;
                    }
                    AppUiResponder.b bVar2 = this.c;
                    aVar.x(baseActivity2, bVar2);
                    boolean z = false;
                    int a2 = ogj.a(ydn.g(ogj.q(bVar2.f14055a.f14056a.intValue()))) - baseActivity2.F(false);
                    int i2 = R$id.time_seek_bar_content;
                    View view = this.d;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(i2);
                    if (!(linearLayout == null || linearLayout.getLayoutParams() == null)) {
                        linearLayout.getLayoutParams().width = a2;
                    }
                    view.setPadding(ydn.f12519a, 0, ydn.b, 0);
                    int intValue = ((Number) aVar.G.getValue()).intValue();
                    int z2 = aVar.z();
                    int dimensionPixelOffset = baseActivity2.getResources().getDimensionPixelOffset(R$dimen.memories_editor_timeset_menu_layout_height_landscape);
                    if (!aVar.l(bVar2)) {
                        dimensionPixelOffset = aVar.y();
                    }
                    int i3 = z2 + dimensionPixelOffset;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                    if (!(i3 == layoutParams.bottomMargin && intValue == layoutParams.height)) {
                        z = true;
                    }
                    if (z) {
                        layoutParams.width = -1;
                        layoutParams.height = intValue;
                        layoutParams.bottomMargin = i3;
                        layoutParams.gravity = 81;
                    }
                    if (z) {
                        view.requestLayout();
                    }
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.ml6
    public final void w(@NonNull ViewGroup viewGroup, @NonNull AppUiResponder.b bVar, @NonNull BaseActivity baseActivity) {
        this.a0.post(new cu6(0, this, baseActivity, bVar));
    }
}
