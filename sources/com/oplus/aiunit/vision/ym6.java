package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: EditorNavigateState.java */
/* loaded from: classes10.dex */
public abstract class ym6 extends zd6 implements w9e {
    public zm6 p;
    public hs6.b q = null;
    public boolean r = false;
    public int s = -1;
    public final Handler t = new Handler(Looper.getMainLooper());

    public ym6(String str, q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super(str, q8h, relativeLayout, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public boolean B() {
        ljk ljk = this.g;
        if (ljk == null || !ljk.z()) {
            super.B();
            return true;
        }
        Q(this.e, new ap6(this, 1));
        return true;
    }

    public abstract zm6 T();

    public void U() {
        this.b.F(0);
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.D();
        }
        this.b.F.h(this);
        ((ConcurrentHashMap) cbl.f2714a.getValue()).clear();
    }

    public abstract void V(int i);

    @Override // com.oplus.aiunit.vision.w9e
    public void d(int i, View view) {
        P(false);
        O(false);
        this.s = view.getId();
        hs6.b bVar = this.q;
        if (bVar != null) {
            bVar.c();
        }
        if (!this.r) {
            k3c.a(new StringBuilder("onEditorStateIconClick, mIsEditPhotoPageLoaded: "), this.r, "EditorNavigateState", null);
        } else {
            this.t.postDelayed(new xm6(this), 33);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public void n(View view) {
        ljk ljk = this.g;
        if (ljk == null || !ljk.z()) {
            U();
            return;
        }
        Q(this.e, new DialogInterface.OnClickListener(this) { // from class: com.oplus.aiunit.vision.wm6

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f11760a;

            {
                this.f11760a = r1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((ym6) this.f11760a).U();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zd6
    public void o() {
        kg8.d("EditorNavigateState", "clickDone, name = " + this.l + ", this = " + this);
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.L(new a());
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public pe6 r() {
        zm6 T = T();
        this.p = T;
        T.A = this;
        T.B = new tnk(this);
        return T;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public void t() {
        super.t();
        zm6 zm6 = this.p;
        if (zm6 != null) {
            zm6.A = null;
            zm6.B = null;
        }
    }

    /* compiled from: EditorNavigateState.java */
    /* loaded from: classes10.dex */
    public class a implements zd6.b {

        /* compiled from: EditorNavigateState.java */
        /* renamed from: com.oplus.aiunit.vision.ym6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public class RunnableC0586a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Uri f12612a;
            public final /* synthetic */ fue b;
            public final /* synthetic */ fue c;
            public final /* synthetic */ Bitmap d;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            public RunnableC0586a(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
                this.f12612a = uri;
                this.b = fue;
                this.c = fue2;
                this.d = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = new StringBuilder("clickDone, run(). name = ");
                a aVar = a.this;
                sb.append(ym6.this.l);
                sb.append(", this = ");
                sb.append(this);
                kg8.e("EditorNavigateState", sb.toString(), null);
                ym6 ym6 = ym6.this;
                r86 r86 = ym6.b;
                if (r86 != null) {
                    r86.A(this.f12612a, this.b, this.c, this.d);
                    if (!ym6.b.v()) {
                        ym6.U();
                    } else {
                        ym6.b.F(1);
                    }
                }
            }
        }

        /* compiled from: EditorNavigateState.java */
        /* loaded from: classes10.dex */
        public class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f12613a;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b(int i) {
                this.f12613a = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = new StringBuilder("onSaveFileTip, tip = ");
                int i = this.f12613a;
                sb.append(i);
                sb.append(", this = ");
                sb.append(this);
                kg8.d("EditorNavigateState", sb.toString());
                r86 r86 = ym6.this.b;
                if (r86 != null) {
                    r86.B(i);
                }
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            if (i != 0) {
                ym6.this.f.post(new b(i));
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            ym6.this.f.post(new RunnableC0586a(uri, fue, fue2, bitmap));
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
        }
    }
}
