package com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.oplus.aiunit.vision.an5;
import com.oplus.aiunit.vision.bn5;
import com.oplus.aiunit.vision.cn5;
import com.oplus.aiunit.vision.dn5;
import com.oplus.aiunit.vision.ec7;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.s3o;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$plurals;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DiySizeContentFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizeContentFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDiySizeContentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiySizeContentFragment.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizeContentFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,606:1\n329#2,4:607\n329#2,2:611\n350#2:613\n331#2,2:614\n329#2,4:616\n*S KotlinDebug\n*F\n+ 1 DiySizeContentFragment.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizeContentFragment\n*L\n226#1:607,4\n236#1:611,2\n237#1:613\n236#1:614,2\n202#1:616,4\n*E\n"})
/* loaded from: classes10.dex */
public final class DiySizeContentFragment extends Fragment {
    public static final /* synthetic */ int y = 0;
    public ScrollView d;
    public LinearLayout e;
    public COUIEditText f;
    public COUIEditText g;
    public COUIEditText h;
    public TextView i;
    public TextView j;
    public TextView k;
    public a l;
    public boolean n;
    public int o;
    public boolean m = true;
    public final b p = new b(this, Looper.getMainLooper());
    public final an5 q = new an5(this);
    public final bn5 r = new bn5(this);
    public final cn5 s = new cn5(this);
    public final f t = new f(this);
    public final c u = new c(this);
    public final e v = new e(this);
    public final dn5 w = new dn5(this, 0);
    public final Lazy x = LazyKt.lazy(new d(this));

    /* compiled from: DiySizeContentFragment.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void H0(boolean z, boolean z2);
    }

    /* compiled from: DiySizeContentFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DiySizeContentFragment f15256a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DiySizeContentFragment diySizeContentFragment, Looper looper) {
            super(looper);
            this.f15256a = diySizeContentFragment;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.coui.appcompat.edittext.COUIEditText");
            ((COUIEditText) obj).setErrorState(true);
            int i = DiySizeContentFragment.y;
            this.f15256a.P1();
        }
    }

    /* compiled from: DiySizeContentFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DiySizeContentFragment f15257a;

        public c(DiySizeContentFragment diySizeContentFragment) {
            this.f15257a = diySizeContentFragment;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            boolean z;
            Intrinsics.checkNotNullParameter(editable, "s");
            DiySizeContentFragment diySizeContentFragment = this.f15257a;
            COUIEditText cOUIEditText = diySizeContentFragment.g;
            COUIEditText cOUIEditText2 = null;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText = null;
            }
            DiySizeContentFragment.M1(diySizeContentFragment, editable, cOUIEditText);
            DiySizeContentFragment.N1(diySizeContentFragment, editable);
            if (editable.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                COUIEditText cOUIEditText3 = diySizeContentFragment.g;
                if (cOUIEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                } else {
                    cOUIEditText2 = cOUIEditText3;
                }
                diySizeContentFragment.Y1(cOUIEditText2, false);
            }
            diySizeContentFragment.O1(false, true);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "inputText");
        }
    }

    /* compiled from: DiySizeContentFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Runnable> {
        final /* synthetic */ DiySizeContentFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(DiySizeContentFragment diySizeContentFragment) {
            super(0);
            this.this$0 = diySizeContentFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(DiySizeContentFragment diySizeContentFragment) {
            Intrinsics.checkNotNullParameter(diySizeContentFragment, "this$0");
            COUIEditText cOUIEditText = diySizeContentFragment.f;
            COUIEditText cOUIEditText2 = null;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText = null;
            }
            cOUIEditText.setFocusable(true);
            COUIEditText cOUIEditText3 = diySizeContentFragment.f;
            if (cOUIEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText3 = null;
            }
            cOUIEditText3.setFocusableInTouchMode(true);
            COUIEditText cOUIEditText4 = diySizeContentFragment.f;
            if (cOUIEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText4 = null;
            }
            cOUIEditText4.requestFocus();
            COUIEditText cOUIEditText5 = diySizeContentFragment.f;
            if (cOUIEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText5 = null;
            }
            Object systemService = cOUIEditText5.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            COUIEditText cOUIEditText6 = diySizeContentFragment.f;
            if (cOUIEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            } else {
                cOUIEditText2 = cOUIEditText6;
            }
            inputMethodManager.showSoftInput(cOUIEditText2, 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new s3o(this.this$0, 9);
        }
    }

