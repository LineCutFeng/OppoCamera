package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.d4i;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.support.dialog.R$style;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorPrivacyWatermarkState.kt */
/* loaded from: classes10.dex */
public final class cp6 extends ym6 {
    public final PhotoEditorView u;
    public yo6 v;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cp6(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("PrivacyWatermark", q8h, relativeLayout, photoEditorView);
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(relativeLayout, "rootView");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        this.u = photoEditorView;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        vrf.b bVar = vrf.l;
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        bVar.getClass();
        if (vrf.b.c(context)) {
            rectF.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_privacy_watermark_bottom_container_bar_height_landscape);
        }
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new gp6(q8h, this.f, this);
    }

    public final void W(String str) {
        d4i d4i;
        jsn jsn;
        c4i f;
        ljk ljk = this.g;
        jsn jsn2 = null;
        r2 = null;
        c4i c4i = null;
        jsn2 = null;
        if (ljk instanceof d4i) {
            d4i = (d4i) ljk;
        } else {
            d4i = null;
        }
        if (d4i != null) {
            isn b0 = d4i.b0();
            if (b0 != null) {
                isn b02 = d4i.b0();
                if (!(b02 == null || (jsn = b02.e) == null)) {
                    isn b03 = d4i.b0();
                    if (!(b03 == null || (f = b03.f()) == null)) {
                        c4i = c4i.a(f, null, str, str, 1);
                    }
                    jsn2 = jsn.a(jsn, null, null, null, null, null, c4i, null, null, null, null, null, false, 8159);
                }
                b0.e = jsn2;
            }
            d4i.a0();
        }
    }

    public final void X(int i) {
        d4i d4i;
        Object[] objArr;
        jsn jsn;
        c4i f;
        String str;
        c4i f2;
        c4i f3;
        PrivacyWatermarkStyle privacyWatermarkStyle;
        ljk ljk = this.g;
        jsn jsn2 = null;
        r3 = null;
        c4i c4i = null;
        jsn2 = null;
        if (ljk instanceof d4i) {
            d4i = (d4i) ljk;
        } else {
            d4i = null;
        }
        if (d4i != null) {
            boolean z = false;
            if (i < 0 || i >= PrivacyWatermarkStyle.values().length) {
                objArr = null;
            } else {
                objArr = 1;
            }
            if (objArr != null) {
                isn b0 = d4i.b0();
                if (!(b0 == null || (f3 = b0.f()) == null || (privacyWatermarkStyle = f3.f2642a) == null || privacyWatermarkStyle.ordinal() != i)) {
                    z = true;
                }
                if (!z) {
                    isn b02 = d4i.b0();
                    if (b02 != null) {
                        isn b03 = d4i.b0();
                        if (!(b03 == null || (jsn = b03.e) == null)) {
                            isn b04 = d4i.b0();
                            if (!(b04 == null || (f = b04.f()) == null)) {
                                PrivacyWatermarkStyle privacyWatermarkStyle2 = PrivacyWatermarkStyle.values()[i];
                                int i2 = d4i.a.f3112a[PrivacyWatermarkStyle.values()[i].ordinal()];
                                if (i2 == 1) {
                                    str = d4i.t().getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                                } else if (i2 == 2) {
                                    str = d4i.t().getResources().getString(R$string.picture_editor_privacy_watermark_for_register);
                                } else if (i2 != 3) {
                                    str = "";
                                } else {
                                    isn b05 = d4i.b0();
                                    if (b05 == null || (f2 = b05.f()) == null) {
                                        str = null;
                                    } else {
                                        str = f2.c;
                                    }
                                }
                                c4i = c4i.a(f, privacyWatermarkStyle2, str, null, 4);
                            }
                            jsn2 = jsn.a(jsn, null, null, null, null, null, c4i, null, null, null, null, null, false, 8159);
                        }
                        b02.e = jsn2;
                    }
                    d4i.a0();
                }
            }
        }
    }

    public final void Y(boolean z) {
        d4i d4i;
        ljk ljk = this.g;
        if (ljk != null) {
            if (ljk instanceof d4i) {
                d4i = (d4i) ljk;
            } else {
                d4i = null;
            }
            if (d4i != null) {
                d4i.c.k = z;
            }
            ljk.L(new a(this));
        }
    }

    public final void Z(int i) {
        sua sua;
        vn6 vn6;
        vn6.g gVar;
        r86 r86 = this.b;
        isn isn = null;
        if (r86 == null || (vn6 = r86.G) == null || (gVar = vn6.b) == null) {
            sua = null;
        } else {
            sua = gVar.f11340a;
        }
        if (sua instanceof isn) {
            isn = (isn) sua;
        }
        if (isn != null) {
            i0o.a(isn, i);
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void o() {
        boolean z;
        vn6.g gVar;
        sua sua;
        qlc qlc;
        vn6 vn6 = this.b.G;
        if (vn6 == null || (gVar = vn6.b) == null || (sua = gVar.f11340a) == null || (qlc = sua.b) == null) {
            z = false;
        } else {
            z = vlc.r(qlc);
        }
        if (!z) {
            Y(false);
        } else if (this.d != null) {
            AlertDialog create = new COUIAlertDialogBuilder(this.e, R$style.COUIAlertDialog_List_Bottom).mo84setTitle(R$string.picture3d_editor_save_olive_dialog_title_backup).setMessage(R$string.picture3d_editor_save_olive_dialog_message_backup).setNeutralButton(R$string.picture3d_editor_save_dialog_overwrite_original, (DialogInterface.OnClickListener) new zo6(this, 0)).setPositiveButton(R$string.picture3d_editor_save_dialog_as_new, (DialogInterface.OnClickListener) new ap6(this, 0)).setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) new bp6()).create();
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            create.show();
            create.getButton(-3).setTextColor(create.getButton(-1).getTextColors());
        }
        Z(0);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        yo6 yo6 = new PhotoEditorView.f() { // from class: com.oplus.aiunit.vision.yo6
            @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.f
            public final void a(int i) {
                cp6 cp6;
                vn6.g gVar;
                yyl yyl;
                cp6 cp62 = cp6.this;
                Intrinsics.checkNotNullParameter(cp62, "this$0");
                if (i == 2) {
                    ljk ljk = cp62.g;
                    Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.privacywatermark.PrivacyWatermarkSheet");
                    d4i d4i = (d4i) ljk;
                    boolean z = true;
                    d4i.u = true;
                    vn6 vn6 = d4i.c;
                    if (vn6 == null || (gVar = vn6.b) == null || (yyl = gVar.e) == null || !yyl.g()) {
                        z = false;
                    }
                    if (z) {
                        d4i.d0();
                    }
                    zd6 zd6 = d4i.e;
                    if (zd6 instanceof cp6) {
                        cp6 = (cp6) zd6;
                    } else {
                        cp6 = null;
                    }
                    if (cp6 != null) {
                        yo6 yo62 = cp6.v;
                        PhotoEditorView photoEditorView = cp6.u;
                        if (yo62 != null) {
                            photoEditorView.o.remove(yo62);
                        } else {
                            photoEditorView.getClass();
                        }
                    }
                }
            }
        };
        this.v = yo6;
        this.u.o.addIfAbsent(yo6);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new d4i();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void u() {
        Z(1);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean x() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    /* compiled from: EditorPrivacyWatermarkState.kt */
    /* loaded from: classes10.dex */
    public static final class a implements zd6.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cp6 f2937a;

        /* compiled from: EditorPrivacyWatermarkState.kt */
        /* renamed from: com.oplus.aiunit.vision.cp6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class RunnableC0138a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ cp6 f2938a;
            public final /* synthetic */ Uri b;
            public final /* synthetic */ fue c;
            public final /* synthetic */ fue d;
            public final /* synthetic */ Bitmap e;

            /* compiled from: EditorPrivacyWatermarkState.kt */
            /* renamed from: com.oplus.aiunit.vision.cp6$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0139a extends Lambda implements Function0<String> {
                final /* synthetic */ cp6 this$0;
                final /* synthetic */ RunnableC0138a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0139a(cp6 cp6, RunnableC0138a aVar) {
                    super(0);
                    this.this$0 = cp6;
                    this.this$1 = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSaveFileComplete], run(). name = " + this.this$0.l + ", this = " + this.this$1;
                }
            }

            /* compiled from: EditorPrivacyWatermarkState.kt */
            /* renamed from: com.oplus.aiunit.vision.cp6$a$a$b */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSaveFileComplete], editorPhotoPage is null return!";
                }
            }

            public RunnableC0138a(cp6 cp6, Uri uri, fue fue, fue fue2, Bitmap bitmap) {
                this.f2938a = cp6;
                this.b = uri;
                this.c = fue;
                this.d = fue2;
                this.e = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                cp6 cp6 = this.f2938a;
                kg8.i("EditorPrivacyWatermarkState", new C0139a(cp6, this), 2);
                r86 r86 = cp6.b;
                if (r86 == null) {
                    kg8.P("EditorPrivacyWatermarkState", null, b.INSTANCE, 2);
                    return;
                }
                r86.A(this.b, this.c, this.d, this.e);
                if (!r86.v()) {
                    cp6.U();
                } else {
                    r86.F(1);
                }
            }
        }

        /* compiled from: EditorPrivacyWatermarkState.kt */
        /* loaded from: classes10.dex */
        public static final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ cp6 f2939a;
            public final /* synthetic */ int b;

            /* compiled from: EditorPrivacyWatermarkState.kt */
            /* renamed from: com.oplus.aiunit.vision.cp6$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0140a extends Lambda implements Function0<String> {
                final /* synthetic */ int $tip;
                final /* synthetic */ b this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0140a(int i, b bVar) {
                    super(0);
                    this.$tip = i;
                    this.this$0 = bVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSaveFileTip], tip = " + this.$tip + ", this = " + this.this$0;
                }
            }

            public b(cp6 cp6, int i) {
                this.f2939a = cp6;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i = this.b;
                kg8.i("EditorPrivacyWatermarkState", new C0140a(i, this), 2);
                r86 r86 = this.f2939a.b;
                if (r86 != null) {
                    r86.B(i);
                }
            }
        }

        public a(cp6 cp6) {
            this.f2937a = cp6;
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            if (i != 0) {
                cp6 cp6 = this.f2937a;
                cp6.f.post(new b(cp6, i));
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(uri, "result");
            Intrinsics.checkNotNullParameter(fue, "itemPath");
            Intrinsics.checkNotNullParameter(fue2, "albumPath");
            Intrinsics.checkNotNullParameter(bitmap, "savedBitmap");
            cp6 cp6 = this.f2937a;
            cp6.f.post(new RunnableC0138a(cp6, uri, fue, fue2, bitmap));
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
        }
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i) {
    }
}
