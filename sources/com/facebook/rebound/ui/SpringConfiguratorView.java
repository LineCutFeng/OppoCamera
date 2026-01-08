package com.facebook.rebound.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TableLayout;
import android.widget.TextView;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.i4l;
import com.oplus.aiunit.vision.lbd;
import com.oplus.aiunit.vision.m9n;
import com.oplus.aiunit.vision.t4l;
import com.oplus.aiunit.vision.u4l;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes5.dex */
public class SpringConfiguratorView extends FrameLayout {
    public static final DecimalFormat l = new DecimalFormat("#.#");

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1363a;
    public final f4l b;
    public final float c;
    public final float d;
    public final int e;
    public SeekBar f;
    public SeekBar g;
    public Spinner h;
    public TextView i;
    public TextView j;
    public h4l k;

    /* loaded from: classes5.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            f4l f4l = SpringConfiguratorView.this.b;
            double d = 1.0d;
            if (f4l.f == 1.0d) {
                d = 0.0d;
            }
            f4l.e(d);
            return true;
        }
    }

    /* loaded from: classes5.dex */
    public class d extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final Context f1367a;
        public final ArrayList b = new ArrayList();

        public d(Context context) {
            this.f1367a = context;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return (long) i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView;
            if (view == null) {
                textView = new TextView(this.f1367a);
                textView.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
                SpringConfiguratorView springConfiguratorView = SpringConfiguratorView.this;
                int a2 = m9n.a(12.0f, springConfiguratorView.getResources());
                textView.setPadding(a2, a2, a2, a2);
                textView.setTextColor(springConfiguratorView.e);
            } else {
                textView = (TextView) view;
            }
            textView.setText((CharSequence) this.b.get(i));
            return textView;
        }
    }

    public SpringConfiguratorView(Context context) {
        this(context, null);
    }

    public SpringConfiguratorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SpringConfiguratorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.f1363a = arrayList;
        int argb = Color.argb(255, 225, 225, 225);
        this.e = argb;
        u4l e2 = u4l.e();
        i4l i4l = i4l.b;
        d dVar = new d(context);
        Resources resources = getResources();
        this.d = (float) m9n.a(40.0f, resources);
        this.c = (float) m9n.a(280.0f, resources);
        f4l b2 = e2.b();
        this.b = b2;
        b bVar = new b();
        b2.d(1.0d, true);
        b2.e(1.0d);
        b2.a(bVar);
        Resources resources2 = getResources();
        int a2 = m9n.a(5.0f, resources2);
        int a3 = m9n.a(10.0f, resources2);
        int a4 = m9n.a(20.0f, resources2);
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(0, 0, a2, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, m9n.a(300.0f, resources2)));
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.setMargins(0, a4, 0, 0);
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout2.setBackgroundColor(Color.argb(100, 0, 0, 0));
        frameLayout.addView(frameLayout2);
        this.h = new Spinner(context, 0);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 48;
        layoutParams3.setMargins(a3, a3, a3, 0);
        this.h.setLayoutParams(layoutParams3);
        frameLayout2.addView(this.h);
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(0, 0, 0, m9n.a(80.0f, resources2));
        layoutParams4.gravity = 80;
        linearLayout.setLayoutParams(layoutParams4);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(a3, a3, a3, a4);
        linearLayout2.setPadding(a3, a3, a3, a3);
        linearLayout2.setLayoutParams(layoutParams5);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2);
        SeekBar seekBar = new SeekBar(context);
        this.f = seekBar;
        seekBar.setLayoutParams(layoutParams);
        linearLayout2.addView(this.f);
        TextView textView = new TextView(getContext());
        this.j = textView;
        textView.setTextColor(argb);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(m9n.a(50.0f, resources2), -1);
        this.j.setGravity(19);
        this.j.setLayoutParams(layoutParams6);
        this.j.setMaxLines(1);
        linearLayout2.addView(this.j);
        LinearLayout linearLayout3 = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams7.setMargins(a3, a3, a3, a4);
        linearLayout3.setPadding(a3, a3, a3, a3);
        linearLayout3.setLayoutParams(layoutParams7);
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3);
        SeekBar seekBar2 = new SeekBar(context);
        this.g = seekBar2;
        seekBar2.setLayoutParams(layoutParams);
        linearLayout3.addView(this.g);
        TextView textView2 = new TextView(getContext());
        this.i = textView2;
        textView2.setTextColor(argb);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(m9n.a(50.0f, resources2), -1);
        this.i.setGravity(19);
        this.i.setLayoutParams(layoutParams8);
        this.i.setMaxLines(1);
        linearLayout3.addView(this.i);
        View view = new View(context);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(m9n.a(60.0f, resources2), m9n.a(40.0f, resources2));
        layoutParams9.gravity = 49;
        view.setLayoutParams(layoutParams9);
        view.setOnTouchListener(new a());
        view.setBackgroundColor(Color.argb(255, 0, 164, (int) EventType.SCENE_MODE_VIDEO_CALL));
        frameLayout.addView(view);
        addView(frameLayout);
        c cVar = new c();
        this.f.setMax(100000);
        this.f.setOnSeekBarChangeListener(cVar);
        this.g.setMax(100000);
        this.g.setOnSeekBarChangeListener(cVar);
        this.h.setAdapter((SpinnerAdapter) dVar);
        this.h.setOnItemSelectedListener(new e());
        Map unmodifiableMap = Collections.unmodifiableMap(i4l.f5347a);
        ArrayList arrayList2 = dVar.b;
        arrayList2.clear();
        dVar.notifyDataSetChanged();
        arrayList.clear();
        for (Map.Entry entry : unmodifiableMap.entrySet()) {
            if (entry.getKey() != h4l.c) {
                arrayList.add(entry.getKey());
                arrayList2.add((String) entry.getValue());
                dVar.notifyDataSetChanged();
            }
        }
        h4l h4l = h4l.c;
        arrayList.add(h4l);
        arrayList2.add((String) unmodifiableMap.get(h4l));
        dVar.notifyDataSetChanged();
        dVar.notifyDataSetChanged();
        if (arrayList.size() > 0) {
            this.h.setSelection(0);
        }
        setTranslationY(this.c);
    }

    /* loaded from: classes5.dex */
    public class b implements t4l {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.t4l
        public final void onSpringUpdate(f4l f4l) {
            float f = (float) f4l.c.f3991a;
            SpringConfiguratorView springConfiguratorView = SpringConfiguratorView.this;
            float f2 = springConfiguratorView.d;
            springConfiguratorView.setTranslationY(((springConfiguratorView.c - f2) * f) + f2);
        }

        @Override // com.oplus.aiunit.vision.t4l
        public final void onSpringActivate(f4l f4l) {
        }

        @Override // com.oplus.aiunit.vision.t4l
        public final void onSpringAtRest(f4l f4l) {
        }

        @Override // com.oplus.aiunit.vision.t4l
        public final void onSpringEndStateChange(f4l f4l) {
        }
    }

    /* loaded from: classes5.dex */
    public class c implements SeekBar.OnSeekBarChangeListener {
        public c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            SpringConfiguratorView springConfiguratorView = SpringConfiguratorView.this;
            if (seekBar == springConfiguratorView.f) {
                double d = (double) (((((float) i) * 200.0f) / 100000.0f) + 0.0f);
                springConfiguratorView.k.b = lbd.g(d);
                String format = SpringConfiguratorView.l.format(d);
                TextView textView = springConfiguratorView.j;
                textView.setText("T:" + format);
            }
            if (seekBar == springConfiguratorView.g) {
                double d2 = (double) (((((float) i) * 50.0f) / 100000.0f) + 0.0f);
                springConfiguratorView.k.f4917a = lbd.d(d2);
                String format2 = SpringConfiguratorView.l.format(d2);
                TextView textView2 = springConfiguratorView.i;
                textView2.setText("F:" + format2);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: classes5.dex */
    public class e implements AdapterView.OnItemSelectedListener {
        public e() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            double d;
            SpringConfiguratorView springConfiguratorView = SpringConfiguratorView.this;
            h4l h4l = (h4l) springConfiguratorView.f1363a.get(i);
            springConfiguratorView.k = h4l;
            double d2 = h4l.b;
            double d3 = 0.0d;
            if (d2 == 0.0d) {
                d = 0.0d;
            } else {
                d = ((d2 - 194.0d) / 3.62d) + 30.0d;
            }
            int round = Math.round(((((float) d) - 0.0f) * 100000.0f) / 200.0f);
            double d4 = h4l.f4917a;
            if (d4 != 0.0d) {
                d3 = 8.0d + ((d4 - 25.0d) / 3.0d);
            }
            int round2 = Math.round(((((float) d3) - 0.0f) * 100000.0f) / 50.0f);
            springConfiguratorView.f.setProgress(round);
            springConfiguratorView.g.setProgress(round2);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
