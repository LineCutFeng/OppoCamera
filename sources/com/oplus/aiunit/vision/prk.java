package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.aiunit.vision.j16;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SingleEditDialog.kt */
@SourceDebugExtension({"SMAP\nSingleEditDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleEditDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditDialog\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,344:1\n107#2:345\n79#2,22:346\n107#2:368\n79#2,22:369\n58#3,23:391\n93#3,3:414\n49#3:417\n65#3,16:418\n93#3,3:434\n*S KotlinDebug\n*F\n+ 1 SingleEditDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditDialog\n*L\n153#1:345\n153#1:346,22\n158#1:368\n158#1:369,22\n280#1:391,23\n280#1:414,3\n294#1:417\n294#1:418,16\n294#1:434,3\n*E\n"})
/* loaded from: classes9.dex */
public final class prk {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8659a;
    public j16 b;
    public COUIEditText c;
    public b f;
    public Integer g;
    public Integer h;
    public int j;
    public final InputMethodManager k;
    public boolean l;
    public String n;
    public String o;
    public int p;
    public String d = "";
    public String e = "";
    public String i = "";
    public boolean m = true;
    public final Lazy q = LazyKt.lazy(new c(this));

    /* compiled from: SingleEditDialog.kt */
    @SourceDebugExtension({"SMAP\nSingleEditDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleEditDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditDialog$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public b f8660a;
        public Context b;
        public Integer f;
        public Integer g;
        public Integer h;
        public Integer i;
        public String c = "";
        public String d = "";
        public String e = "";
        public boolean j = true;

        public final prk a() {
            int i;
            String str;
            Context context = this.b;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            prk prk = new prk(context);
            prk.d = this.c;
            prk.f = this.f8660a;
            prk.e = this.d;
            prk.g = this.g;
            prk.h = this.f;
            prk.i = this.e;
            prk.m = this.j;
            Context context3 = this.b;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            Integer num = this.h;
            if (num != null) {
                i = num.intValue();
            } else {
                i = R$string.common_toast_file_name_illegal;
            }
            String string = context3.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            prk.n = string;
            Integer num2 = this.i;
            if (num2 != null) {
                int intValue = num2.intValue();
                Context context4 = this.b;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context4 = null;
                }
                str = context4.getString(intValue);
            } else {
                str = null;
            }
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                Context context5 = this.b;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context2 = context5;
                }
                sb.append(context2.getResources().getString(R$string.common_invalid_character));
                sb.append("\n \\ / : * ? \" < > |");
                str = sb.toString();
            }
            prk.o = str;
            return prk;
        }

        public final void b(String str) {
            if (str == null) {
                str = "";
            }
            this.d = str;
        }

        public final void c(String str) {
            if (str == null) {
                str = "";
            }
            this.e = str;
        }

        public final void d(String str) {
            if (str == null) {
                str = "";
            }
            this.c = str;
        }
    }

    /* compiled from: SingleEditDialog.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a();

        void b(String str);
    }

    /* compiled from: SingleEditDialog.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ViewTreeObserver.OnGlobalLayoutListener> {
        final /* synthetic */ prk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(prk prk) {
            super(0);
            this.this$0 = prk;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x002d, code lost:
            if (r0.isFocused() == true) goto L_0x0031;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final void invoke$lambda$0(com.oplus.aiunit.vision.prk r4) {
            /*
                java.lang.String r0 = "this$0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                android.content.Context r0 = r4.f8659a
                android.content.res.Resources r0 = r0.getResources()
                android.content.res.Configuration r0 = r0.getConfiguration()
                int r0 = r0.orientation
                int r1 = r4.p
                if (r0 != r1) goto L_0x0017
                goto L_0x003c
            L_0x0017:
                com.oplus.aiunit.vision.srk r1 = new com.oplus.aiunit.vision.srk
                r1.<init>(r4, r0)
                java.lang.String r2 = "SingleEditDialog"
                r3 = 3
                com.oplus.aiunit.vision.kg8.c(r2, r3, r1)
                r4.p = r0
                com.coui.appcompat.edittext.COUIEditText r0 = r4.c
                if (r0 == 0) goto L_0x0030
                boolean r0 = r0.isFocused()
                r1 = 1
                if (r0 != r1) goto L_0x0030
                goto L_0x0031
            L_0x0030:
                r1 = 0
            L_0x0031:
                if (r1 == 0) goto L_0x003c
                android.view.inputmethod.InputMethodManager r0 = r4.k
                if (r0 == 0) goto L_0x003c
                com.coui.appcompat.edittext.COUIEditText r4 = r4.c
                r0.restartInput(r4)
            L_0x003c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.prk.c.invoke$lambda$0(com.oplus.aiunit.vision.prk):void");
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewTreeObserver.OnGlobalLayoutListener invoke() {
            return new rrk(this.this$0);
        }
    }

    public prk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8659a = context;
        String string = context.getResources().getString(R$string.common_toast_file_name_illegal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.n = string;
        this.o = context.getResources().getString(R$string.common_invalid_character) + "\n \\ / : * ? \" < > |";
        this.p = context.getResources().getConfiguration().orientation;
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.k = (InputMethodManager) systemService;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r0.f() == true) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r2 = this;
            com.oplus.aiunit.vision.j16 r0 = r2.b
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.f()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 == 0) goto L_0x0016
            com.oplus.aiunit.vision.j16 r0 = r2.b
            if (r0 == 0) goto L_0x0016
            r0.b()
        L_0x0016:
            com.oplus.aiunit.vision.j16 r0 = r2.b
            if (r0 == 0) goto L_0x0037
            android.view.Window r0 = r0.e()
            if (r0 == 0) goto L_0x0037
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L_0x0037
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L_0x0037
            kotlin.Lazy r2 = r2.q
            java.lang.Object r2 = r2.getValue()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r2 = (android.view.ViewTreeObserver.OnGlobalLayoutListener) r2
            r0.removeOnGlobalLayoutListener(r2)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.prk.a():void");
    }

    public final void b() {
        int i;
        Editable editable;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        COUIEditText cOUIEditText = this.c;
        if (cOUIEditText == null || cOUIEditText.getText() == null) {
            Integer num = this.h;
            if (num != null) {
                i = num.intValue();
            } else {
                i = R$string.common_edit_text_hint;
            }
            kim.g(i);
            return;
        }
        COUIEditText cOUIEditText2 = this.c;
        if (cOUIEditText2 != null) {
            editable = cOUIEditText2.getText();
        } else {
            editable = null;
        }
        String valueOf = String.valueOf(editable);
        int length = valueOf.length() - 1;
        boolean z4 = false;
        int i6 = 0;
        boolean z5 = false;
        while (i6 <= length) {
            if (!z5) {
                i5 = i6;
            } else {
                i5 = length;
            }
            if (Intrinsics.compare((int) valueOf.charAt(i5), 32) <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z5) {
                if (!z3) {
                    z5 = true;
                } else {
                    i6++;
                }
            } else if (!z3) {
                break;
            } else {
                length--;
            }
        }
        String obj = valueOf.subSequence(i6, length + 1).toString();
        if (obj.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Integer num2 = this.h;
            if (num2 != null) {
                i4 = num2.intValue();
            } else {
                i4 = R$string.common_edit_text_hint;
            }
            kim.g(i4);
            return;
        }
        String str = StringsKt__StringsJVMKt.replace$default(obj, ".", "", false, 4, (Object) null);
        int length2 = str.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length2) {
            if (!z6) {
                i3 = i7;
            } else {
                i3 = length2;
            }
            if (Intrinsics.compare((int) str.charAt(i3), 32) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z6) {
                if (!z2) {
                    z6 = true;
                } else {
                    i7++;
                }
            } else if (!z2) {
                break;
            } else {
                length2--;
            }
        }
        if (str.subSequence(i7, length2 + 1).toString().length() == 0) {
            z4 = true;
        }
        if (z4 || (StringsKt__StringsJVMKt.startsWith$default(obj, ".", false, 2, null))) {
            Integer num3 = this.g;
            if (num3 != null) {
                i2 = num3.intValue();
            } else {
                i2 = R$string.common_create_album_invalid_string;
            }
            kim.g(i2);
            return;
        }
        this.l = true;
        b bVar = this.f;
        if (bVar != null) {
            bVar.b(obj);
        }
    }

    public final void c() {
        boolean z;
        Button button;
        COUIEditText cOUIEditText;
        Window e;
        Button button2;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        j16 j16 = this.b;
        boolean z2 = false;
        if (j16 == null || !j16.f()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.l = false;
            j16.a aVar = new j16.a(this.f8659a);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
            cOUIAlertDialogBuilder.setPositiveButton(R$string.common_save, (DialogInterface.OnClickListener) new nld(this, 1));
            cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) new mrk(0));
            aVar.c = new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.nrk
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    prk.b bVar;
                    prk prk = prk.this;
                    Intrinsics.checkNotNullParameter(prk, "this$0");
                    if (!prk.l && (bVar = prk.f) != null) {
                        bVar.a();
                    }
                }
            };
            aVar.j(this.d);
            j16 j162 = (j16) aVar.a();
            j162.k();
            if (this.e.length() > 0) {
                z2 = true;
            }
            AlertDialog alertDialog = j162.b;
            COUIEditText cOUIEditText2 = null;
            if (alertDialog != null) {
                button = alertDialog.getButton(-1);
            } else {
                button = null;
            }
            if (button != null) {
                button.setEnabled(z2);
            }
            Window e2 = j162.e();
            if (!(e2 == null || (decorView = e2.getDecorView()) == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null)) {
                viewTreeObserver.addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) this.q.getValue());
            }
            this.b = j162;
            if (!this.m) {
                AlertDialog alertDialog2 = j162.b;
                if (alertDialog2 != null) {
                    button2 = alertDialog2.getButton(-1);
                } else {
                    button2 = null;
                }
                if (button2 != null) {
                    button2.setOnClickListener(new f84(this, 1));
                }
            }
            String str = this.e;
            String str2 = this.i;
            j16 j163 = this.b;
            if (j163 != null) {
                cOUIEditText = (COUIEditText) j163.c(R$id.edit_text);
            } else {
                cOUIEditText = null;
            }
            if (Intrinsics.areEqual(cOUIEditText, this.c)) {
                kg8.e("SingleEditDialog", "setEditText: inited,editText", null);
            } else {
                if (cOUIEditText != null) {
                    str.length();
                    jyl.a(cOUIEditText, new fyl(this.n));
                    jyl.a(cOUIEditText, new eyl(this.o));
                    this.j = RangesKt.coerceAtLeast(str.length(), 50);
                    cOUIEditText.setHint(str2);
                    cOUIEditText.setText(str);
                    cOUIEditText.selectAll();
                    cOUIEditText.setOnClickListener(new lrk());
                    cOUIEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.oplus.aiunit.vision.ork
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                            prk prk = prk.this;
                            Intrinsics.checkNotNullParameter(prk, "this$0");
                            if (i == 6) {
                                prk.b();
                                return true;
                            } else if (keyEvent == null || keyEvent.getAction() != 1) {
                                return true;
                            } else {
                                if (keyEvent.getKeyCode() != 66) {
                                    return false;
                                }
                                prk.b();
                                return true;
                            }
                        }
                    });
                    cOUIEditText.setOnTouchListener(new bql(1));
                    cOUIEditText.addTextChangedListener(new qrk(cOUIEditText, this));
                    cOUIEditText.addTextChangedListener(new trk(cOUIEditText, this));
                    cOUIEditText2 = cOUIEditText;
                }
                this.c = cOUIEditText2;
            }
            COUIEditText cOUIEditText3 = this.c;
            if (cOUIEditText3 != null) {
                cOUIEditText3.setFocusable(true);
                cOUIEditText3.requestFocus();
                j16 j164 = this.b;
                if (j164 != null && (e = j164.e()) != null) {
                    e.setSoftInputMode(5);
                }
            }
        }
    }

    public final void d() {
        j16 j16 = this.b;
        if (j16 != null) {
            j16.m();
        }
    }
}
