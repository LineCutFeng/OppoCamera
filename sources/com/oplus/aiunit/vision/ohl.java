package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.supertext.core.view.ExtractionIconView;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextBusiness.kt */
@SourceDebugExtension({"SMAP\nSuperTextBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextBusiness.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/recognize/view/SuperTextBusiness\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,325:1\n262#2,2:326\n260#2:328\n*S KotlinDebug\n*F\n+ 1 SuperTextBusiness.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/recognize/view/SuperTextBusiness\n*L\n45#1:326,2\n128#1:328\n*E\n"})
/* loaded from: classes10.dex */
public final class ohl {

    /* renamed from: a  reason: collision with root package name */
    public Function0<Unit> f8061a;
    public boolean b;
    public boolean c;
    public ExtractionIconView d;
    public SuperTextSelectionLayout e;
    public Function1<? super Boolean, Unit> f;
    public Function1<? super Boolean, Unit> g;
    public Function1<? super Boolean, Unit> h;

    /* compiled from: SuperTextBusiness.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8062a;

        static {
            int[] iArr = new int[ExtractionIconView.AnimType.values().length];
            try {
                iArr[ExtractionIconView.AnimType.START_LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExtractionIconView.AnimType.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExtractionIconView.AnimType.END_LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8062a = iArr;
        }
    }

    public final boolean a() {
        boolean z;
        SuperTextSelectionLayout superTextSelectionLayout = this.e;
        if (superTextSelectionLayout == null || !superTextSelectionLayout.b()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        SuperTextSelectionLayout superTextSelectionLayout2 = this.e;
        if (superTextSelectionLayout2 != null) {
            superTextSelectionLayout2.a();
        }
        return true;
    }

    public final void b(boolean z) {
        if (this.c != z) {
            SuperTextSelectionLayout superTextSelectionLayout = this.e;
            if (superTextSelectionLayout != null) {
                SuperTextView superTextView = superTextSelectionLayout.h;
                superTextView.setEnableHighlight(z);
                superTextView.setLinkLineVisible(z);
                if (z) {
                    superTextView.c();
                } else {
                    superTextView.f.a(false, null, true);
                    superTextView.setDoubleClickEnable(false);
                    superTextView.d.p = true;
                    superTextView.k();
                }
            }
            this.c = z;
        }
    }
}
