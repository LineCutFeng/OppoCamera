package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.r86;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: EditorBaseState.java */
/* loaded from: classes10.dex */
public abstract class zd6 {
    public r86 b;
    public final PhotoEditorView c;
    public final q8h d;
    public final Context e;
    public final ViewGroup f;
    @Nullable
    public ljk g;
    public jkd j;
    public final String l;
    public er4 n;
    public e o;

    /* renamed from: a  reason: collision with root package name */
    public final PhotoEditorView.PreviewMode f12946a = PhotoEditorView.PreviewMode.PREVIEW;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public pe6 h = r();

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes10.dex */
    public class a implements b {

        /* compiled from: EditorBaseState.java */
        /* renamed from: com.oplus.aiunit.vision.zd6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public class RunnableC0606a implements Runnable {
            public RunnableC0606a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                kg8.e("EditorBaseState", "clickDone, run() this = " + this, null);
                a aVar = a.this;
                boolean z = zd6.this.g.z();
                zd6 zd6 = zd6.this;
                if (!z) {
                    zd6.g.R();
                }
                if (zd6.j.b()) {
                    zd6.j.a(500);
                    zd6.j.f9614a = new kok(this, 4);
                    return;
                }
                zd6.b.F.h(zd6);
            }
        }

        /* compiled from: EditorBaseState.java */
        /* loaded from: classes10.dex */
        public class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Uri f12949a;
            public final /* synthetic */ fue b;
            public final /* synthetic */ fue c;
            public final /* synthetic */ Bitmap d;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
                this.f12949a = uri;
                this.b = fue;
                this.c = fue2;
                this.d = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                r86 r86 = zd6.this.b;
                if (r86 != null) {
                    r86.A(this.f12949a, this.b, this.c, this.d);
                    zd6.this.b.F(1);
                }
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            zd6.this.j.a(500);
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            zd6 zd6 = zd6.this;
            zd6.j.a(500);
            zd6.f.post(new b(uri, fue, fue2, bitmap));
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
            zd6.this.f.post(new RunnableC0606a());
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
            kg8.e("EditorBaseState", "clickDone, onPrepared() this = " + this, null);
            zd6.this.j.e(0);
        }
    }

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes10.dex */
    public interface b {
        void a(int i);

        void b(Uri uri, fue fue, fue fue2, Bitmap bitmap);

        void c(boolean z);

        void onPrepared();
    }

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes10.dex */
    public interface c {
    }

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes10.dex */
    public class d implements c {
        public d() {
        }

        public final void a(int i) {
            zd6 zd6 = zd6.this;
            if (i == -3) {
                zd6.i(zd6, true);
            } else if (i == -1) {
                zd6.i(zd6, false);
            }
        }
    }

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes10.dex */
    public interface e {
    }

    public zd6(String str, q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        RectF rectF;
        this.l = str;
        this.d = q8h;
        Context v0 = q8h.v0();
        this.e = v0;
        this.f = viewGroup;
        this.c = photoEditorView;
        cy8 cy8 = photoEditorView.A;
        if (cy8 != null) {
            rectF = cy8.t();
        } else {
            rectF = null;
        }
        this.j = new jkd(v0, rectF, 0);
        H(false, false);
    }

    public static void i(zd6 zd6, boolean z) {
        ArrayList arrayList;
        boolean z2;
        OperationType operationType;
        ljk ljk = zd6.g;
        if (ljk != null) {
            if ((ljk instanceof abl) || (ljk instanceof avh)) {
                ljk.c.k = z;
            }
            e eVar = zd6.o;
            if (eVar != null) {
                ks6 ks6 = (ks6) ((eok) eVar).f3785a;
                StickerView stickerView = ks6.p.H;
                if (stickerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                    stickerView = null;
                }
                if (stickerView != null) {
                    StickerView stickerView2 = ks6.p.H;
                    if (stickerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                        stickerView2 = null;
                    }
                    List<String> allTags = stickerView2.getAllTags();
                    if (allTags != null && allTags.contains("EditorStickerUIController")) {
                        ks6.p.A0(ks6.q.v, 0, "");
                    }
                }
            }
            if (zd6.g.L(new de6(zd6)) == 0) {
                vn6 vn6 = zd6.b.G;
                ewn ewn = vn6.f11337a;
                sua sua = vn6.b.f11340a;
                if (sua instanceof isn) {
                    isn isn = (isn) sua;
                    tyn a2 = ewn.a();
                    if (a2 == null || (operationType = a2.c) == null) {
                        operationType = OperationType.WATERMARK_OPERATION_NONE;
                    }
                    i0o.c(0, operationType.ordinal(), isn);
                }
                int f = zd6.b.G.g.b.f() + 1;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((ConcurrentHashMap) cbl.f2714a.getValue()).entrySet()) {
                    if (((Number) entry.getKey()).intValue() < f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (((x9l) entry2.getValue()).f12022a) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((x9l) entry3.getValue()).b);
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((kal) it.next()).toString());
                }
                List take = CollectionsKt.take(arrayList3, 10);
                String str = null;
                String str2 = CollectionsKt___CollectionsKt.joinToString$default(take, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null);
                kg8.e("StickerTrackHelper", "[trackStickerInfo] data is :" + str2, null);
                cbl.a("2006025010", new fbl(str2));
                ((ConcurrentHashMap) cbl.f2714a.getValue()).clear();
                pe6 pe6 = zd6.h;
                if (pe6 instanceof so6) {
                    so6 so6 = (so6) pe6;
                    Uri uri = zd6.b.t;
                    kge<Integer> kge = c9h.f2690a;
                    synchronized (c9h.class) {
                        kge<Integer> kge2 = c9h.f2690a;
                        synchronized (kge2) {
                            int i = kge2.b;
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 <= i; i2++) {
                                arrayList.add(kge2.f6302a.get(i2));
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            str = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null);
                        }
                    }
                    so6.getClass();
                    BuildersKt.launch(y41.f12395a, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new oo6(so6, uri, str));
                }
            }
        }
    }

    public boolean A() {
        return this instanceof ug6;
    }

    public boolean B() {
        n(null);
        return true;
    }

    public void C() {
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.E(true);
        }
    }

    public void F(boolean z) {
        nl.f("onJobEnd, succeed = ", z, "EditorBaseState", null);
        pe6 pe6 = this.h;
        if (pe6 != null) {
            pe6.c0(z);
        }
        this.j.a(500);
    }

    public void G() {
        this.j.e(500);
    }

    public final void H(boolean z, boolean z2) {
        this.f.post(new Runnable(z, z2) { // from class: com.oplus.aiunit.vision.sd6
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                pe6 pe6 = zd6.this.h;
                if (pe6 != null) {
                    pe6.z(this.b, this.c);
                }
            }
        });
    }

    public boolean I(MotionEvent motionEvent) {
        ljk ljk = this.g;
        if (ljk != null) {
            return ljk.N(motionEvent);
        }
        return false;
    }

    public void J(boolean z) {
        this.f.post(new Runnable(z) { // from class: com.oplus.aiunit.vision.ud6
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                pe6 pe6 = zd6.this.h;
                if (pe6 != null) {
                    boolean z2 = this.b;
                    pe6.p0(z2);
                    pe6.x0(z2);
                }
            }
        });
    }

    public void K(boolean z) {
        kg8.d("EditorBaseState", "pause, name = " + this.l + ", isActivityPause = " + z + ", this = " + this);
        q8h q8h = this.d;
        q8h.e1().g();
        try {
            pe6 pe6 = this.h;
            if (pe6 != null) {
                pe6.f0(z);
            }
            ljk ljk = this.g;
            if (ljk != null) {
                ljk.I();
            }
        } finally {
            q8h.e1().e();
        }
    }

    public void L(boolean z, boolean z2, boolean z3, bs6 bs6) {
        kg8.e("EditorBaseState", "[pause]:hasAnimal = true", null);
        q8h q8h = this.d;
        q8h.e1().g();
        try {
            pe6 pe6 = this.h;
            if (pe6 != null) {
                pe6.u0(false);
            }
            GLSplitMenu b2 = q8h.F0().b();
            if (b2 != null) {
                b2.K(0);
                b2.U(EventType.SCENE_MODE_LEARNING, AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
            }
            com.oplus.gallery.pictureeditorpage.gl.widget.a e2 = q8h.V0().e();
            if (e2 != null) {
                e2.K(0);
                e2.f0(EventType.SCENE_MODE_LEARNING, AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
            }
            q8h.r0().y(0);
            this.c.O(this.b.z());
            ljk ljk = this.g;
            if (ljk != null) {
                ljk.I();
            }
        } finally {
            q8h.e1().e();
        }
    }

    public void M() {
        pe6 pe6 = this.h;
        if (pe6 != null) {
            pe6.l0();
        }
    }

    public void N(boolean z) {
        kg8.e("EditorBaseState", "resume, name = " + this.l + ", isActivityResume = " + z + ", this = " + this, null);
        q8h q8h = this.d;
        q8h.e1().g();
        try {
            pe6 pe6 = this.h;
            if (pe6 != null) {
                pe6.m0(z);
            }
            ljk ljk = this.g;
            if (ljk != null) {
                if (z && ljk.o) {
                    kg8.e("EditorBaseState", "resume, mSheet.isActive() = ", null);
                    this.g.I();
                }
                this.g.K();
            }
            PhotoEditorView photoEditorView = this.c;
            if (photoEditorView != null) {
                photoEditorView.G = z();
                photoEditorView.D = y();
                photoEditorView.z = this.f12946a;
            }
        } finally {
            q8h.e1().e();
        }
    }

    public final void O(boolean z) {
        EditorBottomActionBar editorBottomActionBar;
        pe6 pe6 = this.h;
        if (pe6 != null && (editorBottomActionBar = pe6.k) != null) {
            editorBottomActionBar.setButtonsClickable(z);
        }
    }

    public final void P(boolean z) {
        ControlledRelativeLayout controlledRelativeLayout;
        pe6 pe6 = this.h;
        if (pe6 != null && (controlledRelativeLayout = pe6.g) != null) {
            controlledRelativeLayout.setMenuClickable(z);
            pe6.v = z;
        }
    }

    public final void Q(Context context, DialogInterface.OnClickListener onClickListener) {
        if (context == null) {
            kg8.o("EditorBaseState", "showCancelDialog error, context is null", null);
            return;
        }
        er4 er4 = this.n;
        if (er4 == null || !er4.f()) {
            er4.a aVar = new er4.a(context);
            int i = R$string.picture3d_editor_text_abandon_amend;
            uj8 uj8 = new uj8(1, this, onClickListener);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setNeutralButton(i, (DialogInterface.OnClickListener) uj8);
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) new u7c());
            aVar.i(R$string.picture3d_editor_text_abandon_current_modify);
            er4 k = aVar.a();
            k.k();
            this.n = k;
            return;
        }
        kg8.o("EditorBaseState", "showCancelDialog error, dialog already exists or isShowing", null);
    }

    public void R() {
        q8h q8h = this.d;
        q8h.e1().g();
        try {
            if (!this.k) {
                pe6 pe6 = this.h;
                if (pe6 != null) {
                    pe6.v0();
                }
                ljk ljk = this.g;
                if (ljk != null && ljk.n) {
                    ljk.M();
                }
            }
        } finally {
            q8h.e1().e();
        }
    }

    public void S(boolean z) {
        PhotoEditorView photoEditorView;
        int i;
        r86.b bVar = this.b.E;
        bVar.getClass();
        RectF D = D(new RectF(bVar.o));
        if (D != null && (photoEditorView = this.c) != null) {
            if (photoEditorView.F) {
                i = 2;
            } else {
                i = 1;
            }
            photoEditorView.W(D, z, i);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zd6) {
            String str = this.l;
            if (!TextUtils.isEmpty(str) && str.equals(((zd6) obj).l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final void l(zd6 zd6) {
        j(zd6);
        this.b.F.d(zd6);
    }

    public void n(View view) {
        kg8.d("EditorBaseState", "clickCancel, name = " + this.l + ", this = " + this);
        pe6 pe6 = this.h;
        if (pe6 != null) {
            pe6.getClass();
        }
        this.b.E.p = true;
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.D();
        }
        this.b.F.h(this);
        k();
    }

    public void o() {
        kg8.d("EditorBaseState", "clickDone, name = " + this.l + ", this = " + this);
        pe6 pe6 = this.h;
        if (pe6 != null) {
            pe6.getClass();
        }
        this.b.E.p = true;
        P(false);
        O(false);
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.L(new a());
        }
    }

    public void p() {
        kg8.d("EditorBaseState", "create, name = " + this.l + ", this = " + this);
        q8h q8h = this.d;
        q8h.e1().g();
        try {
            pe6 pe6 = this.h;
            if (pe6 != null) {
                pe6.A();
            }
            ljk ljk = this.g;
            if (ljk != null) {
                ljk.F();
            }
            PhotoEditorView photoEditorView = this.c;
            if (photoEditorView != null) {
                photoEditorView.G = z();
                photoEditorView.D = y();
            }
        } finally {
            q8h.e1().e();
        }
    }

    public abstract ljk q();

    public abstract pe6 r();

    public void s(int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        PhotoEditorView photoEditorView = this.c;
        if (!(photoEditorView == null || this.b == null || !z)) {
            boolean z3 = false;
            photoEditorView.u(0, 0, i3 - i, i4 - i2);
            if (!A() || this.m) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.b.E.p || z2) {
                z3 = true;
            }
            S(z3);
            this.m = true;
        }
        if (this.h != null) {
            this.f.post(new Runnable(z, i, i2, i3, i4) { // from class: com.oplus.aiunit.vision.wd6
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zd6.this.h.D(this.b);
                }
            });
        }
    }

    public void t() {
        r86 r86;
        StringBuilder sb = new StringBuilder("destroy, name = ");
        String str = this.l;
        sb.append(str);
        sb.append(", mIsDestroy = ");
        sb.append(this.k);
        sb.append(", this = ");
        sb.append(this);
        kg8.e("EditorBaseState", sb.toString(), null);
        q8h q8h = this.d;
        if (q8h != null) {
            q8h.e1().g();
            try {
                if (!this.k) {
                    jkd jkd = this.j;
                    if (jkd != null) {
                        jkd.a(0);
                    }
                    pe6 pe6 = this.h;
                    if (pe6 != null) {
                        pe6.G();
                    }
                    ljk ljk = this.g;
                    if (ljk != null && ljk.n) {
                        ljk.G();
                    }
                    this.k = true;
                    q8h.e1().e();
                    if ((!"SuperText".equals(str)) && (r86 = this.b) != null) {
                        PhotoEditorView photoEditorView = r86.s;
                        r86.b bVar = r86.E;
                        bVar.getClass();
                        photoEditorView.W(new RectF(bVar.o), true, 2);
                    }
                }
            } finally {
                q8h.e1().e();
            }
        }
    }

    public void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        this.b = r86;
        ljk q = q();
        this.g = q;
        q.A(q8h, photoEditorView, this, r86.G);
    }

    public boolean x() {
        return this instanceof ni6;
    }

    public abstract boolean y();

    public abstract boolean z();

    public void k() {
    }

    public void u() {
    }

    public RectF D(RectF rectF) {
        return rectF;
    }

    public void E(boolean z) {
    }

    public void j(zd6 zd6) {
    }

    public void v(boolean z) {
    }
}
