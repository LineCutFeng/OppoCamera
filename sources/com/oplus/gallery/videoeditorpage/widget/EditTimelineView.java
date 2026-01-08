package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cnj;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.gf2;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tj4;
import com.oplus.aiunit.vision.uj3;
import com.oplus.aiunit.vision.x63;
import com.oplus.aiunit.vision.x7i;
import com.oplus.aiunit.vision.y76;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$styleable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.engine.ui.EditTimelineRecyclerView;
import com.oplus.gallery.videoeditorpage.abilities.engine.ui.EditTimelineSpanView;
import com.oplus.gallery.videoeditorpage.abilities.engine.ui.MultiThumbnailSequenceView;
import com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverAdapter;
import com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverWithTailAdapter;
import com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeTransitionAdapter;
import com.oplus.gallery.videoeditorpage.video.business.track.view.EditTimelineTrailView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.PipSelector;
import com.oplus.gallery.videoeditorpage.video.business.track.view.PipSelectorTab;
import com.videoeditor.requestconverter.data.Constant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class EditTimelineView extends RelativeLayout {
    public static final /* synthetic */ int e0 = 0;
    public EditorTimeCoverAdapter A;
    public EditTimelineTrailView B;
    public PipSelector C;
    public EditorTimeTransitionAdapter D;
    public int E;
    public int H;
    public int O;
    public int P;
    public TextView Q;
    public int R;
    public StringBuilder S;
    public View T;
    public boolean U;
    public int V;
    public ipa b0;
    public int c;
    public int c0;
    public double d;
    public long d0;
    public RelativeLayout e;
    public LinearLayout f;
    public MultiThumbnailSequenceView g;
    public ITimeline j;
    public long m;
    public EditTimelineSpanView n;
    public int o;
    public e p;
    public float s;
    public Button x;
    public EditTimelineRecyclerView y;
    public EditTimelineRecyclerView z;

    /* renamed from: a  reason: collision with root package name */
    public final a f15876a = new a();
    public final int b = ogj.g / 2;
    public boolean k = false;
    public boolean l = false;
    public ArrayList<MultiThumbnailSequenceView.i> q = new ArrayList<>();
    public final ArrayList r = new ArrayList();
    public boolean t = false;
    public int u = 0;
    public long v = 0;
    public boolean w = false;
    public int F = 0;
    public boolean G = false;
    public boolean W = false;
    public final Handler a0 = new Handler();
    public final int h = getResources().getDimensionPixelSize(R$dimen.engine_edit_timeline_view_hand_width);
    public final int i = getResources().getDimensionPixelSize(R$dimen.edit_timeline_preview_cut_to_button_height);

    /* loaded from: classes11.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i;
            long j;
            super.handleMessage(message);
            if (message.what == 10086) {
                EditTimelineView editTimelineView = EditTimelineView.this;
                float f = editTimelineView.s;
                if (!x7i.b(editTimelineView.j)) {
                    int[] iArr = new int[2];
                    editTimelineView.e.getLocationInWindow(iArr);
                    int i2 = (int) ((f + ((float) 0)) - ((float) iArr[0]));
                    if (i2 >= 0) {
                        j = editTimelineView.q(i2);
                    } else {
                        j = -1;
                    }
                    if (j >= 0) {
                        i = editTimelineView.l(j);
                        if (i >= 0 && editTimelineView.w && editTimelineView.u <= 10) {
                            Math.abs(editTimelineView.getNowTime() - editTimelineView.v);
                            return;
                        }
                        return;
                    }
                }
                i = -1;
                if (i >= 0) {
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class b implements EditorTimeCoverAdapter.d {
        public b() {
        }
    }

    /* loaded from: classes11.dex */
    public class c implements EditTimelineSpanView.b {
        public c() {
        }

        public final void a(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
            EditTimelineView.c(EditTimelineView.this, z, z2, i, z3, i2);
        }

        public final void b(boolean z, boolean z2, int i, boolean z3, boolean z4) {
            boolean z5;
            int i2;
            long j;
            EditTimelineView editTimelineView = EditTimelineView.this;
            if (z) {
                editTimelineView.q = editTimelineView.g.getThumbnailSequenceDescArray();
                editTimelineView.getCurrentClip();
                throw null;
            } else if (!z2) {
                int i3 = EditTimelineView.e0;
                spa currentVideoTrack = editTimelineView.getCurrentVideoTrack();
                if (currentVideoTrack == null) {
                    kg8.o("EditTimelineView", "onRightHandChange: videoTrack is null", null);
                    return;
                }
                ipa currentClip = editTimelineView.getCurrentClip();
                int g = editTimelineView.g(currentClip, i);
                if (currentClip.a() == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ArrayList<MultiThumbnailSequenceView.i> n = EditTimelineView.n(currentClip, editTimelineView.q, editTimelineView.p(g), editTimelineView.o, false, z5);
                editTimelineView.q = n;
                MultiThumbnailSequenceView.i iVar = n.get(editTimelineView.o);
                if (iVar != null) {
                    editTimelineView.n.setLayoutWidth((editTimelineView.h * 2) + editTimelineView.h(iVar.c - iVar.b));
                }
                StringBuilder sb = new StringBuilder("onChange: ");
                sb.append(editTimelineView.q.get(0).c);
                sb.append("     ");
                x63.b(sb, editTimelineView.q.get(0).e, "EditTimelineView", null);
                editTimelineView.w(editTimelineView.q);
                editTimelineView.p(g);
                editTimelineView.C(false);
                if (g > 0) {
                    editTimelineView.v();
                }
                if (z3 && currentVideoTrack.s().size() > 1 && editTimelineView.o != currentVideoTrack.s().size() - 1) {
                    MultiThumbnailSequenceView multiThumbnailSequenceView = editTimelineView.g;
                    multiThumbnailSequenceView.scrollTo(multiThumbnailSequenceView.getScrollX() + g, 0);
                }
                if (z4) {
                    MultiThumbnailSequenceView multiThumbnailSequenceView2 = editTimelineView.g;
                    multiThumbnailSequenceView2.scrollTo(multiThumbnailSequenceView2.getScrollX() + g, 0);
                }
                int width = editTimelineView.getWidth() + editTimelineView.g.getScrollX();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) editTimelineView.e.getLayoutParams();
                layoutParams.width = width;
                editTimelineView.e.setLayoutParams(layoutParams);
                if (g < 0) {
                    editTimelineView.v();
                }
                editTimelineView.j();
                editTimelineView.A(g, false);
            } else if (editTimelineView.g != null) {
                editTimelineView.setAligningMiddle(true);
                try {
                    ArrayList<MultiThumbnailSequenceView.i> thumbnailSequenceDescArray = editTimelineView.g.getThumbnailSequenceDescArray();
                    if (thumbnailSequenceDescArray != null && thumbnailSequenceDescArray.size() > (i2 = editTimelineView.o)) {
                        MultiThumbnailSequenceView.i iVar2 = thumbnailSequenceDescArray.get(i2);
                        ipa currentClip2 = editTimelineView.getCurrentClip();
                        if (currentClip2 != null) {
                            long duration = currentClip2.getDuration();
                            if (duration > editTimelineView.d0) {
                                j = iVar2.c;
                            } else {
                                j = iVar2.b + duration;
                            }
                            int B = editTimelineView.B(j);
                            editTimelineView.c = 25;
                            editTimelineView.U = true;
                            editTimelineView.V = B;
                            new j((B - editTimelineView.g.getScrollX()) / 25).run();
                        }
                    }
                    editTimelineView.u();
                    editTimelineView.setAligningMiddle(false);
                } catch (Exception e) {
                    editTimelineView.U = false;
                    kg8.l("EditTimelineView", 3, "seekMultiThumbnailSequenceViewRight, fail:" + e.getMessage(), null);
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface d {
    }

    /* loaded from: classes11.dex */
    public interface e {
    }

    /* loaded from: classes11.dex */
    public interface f {
    }

    /* loaded from: classes11.dex */
    public interface g {
    }

    /* loaded from: classes11.dex */
    public interface h {
    }

    /* loaded from: classes11.dex */
    public interface i {
    }

    /* loaded from: classes11.dex */
    public class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public int f15880a;

        /* loaded from: classes11.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                EditTimelineView.this.U = false;
            }
        }

        public j(int i) {
            this.f15880a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.f15880a;
            EditTimelineView editTimelineView = EditTimelineView.this;
            if (i > 0) {
                this.f15880a = i - 1;
                editTimelineView.g.scrollBy(editTimelineView.c, 0);
                editTimelineView.a0.postDelayed(this, 10);
            } else if (editTimelineView.U) {
                editTimelineView.g.scrollTo(editTimelineView.V, 0);
                editTimelineView.a0.postDelayed(new a(), 20);
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface k {
    }

    /* JADX INFO: finally extract failed */
    public EditTimelineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0.0d;
        new ArrayList();
        this.d0 = Constant.MIN_CLIP_DURATION;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.EditTimelineView);
        try {
            boolean z = obtainStyledAttributes.getBoolean(R$styleable.EditTimelineView_need_show_pip_tab, false);
            obtainStyledAttributes.recycle();
            this.d0 = Constant.MIN_CLIP_DURATION;
            LayoutInflater.from(context).inflate(R$layout.engine_timeline_editor_view, this);
            this.g = (MultiThumbnailSequenceView) findViewById(R$id.edit_multi_thumbnail_sequence_view);
            this.e = (RelativeLayout) findViewById(R$id.edit_timeline_view_container_relative);
            this.f = (LinearLayout) findViewById(R$id.edit_timeline_view_linear_layout);
            this.x = (Button) findViewById(R$id.edit_timeline_view_add_button);
            this.y = (EditTimelineRecyclerView) findViewById(R$id.edit_timeline_view_cover_recycler);
            this.z = (EditTimelineRecyclerView) findViewById(R$id.edit_timeline_view_trans_recycler);
            this.Q = (TextView) findViewById(R$id.edit_timeline_view_text);
            this.B = (EditTimelineTrailView) findViewById(R$id.edit_timeline_trail_view);
            PipSelector pipSelector = (PipSelector) findViewById(R$id.edit_pip_selector);
            this.C = pipSelector;
            if (z) {
                pipSelector.setVisibility(0);
            } else {
                pipSelector.setVisibility(8);
            }
            this.g.setMinSequenceShowDuration(this.d0);
            this.x.setOnClickListener(new cnj(this, 2));
            this.g.setOnScrollChangeListenser(new y76(this));
            this.g.setOnTouchListener(new a(this));
            this.C.setOnItemClickedListener(new uj3(this));
            Resources resources = context.getResources();
            this.R = (int) resources.getDimension(R$dimen.edit_timeline_view_span_text_margin);
            int i2 = R$dimen.edit_timeline_view_size_for_compute;
            this.d = ((double) (((float) resources.getDimensionPixelSize(i2)) / 1000000.0f)) / 1.5d;
            resources.getDimensionPixelOffset(i2);
            this.H = resources.getDimensionPixelOffset(R$dimen.edit_ic_time_edit_add_margin_start);
            this.O = resources.getDimensionPixelOffset(R$dimen.edit_ic_time_edit_add_height);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void a(EditTimelineView editTimelineView, int i2) {
        editTimelineView.getClass();
        if (!TextUtils.equals(null, "editor")) {
            editTimelineView.f.scrollTo(i2, 0);
        } else if (!editTimelineView.l) {
            EditTimelineSpanView timelineTimeSpan = editTimelineView.getTimelineTimeSpan();
            if (timelineTimeSpan == null || timelineTimeSpan.getDragDirection() == 23) {
                editTimelineView.f.scrollTo(i2, 0);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0033, code lost:
        if (r7.G == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0035, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (r7.G == false) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(com.oplus.gallery.videoeditorpage.widget.EditTimelineView r7) {
        /*
            long r0 = r7.getNowTime()
            r2 = 0
            java.lang.String r3 = "preview"
            boolean r3 = android.text.TextUtils.equals(r2, r3)
            java.lang.String r4 = "editor"
            r5 = 0
            if (r3 == 0) goto L_0x0019
            boolean r3 = r7.t
            if (r3 != 0) goto L_0x0037
            boolean r3 = r7.G
            if (r3 != 0) goto L_0x0037
            goto L_0x0035
        L_0x0019:
            boolean r3 = android.text.TextUtils.equals(r2, r4)
            if (r3 == 0) goto L_0x0037
            com.oplus.gallery.videoeditorpage.abilities.engine.ui.EditTimelineSpanView r3 = r7.getTimelineTimeSpan()
            boolean r6 = r7.t
            if (r6 != 0) goto L_0x0037
            if (r3 == 0) goto L_0x0037
            int r3 = r3.getDragDirection()
            r6 = 23
            if (r3 != r6) goto L_0x0037
            boolean r3 = r7.G
            if (r3 != 0) goto L_0x0037
        L_0x0035:
            r3 = 1
            r5 = r3
        L_0x0037:
            if (r5 == 0) goto L_0x005e
            boolean r3 = r7.k
            if (r3 != 0) goto L_0x004a
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 == 0) goto L_0x004a
            r2 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x004a
            r0 = r2
        L_0x004a:
            int r0 = r7.l(r0)
            if (r0 >= 0) goto L_0x0051
            goto L_0x005e
        L_0x0051:
            int r1 = r7.o
            if (r0 == r1) goto L_0x005e
            boolean r2 = r7.U
            if (r2 != 0) goto L_0x005e
            r7.o = r0
            r7.x(r1, r0)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.EditTimelineView.b(com.oplus.gallery.videoeditorpage.widget.EditTimelineView):void");
    }

    public static void c(EditTimelineView editTimelineView, boolean z, boolean z2, int i2, boolean z3, int i3) {
        boolean z4;
        boolean z5;
        EditTimelineSpanView.b bVar;
        int i4;
        int i5;
        int i6 = i2;
        if (z) {
            editTimelineView.P = i3;
            if (i3 > 0) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) editTimelineView.e.getLayoutParams();
                layoutParams.width += editTimelineView.P;
                editTimelineView.e.setLayoutParams(layoutParams);
            }
            editTimelineView.F = editTimelineView.getTimelineTimeSpan().getLeft();
            editTimelineView.q = editTimelineView.g.getThumbnailSequenceDescArray();
            if (editTimelineView.getCurrentClip() != null) {
                throw null;
            }
        } else if (z2) {
            if (editTimelineView.P > 0) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) editTimelineView.e.getLayoutParams();
                layoutParams2.width -= editTimelineView.P;
                editTimelineView.e.setLayoutParams(layoutParams2);
            }
            if (editTimelineView.g != null) {
                editTimelineView.setAligningMiddle(true);
                try {
                    ArrayList<MultiThumbnailSequenceView.i> thumbnailSequenceDescArray = editTimelineView.g.getThumbnailSequenceDescArray();
                    if (thumbnailSequenceDescArray != null && thumbnailSequenceDescArray.size() > (i4 = editTimelineView.o)) {
                        MultiThumbnailSequenceView.i iVar = thumbnailSequenceDescArray.get(i4);
                        editTimelineView.f.scrollTo(editTimelineView.B(editTimelineView.getNowTime()), 0);
                        editTimelineView.c = -25;
                        editTimelineView.U = true;
                        if (editTimelineView.o == 0) {
                            editTimelineView.V = 0;
                            i5 = (0 - editTimelineView.g.getScrollX()) / editTimelineView.c;
                        } else {
                            int B = editTimelineView.B(iVar.b) + 1;
                            editTimelineView.V = B;
                            i5 = (B - editTimelineView.g.getScrollX()) / editTimelineView.c;
                        }
                        new j(i5).run();
                    }
                    editTimelineView.u();
                    editTimelineView.setAligningMiddle(false);
                } catch (Exception e2) {
                    editTimelineView.U = false;
                    kg8.l("EditTimelineView", 3, "seekMultiThumbnailSequenceViewLEFT, fail:" + e2.getMessage(), null);
                }
            }
        } else {
            MultiThumbnailSequenceView.i iVar2 = editTimelineView.q.get(editTimelineView.o);
            long j2 = iVar2.c - iVar2.b;
            ipa currentClip = editTimelineView.getCurrentClip();
            if (currentClip.a() == 1) {
                i6 = editTimelineView.g(currentClip, i6);
            } else {
                long p = editTimelineView.p(i6);
                MultiThumbnailSequenceView.i iVar3 = editTimelineView.q.get(editTimelineView.o);
                if (((long) ((currentClip.getSpeed() * ((double) p)) + ((double) iVar3.d))) < 0) {
                    i6 = editTimelineView.i((long) (currentClip.getSpeed() * ((double) (0 - iVar3.d))));
                } else {
                    long j3 = iVar3.b;
                    long j4 = iVar3.c;
                    if (j4 - (p + j3) < Constant.MIN_CLIP_DURATION) {
                        i6 = editTimelineView.i((j4 - j3) - Constant.MIN_CLIP_DURATION);
                    }
                }
            }
            if (currentClip.a() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            ArrayList<MultiThumbnailSequenceView.i> n = n(currentClip, editTimelineView.q, editTimelineView.p(i6), editTimelineView.o, true, z4);
            editTimelineView.q = n;
            editTimelineView.w(n);
            if (z4) {
                editTimelineView.p(i6);
                editTimelineView.C(true);
            } else {
                editTimelineView.p(i6);
                spa currentVideoTrack = editTimelineView.getCurrentVideoTrack();
                if (currentVideoTrack == null) {
                    kg8.o("EditTimelineView", "trimInPointForClipOnThumbnailSequenceView: iVideoTrack is null", null);
                } else if (currentVideoTrack.s().get(editTimelineView.o) != null) {
                    editTimelineView.q.get(editTimelineView.o);
                    editTimelineView.getTimelineTimeSpan();
                    throw null;
                }
            }
            editTimelineView.v();
            if (editTimelineView.getTimelineTimeSpan().getLeft() <= editTimelineView.F + 10) {
                z5 = true;
            } else {
                z5 = false;
            }
            MultiThumbnailSequenceView.i iVar4 = editTimelineView.q.get(editTimelineView.o);
            long j5 = iVar4.c - iVar4.b;
            long j6 = editTimelineView.d0;
            if (j5 < j6) {
                j5 = j6;
            }
            if (j2 < j6) {
                j2 = j6;
            }
            int i7 = -editTimelineView.i(j5 - j2);
            if (!z3) {
                if (i7 < 0) {
                    editTimelineView.s(i7);
                    EditTimelineSpanView timelineTimeSpan = editTimelineView.getTimelineTimeSpan();
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) timelineTimeSpan.getLayoutParams();
                    if (z5 && timelineTimeSpan.e == 0 && (bVar = timelineTimeSpan.p) != null) {
                        EditTimelineView.this.f.scrollBy(-i7, 0);
                    }
                    int i8 = timelineTimeSpan.e;
                    if (i8 > 0) {
                        timelineTimeSpan.e = i8 + i7;
                    }
                    if (timelineTimeSpan.e < 0) {
                        timelineTimeSpan.e = 0;
                        layoutParams3.width -= i7;
                        EditTimelineSpanView.b bVar2 = timelineTimeSpan.p;
                        if (bVar2 != null) {
                            EditTimelineView.this.f.scrollBy(-i7, 0);
                        }
                    } else {
                        layoutParams3.width -= i7;
                    }
                    layoutParams3.setMargins(timelineTimeSpan.e, 0, 0, 0);
                    timelineTimeSpan.setLayoutParams(layoutParams3);
                } else if (i7 > 0 && editTimelineView.getTimelineTimeSpan().getRightHandX() != editTimelineView.b) {
                    editTimelineView.s(i7);
                }
            }
            int width = editTimelineView.getWidth() + editTimelineView.g.getScrollX();
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) editTimelineView.e.getLayoutParams();
            layoutParams4.width = width;
            editTimelineView.e.setLayoutParams(layoutParams4);
            editTimelineView.j();
            editTimelineView.A(i7, true);
        }
    }

    public static void e(EditTimelineView editTimelineView, int i2, int i3) {
        editTimelineView.getClass();
        if (TextUtils.equals(null, "preview")) {
            editTimelineView.z.setVisibility(0);
        }
        editTimelineView.getNowTime();
        int i4 = editTimelineView.E;
        if (i4 >= 0 && i4 != i2) {
            int i5 = i2 - i3;
            editTimelineView.y.scrollBy(i5, 0);
            if (TextUtils.equals(null, "preview")) {
                editTimelineView.z.scrollBy(i5, 0);
            }
        }
        editTimelineView.E = i2;
    }

    public static void f(int i2, long j2, ArrayList arrayList, boolean z) {
        if (z) {
            j2 = -j2;
        }
        while (true) {
            i2++;
            if (i2 < arrayList.size()) {
                MultiThumbnailSequenceView.i iVar = (MultiThumbnailSequenceView.i) arrayList.get(i2);
                iVar.b += j2;
                iVar.c += j2;
                arrayList.set(i2, iVar);
                StringBuilder sb = new StringBuilder("changeInAndOutWhenAheadClipChange: ");
                sb.append(iVar.b);
                sb.append("   ");
                x63.b(sb, iVar.c, "EditTimelineView", null);
            } else {
                return;
            }
        }
    }

    private int getMinClipShownWidth() {
        return i(this.d0);
    }

    /* access modifiers changed from: private */
    public long getNowTime() {
        return q(this.g.getScrollX());
    }

    private ArrayList<MultiThumbnailSequenceView.i> getThumbNailArray() {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            kg8.o("EditTimelineView", "getThumbNailArray: video Track is null", null);
            return null;
        }
        int size = currentVideoTrack.s().size();
        if (size == 0) {
            kg8.o("EditTimelineView", "getThumbNailArray: clipCount is 0", null);
            return null;
        }
        ArrayList<MultiThumbnailSequenceView.i> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < size; i2++) {
            ipa ipa = currentVideoTrack.s().get(i2);
            if (ipa == null) {
                kg8.o("EditTimelineView", "getThumbNailArray: videoClip is null!", null);
            } else if (!ipa.S0()) {
                kg8.o("EditTimelineView", "getThumbNailArray: videoClip have not bindNvsObj", null);
            } else {
                MultiThumbnailSequenceView.i iVar = new MultiThumbnailSequenceView.i();
                iVar.f15622a = ipa.getFilePath();
                iVar.d = ipa.s();
                iVar.e = ipa.E();
                iVar.b = ipa.getInPoint();
                iVar.c = ipa.getOutPoint();
                kg8.e("EditTimelineView", "getThumbNailArray: trimIn" + ipa.s() + " InPoint: " + ipa.getInPoint() + "  OutPoint: " + ipa.getOutPoint() + " srcFilePath:  " + ipa.O0(), null);
                iVar.f = true;
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }

    private EditTimelineSpanView getTimelineTimeSpan() {
        return this.n;
    }

    public static ArrayList n(ipa ipa, ArrayList arrayList, long j2, int i2, boolean z, boolean z2) {
        long j3;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((MultiThumbnailSequenceView.i) it.next());
        }
        MultiThumbnailSequenceView.i iVar = (MultiThumbnailSequenceView.i) arrayList2.get(i2);
        if (!z) {
            o(ipa, arrayList2, iVar, j2, i2);
        } else if (z2) {
            o(ipa, arrayList2, iVar, -j2, i2);
        } else {
            long j4 = iVar.c;
            long j5 = iVar.b;
            if (((j4 - j2) - j5) - Constant.MIN_CLIP_DURATION < 0) {
                j3 = (j4 - j5) - Constant.MIN_CLIP_DURATION;
            } else {
                j3 = j2;
            }
            long speed = (long) ((ipa.getSpeed() * ((double) j3)) + ((double) iVar.d));
            iVar.d = speed;
            iVar.d = Math.max(speed, 0L);
            iVar.c -= j2;
            arrayList2.set(i2, iVar);
            StringBuilder sb = new StringBuilder("getNewThumbNailArrayOnInChange: inPoint=");
            sb.append(iVar.b);
            sb.append(" outPoint: ");
            sb.append(iVar.c);
            sb.append("  trimIn  ");
            sb.append(iVar.d);
            sb.append("  trimOut: ");
            x63.b(sb, iVar.e, "EditTimelineView", null);
            f(i2, j2, arrayList2, true);
        }
        return arrayList2;
    }

    public static void o(ipa ipa, ArrayList arrayList, MultiThumbnailSequenceView.i iVar, long j2, int i2) {
        long j3 = iVar.c;
        long j4 = iVar.b;
        if (((j3 + j2) - j4) - Constant.MIN_CLIP_DURATION < 0) {
            j2 = (j4 + Constant.MIN_CLIP_DURATION) - j3;
        }
        iVar.e = (long) ((ipa.getSpeed() * ((double) j2)) + ((double) iVar.e));
        iVar.c += j2;
        arrayList.set(i2, iVar);
        StringBuilder sb = new StringBuilder("getNewThumbNailArrayOnOutChange: inPoint=");
        sb.append(iVar.b);
        sb.append(" outPoint: ");
        sb.append(iVar.c);
        sb.append("  trimIn  ");
        sb.append(iVar.d);
        sb.append("  trimOut: ");
        x63.b(sb, iVar.e, "EditTimelineView", null);
        f(i2, j2, arrayList, false);
    }

    private void setupTimelineSpanListener(EditTimelineSpanView editTimelineSpanView) {
        editTimelineSpanView.setOnChangeListener(new c());
    }

    public static void t(int i2) {
        sum.a("onInterceptTouchEvent: mOnSelectItemListener false    index:", i2, "EditTimelineView", null);
    }

    public final void A(int i2, boolean z) {
        PipSelector pipSelector = this.C;
        if (pipSelector != null) {
            ArrayList arrayList = pipSelector.h;
            if (!tj4.b(arrayList)) {
                if (z) {
                    i2 = -i2;
                }
                int i3 = pipSelector.j + i2;
                pipSelector.j = i3;
                long j2 = (long) ((pipSelector.c / 2) + i3);
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        PipSelectorTab pipSelectorTab = (PipSelectorTab) arrayList.get(size);
                        ViewGroup.LayoutParams layoutParams = pipSelectorTab.getLayoutParams();
                        if (layoutParams instanceof RelativeLayout.LayoutParams) {
                            int i4 = ((RelativeLayout.LayoutParams) layoutParams).leftMargin;
                            int i5 = layoutParams.width;
                            long j3 = ((long) (i4 + i5)) - j2;
                            if (j3 >= 0) {
                                if (j3 < ((long) (i5 - (pipSelector.e * 2)))) {
                                    layoutParams.width = (int) (((long) i5) - j3);
                                    pipSelectorTab.setLayoutParams(layoutParams);
                                } else {
                                    pipSelectorTab.setVisibility(4);
                                }
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final int B(long j2) {
        long j3;
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            kg8.n("EditTimelineView", "timelinePositionToLength getCurrentVideoTrack is null");
            return 0;
        } else if (j2 <= 0) {
            return 0;
        } else {
            int u2 = currentVideoTrack.u2();
            int i2 = 0;
            for (int i3 = 0; i3 < u2; i3++) {
                d6a O3 = currentVideoTrack.O3(i3);
                if (O3 == null) {
                    j3 = 0;
                } else {
                    j3 = O3.getDuration();
                }
                long h2 = (long) h(j3);
                if (j2 <= j3 && j3 != 0) {
                    return i2 + ((int) ((h2 * j2) / j3));
                }
                j2 -= j3;
                i2 = (int) (((long) i2) + h2);
            }
            return i2;
        }
    }

    public final void C(boolean z) {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            kg8.o("EditTimelineView", "trimOutPointForClipOnThumbnailSequenceView: videoTrack is null", null);
        } else if (currentVideoTrack.s().get(this.o) != null) {
            MultiThumbnailSequenceView.i iVar = this.q.get(this.o);
            if (!z) {
                EditTimelineSpanView timelineTimeSpan = getTimelineTimeSpan();
                if (iVar.c - iVar.b < this.d0) {
                    timelineTimeSpan.setMaxLeftToLeft(0);
                    timelineTimeSpan.setMaxLeftToRight(0);
                    timelineTimeSpan.setMaxRightToRight(0);
                    timelineTimeSpan.setMaxRightToLeft(0);
                    return;
                }
                throw null;
            }
            getTimelineTimeSpan();
            throw null;
        }
    }

    public final int g(ipa ipa, int i2) {
        MultiThumbnailSequenceView.i iVar = this.q.get(this.o);
        long p = p(i2);
        long j2 = iVar.c;
        long j3 = iVar.b;
        if ((p + j2) - j3 < Constant.MIN_CLIP_DURATION) {
            return i(Constant.MIN_CLIP_DURATION - (j2 - j3));
        }
        if (ipa.a() == 1) {
            return i2;
        }
        ipa.getSpeed();
        throw null;
    }

    public int getClipSize() {
        if (x7i.b(this.j)) {
            kg8.n("EditTimelineView", "getCurrentVideoTrack: timeline is null ");
            return 0;
        }
        spa videoTrack = this.j.getVideoTrack(0);
        if (videoTrack == null) {
            return 0;
        }
        return videoTrack.u2();
    }

    public ipa getCurrentClip() {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            kg8.n("EditTimelineView", "getCurrentClip: videoTrack is null");
            return null;
        }
        int i2 = this.o;
        if (i2 < 0) {
            this.o = 0;
        } else if (i2 >= currentVideoTrack.s().size()) {
            this.o = currentVideoTrack.s().size() - 1;
        }
        return currentVideoTrack.s().get(this.o);
    }

    public spa getCurrentVideoTrack() {
        if (!x7i.b(this.j)) {
            return this.j.getVideoTrack(this.c0);
        }
        kg8.n("EditTimelineView", "getCurrentVideoTrack: timeline is null ");
        return null;
    }

    public int getMultiThumbnailSequenceViewScrollX() {
        return this.g.getScrollX();
    }

    public boolean getScrollPressed() {
        return this.k;
    }

    public ipa getSelectClip() {
        return this.b0;
    }

    public int getSelectClipIndex() {
        return this.o;
    }

    public String getTimelineState() {
        return null;
    }

    public final int h(long j2) {
        long j3 = this.d0;
        if (j2 <= j3) {
            j2 = j3;
        }
        return i(j2);
    }

    public final int i(long j2) {
        return (int) Math.floor((((double) j2) * this.d) + 0.5d);
    }

    public final void j() {
        long j2;
        int i2;
        ArrayList<MultiThumbnailSequenceView.i> arrayList = this.q;
        if (arrayList == null || arrayList.size() <= (i2 = this.o) || i2 < 0) {
            j2 = 0;
        } else {
            j2 = this.q.get(i2).c - this.q.get(this.o).b;
        }
        ipa currentClip = getCurrentClip();
        currentClip.M();
        if (j2 == 0) {
            j2 = currentClip.getDuration();
        }
        this.Q.setText(m(j2));
    }

    public final ipa k(int i2) {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            return null;
        }
        int size = currentVideoTrack.s().size();
        if (i2 < 0 || i2 >= size) {
            return null;
        }
        return currentVideoTrack.s().get(i2);
    }

    public final int l(long j2) {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            kg8.o("EditTimelineView", "getClipIndexByTime: videoTrack is null", null);
            return -1;
        }
        brc q3 = currentVideoTrack.q3(j2);
        if (q3 != null) {
            return currentVideoTrack.i6(q3);
        }
        return -1;
    }

    public final String m(long j2) {
        double d2 = ((double) j2) / 1000000.0d;
        if (d2 < 60.0d) {
            return String.format(Locale.getDefault(), "%.1fs", Double.valueOf(d2));
        }
        StringBuilder sb = this.S;
        if (sb == null) {
            this.S = new StringBuilder();
        } else {
            sb.setLength(0);
        }
        long j3 = j2 / 1000000;
        long j4 = j3 / 3600;
        long j5 = (j3 % 3600) / 60;
        long j6 = j3 % 60;
        if (j4 != 0) {
            this.S.append(j4);
            this.S.append(EventType.EventAssociationExtra.JOINT);
        }
        if (j5 != 0) {
            if (j5 < 10) {
                this.S.append(0);
                this.S.append(j5);
                this.S.append(EventType.EventAssociationExtra.JOINT);
            } else {
                this.S.append(j5);
                this.S.append(EventType.EventAssociationExtra.JOINT);
            }
        }
        if (j6 < 10) {
            this.S.append(0);
        }
        this.S.append(j6);
        return this.S.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01ca  */
    @Override // android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r18) {
        /*
        // Method dump skipped, instructions count: 868
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.EditTimelineView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final long p(int i2) {
        return (long) Math.floor((((double) i2) / this.d) + 0.5d);
    }

    public final long q(int i2) {
        spa currentVideoTrack = getCurrentVideoTrack();
        long j2 = 0;
        if (this.j == null || currentVideoTrack == null) {
            return 0;
        }
        int u2 = currentVideoTrack.u2();
        int i3 = 0;
        for (int i4 = 0; i4 < u2; i4++) {
            long duration = currentVideoTrack.O3(i4).getDuration();
            long h2 = (long) h(duration);
            long j3 = ((long) i3) + h2;
            if (j3 > ((long) i2)) {
                return j2 + ((((long) (i2 - i3)) * duration) / h2);
            }
            i3 = (int) j3;
            j2 += duration;
        }
        return j2;
    }

    public final void r() {
        Pair pair;
        int i2 = this.o;
        ArrayList arrayList = this.r;
        if (i2 >= arrayList.size() || i2 < 0) {
            pair = null;
        } else {
            pair = (Pair) arrayList.get(i2);
        }
        if (pair == null) {
            gf2.a(new StringBuilder("moveDurationText,selectedPosition == null:"), this.o, "EditTimelineView", null);
            return;
        }
        int intValue = ((((Integer) pair.first).intValue() + this.R) - this.g.getScrollX()) + 0;
        int i3 = this.R;
        if (intValue < i3) {
            intValue = i3;
        }
        this.Q.setPadding(intValue, 0, 0, 0);
    }

    public final void s(int i2) {
        if (getTimelineTimeSpan() != null) {
            if (!getTimelineTimeSpan().c) {
                int scrollX = this.g.getScrollX() - i2;
                if (scrollX < 0) {
                    scrollX = -this.g.getScrollX();
                }
                this.g.scrollTo(scrollX, 0);
            } else if (getCurrentClip() != null) {
                this.g.scrollTo(B(getCurrentClip().getInPoint()), 0);
            }
        }
    }

    public void setAligningMiddle(boolean z) {
        this.l = z;
    }

    public void setCenterView(View view) {
        this.T = view;
    }

    public void setEditTrailViewVisibility(int i2) {
        EditTimelineTrailView editTimelineTrailView = this.B;
        if (editTimelineTrailView != null) {
            editTimelineTrailView.setVisibility(i2);
        }
    }

    public void setIgnoreCurrentIndexChange(boolean z) {
        this.G = z;
    }

    public void setMinSequenceShowDuration(long j2) {
        this.d0 = j2;
        MultiThumbnailSequenceView multiThumbnailSequenceView = this.g;
        if (multiThumbnailSequenceView != null) {
            multiThumbnailSequenceView.setMinSequenceShowDuration(j2);
        }
        EditorTimeCoverAdapter editorTimeCoverAdapter = this.A;
        if (editorTimeCoverAdapter != null) {
            editorTimeCoverAdapter.j = i(j2);
        }
    }

    public void setMuteButtonState(boolean z) {
        EditorTimeCoverAdapter editorTimeCoverAdapter = this.A;
        if (editorTimeCoverAdapter != null) {
            editorTimeCoverAdapter.q = z;
            editorTimeCoverAdapter.notifyItemChanged(0);
        }
    }

    public void setMuteButtonVisible(boolean z) {
        EditorTimeCoverAdapter editorTimeCoverAdapter = this.A;
        if (editorTimeCoverAdapter != null) {
            editorTimeCoverAdapter.w = z;
            editorTimeCoverAdapter.notifyItemChanged(0);
        }
    }

    public void setOnMuteClickListener(e eVar) {
        this.p = eVar;
    }

    public void setScrollPressed(boolean z) {
        this.k = z;
    }

    public void setSelectClip(ipa ipa) {
        this.b0 = ipa;
    }

    public void setShowThumbnailSpreadVisibility(boolean z) {
        this.W = z;
    }

    public void setTimeline(ITimeline iTimeline) {
        if (x7i.b(iTimeline)) {
            kg8.n("EditTimelineView", "setTimeline: timeline is null");
        }
        this.j = iTimeline;
    }

    public void setTrackIndex(int i2) {
        this.c0 = i2;
    }

    public final void u() {
        int i2;
        EditorTimeCoverAdapter editorTimeCoverAdapter;
        EditorTimeCoverAdapter.b bVar;
        Drawable drawable;
        ColorStateList colorStateList;
        Drawable drawable2;
        long j2;
        spa currentVideoTrack = getCurrentVideoTrack();
        EditTimelineSpanView editTimelineSpanView = null;
        int i3 = this.h;
        if (currentVideoTrack == null) {
            kg8.o("EditTimelineView", "refreshClipPositions, current video track is null:", null);
        } else {
            kg8.e("EditTimelineView", "refreshClipPositions start", null);
            ArrayList arrayList = this.r;
            arrayList.clear();
            int u2 = currentVideoTrack.u2();
            int i4 = 0;
            int i5 = 0;
            while (i4 < u2) {
                d6a O3 = currentVideoTrack.O3(i4);
                if (O3 == null) {
                    j2 = 0;
                } else {
                    j2 = O3.getDuration();
                }
                int h2 = h(j2) + i5;
                arrayList.add(new Pair(Integer.valueOf(i5), Integer.valueOf(h2)));
                i4++;
                i5 = h2;
            }
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            layoutParams.width = (i3 * 2) + i5;
            this.e.setLayoutParams(layoutParams);
        }
        this.e.removeAllViews();
        this.n = null;
        Context context = getContext();
        EditorTimeCoverAdapter editorTimeCoverAdapter2 = (EditorTimeCoverAdapter) this.y.getAdapter();
        if (editorTimeCoverAdapter2 == null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            this.y.setLayoutManager(linearLayoutManager);
            this.y.setItemAnimator(null);
            y();
        } else {
            ColorStateList colorStateList2 = editorTimeCoverAdapter2.t;
            if (colorStateList2 == null || (drawable = editorTimeCoverAdapter2.v) == null || (colorStateList = editorTimeCoverAdapter2.s) == null || (drawable2 = editorTimeCoverAdapter2.u) == null) {
                bVar = null;
            } else {
                bVar = new EditorTimeCoverAdapter.b();
                bVar.c = colorStateList2;
                bVar.e = drawable;
                bVar.b = colorStateList;
                bVar.d = drawable2;
                bVar.f15628a = editorTimeCoverAdapter2.r;
                bVar.f = editorTimeCoverAdapter2.q;
            }
            y();
            EditorTimeCoverAdapter editorTimeCoverAdapter3 = this.A;
            if (!(editorTimeCoverAdapter3 == null || bVar == null)) {
                String str = bVar.f15628a;
                ColorStateList colorStateList3 = bVar.b;
                ColorStateList colorStateList4 = bVar.c;
                Drawable drawable3 = bVar.d;
                Drawable drawable4 = bVar.e;
                editorTimeCoverAdapter3.r = str;
                editorTimeCoverAdapter3.s = colorStateList3;
                editorTimeCoverAdapter3.t = colorStateList4;
                editorTimeCoverAdapter3.u = drawable3;
                editorTimeCoverAdapter3.v = drawable4;
                editorTimeCoverAdapter3.q = bVar.f;
                editorTimeCoverAdapter3.notifyItemChanged(0);
            }
            this.y.scrollBy(this.g.getScrollX(), 0);
        }
        if (!TextUtils.equals(null, IndexProtocol.CONFIG_DISPLAY) && (i2 = this.o) >= 0 && (editorTimeCoverAdapter = this.A) != null) {
            int i6 = i2 + 1;
            editorTimeCoverAdapter.c = i6;
            editorTimeCoverAdapter.notifyItemChanged(i6);
        }
        if (TextUtils.equals(null, "preview")) {
            if (((EditorTimeTransitionAdapter) this.z.getAdapter()) == null) {
                LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext());
                linearLayoutManager2.setOrientation(0);
                this.z.setLayoutManager(linearLayoutManager2);
                this.z.setItemAnimator(null);
                z();
            } else {
                z();
                this.z.scrollBy(this.g.getScrollX(), 0);
            }
            ipa k2 = k(this.o);
            if (k2 == null) {
                gf2.a(new StringBuilder("initDurationText got null clip:"), this.o, "EditTimelineView", null);
            } else {
                TextView textView = this.Q;
                k2.M();
                textView.setText(m(k2.getDuration()));
            }
            r();
        } else if (TextUtils.equals(null, "editor")) {
            if (k(this.o) != null) {
                editTimelineSpanView = new EditTimelineSpanView(getContext(), 0);
                editTimelineSpanView.setHandleWidth(i3);
            }
            if (editTimelineSpanView != null) {
                ImageView imageView = editTimelineSpanView.h;
                imageView.setVisibility(0);
                imageView.setEnabled(true);
                ImageView imageView2 = editTimelineSpanView.i;
                imageView2.setVisibility(0);
                imageView2.setEnabled(true);
                this.e.addView(editTimelineSpanView);
                this.n = editTimelineSpanView;
            }
        }
    }

    public final void v() {
        int i2;
        ArrayList<MultiThumbnailSequenceView.i> arrayList = this.q;
        if (arrayList != null && arrayList.size() > (i2 = this.o)) {
            int h2 = h(this.q.get(i2).c - this.q.get(this.o).b);
            EditorTimeCoverAdapter editorTimeCoverAdapter = this.A;
            int i3 = this.o + 1;
            editorTimeCoverAdapter.h.set(i3, Integer.valueOf(h2));
            editorTimeCoverAdapter.notifyItemChanged(i3);
        }
    }

    public final void w(ArrayList<MultiThumbnailSequenceView.i> arrayList) {
        boolean z;
        int i2 = this.o;
        if (i2 < 0 || i2 >= arrayList.size()) {
            kg8.o("EditTimelineView", "mSelectClipIndex is invalid!", null);
            return;
        }
        MultiThumbnailSequenceView.i iVar = arrayList.get(this.o);
        boolean z2 = false;
        if (iVar != null && iVar.c - iVar.b < this.d0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            MultiThumbnailSequenceView multiThumbnailSequenceView = this.g;
            for (Map.Entry<MultiThumbnailSequenceView.g, MultiThumbnailSequenceView.f> entry : multiThumbnailSequenceView.m.entrySet()) {
                multiThumbnailSequenceView.q.removeView(entry.getValue().c);
            }
            ArrayList<MultiThumbnailSequenceView.h> arrayList2 = multiThumbnailSequenceView.j;
            arrayList2.clear();
            multiThumbnailSequenceView.k.clear();
            multiThumbnailSequenceView.l = 0;
            multiThumbnailSequenceView.d = arrayList;
            Iterator<MultiThumbnailSequenceView.i> it = arrayList.iterator();
            long j2 = 0;
            int i3 = 0;
            long j3 = 0;
            while (it.hasNext()) {
                MultiThumbnailSequenceView.i next = it.next();
                if (next.f15622a != null) {
                    long j4 = next.b;
                    if (j4 >= j3 && next.c > j4) {
                        long j5 = next.d;
                        if (j5 >= j2 && next.e > j5) {
                            MultiThumbnailSequenceView.h hVar = new MultiThumbnailSequenceView.h();
                            hVar.f15621a = i3;
                            hVar.b = next.f15622a;
                            long j6 = next.b;
                            long j7 = next.c;
                            long j8 = next.d;
                            hVar.c = j8;
                            hVar.d = next.e - j8;
                            hVar.e = j7 - j6;
                            hVar.f = next.f;
                            arrayList2.add(hVar);
                            i3++;
                            j3 = next.c;
                            z2 = false;
                            j2 = 0;
                        }
                    }
                }
                kg8.o("MultiThumbnailSequenceView", "Invalid ThumbnailSequenceDesc!", null);
                z2 = false;
                j2 = 0;
            }
            multiThumbnailSequenceView.d(z2);
        }
    }

    public final void x(int i2, int i3) {
        Pair pair;
        if (i2 < 0 || i3 < 0) {
            kg8.o("EditTimelineView", cfi.a("index of before or after is invalid.before=", i2, " after=", i3), null);
            return;
        }
        EditorTimeCoverAdapter editorTimeCoverAdapter = this.A;
        int i4 = i2 + 1;
        int i5 = i3 + 1;
        editorTimeCoverAdapter.c = i5;
        ArrayList arrayList = editorTimeCoverAdapter.h;
        if (i4 > arrayList.size() - 1 || i5 > arrayList.size() - 1) {
            kg8.o("EditorTimeCoverAdapter", "refresh: index is too big", null);
        } else {
            editorTimeCoverAdapter.notifyItemChanged(i4);
            editorTimeCoverAdapter.notifyItemChanged(i5);
        }
        ipa k2 = k(i3);
        if (!(!TextUtils.equals(null, "editor") || k2 == null || this.n == null)) {
            ArrayList arrayList2 = this.r;
            if (i3 >= arrayList2.size() || i3 < 0) {
                pair = null;
            } else {
                pair = (Pair) arrayList2.get(i3);
            }
            if (pair != null) {
                EditTimelineSpanView editTimelineSpanView = this.n;
                int intValue = ((Integer) pair.first).intValue();
                int intValue2 = (editTimelineSpanView.d * 2) + (((Integer) pair.second).intValue() - intValue);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(intValue, -1);
                layoutParams.width = intValue2;
                layoutParams.setMargins(intValue, 0, 0, 0);
                editTimelineSpanView.setLayoutParams(layoutParams);
                this.n.setAllowTrim(true);
            } else {
                kg8.o("EditTimelineView", "refreshPreviewTimeSpanChanged currentPosition got null", null);
            }
        }
        if (k2 != null) {
            TextView textView = this.Q;
            k2.M();
            textView.setText(m(k2.getDuration()));
        }
    }

    public final void y() {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack != null) {
            if (TextUtils.equals(null, IndexProtocol.CONFIG_DISPLAY)) {
                this.A = new EditorTimeCoverAdapter(getContext(), this.g.getStartPadding(), this.g.getEndPadding(), currentVideoTrack.s(), this.d);
            } else {
                this.A = new EditorTimeCoverWithTailAdapter(getContext(), this.g.getStartPadding(), this.g.getEndPadding(), currentVideoTrack.s(), this.d);
            }
            EditorTimeCoverAdapter editorTimeCoverAdapter = this.A;
            editorTimeCoverAdapter.f = this.W;
            editorTimeCoverAdapter.j = getMinClipShownWidth();
            this.y.setAdapter(this.A);
            EditorTimeCoverAdapter editorTimeCoverAdapter2 = this.A;
            ITimeline iTimeline = this.j;
            if (iTimeline == null) {
                kg8.n("EditTimelineView", "hasExistTailClip: timeline is null");
            } else {
                spa videoTrack = iTimeline.getVideoTrack(0);
                if (videoTrack == null) {
                    kg8.n("EditTimelineView", "hasExistTailClip: video track is null");
                } else {
                    List<ipa> s = videoTrack.s();
                    if (s == null || s.size() == 0) {
                        kg8.n("EditTimelineView", "hasExistTailClip: clips == null");
                    }
                }
            }
            editorTimeCoverAdapter2.d = false;
            this.A.p = new b();
            if (!TextUtils.equals(null, IndexProtocol.CONFIG_DISPLAY)) {
                ((EditorTimeCoverWithTailAdapter) this.A).getClass();
                ((EditorTimeCoverWithTailAdapter) this.A).getClass();
            }
        }
    }

    public final void z() {
        spa currentVideoTrack = getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            kg8.o("EditTimelineView", "refreshTimelineTransitionAdapter: videoTrack is null", null);
            return;
        }
        EditorTimeTransitionAdapter editorTimeTransitionAdapter = new EditorTimeTransitionAdapter(getContext(), this.g.getStartPadding(), this.g.getEndPadding(), currentVideoTrack.s(), currentVideoTrack, this.r);
        this.D = editorTimeTransitionAdapter;
        this.z.setAdapter(editorTimeTransitionAdapter);
    }

    public void setMaxCountString(String str) {
    }

    public void setOnCustomTouchEvent(d dVar) {
    }

    public void setOnPipSelectorClickListener(f fVar) {
    }

    public void setOnScrollChangeListener(g gVar) {
    }

    public void setOnSelectItemListener(h hVar) {
    }

    public void setOnTimelineScrollViewListener(i iVar) {
    }

    public void setThumbnailLoadFinishListener(k kVar) {
    }
}