    /* compiled from: DiySizeContentFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DiySizeContentFragment f15258a;

        public e(DiySizeContentFragment diySizeContentFragment) {
            this.f15258a = diySizeContentFragment;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            boolean z;
            Intrinsics.checkNotNullParameter(editable, "s");
            DiySizeContentFragment diySizeContentFragment = this.f15258a;
            COUIEditText cOUIEditText = diySizeContentFragment.h;
            COUIEditText cOUIEditText2 = null;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                cOUIEditText = null;
            }
            DiySizeContentFragment.M1(diySizeContentFragment, editable, cOUIEditText);
            DiySizeContentFragment.N1(diySizeContentFragment, editable);
            if (editable.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                COUIEditText cOUIEditText3 = diySizeContentFragment.h;
                if (cOUIEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                } else {
                    cOUIEditText2 = cOUIEditText3;
                }
                diySizeContentFragment.Y1(cOUIEditText2, false);
            }
            diySizeContentFragment.S1(false, true);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "inputText");
        }
    }

    /* compiled from: DiySizeContentFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DiySizeContentFragment f15259a;

        public f(DiySizeContentFragment diySizeContentFragment) {
            this.f15259a = diySizeContentFragment;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            boolean z;
            Intrinsics.checkNotNullParameter(editable, "s");
            DiySizeContentFragment diySizeContentFragment = this.f15259a;
            COUIEditText cOUIEditText = diySizeContentFragment.f;
            COUIEditText cOUIEditText2 = null;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText = null;
            }
            DiySizeContentFragment.M1(diySizeContentFragment, editable, cOUIEditText);
            DiySizeContentFragment.N1(diySizeContentFragment, editable);
            if (editable.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                COUIEditText cOUIEditText3 = diySizeContentFragment.f;
                if (cOUIEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                } else {
                    cOUIEditText2 = cOUIEditText3;
                }
                diySizeContentFragment.Y1(cOUIEditText2, false);
            }
            diySizeContentFragment.T1(false, true);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "inputText");
        }
    }

    public static final void M1(DiySizeContentFragment diySizeContentFragment, Editable editable, COUIEditText cOUIEditText) {
        boolean z;
        diySizeContentFragment.getClass();
        String obj = editable.toString();
        if (obj.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String substring = obj.substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            if (Intrinsics.areEqual(substring, "0")) {
                String substring2 = obj.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                cOUIEditText.setText(substring2);
            }
        }
    }

    public static final void N1(DiySizeContentFragment diySizeContentFragment, Editable editable) {
        diySizeContentFragment.getClass();
        if (editable.length() >= 9) {
            kim.g(R$string.picture3d_aiidphoto_hint_exceed_limit);
        }
    }

    public final void O1(boolean z, boolean z2) {
        COUIEditText cOUIEditText;
        TextView textView;
        COUIEditText cOUIEditText2;
        TextView textView2;
        if (this.m) {
            COUIEditText cOUIEditText3 = this.g;
            if (cOUIEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText2 = null;
            } else {
                cOUIEditText2 = cOUIEditText3;
            }
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightErrorText");
                textView2 = null;
            } else {
                textView2 = textView3;
            }
            R1(z, cOUIEditText2, textView2, 1000, 100, R$plurals.picture3d_aiidphoto_hint_height_smaller_than_pixel, R$plurals.picture3d_aiidphoto_hint_height_larger_than_pixel, z2);
            return;
        }
        COUIEditText cOUIEditText4 = this.g;
        if (cOUIEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            cOUIEditText = null;
        } else {
            cOUIEditText = cOUIEditText4;
        }
        TextView textView4 = this.j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightErrorText");
            textView = null;
        } else {
            textView = textView4;
        }
        R1(z, cOUIEditText, textView, 90, 9, R$plurals.picture3d_aiidphoto_hint_height_smaller_than_millimeter, R$plurals.picture3d_aiidphoto_hint_height_larger_than_millimeter, z2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0079, code lost:
        if (W1(r2) != false) goto L_0x007b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean P1() {
        /*
            r6 = this;
            com.coui.appcompat.edittext.COUIEditText r0 = r6.f
            java.lang.String r1 = "widthEditText"
            r2 = 0
            if (r0 != 0) goto L_0x000c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L_0x000c:
            android.text.Editable r0 = r0.getText()
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L_0x001d
            int r0 = r0.length()
            if (r0 != 0) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r0 = r3
            goto L_0x001e
        L_0x001d:
            r0 = r4
        L_0x001e:
            java.lang.String r5 = "heightEditText"
            if (r0 != 0) goto L_0x003f
            com.coui.appcompat.edittext.COUIEditText r0 = r6.g
            if (r0 != 0) goto L_0x002a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        L_0x002a:
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L_0x0039
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r0 = r3
            goto L_0x003a
        L_0x0039:
            r0 = r4
        L_0x003a:
            if (r0 == 0) goto L_0x003d
            goto L_0x003f
        L_0x003d:
            r0 = r3
            goto L_0x0040
        L_0x003f:
            r0 = r4
        L_0x0040:
            if (r0 == 0) goto L_0x004e
            com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment$a r0 = r6.l
            if (r0 == 0) goto L_0x004d
            boolean r6 = r6.V1()
            r0.H0(r3, r6)
        L_0x004d:
            return r3
        L_0x004e:
            com.coui.appcompat.edittext.COUIEditText r0 = r6.f
            if (r0 != 0) goto L_0x0056
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L_0x0056:
            boolean r0 = r6.W1(r0)
            if (r0 != 0) goto L_0x007b
            com.coui.appcompat.edittext.COUIEditText r0 = r6.g
            if (r0 != 0) goto L_0x0064
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        L_0x0064:
            boolean r0 = r6.W1(r0)
            if (r0 != 0) goto L_0x007b
            com.coui.appcompat.edittext.COUIEditText r0 = r6.h
            if (r0 != 0) goto L_0x0074
            java.lang.String r0 = "sizeEditText"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L_0x0075
        L_0x0074:
            r2 = r0
        L_0x0075:
            boolean r0 = r6.W1(r2)
            if (r0 == 0) goto L_0x007c
        L_0x007b:
            r3 = r4
        L_0x007c:
            com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment$a r0 = r6.l
            if (r0 == 0) goto L_0x0089
            r1 = r3 ^ 1
            boolean r6 = r6.V1()
            r0.H0(r1, r6)
        L_0x0089:
            r6 = r3 ^ 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment.P1():boolean");
    }

    public final void Q1(boolean z) {
        boolean z2;
        String str;
        Resources resources;
        boolean z3 = false;
        COUIEditText cOUIEditText = null;
        if (!z) {
            COUIEditText cOUIEditText2 = this.f;
            if (cOUIEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText2 = null;
            }
            Editable text = cOUIEditText2.getText();
            if (text == null || text.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                COUIEditText cOUIEditText3 = this.g;
                if (cOUIEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                    cOUIEditText3 = null;
                }
                Editable text2 = cOUIEditText3.getText();
                if (text2 == null || text2.length() == 0) {
                    z3 = true;
                }
                if (!z3) {
                    COUIEditText cOUIEditText4 = this.g;
                    if (cOUIEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                        cOUIEditText4 = null;
                    }
                    if (!W1(cOUIEditText4)) {
                        COUIEditText cOUIEditText5 = this.f;
                        if (cOUIEditText5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                            cOUIEditText5 = null;
                        }
                        int parseInt = Integer.parseInt(String.valueOf(cOUIEditText5.getText()));
                        COUIEditText cOUIEditText6 = this.g;
                        if (cOUIEditText6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                            cOUIEditText6 = null;
                        }
                        if (parseInt > Integer.parseInt(String.valueOf(cOUIEditText6.getText()))) {
                            TextView textView = this.j;
                            if (textView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("heightErrorText");
                                textView = null;
                            }
                            FragmentActivity activity = getActivity();
                            if (activity == null || (resources = activity.getResources()) == null) {
                                str = null;
                            } else {
                                str = resources.getString(R$string.picture3d_aiidphoto_hint_with_larger_than_height);
                            }
                            textView.setText(str);
                            COUIEditText cOUIEditText7 = this.g;
                            if (cOUIEditText7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                            } else {
                                cOUIEditText = cOUIEditText7;
                            }
                            Y1(cOUIEditText, true);
                            this.n = true;
                        }
                    }
                }
            }
        } else if (this.n) {
            COUIEditText cOUIEditText8 = this.g;
            if (cOUIEditText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            } else {
                cOUIEditText = cOUIEditText8;
            }
            Y1(cOUIEditText, false);
            this.n = false;
        }
    }

    public final void R1(boolean z, COUIEditText cOUIEditText, TextView textView, int i, int i2, int i3, int i4, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        Resources resources;
        Resources resources2;
        boolean z6 = false;
        if (!z) {
            Editable text = cOUIEditText.getText();
            if (text == null || text.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                int parseInt = Integer.parseInt(String.valueOf(cOUIEditText.getText()));
                if (parseInt > i) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (parseInt < i2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z4 || (z5 && !z2)) {
                    z6 = true;
                }
                Y1(cOUIEditText, z6);
                String str = null;
                if (z4) {
                    FragmentActivity activity = getActivity();
                    if (!(activity == null || (resources2 = activity.getResources()) == null)) {
                        str = resources2.getQuantityString(i3, i, Integer.valueOf(i));
                    }
                } else if (!z5 || z2) {
                    str = "";
                } else {
                    FragmentActivity activity2 = getActivity();
                    if (!(activity2 == null || (resources = activity2.getResources()) == null)) {
                        str = resources.getQuantityString(i4, i2, Integer.valueOf(i2));
                    }
                }
                textView.setText(str);
                return;
            }
            return;
        }
        Y1(cOUIEditText, false);
    }

    public final void S1(boolean z, boolean z2) {
        COUIEditText cOUIEditText;
        TextView textView;
        COUIEditText cOUIEditText2 = this.h;
        if (cOUIEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
            cOUIEditText = null;
        } else {
            cOUIEditText = cOUIEditText2;
        }
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeErrorText");
            textView = null;
        } else {
            textView = textView2;
        }
        R1(z, cOUIEditText, textView, 500, 5, R$plurals.picture3d_aiidphoto_hint_size_smaller_than_kb, R$plurals.picture3d_aiidphoto_hint_size_larger_than_kb, z2);
    }

    public final void T1(boolean z, boolean z2) {
        COUIEditText cOUIEditText;
        TextView textView;
        COUIEditText cOUIEditText2;
        TextView textView2;
        if (this.m) {
            COUIEditText cOUIEditText3 = this.f;
            if (cOUIEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText2 = null;
            } else {
                cOUIEditText2 = cOUIEditText3;
            }
            TextView textView3 = this.i;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthErrorText");
                textView2 = null;
            } else {
                textView2 = textView3;
            }
            R1(z, cOUIEditText2, textView2, 1000, 100, R$plurals.picture3d_aiidphoto_hint_width_smaller_than_pixel, R$plurals.picture3d_aiidphoto_hint_width_larger_than_pixel, z2);
            return;
        }
        COUIEditText cOUIEditText4 = this.f;
        if (cOUIEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText = null;
        } else {
            cOUIEditText = cOUIEditText4;
        }
        TextView textView4 = this.i;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthErrorText");
            textView = null;
        } else {
            textView = textView4;
        }
        R1(z, cOUIEditText, textView, 90, 9, R$plurals.picture3d_aiidphoto_hint_width_smaller_than_millimeter, R$plurals.picture3d_aiidphoto_hint_width_larger_than_millimeter, z2);
    }

    public final void U1() {
        ScrollView scrollView = this.d;
        COUIEditText cOUIEditText = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
            scrollView = null;
        }
        scrollView.scrollTo(0, 0);
        COUIEditText cOUIEditText2 = this.f;
        if (cOUIEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText2 = null;
        }
        cOUIEditText2.requestFocus();
        COUIEditText cOUIEditText3 = this.f;
        if (cOUIEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText3 = null;
        }
        Editable text = cOUIEditText3.getText();
        if (text != null) {
            text.clear();
        }
        COUIEditText cOUIEditText4 = this.g;
        if (cOUIEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            cOUIEditText4 = null;
        }
        Editable text2 = cOUIEditText4.getText();
        if (text2 != null) {
            text2.clear();
        }
        COUIEditText cOUIEditText5 = this.h;
        if (cOUIEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
        } else {
            cOUIEditText = cOUIEditText5;
        }
        cOUIEditText.setText("500");
    }

    public final boolean V1() {
        boolean z;
        boolean z2;
        COUIEditText cOUIEditText = this.f;
        COUIEditText cOUIEditText2 = null;
        if (cOUIEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText = null;
        }
        Editable text = cOUIEditText.getText();
        if (text == null || text.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            COUIEditText cOUIEditText3 = this.g;
            if (cOUIEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            } else {
                cOUIEditText2 = cOUIEditText3;
            }
            Editable text2 = cOUIEditText2.getText();
            if (text2 == null || text2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return false;
            }
        }
        return true;
    }

    public final boolean W1(COUIEditText cOUIEditText) {
        int i;
        COUIEditText cOUIEditText2 = this.f;
        COUIEditText cOUIEditText3 = null;
        if (cOUIEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText2 = null;
        }
        if (Intrinsics.areEqual(cOUIEditText, cOUIEditText2)) {
            i = 0;
        } else {
            COUIEditText cOUIEditText4 = this.g;
            if (cOUIEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            } else {
                cOUIEditText3 = cOUIEditText4;
            }
            if (Intrinsics.areEqual(cOUIEditText, cOUIEditText3)) {
                i = 1;
            } else {
                i = 2;
            }
        }
        if (this.p.hasMessages(i) || cOUIEditText.isErrorState()) {
            return true;
        }
        return false;
    }

    public final void X1() {
        COUIEditText cOUIEditText;
        COUIEditText cOUIEditText2 = this.f;
        COUIEditText cOUIEditText3 = null;
        if (cOUIEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText2 = null;
        }
        int i = this.o;
        if (i == 0) {
            cOUIEditText = this.f;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText2 = cOUIEditText3;
            }
            cOUIEditText3 = cOUIEditText;
            cOUIEditText2 = cOUIEditText3;
        } else if (i == 1) {
            cOUIEditText = this.g;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText2 = cOUIEditText3;
            }
            cOUIEditText3 = cOUIEditText;
            cOUIEditText2 = cOUIEditText3;
        } else if (i == 2) {
            cOUIEditText = this.h;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                cOUIEditText2 = cOUIEditText3;
            }
            cOUIEditText3 = cOUIEditText;
            cOUIEditText2 = cOUIEditText3;
        }
        cOUIEditText2.requestFocus();
        cOUIEditText2.setFocusable(true);
        cOUIEditText2.setFocusableInTouchMode(true);
    }

    public final void Y1(COUIEditText cOUIEditText, boolean z) {
        int i;
        COUIEditText cOUIEditText2 = this.f;
        COUIEditText cOUIEditText3 = null;
        if (cOUIEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText2 = null;
        }
        if (Intrinsics.areEqual(cOUIEditText, cOUIEditText2)) {
            i = 0;
        } else {
            COUIEditText cOUIEditText4 = this.g;
            if (cOUIEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            } else {
                cOUIEditText3 = cOUIEditText4;
            }
            if (Intrinsics.areEqual(cOUIEditText, cOUIEditText3)) {
                i = 1;
            } else {
                i = 2;
            }
        }
        b bVar = this.p;
        bVar.removeMessages(i);
        if (z) {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.obj = cOUIEditText;
            bVar.sendMessageDelayed(obtain, 50);
            return;
        }
        cOUIEditText.setErrorState(false);
        P1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        ScrollView scrollView = 0;
        if (configuration.orientation != 2 || !COUIResponsiveUtils.isSmallScreenDp(configuration.screenHeightDp)) {
            ScrollView scrollView2 = this.d;
            if (scrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
                scrollView2 = null;
            }
            ViewGroup.LayoutParams layoutParams = scrollView2.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                LinearLayout linearLayout = this.e;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                    linearLayout = null;
                }
                int height = linearLayout.getHeight();
                LinearLayout linearLayout2 = this.e;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                    linearLayout2 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                }
                if (marginLayoutParams != null) {
                    i = marginLayoutParams.topMargin;
                } else {
                    i = 0;
                }
                layoutParams2.height = height + i;
                scrollView2.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ScrollView scrollView3 = this.d;
        if (scrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
        } else {
            scrollView = scrollView3;
        }
        ViewGroup.LayoutParams layoutParams4 = scrollView.getLayoutParams();
        if (layoutParams4 != null) {
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
            layoutParams5.height = ResourceUtils.a(getContext(), (float) configuration.screenHeightDp) - (getResources().getDimensionPixelSize(R$dimen.picture3d_editor_panel_viewpager_margin_bottom) + (getResources().getDimensionPixelSize(R$dimen.picture3d_editor_panel_viewpager_margin_top) + (getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_bottom_sheet_margin_bottom_smallland_default) + (getResources().getDimensionPixelSize(com.support.tablayout.R$dimen.tablayout_small_layout_height) + getResources().getDimensionPixelSize(com.support.toolbar.R$dimen.toolbar_min_height)))));
            scrollView.setLayoutParams(layoutParams5);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout;
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        Integer num;
        Integer num2;
        Integer num3;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        boolean z4 = false;
        View inflate = layoutInflater.inflate(R$layout.picture3d_aiidphoto_size_fragment_layout, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        View findViewById = inflate.findViewById(R$id.sl_container);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.d = (ScrollView) findViewById;
        View findViewById2 = inflate.findViewById(R$id.cet_width);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.f = (COUIEditText) findViewById2;
        View findViewById3 = inflate.findViewById(R$id.cet_height);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.g = (COUIEditText) findViewById3;
        View findViewById4 = inflate.findViewById(R$id.cet_size);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.h = (COUIEditText) findViewById4;
        View findViewById5 = inflate.findViewById(R$id.tv_width_error);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.i = (TextView) findViewById5;
        View findViewById6 = inflate.findViewById(R$id.tv_height_error);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.j = (TextView) findViewById6;
        View findViewById7 = inflate.findViewById(R$id.tv_size_error);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.k = (TextView) findViewById7;
        View findViewById8 = inflate.findViewById(R$id.content_container);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.e = (LinearLayout) findViewById8;
        ScrollView scrollView = this.d;
        COUIEditText cOUIEditText = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
            scrollView = null;
        }
        ViewParent parent = scrollView.getParent();
        if (parent instanceof FrameLayout) {
            frameLayout = (FrameLayout) parent;
        } else {
            frameLayout = null;
        }
        if (frameLayout != null) {
            frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(this.w);
        }
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getInt("args_type") != 0) {
            z = false;
        } else {
            z = true;
        }
        this.m = z;
        if (z) {
            COUIEditText cOUIEditText2 = this.f;
            if (cOUIEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText2 = null;
            }
            cOUIEditText2.setHint("100 - 1000");
            COUIEditText cOUIEditText3 = this.g;
            if (cOUIEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText3 = null;
            }
            cOUIEditText3.setHint("100 - 1000");
            str = "px";
        } else {
            COUIEditText cOUIEditText4 = this.f;
            if (cOUIEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText4 = null;
            }
            cOUIEditText4.setHint("9 - 90");
            COUIEditText cOUIEditText5 = this.g;
            if (cOUIEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText5 = null;
            }
            cOUIEditText5.setHint("9 - 90");
            str = "mm";
        }
        COUIEditText cOUIEditText6 = this.h;
        if (cOUIEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
            cOUIEditText6 = null;
        }
        cOUIEditText6.setHint("5 - 500");
        ((TextView) inflate.findViewById(R$id.tv_width_unit)).setText(str);
        ((TextView) inflate.findViewById(R$id.tv_height_unit)).setText(str);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || arguments2.getInt("args_width") != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            COUIEditText cOUIEditText7 = this.f;
            if (cOUIEditText7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText7 = null;
            }
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                num3 = Integer.valueOf(arguments3.getInt("args_width"));
            } else {
                num3 = null;
            }
            cOUIEditText7.setText(String.valueOf(num3));
        }
        Bundle arguments4 = getArguments();
        if (arguments4 == null || arguments4.getInt("args_height") != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            COUIEditText cOUIEditText8 = this.g;
            if (cOUIEditText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText8 = null;
            }
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                num2 = Integer.valueOf(arguments5.getInt("args_height"));
            } else {
                num2 = null;
            }
            cOUIEditText8.setText(String.valueOf(num2));
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null && arguments6.getInt("args_size") == 0) {
            z4 = true;
        }
        if (!z4) {
            COUIEditText cOUIEditText9 = this.h;
            if (cOUIEditText9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                cOUIEditText9 = null;
            }
            Bundle arguments7 = getArguments();
            if (arguments7 != null) {
                num = Integer.valueOf(arguments7.getInt("args_size"));
            } else {
                num = null;
            }
            cOUIEditText9.setText(String.valueOf(num));
        }
        COUICardListHelper.setItemCardBackground(inflate.findViewById(R$id.width_item), 1);
        COUICardListHelper.setItemCardBackground(inflate.findViewById(R$id.height_item), 2);
        COUICardListHelper.setItemCardBackground(inflate.findViewById(R$id.size_item), 3);
        COUIEditText cOUIEditText10 = this.f;
        if (cOUIEditText10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText10 = null;
        }
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthErrorText");
            textView = null;
        }
        new ec7(cOUIEditText10, textView);
        COUIEditText cOUIEditText11 = this.g;
        if (cOUIEditText11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            cOUIEditText11 = null;
        }
        TextView textView2 = this.j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightErrorText");
            textView2 = null;
        }
        new ec7(cOUIEditText11, textView2);
        COUIEditText cOUIEditText12 = this.h;
        if (cOUIEditText12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
            cOUIEditText12 = null;
        }
        TextView textView3 = this.k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeErrorText");
            textView3 = null;
        }
        new ec7(cOUIEditText12, textView3);
        COUIEditText cOUIEditText13 = this.f;
        if (cOUIEditText13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText13 = null;
        }
        cOUIEditText13.setOnFocusChangeListener(this.q);
        COUIEditText cOUIEditText14 = this.g;
        if (cOUIEditText14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            cOUIEditText14 = null;
        }
        cOUIEditText14.setOnFocusChangeListener(this.r);
        COUIEditText cOUIEditText15 = this.h;
        if (cOUIEditText15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
            cOUIEditText15 = null;
        }
        cOUIEditText15.setOnFocusChangeListener(this.s);
        COUIEditText cOUIEditText16 = this.f;
        if (cOUIEditText16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText16 = null;
        }
        cOUIEditText16.addTextChangedListener(this.t);
        COUIEditText cOUIEditText17 = this.g;
        if (cOUIEditText17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
            cOUIEditText17 = null;
        }
        cOUIEditText17.addTextChangedListener(this.u);
        COUIEditText cOUIEditText18 = this.h;
        if (cOUIEditText18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
        } else {
            cOUIEditText = cOUIEditText18;
        }
        cOUIEditText.addTextChangedListener(this.v);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        FrameLayout frameLayout;
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        COUIEditText cOUIEditText = this.f;
        if (cOUIEditText != null) {
            COUIEditText cOUIEditText2 = null;
            cOUIEditText.setOnFocusChangeListener(null);
            COUIEditText cOUIEditText3 = this.g;
            if (cOUIEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText3 = null;
            }
            cOUIEditText3.setOnFocusChangeListener(null);
            COUIEditText cOUIEditText4 = this.h;
            if (cOUIEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                cOUIEditText4 = null;
            }
            cOUIEditText4.setOnFocusChangeListener(null);
            COUIEditText cOUIEditText5 = this.f;
            if (cOUIEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText5 = null;
            }
            cOUIEditText5.removeTextChangedListener(this.t);
            COUIEditText cOUIEditText6 = this.g;
            if (cOUIEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText6 = null;
            }
            cOUIEditText6.removeTextChangedListener(this.u);
            COUIEditText cOUIEditText7 = this.h;
            if (cOUIEditText7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                cOUIEditText7 = null;
            }
            cOUIEditText7.removeTextChangedListener(this.v);
            ScrollView scrollView = this.d;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
                scrollView = null;
            }
            ViewParent parent = scrollView.getParent();
            if (parent instanceof FrameLayout) {
                frameLayout = (FrameLayout) parent;
            } else {
                frameLayout = null;
            }
            if (!(frameLayout == null || (viewTreeObserver = frameLayout.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.w);
            }
            COUIEditText cOUIEditText8 = this.f;
            if (cOUIEditText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            } else {
                cOUIEditText2 = cOUIEditText8;
            }
            cOUIEditText2.removeCallbacks((Runnable) this.x.getValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        COUIEditText cOUIEditText = this.f;
        if (cOUIEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
            cOUIEditText = null;
        }
        cOUIEditText.postDelayed((Runnable) this.x.getValue(), 300);
    }
}
