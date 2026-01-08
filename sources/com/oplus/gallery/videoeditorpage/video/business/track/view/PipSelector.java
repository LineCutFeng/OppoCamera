package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.qah;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.tj4;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes11.dex */
public class PipSelector extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15811a;
    public ITimeline b;
    public int c;
    public c d;
    public int j;
    public final HashMap g = new HashMap();
    public final ArrayList h = new ArrayList();
    public NvsIconGenerator i = null;
    public final int e = (int) getResources().getDimension(R$dimen.editor_pip_select_tab_margin_start);
    public final int f = (int) getResources().getDimension(R$dimen.editor_pip_select_tab_icon_margin_to_next);

    /* loaded from: classes11.dex */
    public class a implements NvsIconGenerator.IconCallback {
        public a() {
        }

        @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
        public final void onIconReady(Bitmap bitmap, long j, long j2) {
            b bVar = (b) PipSelector.this.g.get(Long.valueOf(j2));
            if (bVar != null) {
                bVar.f15813a.setThumbViewImage(bitmap);
            }
        }
    }

    /* loaded from: classes11.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public PipSelectorTab f15813a;
    }

    /* loaded from: classes11.dex */
    public interface c {
    }

    public PipSelector(Context context) {
        super(context);
        this.f15811a = context;
    }

    private int getSequenceWidth() {
        xmm xmm = xmm.f12190a;
        Context context = zt4.f13129a;
        xmm.getClass();
        return (int) xmm.e(0, context);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
        this.i = nvsIconGenerator;
        nvsIconGenerator.setIconCallback(new a());
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        NvsIconGenerator nvsIconGenerator = this.i;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
        }
        NvsIconGenerator nvsIconGenerator2 = this.i;
        if (nvsIconGenerator2 != null) {
            nvsIconGenerator2.release();
            this.i = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setOnItemClickedListener(c cVar) {
        this.d = cVar;
    }

    public void setScreenWidth(int i) {
        this.c = i;
        int sequenceWidth = getSequenceWidth() + this.c;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = sequenceWidth;
        setBackgroundColor(0);
        setLayoutParams(layoutParams);
    }

    public void setTimeLine(ITimeline iTimeline) {
        this.b = iTimeline;
        if (!(this.i == null || iTimeline == null)) {
            removeAllViews();
            ArrayList arrayList = this.h;
            arrayList.clear();
            int videoTrackCount = this.b.getVideoTrackCount();
            int i = 1;
            if (videoTrackCount >= 1) {
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    if (i >= videoTrackCount) {
                        break;
                    }
                    spa videoTrack = this.b.getVideoTrack(i);
                    if (videoTrack != null) {
                        int u2 = videoTrack.u2();
                        for (int i2 = 0; i2 < u2; i2++) {
                            arrayList2.add((ipa) videoTrack.O3(i2));
                        }
                    }
                    i++;
                }
                if (!tj4.b(arrayList2)) {
                    Collections.sort(arrayList2, new qah());
                    TreeMap treeMap = new TreeMap();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ipa ipa = (ipa) it.next();
                        long inPoint = ipa.getInPoint();
                        List list = (List) treeMap.get(Long.valueOf(inPoint));
                        if (list == null) {
                            list = new ArrayList();
                            treeMap.put(Long.valueOf(inPoint), list);
                        }
                        list.add(ipa);
                    }
                    if (!treeMap.isEmpty()) {
                        for (Long l : treeMap.keySet()) {
                            List list2 = (List) treeMap.get(l);
                            int size = list2.size() - 1;
                            while (size >= 0 && (list2.size() <= 3 || size + 3 != list2.size() - 1)) {
                                ipa ipa2 = (ipa) list2.get(size);
                                long inPoint2 = ipa2.getInPoint();
                                long outPoint = ipa2.getOutPoint();
                                if (inPoint2 >= 0 && outPoint >= 0 && inPoint2 < outPoint) {
                                    if (outPoint > this.b.getDuration()) {
                                        outPoint = this.b.getDuration();
                                    }
                                    xmm xmm = xmm.f12190a;
                                    Context context = zt4.f13129a;
                                    xmm.getClass();
                                    int i3 = this.c / 2;
                                    int i4 = this.e;
                                    PipSelectorTab pipSelectorTab = new PipSelectorTab(this.f15811a);
                                    this.j = getSequenceWidth();
                                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(((int) xmm.e(outPoint - inPoint2, zt4.f13129a)) + i4, -1);
                                    layoutParams.setMargins((i3 + ((int) xmm.e(inPoint2, context))) - i4, 0, 0, 0);
                                    pipSelectorTab.setLayoutParams(layoutParams);
                                    Message message = new Message();
                                    b bVar = new b();
                                    ipa2.getFilePath();
                                    bVar.f15813a = pipSelectorTab;
                                    message.obj = bVar;
                                    pipSelectorTab.c.setTranslationX((float) (this.f * size));
                                    Bitmap iconFromCache = this.i.getIconFromCache(ipa2.O0(), ipa2.s(), 0);
                                    if (iconFromCache != null) {
                                        pipSelectorTab.setThumbViewImage(iconFromCache);
                                    } else {
                                        this.g.put(Long.valueOf(this.i.getIcon(ipa2.O0(), ipa2.s(), 0)), bVar);
                                    }
                                    pipSelectorTab.setOnTabClickListener(new b(this, ipa2));
                                    addView(pipSelectorTab);
                                    arrayList.add(pipSelectorTab);
                                }
                                size--;
                            }
                        }
                    }
                }
            }
        }
    }

    public PipSelector(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15811a = context;
    }

    public void setPixelPerMicrosecond(double d) {
    }
}
