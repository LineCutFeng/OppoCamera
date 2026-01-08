package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.v9j;
import com.oplus.aiunit.vision.z8j;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class ab2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<fue> $paths;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper bottomMenuHelper) {
            super(0);
            this.this$0 = bottomMenuHelper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            nrj nrj;
            nxc nxc = this.this$0.e;
            if (nxc != null) {
                nxc.a();
            }
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference != null && (nrj = weakReference.get()) != null) {
                nrj.exitSelectionMode();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ab2(BottomMenuHelper bottomMenuHelper, List<fue> list) {
        super(0);
        this.this$0 = bottomMenuHelper;
        this.$paths = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        BaseActivity baseActivity;
        WeakReference<BaseActivity> weakReference = this.this$0.f13559a;
        if (weakReference != null && (baseActivity = weakReference.get()) != null) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            v9j v9j = new v9j();
            int size = this.$paths.size();
            a aVar = new a(this.this$0);
            Intrinsics.checkNotNullParameter(baseActivity, "context");
            boolean c = v9j.c();
            v9j.b bVar = v9j.c;
            if (c) {
                z8j.a aVar2 = new z8j.a(baseActivity);
                COUIThemeOverlay.getInstance().applyThemeOverlays(baseActivity);
                aVar2.e = aVar2.c().getString(R$string.base_encrypt_progress_title_with_chip);
                aVar2.g = size;
                aVar2.e(false);
                aVar2.g(new DialogInterface.OnCancelListener(aVar) { // from class: com.oplus.aiunit.vision.r9j

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function0 f9343a;

                    {
                        this.f9343a = r1;
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        Function0 function0 = this.f9343a;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
                int i = R$string.common_cancel;
                azk azk = new azk(aVar, 2);
                aVar2.i = aVar2.c().getString(i);
                aVar2.h = azk;
                aVar2.h(new bzk(aVar, 1));
                z8j z8j = new z8j(aVar2);
                z8j.f = aVar2.e;
                z8j.h = aVar2.f;
                z8j.i = aVar2.g;
                z8j.v = aVar2.i;
                z8j.g = aVar2.h;
                bi5.a(z8j.b, new w9j(aVar, z8j));
                v9j.b = z8j;
                z8j.j(bVar);
            } else {
                h6i.a aVar3 = new h6i.a(baseActivity, true);
                COUIThemeOverlay.getInstance().applyThemeOverlays(baseActivity);
                aVar3.i(R$string.base_encrypt_progress_text);
                aVar3.e(false);
                aVar3.g(new DialogInterface.OnCancelListener(aVar) { // from class: com.oplus.aiunit.vision.s9j

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function0 f9814a;

                    {
                        this.f9814a = r1;
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        Function0 function0 = this.f9814a;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
                aVar3.f8573a.setPositiveButton(17039360, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(aVar) { // from class: com.oplus.aiunit.vision.t9j

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function0 f10260a;

                    {
                        this.f10260a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        Function0 function0 = this.f10260a;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
                aVar3.h(new DialogInterface.OnKeyListener(aVar) { // from class: com.oplus.aiunit.vision.u9j

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function0 f10708a;

                    {
                        this.f10708a = r1;
                    }

                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                        if (i2 != 4 || keyEvent.getAction() != 1) {
                            return false;
                        }
                        Function0 function0 = this.f10708a;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        dialogInterface.dismiss();
                        return true;
                    }
                });
                h6i k = aVar3.a();
                bi5.a(k.b, new x9j(aVar, k));
                v9j.f11155a = k;
                k.j(bVar);
            }
            bottomMenuHelper.k = v9j;
            v9j v9j2 = this.this$0.k;
            if (v9j2 != null) {
                t3c.a().postDelayed(v9j2.g, 300);
            }
        }
    }
}
